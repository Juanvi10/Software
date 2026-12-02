package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

import Model.Sensor;
import Model.SensorModel;
import View.*;

public class SensorControl {

    private static SensorControl instance = null;

    public static final int NAVE_ANCHO = 150;
    public static final int NAVE_LARGO = 15;

    private final SensorModel sensorModel = new SensorModel();
    private int idSensorSeleccionado = -1;

    private Gestor ventanaGestor;
    private IntroducirSensor ventanaIntroducirSensor;
    private ListaSensores ventanaDarDeBaja;
    private EliminarSensor ventanaEliminarSensor;

    private Operador ventanaOperador;
    private ListaSensores ventanaSuscribirse;
    private SuscribirseConfirmar ventanaSuscribirseConfirmar;
    private ListaSensores ventanaDesvincularse;
    private DesvincularSeguro ventanaDesvincularSeguro;
    private ListaSensores ventanaLecturas;
    private InfoLecturas ventanaInfoLecturas;

    private ReporteAlerta ventanaReporteAlerta;
    private ReporteMitigacion ventanaReporteMitigacion;
    private PantallaError ventanaErrorMitigacion;
    private SensorAnadido ventanaSensorAnadido;

    private static final String TEXTO_SIN_ALERTAS = "Sin alertas pendientes. Las alertas en tiempo real " 
            + "se activarán al acoplar el simulador de sensores.";

    private SensorControl() {}

    public static SensorControl getInstance() {
        if (instance == null) {
            instance = new SensorControl();
        }
        return instance;
    }

    public void cargarSensores() {
        sensorModel.fillDB(Ficheros.SENSORES);
        sensorModel.cargarContador(Ficheros.CONTADOR_SENSORES);
    }

    public void guardarSensores() {
        sensorModel.saveDB(Ficheros.SENSORES);
        sensorModel.guardarContador(Ficheros.CONTADOR_SENSORES);
    }

    public Gestor getVentanaGestor() {
        return ventanaGestor;
    }

