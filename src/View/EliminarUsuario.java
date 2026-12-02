package View;

import java.awt.BorderLayout;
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
import javax.swing.LayoutStyle.ComponentPlacement;

public class EliminarUsuario extends JFrame {

    public JButton btnSi;
    public JButton btnNo;
    public JPanel contentPane;

    public EliminarUsuario() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 260);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JLabel lblConfirmar = new JLabel("¿Seguro que quieres darte de baja?", SwingConstants.CENTER);
        lblConfirmar.setFont(new Font("Tahoma", Font.BOLD, 18));

        btnNo = new JButton("No");
        btnNo.setFont(new Font("Tahoma", Font.PLAIN, 15));

        JPanel botones = new JPanel(new GridLayout(1, 2, 20, 20));
        
                btnSi = new JButton("Sí");
                botones.add(btnSi);
                btnSi.setFont(new Font("Tahoma", Font.PLAIN, 15));
        botones.add(btnNo);
        GroupLayout gl_contentPane = new GroupLayout(contentPane);
        gl_contentPane.setHorizontalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addComponent(botones, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        		.addGroup(Alignment.TRAILING, gl_contentPane.createSequentialGroup()
        			.addContainerGap(GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        			.addComponent(lblConfirmar, GroupLayout.PREFERRED_SIZE, 430, GroupLayout.PREFERRED_SIZE)
        			.addContainerGap())
        );
        gl_contentPane.setVerticalGroup(
        	gl_contentPane.createParallelGroup(Alignment.LEADING)
        		.addGroup(gl_contentPane.createSequentialGroup()
        			.addContainerGap()
        			.addComponent(lblConfirmar, GroupLayout.PREFERRED_SIZE, 173, GroupLayout.PREFERRED_SIZE)
        			.addGap(18)
        			.addComponent(botones, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
        );
        contentPane.setLayout(gl_contentPane);
    }

    public void addSiListener(ActionListener listener) {
        btnSi.addActionListener(listener);
    }

    public void addNoListener(ActionListener listener) {
        btnNo.addActionListener(listener);
    }
}