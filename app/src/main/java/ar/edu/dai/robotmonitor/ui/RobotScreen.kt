package ar.edu.dai.robotmonitor.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Conecta con el ViewModel. La pantalla solo dibuja el estado y avisa acciones. */
@Composable
fun RobotRoute(vm: RobotViewModel) {
    val estado by vm.uiState.collectAsStateWithLifecycle()
    val operador by vm.operador.collectAsStateWithLifecycle()
    RobotScreen(
        estado = estado,
        operador = operador,
        onActualizar = vm::actualizar,
        onCriticos = vm::alternarCriticos,
        onBuscar = vm::buscar,
        onSolicitar = vm::solicitar,
        onConsultarOperador = vm::consultarOperador
    )
}

@Composable
fun RobotScreen(
    estado: RobotUiState,
    operador: OperadorUi,
    onActualizar: () -> Unit,
    onCriticos: (Boolean) -> Unit,
    onBuscar: (String) -> Unit,
    onSolicitar: (String) -> Unit,
    onConsultarOperador: () -> Unit
) {
    val hora = remember { SimpleDateFormat("HH:mm:ss", Locale.getDefault()) }
    Scaffold { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Text("Robot Operations Monitor", style = MaterialTheme.typography.headlineSmall)
                Text("DAI · MVVM + Repository + Room", style = MaterialTheme.typography.labelMedium)
            }
            item {
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        Text("Operador", style = MaterialTheme.typography.titleSmall)
                        OutlinedButton(onClick = onConsultarOperador, enabled = !operador.cargando) {
                            Text("Consultar operador")
                        }
                        if (operador.cargando) LinearProgressIndicator(Modifier.fillMaxWidth())
                        Text(operador.mensaje, style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
            item {
                OutlinedTextField(value = estado.busqueda, onValueChange = onBuscar,
                    label = { Text("Buscar por nombre o ID") }, singleLine = true,
                    modifier = Modifier.fillMaxWidth())
            }
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(selected = !estado.soloCriticos, onClick = { onCriticos(false) },
                        label = { Text("Todos") })
                    FilterChip(selected = estado.soloCriticos, onClick = { onCriticos(true) },
                        label = { Text("Críticos (ERROR o batería < 20 %)") })
                }
            }
            item {
                Button(onClick = onActualizar, enabled = !estado.actualizando,
                    modifier = Modifier.fillMaxWidth()) { Text("Actualizar") }
                if (estado.actualizando) LinearProgressIndicator(Modifier.fillMaxWidth())
                estado.ultimaSincronizacion?.let {
                    Text("Última actualización correcta: ${hora.format(Date(it))}",
                        style = MaterialTheme.typography.bodySmall)
                }
            }
            when (estado.contenido) {
                Contenido.CARGA_INICIAL -> item { Text("Cargando la flota...") }
                Contenido.ERROR_SIN_DATOS -> item {
                    Text("No se pudo obtener la flota y no hay datos guardados: ${estado.errorActualizacion}",
                        color = MaterialTheme.colorScheme.error)
                    OutlinedButton(onClick = onActualizar, enabled = !estado.actualizando) { Text("Reintentar") }
                }
                Contenido.FLOTA_VACIA -> item {
                    estado.errorActualizacion?.let { AvisoDatosGuardados(it) }
                    Text("Flota vacía confirmada: el servidor informó cero robots.")
                }
                Contenido.CON_DATOS -> {
                    estado.errorActualizacion?.let { item { AvisoDatosGuardados(it) } }
                    item {
                        Text("Robots: ${estado.visibles.size} de ${estado.total}",
                            style = MaterialTheme.typography.titleMedium)
                    }
                    if (estado.visibles.isEmpty()) item { Text("Ningún robot cumple el filtro.") }
                    items(estado.visibles, key = { it.robot.id }) { item ->
                        RobotCard(item, onSolicitar = { onSolicitar(item.robot.id) })
                    }
                }
            }
        }
    }
}

@Composable
private fun AvisoDatosGuardados(error: String) {
    Text("No se pudo actualizar ($error). Se muestran los últimos datos guardados.",
        color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
}

@Composable
private fun RobotCard(item: RobotItem, onSolicitar: () -> Unit) {
    val r = item.robot
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text("${r.id} · ${r.name}", style = MaterialTheme.typography.titleMedium)
            Text("Sector: ${r.sector}")
            Text("Batería: ${r.battery} % · Estado: ${r.status}" + if (item.critico) " · CRÍTICO" else "",
                color = if (item.critico) Color(0xFFB3261E) else Color.Unspecified)
            LinearProgressIndicator(progress = { (r.battery / 100f).coerceIn(0f, 1f) },
                modifier = Modifier.fillMaxWidth())
            Text("Telemetría de hace ${item.antiguedadSeg} s", style = MaterialTheme.typography.bodySmall)
            Button(onClick = onSolicitar, enabled = item.motivoBloqueo == null,
                modifier = Modifier.fillMaxWidth()) { Text("Solicitar operación") }
            item.motivoBloqueo?.let {
                Text("No disponible: $it", style = MaterialTheme.typography.bodySmall)
            }
            item.solicitud?.let { Text(textoSolicitud(it), style = MaterialTheme.typography.bodyMedium) }
        }
    }
}

private fun textoSolicitud(s: EstadoSolicitud): String = when (s) {
    EstadoSolicitud.EnCurso -> "Solicitud en curso..."
    is EstadoSolicitud.Aceptada -> "Aceptada por el gateway (${s.detalle}). Aceptada no significa ejecutada."
    is EstadoSolicitud.Rechazada -> "Rechazada explícitamente: ${s.detalle}"
    is EstadoSolicitud.Desconocida -> "Resultado desconocido (${s.motivo}). No se reenvía sola: verificá el robot antes de volver a pedir."
    is EstadoSolicitud.NoPermitida -> "No se envió: ${s.motivo}"
}