package modelo;

import java.sql.SQLException;

public class DatabaseService {
    public Conexion conexion;

    public DatabaseService(Conexion conexion) {
        this.conexion = conexion;
    }

    //Crea la tabla de aulas
    public boolean crearAulas() {
        try {
            conexion.connection.createStatement().execute(
                    """
                            CREATE TABLE IF NOT EXISTS aulas (
                                Cod_aula CHAR(4) PRIMARY KEY,
                                Nombre_aula VARCHAR(55),
                                Ubicacion VARCHAR(50),
                                Capacidad_Alumnos INT
                            )
                            """
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    //Crea la tabla de equipos
    public boolean crearEquipos() {
        try {
            conexion.connection.createStatement().execute(
                    """
                            CREATE TABLE IF NOT EXISTS equipos (
                                Cod_equipo CHAR(5) PRIMARY KEY,
                                Marca_Modelo VARCHAR(50),
                                Procesador VARCHAR(50),
                                Direccion_IP CHAR(15),
                                Sistema_Operativo VARCHAR(30),
                                RAM INT,
                                Almacenamiento DOUBLE,
                                Cod_aula CHAR(4),
                                FOREIGN KEY (Cod_aula) REFERENCES aulas(Cod_aula)
                            )
                            """
            );
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
