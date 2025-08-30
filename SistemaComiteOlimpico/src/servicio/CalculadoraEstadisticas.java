package servicio;

import modelo.Deportista;
import modelo.RegistroEntrenamiento;
import java.util.List;
import java.util.Date;

public class CalculadoraEstadisticas {
    
    public double calcularMejorMarcaGlobal(List<Deportista> deportistas) {
        if (deportistas.isEmpty()) return 0.0;
        
        double mejorMarca = Double.MIN_VALUE;
        for (Deportista deportista : deportistas) {
            if (deportista.getEstadisticas().getMejorMarca() > mejorMarca) {
                mejorMarca = deportista.getEstadisticas().getMejorMarca();
            }
        }
        return mejorMarca;
    }
    
    public double calcularPromedioGlobal(List<Deportista> deportistas) {
        if (deportistas.isEmpty()) return 0.0;
        
        double sumaTotal = 0;
        int totalEntrenamientos = 0;
        
        for (Deportista deportista : deportistas) {
            sumaTotal += deportista.getEstadisticas().getPromedio() * 
                        deportista.getEstadisticas().getTotalEntrenamientos();
            totalEntrenamientos += deportista.getEstadisticas().getTotalEntrenamientos();
        }
        
        return totalEntrenamientos > 0 ? sumaTotal / totalEntrenamientos : 0.0;
    }
    
    public Deportista encontrarDeportistaConMejorRendimiento(List<Deportista> deportistas) {
        if (deportistas.isEmpty()) return null;
        
        Deportista mejorDeportista = deportistas.get(0);
        for (Deportista deportista : deportistas) {
            if (deportista.getEstadisticas().getMejorMarca() > 
                mejorDeportista.getEstadisticas().getMejorMarca()) {
                mejorDeportista = deportista;
            }
        }
        return mejorDeportista;
    }
    
    public double calcularProgreso(Deportista deportista, int ultimosNEntrenamientos) {
        List<RegistroEntrenamiento> registros = deportista.getRegistrosEntrenamiento();
        if (registros.size() < 2 || ultimosNEntrenamientos < 2) return 0.0;
        
        int n = Math.min(ultimosNEntrenamientos, registros.size());
        double primerValor = registros.get(registros.size() - n).getValor();
        double ultimoValor = registros.get(registros.size() - 1).getValor();
        
        // Para deportes donde un valor menor es mejor (tiempos)
        if (primerValor > ultimoValor) {
            return ((primerValor - ultimoValor) / primerValor) * 100;
        } 
        // Para deportes donde un valor mayor es mejor (distancias, pesos)
        else {
            return ((ultimoValor - primerValor) / primerValor) * 100;
        }
    }
    
    public void generarReporteMensual(Deportista deportista, int mes, int año) {
        System.out.println("\n=== REPORTE MENSUAL - " + deportista.getNombre().toUpperCase() + " ===");
        System.out.println("Mes: " + mes + "/" + año);
        
        List<RegistroEntrenamiento> registros = deportista.getRegistrosEntrenamiento();
        double mejorMarcaMes = Double.MIN_VALUE;
        double peorMarcaMes = Double.MAX_VALUE;
        double suma = 0;
        int contador = 0;
        
        for (RegistroEntrenamiento registro : registros) {
            Date fecha = registro.getFecha();
            java.util.Calendar cal = java.util.Calendar.getInstance();
            cal.setTime(fecha);
            
            int registroMes = cal.get(java.util.Calendar.MONTH) + 1; // Enero = 1
            int registroAño = cal.get(java.util.Calendar.YEAR);
            
            if (registroMes == mes && registroAño == año) {
                double valor = registro.getValor();
                if (valor > mejorMarcaMes) mejorMarcaMes = valor;
                if (valor < peorMarcaMes) peorMarcaMes = valor;
                suma += valor;
                contador++;
                
                System.out.printf("%tF - %s: %.2f %s%n", 
                                 fecha,
                                 registro.getTipoEntrenamiento(),
                                 valor,
                                 deportista.getDisciplina().getUnidadMedida());
            }
        }
        
        if (contador > 0) {
            System.out.println("\n--- ESTADÍSTICAS DEL MES ---");
            System.out.println("Mejor marca: " + mejorMarcaMes + " " + 
                             deportista.getDisciplina().getUnidadMedida());
            System.out.println("Peor marca: " + peorMarcaMes + " " + 
                             deportista.getDisciplina().getUnidadMedida());
            System.out.println("Promedio: " + (suma / contador) + " " + 
                             deportista.getDisciplina().getUnidadMedida());
            System.out.println("Total entrenamientos: " + contador);
        } else {
            System.out.println("No hay entrenamientos registrados para este mes.");
        }
    }
    
    public void compararDeportistas(Deportista deportista1, Deportista deportista2) {
        if (!deportista1.getDisciplina().getNombre().equals(
            deportista2.getDisciplina().getNombre())) {
            System.out.println("Los deportistas no pertenecen a la misma disciplina.");
            return;
        }
        
        System.out.println("\n=== COMPARACIÓN DE DEPORTISTAS ===");
        System.out.println("Disciplina: " + deportista1.getDisciplina().getNombre());
        System.out.println("\n" + deportista1.getNombre() + ":");
        System.out.println("  Mejor marca: " + deportista1.getEstadisticas().getMejorMarca());
        System.out.println("  Promedio: " + deportista1.getEstadisticas().getPromedio());
        System.out.println("  Total entrenamientos: " + 
                          deportista1.getEstadisticas().getTotalEntrenamientos());
        
        System.out.println("\n" + deportista2.getNombre() + ":");
        System.out.println("  Mejor marca: " + deportista2.getEstadisticas().getMejorMarca());
        System.out.println("  Promedio: " + deportista2.getEstadisticas().getPromedio());
        System.out.println("  Total entrenamientos: " + 
                          deportista2.getEstadisticas().getTotalEntrenamientos());
        
        double diferencia = deportista1.getEstadisticas().getMejorMarca() - 
                          deportista2.getEstadisticas().getMejorMarca();
        System.out.println("\nDiferencia en mejor marca: " + Math.abs(diferencia));
        
        if (diferencia > 0) {
            System.out.println(deportista1.getNombre() + " tiene mejor rendimiento.");
        } else if (diferencia < 0) {
            System.out.println(deportista2.getNombre() + " tiene mejor rendimiento.");
        } else {
            System.out.println("Ambos deportistas tienen el mismo rendimiento.");
        }
    }
}