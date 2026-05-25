package modelo;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EquipoService {

    Conexion conexion;
    ArrayList<Equipo> equipos = new ArrayList<>();

    public EquipoService(Conexion conexion) {
        this.conexion = conexion;
    }

    public void actualizarEquipos() {
        equipos.clear();
        String query = "SELECT * FROM equipos";
        try {
            Statement statement = conexion.connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                equipos.add(new Equipo(
                        rs.getString("Cod_equipo"),
                        rs.getString("Marca_Modelo"),
                        rs.getString("Procesador"),
                        rs.getString("Direccion_IP"),
                        rs.getString("Sistema_Operativo"),
                        rs.getInt("RAM"),
                        rs.getDouble("Almacenamiento"),
                        rs.getString("Cod_Aula")
                ));
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public int cantidadEquipasAula(String Cod_aula) {
        ArrayList<Equipo> equiposAula = new ArrayList<>();
        String query = "SELECT * FROM equipos WHERE Cod_aula=?" ;
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, Cod_aula);
            ResultSet rs = psi.executeQuery();
            while (rs.next()) {
                equiposAula.add(new Equipo(
                        rs.getString("Cod_equipo"),
                        rs.getString("Marca_Modelo"),
                        rs.getString("Procesador"),
                        rs.getString("Direccion_IP"),
                        rs.getString("Sistema_Operativo"),
                        rs.getInt("RAM"),
                        rs.getDouble("Almacenamiento"),
                        rs.getString("Cod_Aula")
                ));
            }
            rs.close();
            return equiposAula.size();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Equipo> getEquiposAula(String Cod_aula) {
        ArrayList<Equipo> equiposAula = new ArrayList<>();
        String query = "SELECT * FROM equipos WHERE Cod_aula=?" ;
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, Cod_aula);
            ResultSet rs = psi.executeQuery();
            while (rs.next()) {
                equiposAula.add(new Equipo(
                        rs.getString("Cod_equipo"),
                        rs.getString("Marca_Modelo"),
                        rs.getString("Procesador"),
                        rs.getString("Direccion_IP"),
                        rs.getString("Sistema_Operativo"),
                        rs.getInt("RAM"),
                        rs.getDouble("Almacenamiento"),
                        rs.getString("Cod_Aula")
                ));
            }
            rs.close();
            return equiposAula;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insetarEquipo(String Cod_equipo, String Marca_Modelo, String Procesador, String Direccion_IP, String Sistema_Operativo, int RAM, double Almacenamiento, String Cod_aula) {

        String query = "INSERT INTO equipos(Cod_equipo, Marca_Modelo, Procesador, Direccion_IP, Sistema_Operativo, RAM, Almacenamiento, Cod_aula) VALUES (?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, Cod_equipo);
            psi.setString(2, Marca_Modelo);
            psi.setString(3, Procesador);
            psi.setString(4, Direccion_IP);
            psi.setString(5, Sistema_Operativo);
            psi.setInt(6, RAM);
            psi.setDouble(7, Almacenamiento);
            psi.setString(8, Cod_aula);
            psi.executeUpdate();
            psi.close();
            actualizarEquipos();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void modificarRAM(Equipo equipo, int nuevaRAM) {
        String query = "UPDATE equipos SET RAM=? WHERE Cod_equipo=?";
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setInt(1, nuevaRAM);
            psi.setString(2, equipo.getCod_equipo());
            psi.executeUpdate();
            psi.close();
            actualizarEquipos();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void borrarAulasCodigo(String Cod_aula) {
        String query = "DELETE FROM equipos WHERE Cod_aula=?";
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, Cod_aula);
            psi.executeUpdate();
            psi.close();
            actualizarEquipos();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ArrayList<Equipo> getEquipos() {
        actualizarEquipos();
        return equipos;
    }

}
