package modelo;

import java.util.Date;

public class RegistroEntrenamiento {
    private Date fecha;
    private String tipoEntrenamiento;
    private double valor;
    private String observaciones;

    public RegistroEntrenamiento(Date fecha, String tipoEntrenamiento, double valor, String observaciones) {
        this.fecha = fecha;
        this.tipoEntrenamiento = tipoEntrenamiento;
        this.valor = valor;
        this.observaciones = observaciones;
    }

    // Getters
    public Date getFecha() { return fecha; }
    public String getTipoEntrenamiento() { return tipoEntrenamiento; }
    public double getValor() { return valor; }
    public String getObservaciones() { return observaciones; }

    public String toJson() {
        return String.format("{\"fecha\":\"%tF\",\"tipoEntrenamiento\":\"%s\",\"valor\":%.2f,\"observaciones\":\"%s\"}",
                            fecha, tipoEntrenamiento, valor, observaciones);
    }
}