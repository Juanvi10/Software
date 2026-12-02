package View;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.border.EmptyBorder;

public class Registro extends JFrame {

    public JButton btnConfirmar;
    public JButton btnAtras;
    public JPanel contentPane;
    public JTextField UserTextField;
    public JPasswordField passwordField;
    public JPasswordField ConfirmPasswordField;
    public JComboBox<String> cmbRol;

    public Registro() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblRol = new JLabel("Rol:");
        lblRol.setFont(new Font("Tahoma", Font.PLAIN, 15));

        cmbRol = new JComboBox<>(new String[]{"Operador", "Gestor"});
        cmbRol.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblUsuario = new JLabel("Nombre de Usuario:");
        lblUsuario.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblConfirm = new JLabel("Confirmar Contraseña:");
        lblConfirm.setFont(new Font("Tahoma", Font.PLAIN, 15));

        UserTextField = new JTextField();
        UserTextField.setFont(new Font("Tahoma", Font.PLAIN, 15));
        UserTextField.setColumns(10);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Tahoma", Font.PLAIN, 15));

        ConfirmPasswordField = new JPasswordField();
        ConfirmPasswordField.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JLabel lblTitulo = new JLabel("REGISTRO");
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 20));

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnAtras = new JButton("Volver Atras");
        btnAtras.setBackground(new Color(255, 0, 0));
        btnAtras.setForeground(Color.WHITE);
        btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 15));

        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(25)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
                        .addComponent(lblRol)
                        .addComponent(lblUsuario)
                        .addComponent(lblPass)
                        .addComponent(lblConfirm))
                    .addGap(15)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
                        .addComponent(cmbRol, 0, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(UserTextField, GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                        .addComponent(passwordField)
                        .addComponent(ConfirmPasswordField))
                    .addContainerGap(30, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(160)
                    .addComponent(lblTitulo)
                    .addContainerGap(160, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(30)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 70, Short.MAX_VALUE)
                    .addComponent(btnConfirmar, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                    .addGap(30))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(10)
                    .addComponent(lblTitulo)
                    .addGap(15)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblRol)
                        .addComponent(cmbRol, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE))
                    .addGap(12)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblUsuario)
                        .addComponent(UserTextField, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE))
                    .addGap(12)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblPass)
                        .addComponent(passwordField, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE))
                    .addGap(12)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblConfirm)
                        .addComponent(ConfirmPasswordField, GroupLayout.PREFERRED_SIZE, 25, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnConfirmar, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public String getLogin() {
        return UserTextField.getText().trim();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }

    public String getConfirmacion() {
        return new String(ConfirmPasswordField.getPassword());
    }

    public String getRol() {
        return (String) cmbRol.getSelectedItem();
    }

    public void limpiar() {
        UserTextField.setText("");
        passwordField.setText("");
        ConfirmPasswordField.setText("");
        cmbRol.setSelectedIndex(0);
    }

    public void addContinuarListener(ActionListener listener) {
        btnConfirmar.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }
}