package modelo;

public class Estadisticas {
    private double mejorMarca;
    private double peorMarca;
    private double promedio;
    private int totalEntrenamientos;

    public Estadisticas() {
        this.mejorMarca = 0;
        this.peorMarca = 0;
        this.promedio = 0;
        this.totalEntrenamientos = 0;
    }

    public void actualizarEstadisticas(double nuevoValor) {
        if (totalEntrenamientos == 0) {
            mejorMarca = nuevoValor;
            peorMarca = nuevoValor;
            promedio = nuevoValor;
        } else {
            if (nuevoValor > mejorMarca) mejorMarca = nuevoValor;
            if (nuevoValor < peorMarca) peorMarca = nuevoValor;
            promedio = ((promedio * totalEntrenamientos) + nuevoValor) / (totalEntrenamientos + 1);
        }
        totalEntrenamientos++;
    }

    // Getters
    public double getMejorMarca() { return mejorMarca; }
    public double getPeorMarca() { return peorMarca; }
    public double getPromedio() { return promedio; }
    public int getTotalEntrenamientos() { return totalEntrenamientos; }

    public String toJson() {
        return String.format("{\"mejorMarca\":%.2f,\"peorMarca\":%.2f,\"promedio\":%.2f,\"totalEntrenamientos\":%d}",
                            mejorMarca, peorMarca, promedio, totalEntrenamientos);
    }
}