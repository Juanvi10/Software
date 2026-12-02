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
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ReporteAlerta extends JFrame {

    public JTextArea txtInfo;
    public JButton btnGenerar;
    public JButton btnOk;
    public JButton btnAtras;
    public JButton btnSalir;
    public JPanel contentPane;

    public ReporteAlerta() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);

        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Reporte de Alerta", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        txtInfo = new JTextArea(6, 25);
        txtInfo.setEditable(false);
        txtInfo.setLineWrap(true);
        txtInfo.setWrapStyleWord(true);
        txtInfo.setFont(new Font("Tahoma", Font.PLAIN, 13));

        btnAtras = new JButton("Atrás");
        btnOk = new JButton("Ok");
        btnGenerar = new JButton("Generar reporte");
        btnSalir = new JButton("Salir");
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setForeground(Color.WHITE);

        JPanel botones = new JPanel(new GridLayout(1, 4, 8, 8));
        botones.add(btnAtras);
        botones.add(btnOk);
        botones.add(btnGenerar);
        botones.add(btnSalir);

        contentPane.add(lblTitulo, BorderLayout.NORTH);
        contentPane.add(new JScrollPane(txtInfo), BorderLayout.CENTER);
        contentPane.add(botones, BorderLayout.SOUTH);
    }

    public void mostrarInformacion(String texto) {
        txtInfo.setText(texto);
    }

    public void addGenerarListener(ActionListener listener) {
        btnGenerar.addActionListener(listener);
    }

    public void addOkListener(ActionListener listener) {
        btnOk.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }

    public void addSalirListener(ActionListener listener) {
        btnSalir.addActionListener(listener);
    }
}