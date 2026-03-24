public class Camioneta extends Vehiculo {
    private String traccion;
    private double capacidadCargaKg;
    private int filasAsientos;

    public Camioneta(String placa, String marca, String modelo, int anio, double costoPorDia,
                     String traccion, double capacidadCargaKg, int filasAsientos) {
        super(placa, marca, modelo, anio, costoPorDia);
        this.traccion = traccion;
        this.capacidadCargaKg = capacidadCargaKg;
        this.filasAsientos = filasAsientos;
    }

    public String getTraccion() {
        return traccion;
    }

    @Override
    public double calcularCosto(int dias) {
        double total = super.calcularCosto(dias);

        if (traccion.equalsIgnoreCase("4x4")) {
            total += total * 0.15;
        }

        return total;
    }
}