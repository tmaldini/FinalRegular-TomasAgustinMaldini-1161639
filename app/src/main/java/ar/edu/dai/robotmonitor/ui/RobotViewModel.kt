package ar.edu.dai.robotmonitor.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.viewModelScope
import ar.edu.dai.robotmonitor.data.AppGraph
import ar.edu.dai.robotmonitor.domain.ResultadoActualizacion
import ar.edu.dai.robotmonitor.domain.ResultadoSolicitud
import ar.edu.dai.robotmonitor.domain.Robot
import ar.edu.dai.robotmonitor.domain.RobotRules
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** Estado de cada solicitud operativa. Vive en el ViewModel: sobrevive a la rotación y al segundo plano. */
sealed interface EstadoSolicitud {
    data object EnCurso : EstadoSolicitud
    data class Aceptada(val detalle: String) : EstadoSolicitud
    data class Rechazada(val detalle: String) : EstadoSolicitud
    data class Desconocida(val motivo: String) : EstadoSolicitud
    data class NoPermitida(val motivo: String) : EstadoSolicitud
}

/** Las cuatro situaciones de carga que pide la consigna. */
enum class Contenido { CARGA_INICIAL, FLOTA_VACIA, ERROR_SIN_DATOS, CON_DATOS }

data class RobotItem(
    val robot: Robot,
    val critico: Boolean,
    val antiguedadSeg: Long,
    val motivoBloqueo: String?,      // null = se puede solicitar
    val solicitud: EstadoSolicitud?
)

data class RobotUiState(
    val contenido: Contenido = Contenido.CARGA_INICIAL,
    val actualizando: Boolean = false,
    val errorActualizacion: String? = null,   // con datos: se muestra como aviso, sin esconder la lista
    val ultimaSincronizacion: Long? = null,
    val soloCriticos: Boolean = false,
    val busqueda: String = "",
    val visibles: List<RobotItem> = emptyList(),
    val total: Int = 0
)

data class OperadorUi(val cargando: Boolean = false, val mensaje: String = "Sin consulta")

private data class Sincronizacion(val actualizando: Boolean = false, val error: String? = null)
private data class Datos(val robots: List<Robot>, val ultima: Long?)
private data class Filtros(val soloCriticos: Boolean, val busqueda: String)

class RobotViewModel(app: Application, private val saved: SavedStateHandle) : AndroidViewModel(app) {
    private val repo = AppGraph.repository(app)

    // Filtro y búsqueda en SavedStateHandle: sobreviven a la rotación (y a la muerte del proceso).
    private val soloCriticos = saved.getStateFlow(KEY_CRITICOS, false)
    private val busqueda = saved.getStateFlow(KEY_BUSQUEDA, "")

    // Tapa y vidrio: privados mutables, públicos de solo lectura.
    private val _sync = MutableStateFlow(Sincronizacion())
    private val _solicitudes = MutableStateFlow<Map<String, EstadoSolicitud>>(emptyMap())
    private val _operador = MutableStateFlow(OperadorUi())
    val operador: StateFlow<OperadorUi> = _operador.asStateFlow()

    // Última flota de Room, siempre disponible para validar acciones (aunque nadie mire la pantalla).
    private val flotaActual = repo.robots.stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    // Reloj de 1 s: la antigüedad (y por lo tanto si se puede solicitar) se recalcula sola.
    private val reloj = flow { while (true) { emit(System.currentTimeMillis()); delay(1_000) } }

    private val datos = combine(repo.robots, repo.ultimaSincronizacion) { r, u -> Datos(r, u) }
    private val filtros = combine(soloCriticos, busqueda) { c, b -> Filtros(c, b) }

