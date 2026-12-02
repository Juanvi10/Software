package View;

import Model.Sensor;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListSelectionModel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class ListaSensores extends JFrame {

    public JButton btnConfirmar;
    public JButton btnAtras;
    public JButton btnSalir;
    public JList<String> lista;
    public DefaultListModel<String> modelo;
    public List<Integer> ids;
    public JPanel contentPane;

    public ListaSensores(String titulo, boolean seleccionMultiple) {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 320);
        contentPane = new JPanel(new BorderLayout(10, 10));
        contentPane.setBorder(new EmptyBorder(10, 10, 10, 10));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel(titulo, SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 18));

        modelo = new DefaultListModel<>();
        lista = new JList<>(modelo);
        ids = new ArrayList<>();

        lista.setSelectionMode(seleccionMultiple
                ? ListSelectionModel.MULTIPLE_INTERVAL_SELECTION
                : ListSelectionModel.SINGLE_SELECTION);

        btnConfirmar = new JButton("Confirmar");
        btnConfirmar.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnAtras = new JButton("Atrás");
        btnAtras.setFont(new Font("Tahoma", Font.PLAIN, 14));

        btnSalir = new JButton("Salir");
        btnSalir.setFont(new Font("Tahoma", Font.PLAIN, 14));
        btnSalir.setBackground(new Color(255, 0, 0));
        btnSalir.setForeground(Color.WHITE);

        JPanel botones = new JPanel(new GridLayout(1, 3, 10, 10));
        botones.add(btnAtras);
        botones.add(btnConfirmar);
        botones.add(btnSalir);

        contentPane.add(lblTitulo, BorderLayout.NORTH);
        contentPane.add(new JScrollPane(lista), BorderLayout.CENTER);
        contentPane.add(botones, BorderLayout.SOUTH);
    }

    public void setSensores(List<Sensor> sensores) {
        modelo.clear();
        ids.clear();
        lista.clearSelection();
        for (Sensor s : sensores) {
            modelo.addElement("Sensor " + s.getIdSensor() + " - " + s.getTipo()
                    + " (" + (int) s.getCoordX() + ", " + (int) s.getCoordY() + ")");
            ids.add(s.getIdSensor());
        }
    }

    public List<Integer> getIdsSeleccionados() {
        List<Integer> seleccionados = new ArrayList<>();
        for (int indice : lista.getSelectedIndices()) {
            seleccionados.add(ids.get(indice));
        }
        return seleccionados;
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