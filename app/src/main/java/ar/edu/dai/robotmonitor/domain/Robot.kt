package ar.edu.dai.robotmonitor.domain

data class Robot(
    val id: String,
    val name: String,
    val sector: String,
    val battery: Int,
    val status: String,
    val updatedAt: Long
)

/** Reglas del negocio en un solo lugar: las usan la UI (para mostrar) y el ViewModel (para validar). */
object RobotRules {
    const val BATERIA_MINIMA = 20
    const val ANTIGUEDAD_MAXIMA_MS = 30_000L

    /** Crítico: estado ERROR o batería estrictamente menor a 20 %. */
    fun esCritico(robot: Robot): Boolean = robot.status == "ERROR" || robot.battery < BATERIA_MINIMA

    fun antiguedadMs(robot: Robot, ahora: Long): Long = (ahora - robot.updatedAt).coerceAtLeast(0)

    /** Devuelve el motivo por el que NO se puede solicitar, o null si se puede. */
    fun motivoBloqueo(robot: Robot, ahora: Long, solicitudEnCurso: Boolean): String? = when {
        solicitudEnCurso -> "Ya hay una solicitud en curso para este robot."
        robot.status != "IDLE" -> "Estado ${robot.status}: solo se puede solicitar en IDLE."
        robot.battery < BATERIA_MINIMA -> "Batería ${robot.battery} %: se necesita 20 % o más."
        antiguedadMs(robot, ahora) > ANTIGUEDAD_MAXIMA_MS ->
            "Telemetría de ${antiguedadMs(robot, ahora) / 1000} s: debe tener 30 s o menos."
        else -> null
    }
}

sealed interface ResultadoActualizacion {
    data object Exito : ResultadoActualizacion
    data class Fallo(val mensaje: String) : ResultadoActualizacion
}

sealed interface ResultadoSolicitud {
    data class Aceptada(val detalle: String) : ResultadoSolicitud
    data class Rechazada(val detalle: String) : ResultadoSolicitud
    data class Desconocida(val motivo: String) : ResultadoSolicitud
}