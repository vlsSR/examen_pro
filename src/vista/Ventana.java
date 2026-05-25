package vista;

import modelo.Aula;
import modelo.Equipo;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Ventana extends JFrame {
    private JPanel panelNorte = new JPanel(new FlowLayout());
    private JPanel panelCentro = new JPanel(new GridLayout(1, 3));
    private JPanel panelSur = new JPanel(new FlowLayout(FlowLayout.CENTER));
    private JLabel lblAulas = new JLabel("Aulas");
    public JButton nuevaAula = new JButton("Nueva Aula");
    public JButton addEquipo = new JButton("Añadir Equipo");
    public JButton modificarRAM = new JButton("Modificar RAM");
    public JButton clausurarAula = new JButton("Clausurar Aula");
    public DefaultListModel<Equipo> modeloListaEquipo = new DefaultListModel<>();
    public JList<Equipo> listaEquipos = new JList<>(modeloListaEquipo);
    public JScrollPane scrollEquipos = new JScrollPane(listaEquipos);

    public DefaultListModel<Aula> modeloListaAula = new DefaultListModel<>();
    public JList<Aula> listaAula = new JList<>(modeloListaAula);
    public JScrollPane scrollAula = new JScrollPane(listaAula);
    //public ArrayList<Aula> listaAulas = new ArrayList<>();
    //public JComboBox<Aula> comboBox = new JComboBox<Aula>();
    public JTextField txCodigo = new JTextField("Codigo", 20);
    public JTextField txNombre = new JTextField("Nombre", 20);
    public JTextField txUbicacion = new JTextField("Ubicacion",20);
    public JTextField txCapacidad = new JTextField("Capacidad", 20);



    public Ventana() {
        txCodigo.setEditable(false);
        txUbicacion.setEditable(false);
        txNombre.setEditable(false);
        txCapacidad.setEditable(false);

        setLayout(new BorderLayout());

        panelNorte.add(lblAulas);
        panelNorte.add(nuevaAula);

        /*listaAulas.forEach(aula -> comboBox.addItem(aula));
        comboBox.updateUI();
        panelNorte.add(comboBox);
         */
        panelNorte.add(scrollAula);
        JPanel panelCentroIzquierdo = new JPanel(new GridLayout(4, 2));
        JLabel lblCodigo = new JLabel("Codigo");
        JLabel lblNombre = new JLabel("Nombre");
        JLabel lblUbicacion = new JLabel("Ubicacion");
        JLabel lblCapacidad = new JLabel("Capacidad");
        panelCentroIzquierdo.add(lblCodigo);
        panelCentroIzquierdo.add(txCodigo);
        panelCentroIzquierdo.add(lblNombre);
        panelCentroIzquierdo.add(txNombre);
        panelCentroIzquierdo.add(lblUbicacion);
        panelCentroIzquierdo.add(txUbicacion);
        panelCentroIzquierdo.add(lblCapacidad);
        panelCentroIzquierdo.add(txCapacidad);

        JPanel panelCentroDerecha = new JPanel(new FlowLayout());
        panelCentroDerecha.add(scrollEquipos);
        panelCentro.add(panelCentroIzquierdo);
        panelCentro.add(panelCentroDerecha);

        panelSur.add(addEquipo);
        panelSur.add(modificarRAM);
        panelSur.add(clausurarAula);
        add(panelNorte, BorderLayout.NORTH);
        add(panelCentro, BorderLayout.CENTER);
        add(panelSur, BorderLayout.SOUTH);

        setSize(800, 600);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
