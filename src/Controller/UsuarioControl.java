package Controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

import Model.Usuario;
import Model.UsuarioModel;
import View.*;

public class UsuarioControl {

    private static UsuarioControl instance = null;

    private static final String REGEX_LOGIN = "[A-Za-z][A-Za-z0-9]{0,5}";
    private static final String REGEX_PASSWORD = "[A-Za-z0-9._]{1,6}";

    private final UsuarioModel usuarioModel = new UsuarioModel();
    private Usuario usuarioActual = null;

    private Bienvenida ventanaBienvenida;
    private Login ventanaLogin;
    private Registro ventanaRegistro;
    private Recuperar ventanaRecuperar;
    private SelectorModo ventanaSelectorModo;
    private EliminarUsuario ventanaEliminarUsuario;
    private PantallaError ventanaErrorGestor;

    private JFrame ventanaOrigenBaja;

    private UsuarioControl() {}

    public static UsuarioControl getInstance() {
        if (instance == null) {
            instance = new UsuarioControl();
        }
        return instance;
    }

    public void cargarUsuarios() {
        usuarioModel.fillDB(Ficheros.USUARIOS);
    }

    public void guardarTodo() {
        usuarioModel.saveDB(Ficheros.USUARIOS);
        SensorControl.getInstance().guardarSensores();
    }

    public void logout(JFrame origen) {
        usuarioActual = null;
        guardarTodo();
        if (origen != null) {
            origen.setVisible(false);
        }
        if (ventanaBienvenida != null) {
            ventanaBienvenida.setVisible(true);
        }
    }

    public static String validarLogin(String login) {
        if (login == null || login.trim().isEmpty()) {
            return "El login name es obligatorio.";
        }
        if (!login.matches(REGEX_LOGIN)) {
            return "Login: máximo 6 caracteres alfanuméricos y debe empezar por una letra.";
        }
        return null;
    }

    public static String validarPassword(String password) {
        if (password == null || password.trim().isEmpty()) {
            return "La contraseña es obligatoria.";
        }
        if (!password.matches(REGEX_PASSWORD)) {
            return "Contraseña: máximo 6 caracteres (letras, dígitos, '.' o '_').";
        }
        long digitos = password.chars().filter(Character::isDigit).count();
        if (digitos < 2) {
            return "Contraseña: debe contener al menos dos dígitos.";
        }
        return null;
    }

    public Bienvenida getVentanaBienvenida() {
        return ventanaBienvenida;
    }

