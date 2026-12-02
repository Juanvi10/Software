package View;

import Model.Sensor;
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
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class IntroducirSensor extends JFrame {

    public JButton btnConfirmar;
    public JButton btnAtras;
    public JButton btnSalir;
    public JTextField NombretextField;
    public JComboBox<String> cmbTipo;
    public JTextField XtextField;
    public JTextField YtextField;
    public JPanel contentPane;

    public IntroducirSensor() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Introduce el sensor deseado", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        JLabel lblTipo = new JLabel("Tipo de sensor:");
        lblTipo.setFont(new Font("Tahoma", Font.PLAIN, 14));

        cmbTipo = new JComboBox<>(Sensor.TIPOS.toArray(new String[0]));
        cmbTipo.setFont(new Font("Tahoma", Font.PLAIN, 14));

        JLabel lblNombre = new JLabel("ID/Nombre Sensor:");
        lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 14));

        NombretextField = new JTextField();
        NombretextField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        NombretextField.setColumns(10);

        JLabel lblX = new JLabel("Coordenada X (0-149):");
        lblX.setFont(new Font("Tahoma", Font.PLAIN, 14));

        XtextField = new JTextField();
        XtextField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        XtextField.setColumns(10);

        JLabel lblY = new JLabel("Coordenada Y (0-14):");
        lblY.setFont(new Font("Tahoma", Font.PLAIN, 14));

        YtextField = new JTextField();
        YtextField.setFont(new Font("Tahoma", Font.PLAIN, 14));
        YtextField.setColumns(10);

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setForeground(Color.WHITE);

        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(30)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING)
                        .addComponent(lblTipo)
                        .addComponent(lblNombre)
                        .addComponent(lblX)
                        .addComponent(lblY))
                    .addGap(20)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
                        .addComponent(cmbTipo, 0, 180, Short.MAX_VALUE)
                        .addComponent(NombretextField)
                        .addComponent(XtextField)
                        .addComponent(YtextField))
                    .addContainerGap(30, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(60)
                    .addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(64, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(20)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                    .addGap(40)
                    .addComponent(btnConfirmar, GroupLayout.PREFERRED_SIZE, 110, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                    .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                    .addGap(20))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(12)
                    .addComponent(lblTitulo)
                    .addGap(15)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblTipo)
                        .addComponent(cmbTipo, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE))
                    .addGap(10)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblNombre)
                        .addComponent(NombretextField, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE))
                    .addGap(10)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblX)
                        .addComponent(XtextField, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE))
                    .addGap(10)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblY)
                        .addComponent(YtextField, GroupLayout.PREFERRED_SIZE, 24, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnConfirmar, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public String getTipo() {
        return (String) cmbTipo.getSelectedItem();
    }

    public String getTextoCoordX() {
        return XtextField.getText().trim();
    }

    public String getTextoCoordY() {
        return YtextField.getText().trim();
    }

    public void limpiar() {
        cmbTipo.setSelectedIndex(0);
        NombretextField.setText("");
        XtextField.setText("");
        YtextField.setText("");
    }

    public void addConfirmarListener(ActionListener listener) {
        btnConfirmar.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}