package modelo;

public class Curso {
    private String codigo, nombre, intensidad;

    public Curso(String codigo, String nombre, String intensidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.intensidad = intensidad;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getIntensidad() { return intensidad; }
}