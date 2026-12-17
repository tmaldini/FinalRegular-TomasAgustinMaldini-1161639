package ar.edu.dai.robotmonitor.domain;

/**
 * Reglas del negocio en un solo lugar: las usan la UI (para mostrar) y el ViewModel (para validar).
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\tJ \u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2 = {"Lar/edu/dai/robotmonitor/domain/RobotRules;", "", "()V", "ANTIGUEDAD_MAXIMA_MS", "", "BATERIA_MINIMA", "", "antiguedadMs", "robot", "Lar/edu/dai/robotmonitor/domain/Robot;", "ahora", "esCritico", "", "motivoBloqueo", "", "solicitudEnCurso", "app_debug"})
public final class RobotRules {
    public static final int BATERIA_MINIMA = 20;
    public static final long ANTIGUEDAD_MAXIMA_MS = 30000L;
    @org.jetbrains.annotations.NotNull()
    public static final ar.edu.dai.robotmonitor.domain.RobotRules INSTANCE = null;
    
    private RobotRules() {
        super();
    }
    
    /**
     * Crítico: estado ERROR o batería estrictamente menor a 20 %.
     */
    public final boolean esCritico(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot) {
        return false;
    }
    
    public final long antiguedadMs(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot, long ahora) {
        return 0L;
    }
    
    /**
     * Devuelve el motivo por el que NO se puede solicitar, o null si se puede.
     */
    @org.jetbrains.annotations.Nullable()
    public final java.lang.String motivoBloqueo(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.domain.Robot robot, long ahora, boolean solicitudEnCurso) {
        return null;
    }
}