    public void setVentanaBienvenida(Bienvenida ventanaBienvenida) {
        this.ventanaBienvenida = ventanaBienvenida;

        this.ventanaBienvenida.addLoginListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaBienvenida.setVisible(false);
                ventanaLogin.setVisible(true);
            }
        });

        this.ventanaBienvenida.addRegistroListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaBienvenida.setVisible(false);
                ventanaRegistro.setVisible(true);
            }
        });

        this.ventanaBienvenida.addSalirListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarTodo();
                System.exit(0);
            }
        });
    }

    public Login getVentanaLogin() {
        return ventanaLogin;
    }

    public void setVentanaLogin(Login ventanaLogin) {
        this.ventanaLogin = ventanaLogin;

        this.ventanaLogin.addContinuarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String login = ventanaLogin.getLogin();
                String pass = ventanaLogin.getPassword();

                String error = validarLogin(login);
                if (error == null) {
                    error = validarPassword(pass);
                }
                if (error != null) {
                    JOptionPane.showMessageDialog(ventanaLogin, error, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Usuario u = usuarioModel.getUsuario(login);
                if (u == null || !u.getPassword().equals(pass)) {
                    JOptionPane.showMessageDialog(ventanaLogin, "Login o contraseña incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                usuarioActual = u;
                ventanaLogin.limpiar();
                ventanaSelectorModo.setGestorHabilitado(u.getType() == Usuario.GESTOR);
                ventanaSelectorModo.setOperadorHabilitado(u.getType() == Usuario.OPERADOR);
                ventanaLogin.setVisible(false);
                ventanaSelectorModo.setVisible(true);
            }
        });

        this.ventanaLogin.addRecuperarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaLogin.setVisible(false);
                ventanaRecuperar.setVisible(true);
            }
        });

        this.ventanaLogin.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaLogin.setVisible(false);
                ventanaBienvenida.setVisible(true);
            }
        });
    }

    public Registro getVentanaRegistro() {
        return ventanaRegistro;
    }

    public void setVentanaRegistro(Registro ventanaRegistro) {
        this.ventanaRegistro = ventanaRegistro;

        this.ventanaRegistro.addContinuarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String login = ventanaRegistro.getLogin();
                String pass1 = ventanaRegistro.getPassword();
                String pass2 = ventanaRegistro.getConfirmacion();
                char tipo = ventanaRegistro.getRol().equalsIgnoreCase("Gestor") ? Usuario.GESTOR : Usuario.OPERADOR;

                String error = validarLogin(login);
                if (error == null) {
                    error = validarPassword(pass1);
                }
                if (error == null && !pass1.equals(pass2)) {
                    error = "Las contraseñas no coinciden.";
                }
                if (error == null && usuarioModel.existeUsuario(login)) {
                    error = "Ya existe un usuario con ese login.";
                }
                if (error != null) {
                    JOptionPane.showMessageDialog(ventanaRegistro, error, "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (tipo == Usuario.GESTOR && usuarioModel.existeGestor()) {
                    ventanaRegistro.setVisible(false);
                    ventanaErrorGestor.setVisible(true);
                    return;
                }

                usuarioModel.addUsuario(new Usuario(login, pass1, tipo));
                usuarioModel.saveDB(Ficheros.USUARIOS);

                JOptionPane.showMessageDialog(ventanaRegistro, "Registro correcto. Rol asignado: "
                        + (tipo == Usuario.GESTOR ? "Gestor" : "Operador") + ".");
                ventanaRegistro.limpiar();
                ventanaRegistro.setVisible(false);
                ventanaLogin.setVisible(true);
            }
        });

        this.ventanaRegistro.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaRegistro.setVisible(false);
                ventanaBienvenida.setVisible(true);
            }
        });
    }

    public Recuperar getVentanaRecuperar() {
        return ventanaRecuperar;
    }

    public void setVentanaRecuperar(Recuperar ventanaRecuperar) {
        this.ventanaRecuperar = ventanaRecuperar;

        this.ventanaRecuperar.addBuscarListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String login = ventanaRecuperar.getLogin();
                Usuario u = usuarioModel.getUsuario(login);
                if (u == null) {
                    ventanaRecuperar.mostrarPassword("");
                    JOptionPane.showMessageDialog(ventanaRecuperar, "No existe ningún usuario con ese login.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    ventanaRecuperar.mostrarPassword("Contraseña: " + u.getPassword());
                }
            }
        });

        this.ventanaRecuperar.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaRecuperar.setVisible(false);
                ventanaLogin.setVisible(true);
            }
        });
    }

    public SelectorModo getVentanaSelectorModo() {
        return ventanaSelectorModo;
    }

    public void setVentanaSelectorModo(SelectorModo ventanaSelectorModo) {
        this.ventanaSelectorModo = ventanaSelectorModo;

        this.ventanaSelectorModo.addOperadorListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual != null && usuarioActual.getType() == Usuario.OPERADOR) {
                    ventanaSelectorModo.setVisible(false);
                    SensorControl.getInstance().getVentanaOperador().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(ventanaSelectorModo, "Solo el Operador puede acceder a este modo.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.ventanaSelectorModo.addGestorListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual != null && usuarioActual.getType() == Usuario.GESTOR) {
                    ventanaSelectorModo.setVisible(false);
                    SensorControl.getInstance().getVentanaGestor().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(ventanaSelectorModo, "Solo el Gestor puede acceder a este modo.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        this.ventanaSelectorModo.addDarseDeBajaListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaOrigenBaja = ventanaSelectorModo;
                ventanaSelectorModo.setVisible(false);
                ventanaEliminarUsuario.setVisible(true);
            }
        });

        this.ventanaSelectorModo.addLogOutListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usuarioActual = null;
                guardarTodo();
                ventanaSelectorModo.setVisible(false);
                ventanaBienvenida.setVisible(true);
            }
        });

        this.ventanaSelectorModo.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                usuarioActual = null;
                guardarTodo();
                ventanaSelectorModo.setVisible(false);
                ventanaLogin.setVisible(true);
            }
        });
    }

    public EliminarUsuario getVentanaEliminarUsuario() {
        return ventanaEliminarUsuario;
    }

    public void setVentanaEliminarUsuario(EliminarUsuario ventanaEliminarUsuario) {
        this.ventanaEliminarUsuario = ventanaEliminarUsuario;

        this.ventanaEliminarUsuario.addSiListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (usuarioActual != null) {
                    usuarioModel.removeUsuario(usuarioActual.getLoginName());
                    usuarioActual = null;
                }
                guardarTodo();
                JOptionPane.showMessageDialog(ventanaEliminarUsuario, "Tu cuenta ha sido eliminada.");
                ventanaEliminarUsuario.setVisible(false);
                ventanaBienvenida.setVisible(true);
            }
        });

        this.ventanaEliminarUsuario.addNoListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaEliminarUsuario.setVisible(false);
                if (ventanaOrigenBaja != null) {
                    ventanaOrigenBaja.setVisible(true);
                }
            }
        });
    }

    public PantallaError getVentanaErrorGestor() {
        return ventanaErrorGestor;
    }

    public void setVentanaErrorGestor(PantallaError ventanaErrorGestor) {
        this.ventanaErrorGestor = ventanaErrorGestor;

        this.ventanaErrorGestor.addAtrasListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaErrorGestor.setVisible(false);
                ventanaRegistro.setVisible(true);
            }
        });
    }

    public void setVentanaOperador(Operador v) {
        v.addEliminarCuentaListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                ventanaOrigenBaja = v;
                v.setVisible(false);
                ventanaEliminarUsuario.setVisible(true);
            }
        });
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }
}