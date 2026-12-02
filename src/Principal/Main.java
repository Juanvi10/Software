package Principal;

import java.awt.EventQueue;
import Controller.UsuarioControl;
import Controller.SensorControl;
import View.*;

public class Main {

    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    UsuarioControl uControl = UsuarioControl.getInstance();
                    SensorControl sControl = SensorControl.getInstance();

                    uControl.cargarUsuarios();
                    sControl.cargarSensores();

                    Runtime.getRuntime().addShutdownHook(new Thread(new Runnable() {
                        public void run() {
                            uControl.guardarTodo();
                        }
                    }));

                    Bienvenida vBienvenida = new Bienvenida();
                    Login vLogin = new Login();
                    Registro vRegistro = new Registro();
                    Recuperar vRecuperar = new Recuperar();
                    SelectorModo vSelectorModo = new SelectorModo();
                    EliminarUsuario vEliminarUsuario = new EliminarUsuario();
                    PantallaError vErrorGestor = new PantallaError("Ya hay un gestor registrado en la granja.");
                    PantallaError vErrorMitigacion = new PantallaError("ID incorrecto o coordenadas no válidas.");

                    Gestor vGestor = new Gestor();
                    IntroducirSensor vIntroducirSensor = new IntroducirSensor();
                    EliminarSensor vEliminarSensor = new EliminarSensor();

                    ListaSensores vDarDeBaja = new ListaSensores("Dar de baja sensor", false);
                    ListaSensores vSuscribirse = new ListaSensores("Suscribirse a:", true);
                    ListaSensores vDesvincularse = new ListaSensores("Desvincularse de:", true);
                    ListaSensores vLecturas = new ListaSensores("Elige un sensor para leer", false);

                    Operador vOperador = new Operador();
                    SuscribirseConfirmar vSuscribirseConfirmar = new SuscribirseConfirmar();
                    DesvincularSeguro vDesvincularSeguro = new DesvincularSeguro();
                    InfoLecturas vInfoLecturas = new InfoLecturas();
                    ReporteAlerta vReporteAlerta = new ReporteAlerta();
                    ReporteMitigacion vReporteMitigacion = new ReporteMitigacion();
                    SensorAnadido vSensorAnadido = new SensorAnadido();

                    uControl.setVentanaBienvenida(vBienvenida);
                    uControl.setVentanaRegistro(vRegistro);
                    uControl.setVentanaLogin(vLogin);
                    uControl.setVentanaRecuperar(vRecuperar);
                    uControl.setVentanaSelectorModo(vSelectorModo);
                    uControl.setVentanaEliminarUsuario(vEliminarUsuario);
                    uControl.setVentanaErrorGestor(vErrorGestor);
                    uControl.setVentanaOperador(vOperador);

                    sControl.setVentanaGestor(vGestor);
                    sControl.setVentanaIntroducirSensor(vIntroducirSensor);
                    sControl.setVentanaDarDeBaja(vDarDeBaja);
                    sControl.setVentanaEliminarSensor(vEliminarSensor);
                    sControl.setVentanaOperador(vOperador);
                    sControl.setVentanaSuscribirse(vSuscribirse);
                    sControl.setVentanaSuscribirseConfirmar(vSuscribirseConfirmar);
                    sControl.setVentanaDesvincularse(vDesvincularse);
                    sControl.setVentanaDesvincularSeguro(vDesvincularSeguro);
                    sControl.setVentanaLecturas(vLecturas);
                    sControl.setVentanaInfoLecturas(vInfoLecturas);
                    sControl.setVentanaReporteAlerta(vReporteAlerta);
                    sControl.setVentanaReporteMitigacion(vReporteMitigacion);
                    sControl.setVentanaErrorMitigacion(vErrorMitigacion);
                    sControl.setVentanaSensorAnadido(vSensorAnadido);

                    vBienvenida.setVisible(true);

                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}