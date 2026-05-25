package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public Connection connection;
    private String base = "examen";
    private String url = "jdbc:mysql://localhost:3306/";
    private String user = "root";
    private String password = "1234";

    public void openConnection() {
        try {
            connection = DriverManager.getConnection(url, user, password);
            connection.createStatement().execute("USE "+base);
        } catch (SQLException ex) {
            System.err.print(ex);
        }
    }

    public void createDatabase() {
        try {
            connection = DriverManager.getConnection(url, user, password);
            connection.createStatement().execute("CREATE DATABASE IF NOT EXISTS examen");
        } catch (SQLException ex) {
            System.err.print(ex);
        }
    }

    public void closeConnection() {
        try {
            connection.close();
        } catch (SQLException ex) {
            System.err.print(ex);
        }
    }
}