    public void setVentanaGestor(Gestor ventanaGestor) {
        this.ventanaGestor = ventanaGestor;

        this.ventanaGestor.addDarDeAltaListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaIntroducirSensor.limpiar();
                ventanaGestor.setVisible(false);
                ventanaIntroducirSensor.setVisible(true);
            }
        });

        this.ventanaGestor.addDarDeBajaListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDarDeBaja.setSensores(sensorModel.getSensoresActivos());
                ventanaGestor.setVisible(false);
                ventanaDarDeBaja.setVisible(true);
            }
        });

        this.ventanaGestor.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaGestor.setVisible(false);
                UsuarioControl.getInstance().getVentanaSelectorModo().setVisible(true);
            }
        });

        this.ventanaGestor.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaGestor);
            }
        });
    }

    public IntroducirSensor getVentanaIntroducirSensor() {
        return ventanaIntroducirSensor;
    }

    public void setVentanaIntroducirSensor(IntroducirSensor ventanaIntroducirSensor) {
        this.ventanaIntroducirSensor = ventanaIntroducirSensor;

        this.ventanaIntroducirSensor.addConfirmarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String tipo = ventanaIntroducirSensor.getTipo();

                int x;
                int y;
                try {
                    x = Integer.parseInt(ventanaIntroducirSensor.getTextoCoordX());
                    y = Integer.parseInt(ventanaIntroducirSensor.getTextoCoordY());
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(ventanaIntroducirSensor, 
                        "Las coordenadas X e Y son obligatorias y deben ser números enteros (resolución de 1 m²).", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (x < 0 || x >= NAVE_ANCHO || y < 0 || y >= NAVE_LARGO) {
                    JOptionPane.showMessageDialog(ventanaIntroducirSensor, 
                        "Las coordenadas deben estar dentro de la nave: X entre 0 y "
                        + (NAVE_ANCHO - 1) + ", Y entre 0 y " + (NAVE_LARGO - 1) + ".", 
                        "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int id = sensorModel.reservarId();
                sensorModel.addSensor(new Sensor(tipo, id, x, y, true));
                ventanaIntroducirSensor.limpiar();
                ventanaSensorAnadido.mostrarSensor(id, tipo, x, y);
                ventanaIntroducirSensor.setVisible(false);
                ventanaSensorAnadido.setVisible(true);
            }
        });

        this.ventanaIntroducirSensor.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaIntroducirSensor.setVisible(false);
                ventanaGestor.setVisible(true);
            }
        });

        this.ventanaIntroducirSensor.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaIntroducirSensor);
            }
        });
    }

    public ListaSensores getVentanaDarDeBaja() {
        return ventanaDarDeBaja;
    }

    public void setVentanaDarDeBaja(ListaSensores ventanaDarDeBaja) {
        this.ventanaDarDeBaja = ventanaDarDeBaja;

        this.ventanaDarDeBaja.addConfirmarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<Integer> ids = ventanaDarDeBaja.getIdsSeleccionados();
                if (ids.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaDarDeBaja, "Selecciona un sensor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                idSensorSeleccionado = ids.get(0);
                ventanaDarDeBaja.setVisible(false);
                ventanaEliminarSensor.setVisible(true);
            }
        });

        this.ventanaDarDeBaja.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDarDeBaja.setVisible(false);
                ventanaGestor.setVisible(true);
            }
        });

        this.ventanaDarDeBaja.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaDarDeBaja);
            }
        });
    }

    public EliminarSensor getVentanaEliminarSensor() {
        return ventanaEliminarSensor;
    }

    public void setVentanaEliminarSensor(EliminarSensor ventanaEliminarSensor) {
        this.ventanaEliminarSensor = ventanaEliminarSensor;

        this.ventanaEliminarSensor.addSiListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sensorModel.desactivarSensor(idSensorSeleccionado);
                JOptionPane.showMessageDialog(ventanaEliminarSensor, "Sensor " + idSensorSeleccionado + " dado de baja.");
                ventanaEliminarSensor.setVisible(false);
                ventanaGestor.setVisible(true);
            }
        });

        this.ventanaEliminarSensor.addNoListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaEliminarSensor.setVisible(false);
                ventanaDarDeBaja.setVisible(true);
            }
        });

        this.ventanaEliminarSensor.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaEliminarSensor);
            }
        });
    }

    public Operador getVentanaOperador() {
        return ventanaOperador;
    }

    public void setVentanaOperador(Operador ventanaOperador) {
        this.ventanaOperador = ventanaOperador;

        this.ventanaOperador.addAlertaListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaReporteAlerta.mostrarInformacion(TEXTO_SIN_ALERTAS);
                ventanaOperador.setVisible(false);
                ventanaReporteAlerta.setVisible(true);
            }
        });

        this.ventanaOperador.addSuscribirseListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaSuscribirse.setSensores(sensorModel.getSensoresActivos());
                ventanaOperador.setVisible(false);
                ventanaSuscribirse.setVisible(true);
            }
        });

        this.ventanaOperador.addDesvincularseListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDesvincularse.setSensores(sensorModel.getSensoresActivos());
                ventanaOperador.setVisible(false);
                ventanaDesvincularse.setVisible(true);
            }
        });

        this.ventanaOperador.addLecturasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaLecturas.setSensores(sensorModel.getSensoresActivos());
                ventanaOperador.setVisible(false);
                ventanaLecturas.setVisible(true);
            }
        });

        this.ventanaOperador.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaOperador.setVisible(false);
                UsuarioControl.getInstance().getVentanaSelectorModo().setVisible(true);
            }
        });

        this.ventanaOperador.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaOperador);
            }
        });
    }

    public ListaSensores getVentanaSuscribirse() {
        return ventanaSuscribirse;
    }

    public void setVentanaSuscribirse(ListaSensores ventanaSuscribirse) {
        this.ventanaSuscribirse = ventanaSuscribirse;

        this.ventanaSuscribirse.addConfirmarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (ventanaSuscribirse.getIdsSeleccionados().isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaSuscribirse, "Selecciona al menos un sensor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                ventanaSuscribirse.setVisible(false);
                ventanaSuscribirseConfirmar.setVisible(true);
            }
        });

        this.ventanaSuscribirse.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaSuscribirse.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaSuscribirse.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaSuscribirse);
            }
        });
    }

    public SuscribirseConfirmar getVentanaSuscribirseConfirmar() {
        return ventanaSuscribirseConfirmar;
    }

    public void setVentanaSuscribirseConfirmar(SuscribirseConfirmar ventanaSuscribirseConfirmar) {
        this.ventanaSuscribirseConfirmar = ventanaSuscribirseConfirmar;

        this.ventanaSuscribirseConfirmar.addOkListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaSuscribirseConfirmar.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaSuscribirseConfirmar.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaSuscribirseConfirmar);
            }
        });
    }

    public ListaSensores getVentanaDesvincularse() {
        return ventanaDesvincularse;
    }

    public void setVentanaDesvincularse(ListaSensores ventanaDesvincularse) {
        this.ventanaDesvincularse = ventanaDesvincularse;

        this.ventanaDesvincularse.addConfirmarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (ventanaDesvincularse.getIdsSeleccionados().isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaDesvincularse, "Selecciona al menos un sensor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                ventanaDesvincularse.setVisible(false);
                ventanaDesvincularSeguro.setVisible(true);
            }
        });

        this.ventanaDesvincularse.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDesvincularse.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaDesvincularse.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaDesvincularse);
            }
        });
    }

    public DesvincularSeguro getVentanaDesvincularSeguro() {
        return ventanaDesvincularSeguro;
    }

    public void setVentanaDesvincularSeguro(DesvincularSeguro ventanaDesvincularSeguro) {
        this.ventanaDesvincularSeguro = ventanaDesvincularSeguro;

        this.ventanaDesvincularSeguro.addSiListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDesvincularSeguro.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaDesvincularSeguro.addNoListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaDesvincularSeguro.setVisible(false);
                ventanaDesvincularse.setVisible(true);
            }
        });

        this.ventanaDesvincularSeguro.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaDesvincularSeguro);
            }
        });
    }

    public ListaSensores getVentanaLecturas() {
        return ventanaLecturas;
    }

    public void setVentanaLecturas(ListaSensores ventanaLecturas) {
        this.ventanaLecturas = ventanaLecturas;

        this.ventanaLecturas.addConfirmarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                List<Integer> ids = ventanaLecturas.getIdsSeleccionados();
                if (ids.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaLecturas, "Selecciona un sensor.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                idSensorSeleccionado = ids.get(0);
                Sensor s = sensorModel.getSensor(idSensorSeleccionado);
                if (s != null) {
                    ventanaInfoLecturas.mostrarSensor(
                        s.getIdSensor(),
                        s.getTipo(),
                        (int) s.getCoordX(),
                        (int) s.getCoordY(),
                        "Sin lecturas (simulador no acoplado en esta fase)");
                }
                ventanaLecturas.setVisible(false);
                ventanaInfoLecturas.setVisible(true);
            }
        });

        this.ventanaLecturas.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaLecturas.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaLecturas.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaLecturas);
            }
        });
    }

    public InfoLecturas getVentanaInfoLecturas() {
        return ventanaInfoLecturas;
    }

    public void setVentanaInfoLecturas(InfoLecturas ventanaInfoLecturas) {
        this.ventanaInfoLecturas = ventanaInfoLecturas;

        this.ventanaInfoLecturas.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaInfoLecturas.setVisible(false);
                ventanaLecturas.setVisible(true);
            }
        });

        this.ventanaInfoLecturas.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaInfoLecturas);
            }
        });
    }

    public ReporteAlerta getVentanaReporteAlerta() {
        return ventanaReporteAlerta;
    }

    public void setVentanaReporteAlerta(ReporteAlerta ventanaReporteAlerta) {
        this.ventanaReporteAlerta = ventanaReporteAlerta;

        this.ventanaReporteAlerta.addGenerarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaReporteMitigacion.limpiar();
                if (UsuarioControl.getInstance().getUsuarioActual() != null) {
                    ventanaReporteMitigacion.setResponsable(
                            UsuarioControl.getInstance().getUsuarioActual().getLoginName());
                }
                ventanaReporteAlerta.setVisible(false);
                ventanaReporteMitigacion.setVisible(true);
            }
        });

        this.ventanaReporteAlerta.addOkListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaReporteAlerta.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaReporteAlerta.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaReporteAlerta.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaReporteAlerta.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaReporteAlerta);
            }
        });
    }

    public ReporteMitigacion getVentanaReporteMitigacion() {
        return ventanaReporteMitigacion;
    }

    public void setVentanaReporteMitigacion(ReporteMitigacion ventanaReporteMitigacion) {
        this.ventanaReporteMitigacion = ventanaReporteMitigacion;

        this.ventanaReporteMitigacion.addGenerarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String operador = (UsuarioControl.getInstance().getUsuarioActual() != null)
                        ? UsuarioControl.getInstance().getUsuarioActual().getLoginName() : "Operador";
                String tiempo = ventanaReporteMitigacion.getTextoTiempo();

                if (tiempo.isEmpty()) {
                    JOptionPane.showMessageDialog(ventanaReporteMitigacion, "Indica el tiempo estimado de resolución.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int id;
                int x;
                int y;
                try {
                    id = Integer.parseInt(ventanaReporteMitigacion.getTextoSensorId());
                    String[] coords = ventanaReporteMitigacion.getTextoCoordenadas().split(",");
                    if (coords.length != 2) {
                        throw new NumberFormatException();
                    }
                    x = Integer.parseInt(coords[0].trim());
                    y = Integer.parseInt(coords[1].trim());
                } catch (NumberFormatException ex) {
                    ventanaReporteMitigacion.setVisible(false);
                    ventanaErrorMitigacion.setVisible(true);
                    return;
                }

                Sensor s = sensorModel.getSensor(id);
                if (s == null || !s.isActivo()
                        || (int) s.getCoordX() != x || (int) s.getCoordY() != y) {
                    ventanaReporteMitigacion.setVisible(false);
                    ventanaErrorMitigacion.setVisible(true);
                    return;
                }

                String informe = operador + " se encargará de resolver el problema del Sensor " + id
                        + " ubicado en Lugar " + x + "," + y;
                JOptionPane.showMessageDialog(ventanaReporteMitigacion, informe + "\nTiempo estimado: " + tiempo);
                ventanaReporteMitigacion.limpiar();
                ventanaReporteMitigacion.setVisible(false);
                ventanaOperador.setVisible(true);
            }
        });

        this.ventanaReporteMitigacion.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaReporteMitigacion.setVisible(false);
                ventanaReporteAlerta.setVisible(true);
            }
        });

        this.ventanaReporteMitigacion.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaReporteMitigacion);
            }
        });
    }

    public PantallaError getVentanaErrorMitigacion() {
        return ventanaErrorMitigacion;
    }

    public void setVentanaErrorMitigacion(PantallaError ventanaErrorMitigacion) {
        this.ventanaErrorMitigacion = ventanaErrorMitigacion;

        this.ventanaErrorMitigacion.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaErrorMitigacion.setVisible(false);
                ventanaReporteMitigacion.setVisible(true);
            }
        });
    }

    public SensorAnadido getVentanaSensorAnadido() {
        return ventanaSensorAnadido;
    }

    public void setVentanaSensorAnadido(SensorAnadido ventanaSensorAnadido) {
        this.ventanaSensorAnadido = ventanaSensorAnadido;

        this.ventanaSensorAnadido.addOkListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaSensorAnadido.setVisible(false);
                ventanaGestor.setVisible(true);
            }
        });

        this.ventanaSensorAnadido.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                UsuarioControl.getInstance().logout(ventanaSensorAnadido);
            }
        });
    }
}