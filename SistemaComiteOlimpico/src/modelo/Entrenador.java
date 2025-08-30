package modelo;

import java.util.ArrayList;
import java.util.List;

public class Entrenador extends Persona {
    private String licencia;
    private int añosExperiencia;
    private List<Deporte> deportes;
    private List<Deportista> deportistasEntrenados;

    public Entrenador(String id, String nombre, int edad, String nacionalidad, 
                     String email, String telefono, String licencia, int añosExperiencia) {
        super(id, nombre, edad, nacionalidad, email, telefono);
        this.licencia = licencia;
        this.añosExperiencia = añosExperiencia;
        this.deportes = new ArrayList<>();
        this.deportistasEntrenados = new ArrayList<>();
    }

    public void agregarDeporte(Deporte deporte) {
        deportes.add(deporte);
    }

    public void agregarDeportista(Deportista deportista) {
        deportistasEntrenados.add(deportista);
    }

    // Getters
    public String getLicencia() { return licencia; }
    public int getAñosExperiencia() { return añosExperiencia; }
    public List<Deporte> getDeportes() { return deportes; }
    public List<Deportista> getDeportistasEntrenados() { return deportistasEntrenados; }

    @Override
    public String toJson() {
        StringBuilder json = new StringBuilder();
        json.append("{")
            .append("\"id\":\"").append(id).append("\",")
            .append("\"nombre\":\"").append(nombre).append("\",")
            .append("\"edad\":").append(edad).append(",")
            .append("\"nacionalidad\":\"").append(nacionalidad).append("\",")
            .append("\"email\":\"").append(email).append("\",")
            .append("\"telefono\":\"").append(telefono).append("\",")
            .append("\"tipo\":\"entrenador\",")
            .append("\"licencia\":\"").append(licencia).append("\",")
            .append("\"añosExperiencia\":").append(añosExperiencia).append(",")
            .append("\"deportes\":[");
        
        for (int i = 0; i < deportes.size(); i++) {
            if (i > 0) json.append(",");
            json.append("\"").append(deportes.get(i).getNombre()).append("\"");
        }
        json.append("],\"deportistasEntrenados\":[");
        
        for (int i = 0; i < deportistasEntrenados.size(); i++) {
            if (i > 0) json.append(",");
            json.append("\"").append(deportistasEntrenados.get(i).getId()).append("\"");
        }
        json.append("]}");
        
        return json.toString();
    }
}