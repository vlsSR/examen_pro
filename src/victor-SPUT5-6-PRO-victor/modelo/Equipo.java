package modelo;

public class Equipo {
    private String Cod_equipo;
    private String Marca_Modelo;
    private String Procesador;
    private String Direccion_IP;
    private String Sistema_Operativo;
    private int RAM;
    private double Almacenamiento;
    private String Cod_aula;

    public Equipo(String cod_equipo, String marca_Modelo, String procesador, String direccion_IP, String sistema_Operativo, int RAM, double almacenamiento, String cod_aula) {
        Cod_equipo = cod_equipo;
        Marca_Modelo = marca_Modelo;
        Procesador = procesador;
        Direccion_IP = direccion_IP;
        Sistema_Operativo = sistema_Operativo;
        this.RAM = RAM;
        Almacenamiento = almacenamiento;
        Cod_aula = cod_aula;
    }

    public String getCod_equipo() {
        return Cod_equipo;
    }

    public void setCod_equipo(String cod_equipo) {
        Cod_equipo = cod_equipo;
    }

    public String getMarca_Modelo() {
        return Marca_Modelo;
    }

    public void setMarca_Modelo(String marca_Modelo) {
        Marca_Modelo = marca_Modelo;
    }

    public String getProcesador() {
        return Procesador;
    }

    public void setProcesador(String procesador) {
        Procesador = procesador;
    }

    public String getDireccion_IP() {
        return Direccion_IP;
    }

    public void setDireccion_IP(String direccion_IP) {
        Direccion_IP = direccion_IP;
    }

    public String getSistema_Operativo() {
        return Sistema_Operativo;
    }

    public void setSistema_Operativo(String sistema_Operativo) {
        Sistema_Operativo = sistema_Operativo;
    }

    public int getRAM() {
        return RAM;
    }

    public void setRAM(int RAM) {
        this.RAM = RAM;
    }

    public double getAlmacenamiento() {
        return Almacenamiento;
    }

    public void setAlmacenamiento(double almacenamiento) {
        Almacenamiento = almacenamiento;
    }

    public String getCod_aula() {
        return Cod_aula;
    }

    public void setCod_aula(String cod_aula) {
        Cod_aula = cod_aula;
    }

    @Override
    public String toString() {
        return "Equipo{" +
                "Cod_equipo='" + Cod_equipo + '\'' +
                ", Marca_Modelo='" + Marca_Modelo + '\'' +
                ", Procesador='" + Procesador + '\'' +
                ", Direccion_IP='" + Direccion_IP + '\'' +
                ", Sistema_Operativo='" + Sistema_Operativo + '\'' +
                ", RAM=" + RAM +
                ", Almacenamiento=" + Almacenamiento +
                ", Cod_aula='" + Cod_aula + '\'' +
                '}';
    }
}
