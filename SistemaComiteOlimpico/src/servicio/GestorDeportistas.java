package servicio;

import modelo.Deportista;
import modelo.RegistroEntrenamiento;
import java.util.Date;
import java.util.List;

public class GestorDeportistas {
    public void agregarEntrenamiento(Deportista deportista, Date fecha, 
                                   String tipoEntrenamiento, double valor, String observaciones) {
        RegistroEntrenamiento registro = new RegistroEntrenamiento(fecha, tipoEntrenamiento, valor, observaciones);
        deportista.agregarRegistroEntrenamiento(registro);
    }

    public void mostrarEstadisticas(Deportista deportista) {
        System.out.println("\n=== ESTADÍSTICAS DE " + deportista.getNombre().toUpperCase() + " ===");
        System.out.println("Mejor marca: " + deportista.getEstadisticas().getMejorMarca() + 
                          " " + deportista.getDisciplina().getUnidadMedida());
        System.out.println("Peor marca: " + deportista.getEstadisticas().getPeorMarca() + 
                          " " + deportista.getDisciplina().getUnidadMedida());
        System.out.println("Promedio: " + String.format("%.2f", deportista.getEstadisticas().getPromedio()) + 
                          " " + deportista.getDisciplina().getUnidadMedida());
        System.out.println("Total entrenamientos: " + deportista.getEstadisticas().getTotalEntrenamientos());
    }

    public void mostrarHistorialEntrenamientos(Deportista deportista) {
        System.out.println("\n=== HISTORIAL DE ENTRENAMIENTOS ===");
        List<RegistroEntrenamiento> registros = deportista.getRegistrosEntrenamiento();
        
        if (registros.isEmpty()) {
            System.out.println("No hay entrenamientos registrados.");
        } else {
            for (RegistroEntrenamiento registro : registros) {
                System.out.printf("%tF - %s: %.2f %s - %s%n",
                                 registro.getFecha(),
                                 registro.getTipoEntrenamiento(),
                                 registro.getValor(),
                                 deportista.getDisciplina().getUnidadMedida(),
                                 registro.getObservaciones());
            }
        }
    }
}