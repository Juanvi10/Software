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
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;

public class SensorAnadido extends JFrame {

    public JLabel lblMensaje;
    public JButton btnOk;
    public JButton btnSalir;
    public JPanel contentPane;

    public SensorAnadido() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 260);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Sensor Añadido", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        lblMensaje = new JLabel(" ", SwingConstants.CENTER);
        lblMensaje.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnOk = new JButton("Ok");
        btnOk.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setForeground(Color.WHITE);

        JPanel botones = new JPanel(new GridLayout(1, 2, 15, 15));
        botones.add(btnOk);
        botones.add(btnSalir);
        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        		.addComponent(lblMensaje, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        		.addComponent(botones, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        );
        gl_contentPane.setVerticalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_contentPane.createSequentialGroup()
        			.addComponent(lblTitulo)
        			.addGap(10)
        			.addComponent(lblMensaje, GroupLayout.PREFERRED_SIZE, 141, GroupLayout.PREFERRED_SIZE)
        			.addGap(10)
        			.addComponent(botones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void mostrarSensor(int id, String tipo, int x, int y) {
        lblMensaje.setText("<html><center>Se ha añadido el sensor " + id + " (" + tipo
                + ")<br>en las coordenadas " + x + ", " + y + "</center></html>");
    }

    public void addOkListener(ActionListener listener) {
        btnOk.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}