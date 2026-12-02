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
import javax.swing.LayoutStyle.ComponentPlacement;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class Operador extends JFrame {

    public JButton btnAlerta;
    public JButton btnSuscribirse;
    public JButton btnDesvincularse;
    public JButton btnLecturas;
    public JButton btnEliminarCuenta;
    public JButton btnAtras;
    public JButton btnSalir;
    public JPanel contentPane;

    public Operador() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 380);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Operador", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 20));

        btnAlerta = new JButton("NOTIFICACIÓN ALERTA");
        btnAlerta.setFont(new Font("Tahoma", Font.BOLD, 13));
        btnAlerta.setBackground(new Color(255, 0, 0));
        btnAlerta.setForeground(Color.WHITE);

        btnSuscribirse = new JButton("Suscribirse");
        btnSuscribirse.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnDesvincularse = new JButton("Desvincularse");
        btnDesvincularse.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnLecturas = new JButton("Lecturas");
        btnLecturas.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnEliminarCuenta = new JButton("Eliminar cuenta");
        btnEliminarCuenta.setFont(new Font("Tahoma", Font.PLAIN, 14));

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
                    .addGap(150)
                    .addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(154, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(110)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.LEADING, false)
                        .addComponent(btnAlerta, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnSuscribirse, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnDesvincularse, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLecturas, GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE))
                    .addContainerGap(114, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(20)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                    .addGap(25)
                    .addComponent(btnEliminarCuenta, GroupLayout.PREFERRED_SIZE, 140, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                    .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE)
                    .addGap(20))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(10)
                    .addComponent(lblTitulo)
                    .addGap(12)
                    .addComponent(btnAlerta, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(btnSuscribirse, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(btnDesvincularse, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                    .addGap(10)
                    .addComponent(btnLecturas, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEliminarCuenta, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSalir, GroupLayout.PREFERRED_SIZE, 32, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void addAlertaListener(ActionListener listener) {
        btnAlerta.addActionListener(listener);
    }

    public void addSuscribirseListener(ActionListener listener) {
        btnSuscribirse.addActionListener(listener);
    }

    public void addDesvincularseListener(ActionListener listener) {
        btnDesvincularse.addActionListener(listener);
    }

    public void addLecturasListener(ActionListener listener) {
        btnLecturas.addActionListener(listener);
    }

    public void addEliminarCuentaListener(ActionListener listener) {
        btnEliminarCuenta.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}