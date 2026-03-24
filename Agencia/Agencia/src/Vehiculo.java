public abstract class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private int anio;
    private double costoPorDia;

    public Vehiculo(String placa, String marca, String modelo, int anio, double costoPorDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        setCostoPorDia(costoPorDia);
    }

    
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public double getCostoPorDia() { return costoPorDia; }

   
    public void setCostoPorDia(double costoPorDia) {
        if (costoPorDia > 0) {
            this.costoPorDia = costoPorDia;
        } else {
            this.costoPorDia = 1;
        }
    }

    public double calcularCosto(int dias) {
        return dias * costoPorDia;
    }
}