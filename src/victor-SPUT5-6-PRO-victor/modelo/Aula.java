package modelo;

public class Aula {
    private String Cod_aula;
    private String Nombre_Aula;
    private String Ubicacion;
    private int Capacidad_Alumnos;

    public Aula(String cod_aula, String nombre_Aula, String ubicacion, int capacidad_Alumnos) {
        this.Cod_aula = cod_aula;
        Nombre_Aula = nombre_Aula;
        Ubicacion = ubicacion;
        Capacidad_Alumnos = capacidad_Alumnos;
    }

    public String getCod_aula() {
        return Cod_aula;
    }

    public void setCod_aula(String cod_aula) {
        Cod_aula = cod_aula;
    }

    public String getNombre_Aula() {
        return Nombre_Aula;
    }

    public void setNombre_Aula(String nombre_Aula) {
        Nombre_Aula = nombre_Aula;
    }

    public String getUbicacion() {
        return Ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        Ubicacion = ubicacion;
    }

    public int getCapacidad_Alumnos() {
        return Capacidad_Alumnos;
    }

    public void setCapacidad_Alumnos(int capacidad_Alumnos) {
        Capacidad_Alumnos = capacidad_Alumnos;
    }

    @Override
    public String toString() {
        return "Aula{" +
                "Cod_aula='" + Cod_aula + '\'' +
                ", Nombre_Aula='" + Nombre_Aula + '\'' +
                ", Ubicacion='" + Ubicacion + '\'' +
                ", Capacidad_Alumnos=" + Capacidad_Alumnos +
                '}';
    }
}