    // Filtro reactivo: se recalcula cuando cambia la flota, el filtro, la búsqueda, una solicitud o el reloj.
    val uiState: StateFlow<RobotUiState> =
        combine(datos, filtros, _sync, _solicitudes, reloj) { d, f, s, sol, ahora ->
            construir(d, f, s, sol, ahora)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), RobotUiState())

    init { actualizar() }   // carga inicial controlada: una vez por ViewModel, no por recomposición

    fun actualizar() {
        if (_sync.value.actualizando) return
        _sync.value = Sincronizacion(actualizando = true, error = _sync.value.error)
        viewModelScope.launch {
            val r = repo.actualizar()
            _sync.value = Sincronizacion(
                actualizando = false,
                error = (r as? ResultadoActualizacion.Fallo)?.mensaje
            )
        }
    }

    fun alternarCriticos(valor: Boolean) { saved[KEY_CRITICOS] = valor }
    fun buscar(texto: String) { saved[KEY_BUSQUEDA] = texto }

    /** Validación real de la acción (no solo el botón deshabilitado). */
    fun solicitar(id: String) {
        if (_solicitudes.value[id] is EstadoSolicitud.EnCurso) return   // sin duplicados
        val robot = flotaActual.value.firstOrNull { it.id == id }
        val motivo = if (robot == null) "El robot ya no está en la flota."
        else RobotRules.motivoBloqueo(robot, System.currentTimeMillis(), solicitudEnCurso = false)
        if (motivo != null) {
            _solicitudes.update { it + (id to EstadoSolicitud.NoPermitida(motivo)) }
            return
        }
        _solicitudes.update { it + (id to EstadoSolicitud.EnCurso) }
        viewModelScope.launch {
            val estado = when (val r = repo.solicitarOperacion(id)) {
                is ResultadoSolicitud.Aceptada -> EstadoSolicitud.Aceptada(r.detalle)
                is ResultadoSolicitud.Rechazada -> EstadoSolicitud.Rechazada(r.detalle)
                is ResultadoSolicitud.Desconocida -> EstadoSolicitud.Desconocida(r.motivo)
            }
            _solicitudes.update { it + (id to estado) }
            // No se reenvía nada automáticamente: si es Desconocida, decide el operador.
        }
    }

    fun consultarOperador() {
        if (_operador.value.cargando) return
        _operador.value = OperadorUi(cargando = true, mensaje = "Consultando operador...")
        viewModelScope.launch {
            _operador.value = OperadorUi(cargando = false, mensaje = repo.consultarOperador())
        }
    }

    private fun construir(
        d: Datos, f: Filtros, s: Sincronizacion, sol: Map<String, EstadoSolicitud>, ahora: Long
    ): RobotUiState {
        val contenido = when {
            d.robots.isNotEmpty() -> Contenido.CON_DATOS
            d.ultima != null -> Contenido.FLOTA_VACIA                 // hubo un 200 con lista vacía
            s.error != null && !s.actualizando -> Contenido.ERROR_SIN_DATOS
            else -> Contenido.CARGA_INICIAL
        }
        val texto = f.busqueda.trim()
        val visibles = d.robots
            .filter { !f.soloCriticos || RobotRules.esCritico(it) }
            .filter { texto.isEmpty() || it.name.contains(texto, true) || it.id.contains(texto, true) }
            .map { r ->
                val enCurso = sol[r.id] is EstadoSolicitud.EnCurso
                RobotItem(
                    robot = r,
                    critico = RobotRules.esCritico(r),
                    antiguedadSeg = RobotRules.antiguedadMs(r, ahora) / 1000,
                    motivoBloqueo = RobotRules.motivoBloqueo(r, ahora, enCurso),
                    solicitud = sol[r.id]
                )
            }
        return RobotUiState(
            contenido = contenido,
            actualizando = s.actualizando,
            errorActualizacion = s.error,
            ultimaSincronizacion = d.ultima,
            soloCriticos = f.soloCriticos,
            busqueda = f.busqueda,
            visibles = visibles,
            total = d.robots.size
        )
    }

    private companion object {
        const val KEY_CRITICOS = "solo_criticos"
        const val KEY_BUSQUEDA = "busqueda"
    }
}