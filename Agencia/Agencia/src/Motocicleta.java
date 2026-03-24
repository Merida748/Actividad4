public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipo;
    private boolean incluyeCasco;

    public Motocicleta(String placa, String marca, String modelo, int anio, double costoPorDia,
                       int cilindrada, String tipo, boolean incluyeCasco) {
        super(placa, marca, modelo, anio, costoPorDia);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
        this.incluyeCasco = incluyeCasco;
    }

    @Override
    public double calcularCosto(int dias) {
        double total = super.calcularCosto(dias);
        total -= total * 0.05;
        return total;
    }

    public int getCilindrada() { return cilindrada; }
    public String getTipo() { return tipo; }
    public boolean isIncluyeCasco() { return incluyeCasco; }
}