package servicio;

import modelo.Entrenador;
import modelo.Deportista;
import modelo.Deporte;
import java.util.List;

public class GestorEntrenadores {
    
    public void asignarDeportista(Entrenador entrenador, Deportista deportista) {
        entrenador.agregarDeportista(deportista);
        System.out.println("Deportista " + deportista.getNombre() + 
                          " asignado al entrenador " + entrenador.getNombre());
    }
    
    public void mostrarDeportistasEntrenados(Entrenador entrenador) {
        System.out.println("\n=== DEPORTISTAS ENTRENADOS POR " + 
                          entrenador.getNombre().toUpperCase() + " ===");
        
        List<Deportista> deportistas = entrenador.getDeportistasEntrenados();
        
        if (deportistas.isEmpty()) {
            System.out.println("No tiene deportistas asignados.");
        } else {
            for (Deportista deportista : deportistas) {
                System.out.println("- " + deportista.getNombre() + 
                                 " (" + deportista.getDeporte().getNombre() + 
                                 " - " + deportista.getDisciplina().getNombre() + ")");
            }
        }
    }
    
    public void mostrarEstadisticasEntrenador(Entrenador entrenador) {
        System.out.println("\n=== ESTADÍSTICAS ENTRENADOR " + 
                          entrenador.getNombre().toUpperCase() + " ===");
        System.out.println("Licencia: " + entrenador.getLicencia());
        System.out.println("Años de experiencia: " + entrenador.getAñosExperiencia());
        
        System.out.println("\nDeportes que entrena:");
        List<Deporte> deportes = entrenador.getDeportes();
        if (deportes.isEmpty()) {
            System.out.println("No tiene deportes asignados.");
        } else {
            for (Deporte deporte : deportes) {
                System.out.println("- " + deporte.getNombre());
            }
        }
        
        System.out.println("\nTotal deportistas: " + 
                          entrenador.getDeportistasEntrenados().size());
    }
    
    public void agregarDeporteEntrenador(Entrenador entrenador, Deporte deporte) {
        if (!entrenador.getDeportes().contains(deporte)) {
            entrenador.agregarDeporte(deporte);
            System.out.println("Deporte " + deporte.getNombre() + 
                              " agregado al entrenador " + entrenador.getNombre());
        } else {
            System.out.println("El entrenador ya tiene asignado el deporte " + 
                              deporte.getNombre());
        }
    }
}