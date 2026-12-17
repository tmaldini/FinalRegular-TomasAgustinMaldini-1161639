package ar.edu.dai.robotmonitor.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0003\u001a\u0010\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001ap\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00010\u00132\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00132\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007\u001a\u0010\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0002\u00a8\u0006\u001a"}, d2 = {"AvisoDatosGuardados", "", "error", "", "RobotCard", "item", "Lar/edu/dai/robotmonitor/ui/RobotItem;", "onSolicitar", "Lkotlin/Function0;", "RobotRoute", "vm", "Lar/edu/dai/robotmonitor/ui/RobotViewModel;", "RobotScreen", "estado", "Lar/edu/dai/robotmonitor/ui/RobotUiState;", "operador", "Lar/edu/dai/robotmonitor/ui/OperadorUi;", "onActualizar", "onCriticos", "Lkotlin/Function1;", "", "onBuscar", "onConsultarOperador", "textoSolicitud", "s", "Lar/edu/dai/robotmonitor/ui/EstadoSolicitud;", "app_debug"})
public final class RobotScreenKt {
    
    /**
     * Conecta con el ViewModel. La pantalla solo dibuja el estado y avisa acciones.
     */
    @androidx.compose.runtime.Composable()
    public static final void RobotRoute(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotViewModel vm) {
    }
    
    @androidx.compose.runtime.Composable()
    public static final void RobotScreen(@org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.RobotUiState estado, @org.jetbrains.annotations.NotNull()
    ar.edu.dai.robotmonitor.ui.OperadorUi operador, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onActualizar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> onCriticos, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onBuscar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> onSolicitar, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<kotlin.Unit> onConsultarOperador) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void AvisoDatosGuardados(java.lang.String error) {
    }
    
    @androidx.compose.runtime.Composable()
    private static final void RobotCard(ar.edu.dai.robotmonitor.ui.RobotItem item, kotlin.jvm.functions.Function0<kotlin.Unit> onSolicitar) {
    }
    
    private static final java.lang.String textoSolicitud(ar.edu.dai.robotmonitor.ui.EstadoSolicitud s) {
        return null;
    }
}