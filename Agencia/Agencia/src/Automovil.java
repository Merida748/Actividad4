public class Automovil extends Vehiculo {
    private int numPuertas;
    private String transmision;
    private int capacidadPasajeros;

    public Automovil(String placa, String marca, String modelo, int anio, double costoPorDia,
                     int numPuertas, String transmision, int capacidadPasajeros) {
        super(placa, marca, modelo, anio, costoPorDia);
        this.numPuertas = numPuertas;
        this.transmision = transmision;
        this.capacidadPasajeros = capacidadPasajeros;
    }

    
    public int getNumPuertas() { return numPuertas; }
    public String getTransmision() { return transmision; }
    public int getCapacidadPasajeros() { return capacidadPasajeros; }
}