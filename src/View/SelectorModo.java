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

public class SelectorModo extends JFrame {

    public JButton btnOperador;
    public JButton btnGestor;
    public JButton btnDarseDeBaja;
    public JButton btnLogOut;
    public JButton btnAtras;
    public JPanel contentPane;

    public SelectorModo() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Seleccione Modo de Operación", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.PLAIN, 20));

        btnOperador = new JButton("Operador");
        btnOperador.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnGestor = new JButton("Gestor");
        btnGestor.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnDarseDeBaja = new JButton("Darse de Baja");
        btnDarseDeBaja.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 15));

        btnLogOut = new JButton("Cerrar Sesión");
        btnLogOut.setFont(new Font("Tahoma", Font.PLAIN, 15));
        btnLogOut.setBackground(new Color(255, 0, 0));
        btnLogOut.setForeground(Color.WHITE);

        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(50)
                    .addComponent(lblTitulo, GroupLayout.PREFERRED_SIZE, 324, GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(50, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(130)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.TRAILING, false)
                        .addComponent(btnDarseDeBaja, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnGestor, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnOperador, Alignment.LEADING, GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE))
                    .addContainerGap(134, Short.MAX_VALUE))
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(30)
                    .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 120, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 124, Short.MAX_VALUE)
                    .addComponent(btnLogOut, GroupLayout.PREFERRED_SIZE, 130, GroupLayout.PREFERRED_SIZE)
                    .addGap(20))
        );
        gl_contentPane.setVerticalGroup(
            gl_contentPane.createParallelGroup(Alignment.LEADING)
                .addGroup(gl_contentPane.createSequentialGroup()
                    .addGap(15)
                    .addComponent(lblTitulo)
                    .addGap(18)
                    .addComponent(btnOperador, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.UNRELATED)
                    .addComponent(btnGestor, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.UNRELATED)
                    .addComponent(btnDarseDeBaja, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                    .addPreferredGap(ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                    .addGroup(gl_contentPane.createParallelGroup(Alignment.BASELINE)
                        .addComponent(btnAtras, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnLogOut, GroupLayout.PREFERRED_SIZE, 35, GroupLayout.PREFERRED_SIZE))
                    .addGap(15))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void setGestorHabilitado(boolean activo) {
        btnGestor.setEnabled(activo);
    }

    public void setOperadorHabilitado(boolean activo) {
        btnOperador.setEnabled(activo);
    }

    public void addOperadorListener(ActionListener listener) {
        btnOperador.addActionListener(listener);
    }

    public void addGestorListener(ActionListener listener) {
        btnGestor.addActionListener(listener);
    }

    public void addDarseDeBajaListener(ActionListener listener) {
        btnDarseDeBaja.addActionListener(listener);
    }

    public void addLogOutListener(ActionListener listener) {
        btnLogOut.addActionListener(listener);
    }

    public void addAtrasListener(ActionListener listener) {
        btnAtras.addActionListener(listener);
    }
}