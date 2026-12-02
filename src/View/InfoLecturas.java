package View;

import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class InfoLecturas extends JFrame {

    public JTextField textNombre;
    public JTextField textTipo;
    public JTextField textX;
    public JTextField texty;
    public JTextField textField;
    public JButton btnAtras;
    public JButton btnSalir;
    public JPanel contentPane;

    public InfoLecturas() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Info del sensor:", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textNombre = new JTextField();
        textNombre.setEditable(false);

        JLabel lblTipo = new JLabel("Tipo:");
        lblTipo.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textTipo = new JTextField();
        textTipo.setEditable(false);

        JLabel lblX = new JLabel("Coordenada X:");
        lblX.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textX = new JTextField();
        textX.setEditable(false);

        JLabel lblY = new JLabel("Coordenada Y:");
        lblY.setFont(new Font("Tahoma", Font.PLAIN, 14));
        texty = new JTextField();
        texty.setEditable(false);

        JLabel lblInfo = new JLabel("Información:");
        lblInfo.setFont(new Font("Tahoma", Font.PLAIN, 14));
        textField = new JTextField();
        textField.setEditable(false);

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
                        .addComponent(lblNombre)
                        .addComponent(lblTipo)
                        .addComponent(lblX)
                        .addComponent(lblY)
                        .addComponent(lblInfo))
                    .addGap(25)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
                        .addComponent(textNombre, GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                        .addComponent(textTipo)
                        .addComponent(textX)
                        .addComponent(texty)
                        .addComponent(textField))
                    .addContainerGap(30, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(120)
                    .addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 180, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(124, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(40)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 144, Short.MAX_VALUE)
                    .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 100, GroupLayout.PREFERRED_SIZE)
                    .addGap(40))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(10)
                    .addComponent(lblTitulo)
                    .addGap(15)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblNombre)
                        .addComponent(textNombre, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                    .addGap(8)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblTipo)
                        .addComponent(textTipo, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                    .addGap(8)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblX)
                        .addComponent(textX, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                    .addGap(8)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblY)
                        .addComponent(texty, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                    .addGap(8)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(lblInfo)
                        .addComponent(textField, GroupLayout.PREFERRED_SIZE, 22, GroupLayout.PREFERRED_SIZE))
                    .addPreferredGap(ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void mostrarSensor(int id, String tipo, int x, int y, String info) {
        textNombre.setText("Sensor " + id);
        textTipo.setText(tipo);
        textX.setText(String.valueOf(x));
        texty.setText(String.valueOf(y));
        textField.setText(info);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}