import java.util.Date;

public class App {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan Pérez", "2721234567", "INE123");

        Motocicleta moto = new Motocicleta(
                "XYZ789", "Honda", "CBR", 2023, 500,
                250, "Deportiva", true
        );

        Date inicio = new Date();
        Date fin = new Date(inicio.getTime() + (8L * 24 * 60 * 60 * 1000));

        Renta renta = new Renta(new Date(), inicio, fin, moto, cliente);

        System.out.println("Total a pagar: $" + renta.calcularTotal());
    }
}