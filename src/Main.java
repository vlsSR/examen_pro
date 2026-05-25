import controlador.Controlador;
import modelo.AulaService;
import modelo.Conexion;
import modelo.DatabaseService;
import modelo.EquipoService;
import vista.Ventana;

public class Main {
    public static void main(String[] args) {
        Conexion conexion = new Conexion();
        Ventana ventana = new Ventana();
        DatabaseService databaseService = new DatabaseService(conexion);
        AulaService aulaService = new AulaService(conexion);
        EquipoService equipoService = new EquipoService(conexion);
        new Controlador(databaseService, conexion, ventana, aulaService, equipoService);
    }
}
