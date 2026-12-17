# Robot Operations Monitor · Nota de entrega

## Decisión de arquitectura
MVVM + Repository.
- `MainActivity` solo arma la pantalla.
- `RobotScreen` dibuja un `RobotUiState` y avisa acciones.
- `RobotViewModel` expone el estado con `StateFlow`.
- `RobotRepository` es el único que accede a Retrofit, Room y el mock.
- Las reglas de negocio están en `RobotRules`.

**Síntoma que la motivó:** todo estaba en el Composable, con `remember` y `LaunchedEffect`. Al rotar se perdía el resultado y se volvía a consultar. Un error borraba la lista, no había datos guardados y se podía solicitar sin validar.

## Qué se implementó
1. **Arquitectura:**
   - La UI no accede a Retrofit ni a Room.
   - El estado se recolecta con `collectAsStateWithLifecycle`.
   - La carga inicial está en el `init` del ViewModel, así que no se repite por recomposición.
   - La consulta de operador se trasladó al Repository.
2. **Persistencia:**
   - Room es la fuente de verdad y el reemplazo de la flota es atómico (`@Transaction`).
   - Un error no borra los datos guardados.
   - La tabla `sync_info` distingue carga inicial, flota vacía confirmada, error sin datos y error con datos, también después de reiniciar.
3. **Filtro:**
   - Chips "Todos / Críticos" (ERROR o batería < 20 %).
   - La lista se calcula con `combine`, así que reacciona al cambio de filtro y de datos.
   - El filtro está en `SavedStateHandle`, así que sobrevive a la rotación.
4. **Solicitudes:**
   - Las 4 condiciones se validan también en el ViewModel: IDLE, batería ≥ 20 %, telemetría ≤ 30 s y ninguna en curso.
   - No hay duplicados, porque se ignora la solicitud si ya hay una en curso.
   - Se muestra el motivo del bloqueo y se distingue en curso, aceptada, rechazada y desconocida.
   - Nunca se reenvía automáticamente.

## Pruebas con los escenarios
| Escenario | Acción | Resultado esperado |
|---|---|---|
| `normal` → `http_error` | Actualizar, cerrar y reabrir la app | Aviso «No se pudo actualizar (503)…» y siguen los 3 robots |
| `empty` | Actualizar | «Flota vacía confirmada» |
| `normal` | Filtro Críticos y rotar | R02 y R03 (2 de 3); el filtro se conserva |
| `low_battery` | Actualizar con el filtro activo | Se suma R01 (10 %) |
| `normal` | Mirar R02 y R03 | Botón deshabilitado con el motivo (batería 15 % / ERROR) |
| `stale` | Actualizar | R01 bloqueado por telemetría > 30 s |
| `operation_timeout` | Solicitar en R01 | «Resultado desconocido… No se reenvía sola» |
| `operation_rejected` | Solicitar en R01 | «Rechazada explícitamente…» |
