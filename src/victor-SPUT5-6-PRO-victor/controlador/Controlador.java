package controlador;

import modelo.*;
import vista.Ventana;

import javax.swing.*;
import java.util.ArrayList;

public class Controlador {
    private DatabaseService databaseService;
    private Conexion conexion;
    private Ventana ventana;
    private AulaService aulaService;
    private EquipoService equipoService;

    //Inicio del programa
    public Controlador(DatabaseService databaseService, Conexion conexion, Ventana ventana, AulaService aulaService, EquipoService equipoService) {
        this.databaseService = databaseService;
        this.conexion = conexion;
        this.ventana = ventana;
        this.aulaService = aulaService;
        this.equipoService = equipoService;

        conexion.createDatabase();
        conexion.closeConnection();
        conexion.openConnection();

        databaseService.crearAulas();
        databaseService.crearEquipos();
        actualizarListaAula();
        actualizarListaEquipo();
        ventana.nuevaAula.addActionListener(e -> addAula());
        ventana.addEquipo.addActionListener(e -> addEquipo());
        ventana.clausurarAula.addActionListener(e -> clausurarAula());
        ventana.modificarRAM.addActionListener(e -> modificarRAM());
    }

    //Añade un aula y le asigna solo el codigo
    public void addAula() {
        String nombre = JOptionPane.showInputDialog(ventana, "Nombre: ");
        String ubicacion = JOptionPane.showInputDialog(ventana, "Ubicacion");
        int capacidad = 0;
        boolean valido = false;
        do {
            try {
                capacidad = Integer.parseInt(JOptionPane.showInputDialog(ventana, "Capacidad: "));
                valido = true;
            } catch (NumberFormatException e) {
                valido = false;
                JOptionPane.showMessageDialog(ventana, "Introduce un numero");
            }
        } while (!valido);
        String cod_aula = nombre.substring(0,3).toUpperCase()+(aulaService.getAulasSize()+1);
        aulaService.insertarAula(cod_aula, nombre, ubicacion, capacidad);
        actualizarListaAula();
    }

    //Añade un equipo comprobando los valores y si entran mas en el aula
    public void addEquipo() {
        Aula aula = ventana.listaAula.getSelectedValue();
        int cantidad = 0;
        try {
            cantidad = equipoService.cantidadEquipasAula(aula.getCod_aula());
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(ventana, "Selecciona un aula");
            return;
        }
        if (cantidad >= 31) {
            JOptionPane.showMessageDialog(ventana, "No se pueden añadir mas equipos a este aula");
            return;
        } else {
            String Cod_aula = aula.getCod_aula();
            String Cod_equipo = JOptionPane.showInputDialog(ventana, "Codigo de equipo");
            String marcaModelo = JOptionPane.showInputDialog(ventana, "Marca modelo:");
            String procesador = JOptionPane.showInputDialog(ventana, "Procesador: ");
            String direccionIP = JOptionPane.showInputDialog(ventana, "Direccion IP: ");
            String sistemaOperativo = JOptionPane.showInputDialog(ventana, "Sistema operativo");
            int ram = 0;
            double almacenamiento = 0.0;
            boolean valido = false;
            do {
                try {
                    ram = Integer.parseInt(JOptionPane.showInputDialog(ventana, "RAM: "));
                    valido = true;
                } catch (NumberFormatException e) {
                    valido = false;
                    JOptionPane.showMessageDialog(ventana, "Introduce un numero");
                }
            } while (!valido);
            valido = false;
            do {
                try {
                    almacenamiento = Double.parseDouble(JOptionPane.showInputDialog(ventana, "Almacenamiento: "));
                    valido = true;
                } catch (NumberFormatException e) {
                    valido = false;
                    JOptionPane.showMessageDialog(ventana, "Introduce un numero");
                }
            } while (!valido);

            equipoService.insetarEquipo(Cod_equipo, marcaModelo, procesador, direccionIP, sistemaOperativo, ram, almacenamiento, Cod_aula);
            actualizarListaEquipo();
        }
    }

    //Clausuar un aula si se cumplen las condiciones
    public void clausurarAula() {
        Aula aula = ventana.listaAula.getSelectedValue();
        int comprobacion = 0;
        try {
            comprobacion = equipoService.cantidadEquipasAula(aula.getCod_aula());
        } catch (NullPointerException ex) {
            JOptionPane.showMessageDialog(ventana, "Selecciona un aula");
            return;
        }
        ArrayList<Equipo> equiposAula = equipoService.getEquiposAula(aula.getCod_aula());
        for(Equipo equipo: equiposAula) {
            if (equipo.getRAM() >= 32) {
                JOptionPane.showMessageDialog(ventana, "No se puede clausurar el aula, hay un ordenador con 32 o mas de ram");
                return;
            } else {
                equipoService.borrarAulasCodigo(aula.getCod_aula());
                aulaService.borrarAula(aula);
            }
        }
        actualizarListaAula();
        actualizarListaEquipo();
    }

    //Modifica la ram de un quipo
    public void modificarRAM() {
        Equipo equipo = ventana.listaEquipos.getSelectedValue();
        int ram = 0;
        boolean valido = false;
        do {
            try {
                ram = Integer.parseInt(JOptionPane.showInputDialog(ventana, "RAM: "));
                valido = true;
            } catch (NumberFormatException e) {
                valido = false;
                JOptionPane.showMessageDialog(ventana, "Introduce un numero");
            }
        } while (!valido);
        equipoService.modificarRAM(equipo, ram);
        int indice = ventana.listaEquipos.getSelectedIndex();
        ventana.modeloListaEquipo.remove(indice);
        ventana.modeloListaEquipo.addElement(new Equipo(equipo.getCod_equipo(), equipo.getMarca_Modelo(), equipo.getProcesador(), equipo.getDireccion_IP(), equipo.getSistema_Operativo(), ram, equipo.getAlmacenamiento(), equipo.getCod_aula()));
    }

    //Actualiza la lista de aulas en la ventana
    public void actualizarListaAula() {
        ventana.modeloListaAula.clear();
        for (Aula aula: aulaService.getAulas()) {
            ventana.modeloListaAula.addElement(aula);
        }
    }

    //Actualiza la lista de equipos en la ventana
    public void actualizarListaEquipo() {
        ventana.modeloListaEquipo.clear();
        for (Equipo equipo: equipoService.getEquipos()) {
            ventana.modeloListaEquipo.addElement(equipo);
        }
    }
}
