package modelo;

public class Deporte {
    private String nombre;
    private String descripcion;

    public Deporte(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }

    public String toJson() {
        return "{\"nombre\":\"" + nombre + "\",\"descripcion\":\"" + descripcion + "\"}";
    }
}