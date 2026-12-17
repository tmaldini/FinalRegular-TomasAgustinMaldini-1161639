package ar.edu.dai.robotmonitor.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u0012J\u0014\u0010\u0015\u001a\u00020\u00142\n\u0010\u0016\u001a\u00060\u0017j\u0002`\u0018H\u0002J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0014H\u0096@\u00a2\u0006\u0002\u0010\u001cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f\u00a8\u0006\u001d"}, d2 = {"Lar/edu/dai/robotmonitor/data/DefaultRobotRepository;", "Lar/edu/dai/robotmonitor/data/RobotRepository;", "client", "Lar/edu/dai/robotmonitor/remote/ApiClient;", "dao", "Lar/edu/dai/robotmonitor/local/RobotDao;", "(Lar/edu/dai/robotmonitor/remote/ApiClient;Lar/edu/dai/robotmonitor/local/RobotDao;)V", "robots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/domain/Robot;", "getRobots", "()Lkotlinx/coroutines/flow/Flow;", "ultimaSincronizacion", "", "getUltimaSincronizacion", "actualizar", "Lar/edu/dai/robotmonitor/domain/ResultadoActualizacion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consultarOperador", "", "mensajeDeError", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "solicitarOperacion", "Lar/edu/dai/robotmonitor/domain/ResultadoSolicitud;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class DefaultRobotRepository implements ar.edu.dai.robotmonitor.data.RobotRepository {
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.remote.ApiClient client = null;
    @org.jetbrains.annotations.NotNull()
    private final ar.edu.dai.robotmonitor.local.RobotDao dao = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.Robot>> robots = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.flow.Flow<java.lang.Long> ultimaSincronizacion = null;
    
    public DefaultRobotRepository(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.remote.ApiClient client, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.local.RobotDao dao) {
        super();
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.Robot>> getRobots() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public kotlinx.coroutines.flow.Flow<java.lang.Long> getUltimaSincronizacion() {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.ResultadoActualizacion> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object solicitarOperacion(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.ResultadoSolicitud> $completion) {
        return null;
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public java.lang.Object consultarOperador(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion) {
        return null;
    }
    
    private final java.lang.String mensajeDeError(java.lang.Exception e) {
        return null;
    }
}