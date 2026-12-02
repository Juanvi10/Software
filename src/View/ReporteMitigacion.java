package View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;

public class ReporteMitigacion extends JFrame {

    public JTextField txtResponsable;
    public JTextField txtTiempo;
    public JTextField txtSensorId;
    public JTextField txtCoordenadas;
    public JButton btnGenerar;
    public JButton btnAtras;
    public JButton btnSalir;
    public JPanel contentPane;

    public ReporteMitigacion() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Reporte de Mitigación", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        txtResponsable = new JTextField(15);
        txtResponsable.setEditable(false);
        txtTiempo = new JTextField(15);
        txtSensorId = new JTextField(15);
        txtCoordenadas = new JTextField(15);

        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 8));
        formulario.add(new JLabel("Responsabilidad de:"));
        formulario.add(txtResponsable);
        formulario.add(new JLabel("Tiempo estimado:"));
        formulario.add(txtTiempo);
        formulario.add(new JLabel("Sensor ID:"));
        formulario.add(txtSensorId);
        formulario.add(new JLabel("Coordenadas (X,Y):"));
        formulario.add(txtCoordenadas);

        btnAtras = new JButton("Atrás");
        btnGenerar = new JButton("Generar");
        btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setForeground(Color.WHITE);

        JPanel botones = new JPanel(new GridLayout(1, 3, 10, 10));
        botones.add(btnAtras);
        botones.add(btnGenerar);
        botones.add(btnSalir);
        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        		.addComponent(formulario, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        		.addComponent(botones, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        );
        gl_contentPane.setVerticalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_contentPane.createSequentialGroup()
        			.addComponent(lblTitulo)
        			.addGap(10)
        			.addComponent(formulario, GroupLayout.PREFERRED_SIZE, 201, GroupLayout.PREFERRED_SIZE)
        			.addGap(10)
        			.addComponent(botones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void setResponsable(String login) {
        txtResponsable.setText(login);
    }

    public String getTextoTiempo() {
        return txtTiempo.getText().trim();
    }

    public String getTextoSensorId() {
        return txtSensorId.getText().trim();
    }

    public String getTextoCoordenadas() {
        return txtCoordenadas.getText().trim();
    }

    public void limpiar() {
        txtTiempo.setText("");
        txtSensorId.setText("");
        txtCoordenadas.setText("");
    }

    public void addGenerarListener(ActionListener listener) {
        btnGenerar.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}