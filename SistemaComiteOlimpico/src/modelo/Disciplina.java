package modelo;

public class Disciplina {
    private String nombre;
    private String unidadMedida;

    public Disciplina(String nombre, String unidadMedida) {
        this.nombre = nombre;
        this.unidadMedida = unidadMedida;
    }

    // Getters
    public String getNombre() { return nombre; }
    public String getUnidadMedida() { return unidadMedida; }

    public String toJson() {
        return "{\"nombre\":\"" + nombre + "\",\"unidadMedida\":\"" + unidadMedida + "\"}";
    }
}