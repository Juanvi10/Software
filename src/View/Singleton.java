package View;

public class Singleton {
    private Bienvenida FrameBienvenida;
    private DesvincularSeguro FrameDesvincularSeguro;
    private EliminarSensor FrameEliminarSensor;
    private EliminarUsuario FrameEliminarUsuario;
    private Gestor FrameGestor;
    private InfoLecturas FrameInfoLecturas;
    private IntroducirSensor FrameIntroducirSensor;
    private ListaSensores FrameListaSensores;
    private Login FrameLogin;
    private Operador FrameOperador;
    private PantallaError FramePantallaError;
    private Recuperar FrameRecuperar;
    private Registro FrameRegistro;
    private ReporteAlerta FrameReporteAlerta;
    private ReporteMitigacion FrameReporteMitigacion;
    private SelectorModo FrameSelectorModo;
    private SensorAnadido FrameSensorAnadido;
    private SuscribirseConfirmar FrameSuscribirseConfirmar;

    private static Singleton INSTANCES = null;

    private Singleton() {}

    public static Singleton getInstance() {
        if (INSTANCES == null) {
            INSTANCES = new Singleton();
        }
        return INSTANCES;
    }

    // Getters y Setters para Bienvenida
    public Bienvenida getFrameBienvenida() {
        return FrameBienvenida;
    }

    public void setFrameBienvenida(Bienvenida frameBienvenida) {
        this.FrameBienvenida = frameBienvenida;
    }

    // Getters y Setters para DesvincularSeguro
    public DesvincularSeguro getFrameDesvincularSeguro() {
        return FrameDesvincularSeguro;
    }

    public void setFrameDesvincularSeguro(DesvincularSeguro frameDesvincularSeguro) {
        this.FrameDesvincularSeguro = frameDesvincularSeguro;
    }

    // Getters y Setters para EliminarSensor
    public EliminarSensor getFrameEliminarSensor() {
        return FrameEliminarSensor;
    }

    public void setFrameEliminarSensor(EliminarSensor frameEliminarSensor) {
        this.FrameEliminarSensor = frameEliminarSensor;
    }

    // Getters y Setters para EliminarUsuario
    public EliminarUsuario getFrameEliminarUsuario() {
        return FrameEliminarUsuario;
    }

    public void setFrameEliminarUsuario(EliminarUsuario frameEliminarUsuario) {
        this.FrameEliminarUsuario = frameEliminarUsuario;
    }

    // Getters y Setters para Gestor
    public Gestor getFrameGestor() {
        return FrameGestor;
    }

    public void setFrameGestor(Gestor frameGestor) {
        this.FrameGestor = frameGestor;
    }

    // Getters y Setters para InfoLecturas
    public InfoLecturas getFrameInfoLecturas() {
        return FrameInfoLecturas;
    }

    public void setFrameInfoLecturas(InfoLecturas frameInfoLecturas) {
        this.FrameInfoLecturas = frameInfoLecturas;
    }

    // Getters y Setters para IntroducirSensor
    public IntroducirSensor getFrameIntroducirSensor() {
        return FrameIntroducirSensor;
    }

    public void setFrameIntroducirSensor(IntroducirSensor frameIntroducirSensor) {
        this.FrameIntroducirSensor = frameIntroducirSensor;
    }

    // Getters y Setters para ListaSensores
    public ListaSensores getFrameListaSensores() {
        return FrameListaSensores;
    }

    public void setFrameListaSensores(ListaSensores frameListaSensores) {
        this.FrameListaSensores = frameListaSensores;
    }

    // Getters y Setters para Login
    public Login getFrameLogin() {
        return FrameLogin;
    }

    public void setFrameLogin(Login frameLogin) {
        this.FrameLogin = frameLogin;
    }

    // Getters y Setters para Operador
    public Operador getFrameOperador() {
        return FrameOperador;
    }

    public void setFrameOperador(Operador frameOperador) {
        this.FrameOperador = frameOperador;
    }

    // Getters y Setters para PantallaError
    public PantallaError getFramePantallaError() {
        return FramePantallaError;
    }

    public void setFramePantallaError(PantallaError framePantallaError) {
        this.FramePantallaError = framePantallaError;
    }

    // Getters y Setters para Recuperar
    public Recuperar getFrameRecuperar() {
        return FrameRecuperar;
    }

    public void setFrameRecuperar(Recuperar frameRecuperar) {
        this.FrameRecuperar = frameRecuperar;
    }

    // Getters y Setters para Registro
    public Registro getFrameRegistro() {
        return FrameRegistro;
    }

    public void setFrameRegistro(Registro frameRegistro) {
        this.FrameRegistro = frameRegistro;
    }

    // Getters y Setters para ReporteAlerta
    public ReporteAlerta getFrameReporteAlerta() {
        return FrameReporteAlerta;
    }

    public void setFrameReporteAlerta(ReporteAlerta frameReporteAlerta) {
        this.FrameReporteAlerta = frameReporteAlerta;
    }

    // Getters y Setters para ReporteMitigacion
    public ReporteMitigacion getFrameReporteMitigacion() {
        return FrameReporteMitigacion;
    }

    public void setFrameReporteMitigacion(ReporteMitigacion frameReporteMitigacion) {
        this.FrameReporteMitigacion = frameReporteMitigacion;
    }

    // Getters y Setters para SelectorModo
    public SelectorModo getFrameSelectorModo() {
        return FrameSelectorModo;
    }

    public void setFrameSelectorModo(SelectorModo frameSelectorModo) {
        this.FrameSelectorModo = frameSelectorModo;
    }

    // Getters y Setters para SensorAnadido
    public SensorAnadido getFrameSensorAnadido() {
        return FrameSensorAnadido;
    }

    public void setFrameSensorAnadido(SensorAnadido frameSensorAnadido) {
        this.FrameSensorAnadido = frameSensorAnadido;
    }

    // Getters y Setters para SuscribirseConfirmar
    public SuscribirseConfirmar getFrameSuscribirseConfirmar() {
        return FrameSuscribirseConfirmar;
    }

    public void setFrameSuscribirseConfirmar(SuscribirseConfirmar frameSuscribirseConfirmar) {
        this.FrameSuscribirseConfirmar = frameSuscribirseConfirmar;
    }
}