package modelo;

import java.sql.*;
import java.util.ArrayList;

public class AulaService {
    Conexion conexion;
    ArrayList<Aula> aulas = new ArrayList<>();

    public AulaService(Conexion conexion) {
        this.conexion = conexion;
    }

    public void actualizarAulas() {
        aulas.clear();
        String query = "SELECT * FROM aulas";
        try {
            Statement statement = conexion.connection.createStatement();
            ResultSet rs = statement.executeQuery(query);
            while (rs.next()) {
                aulas.add(new Aula(
                        rs.getString("Cod_aula"),
                        rs.getString("Nombre_aula"),
                        rs.getString("Ubicacion"),
                        rs.getInt("Capacidad_Alumnos")
                ));
            }
            rs.close();
            statement.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void insertarAula(String Cod_aula, String Nombre_aula, String Ubicacion, int Capacidad_Alumnos) {

        String query = "INSERT INTO aulas(Cod_aula, Nombre_aula, Ubicacion, Capacidad_Alumnos) VALUES (?,?,?,?)";
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, Cod_aula);
            psi.setString(2, Nombre_aula);
            psi.setString(3, Ubicacion);
            psi.setInt(4, Capacidad_Alumnos);
            psi.executeUpdate();
            psi.close();
            actualizarAulas();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public ArrayList<Aula> getAulas() {
        actualizarAulas();
        return aulas;
    }

    public int getAulasSize() {
        actualizarAulas();
        return aulas.size();
    }

    public void borrarAula(Aula aula) {
        String query = "DELETE FROM aulas WHERE Cod_aula=?";
        try {
            PreparedStatement psi = conexion.connection.prepareStatement(query);
            psi.setString(1, aula.getCod_aula());
            psi.executeUpdate();
            psi.close();
            actualizarAulas();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }
}
