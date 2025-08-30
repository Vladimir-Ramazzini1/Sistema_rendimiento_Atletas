package servicio;

import modelo.Persona;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class JsonDataManager {
    private static final String ARCHIVO_JSON = "datos_comite_olimpico.json";

    public void guardarDatos(List<Persona> personas) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_JSON))) {
            writer.println("{");
            writer.println("\"personas\": [");
            
            for (int i = 0; i < personas.size(); i++) {
                if (i > 0) writer.println(",");
                writer.print(personas.get(i).toJson());
            }
            
            writer.println("\n],");
            writer.println("\"totalRegistros\": " + personas.size());
            writer.println("}");
            
            System.out.println("Datos guardados exitosamente en " + ARCHIVO_JSON);
        } catch (IOException e) {
            System.out.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    public List<Persona> cargarDatos() {
        List<Persona> personas = new ArrayList<>();
        // Implementación simplificada - en un caso real se usaría una librería JSON
        System.out.println("Funcionalidad de carga de datos JSON será implementada en la siguiente versión");
        return personas;
    }
}