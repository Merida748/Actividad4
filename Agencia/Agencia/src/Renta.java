import java.util.Date;

public class Renta {
    private Date fechaRenta;
    private Date fechaInicio;
    private Date fechaFin;
    private Vehiculo vehiculo;
    private Cliente cliente;

    public Renta(Date fechaRenta, Date fechaInicio, Date fechaFin, Vehiculo vehiculo, Cliente cliente) {
        this.fechaRenta = fechaRenta;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.vehiculo = vehiculo;
        this.cliente = cliente;
    }

    public double calcularTotal() {
        long diferencia = fechaFin.getTime() - fechaInicio.getTime();
        int dias = (int) (diferencia / (1000 * 60 * 60 * 24));

        double total = vehiculo.calcularCosto(dias);

        if (dias > 7) {
            total -= total * 0.10;
        }

        return total;
    }
}