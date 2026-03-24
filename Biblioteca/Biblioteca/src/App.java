public class App {
    public static void main(String[] args) {

        Persona persona = new Persona("Luis", "INE123", "2721111111", "Orizaba");

        Libro libro = new Libro("L1", "El Quijote", "Cervantes", 1605, 300, "Novela", "Planeta");
        Revista revista = new Revista("R1", "National Geographic", "Varios", 2024, 50, 120, "Marzo");

        Prestamo prestamo = new Prestamo(persona);

        prestamo.prestarMaterial(libro);
        prestamo.prestarMaterial(revista);

        prestamo.mostrarInfo();

        prestamo.devolverMaterial(libro);

        System.out.println("\nDespués de devolver:");
        prestamo.mostrarInfo();
    }
}