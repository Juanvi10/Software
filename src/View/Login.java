package View;

import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;

public class Login extends JFrame {

    public JButton btnAtras;
    public JButton btnContinuar;
    public JButton btnRecuperar;
    public JTextField LoginTextField;
    public JPasswordField passwordField;
    public JPanel contentPane;

    public Login() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblLogin = new JLabel("Login Name:");
        lblLogin.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(new Font("Tahoma", Font.PLAIN, 15));

        LoginTextField = new JTextField();
        LoginTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        LoginTextField.setColumns(10);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblTitulo = new JLabel("INICIO DE SESIÓN");
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 20));

        btnContinuar = new JButton("Continuar");
        btnContinuar.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnRecuperar = new JButton("¿Has olvidado la contraseña?");
        btnRecuperar.setFont(new Font("Tahoma", Font.PLAIN, 12));

        btnAtras = new JButton("Volver atrás");
        btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 15));

        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(40)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
                        .addGroup(gl_contentPane.createSequentialGroup()
                            .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
                                .addComponent(lblLogin)
                                .addComponent(lblPassword))
                            .addGap(30)
                            .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
                                .addComponent(passwordField)
                                .addComponent(LoginTextField, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)))
                        .addGroup(gl_contentPane.createSequentialGroup()
                            .addGap(90)
                            .addComponent(lblTitulo)))
                    .addContainerGap(40, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(30)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 100, Short.MAX_VALUE)
                    .addComponent(btnContinuar, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                    .addGap(30))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(110)
                    .addComponent(btnRecuperar, GroupLayout.PREFERRED_SIZE, 210, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(110, Short.MAX_VALUE))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(15)
                    .addComponent(lblTitulo)
                    .addGap(25)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblLogin)
                        .addComponent(LoginTextField, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                    .addGap(20)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblPassword)
                        .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 28, GroupLayout.PREFERRED_SIZE))
                    .addGap(15)
                    .addComponent(btnRecuperar)
                    .addPreferredGap(ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnContinuar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public String getLogin() {
        return LoginTextField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public void limpiar() {
        LoginTextField.setText("");
        passwordField.setText("");
    }

    public void addContinuarListener(ActionListener listener) {
        btnContinuar.addActionListener(listener);
    }

    public void addRecuperarListener(ActionListener listener) {
        btnRecuperar.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }
}