package modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import static java.lang.Class.forName;

public class Conexion {
    public Connection connection;
    private String base = "examen";
    private String url = "jdbc:mysql://localhost:3306/";
    private String user = "root";
    private String password = "1234";

    public void openConnection() {
        try {
            forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            connection.createStatement().execute("USE "+base);
        } catch (SQLException ex) {
            System.err.print(ex);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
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
