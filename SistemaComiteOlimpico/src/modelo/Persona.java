package modelo;

public abstract class Persona {
    protected String id;
    protected String nombre;
    protected int edad;
    protected String nacionalidad;
    protected String email;
    protected String telefono;

    public Persona(String id, String nombre, int edad, String nacionalidad, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.email = email;
        this.telefono = telefono;
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getNacionalidad() { return nacionalidad; }
    public String getEmail() { return email; }
    public String getTelefono() { return telefono; }

    public abstract String toJson();
}