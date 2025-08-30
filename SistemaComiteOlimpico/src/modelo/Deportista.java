package modelo;

import java.util.ArrayList;
import java.util.List;

public class Deportista extends Persona {
    private Deporte deporte;
    private Disciplina disciplina;
    private String categoria;
    private Estadisticas estadisticas;
    private List<RegistroEntrenamiento> registrosEntrenamiento;

    public Deportista(String id, String nombre, int edad, String nacionalidad, 
                     String email, String telefono, Deporte deporte, 
                     Disciplina disciplina, String categoria) {
        super(id, nombre, edad, nacionalidad, email, telefono);
        this.deporte = deporte;
        this.disciplina = disciplina;
        this.categoria = categoria;
        this.estadisticas = new Estadisticas();
        this.registrosEntrenamiento = new ArrayList<>();
    }

    public void agregarRegistroEntrenamiento(RegistroEntrenamiento registro) {
        registrosEntrenamiento.add(registro);
        estadisticas.actualizarEstadisticas(registro.getValor());
    }

    // Getters
    public Deporte getDeporte() { return deporte; }
    public Disciplina getDisciplina() { return disciplina; }
    public String getCategoria() { return categoria; }
    public Estadisticas getEstadisticas() { return estadisticas; }
    public List<RegistroEntrenamiento> getRegistrosEntrenamiento() { return registrosEntrenamiento; }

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
            .append("\"tipo\":\"deportista\",")
            .append("\"deporte\":\"").append(deporte.getNombre()).append("\",")
            .append("\"disciplina\":\"").append(disciplina.getNombre()).append("\",")
            .append("\"categoria\":\"").append(categoria).append("\",")
            .append("\"estadisticas\":").append(estadisticas.toJson()).append(",")
            .append("\"registrosEntrenamiento\":[");
        
        for (int i = 0; i < registrosEntrenamiento.size(); i++) {
            if (i > 0) json.append(",");
            json.append(registrosEntrenamiento.get(i).toJson());
        }
        json.append("]}");
        
        return json.toString();
    }
}