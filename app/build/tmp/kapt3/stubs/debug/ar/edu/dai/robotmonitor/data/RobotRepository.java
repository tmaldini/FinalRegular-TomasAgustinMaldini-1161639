package ar.edu.dai.robotmonitor.data;

/**
 * Contrato que ve el ViewModel: no sabe nada de Retrofit, Room ni del mock.
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u000b\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fH\u00a6@\u00a2\u0006\u0002\u0010\u0013R\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u0007\u00a8\u0006\u0014"}, d2 = {"Lar/edu/dai/robotmonitor/data/RobotRepository;", "", "robots", "Lkotlinx/coroutines/flow/Flow;", "", "Lar/edu/dai/robotmonitor/domain/Robot;", "getRobots", "()Lkotlinx/coroutines/flow/Flow;", "ultimaSincronizacion", "", "getUltimaSincronizacion", "actualizar", "Lar/edu/dai/robotmonitor/domain/ResultadoActualizacion;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "consultarOperador", "", "solicitarOperacion", "Lar/edu/dai/robotmonitor/domain/ResultadoSolicitud;", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface RobotRepository {
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.util.List<ar.edu.dai.robotmonitor.domain.Robot>> getRobots();
    
    @org.jetbrains.annotations.NotNull()
    public abstract kotlinx.coroutines.flow.Flow<java.lang.Long> getUltimaSincronizacion();
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object actualizar(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.ResultadoActualizacion> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object solicitarOperacion(@org.jetbrains.annotations.NotNull()
    java.lang.String id, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super ar.edu.dai.robotmonitor.domain.ResultadoSolicitud> $completion);
    
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object consultarOperador(@org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super java.lang.String> $completion);
}