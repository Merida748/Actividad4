import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Prestamo {
    private Date fechaSolicitud;
    private Date fechaDevolucion;
    private List<Material> materiales;
    private Persona persona;

    public Prestamo(Persona persona) {
        this.persona = persona;
        this.fechaSolicitud = new Date();
        this.materiales = new ArrayList<>();
    }

    public boolean prestarMaterial(Material material) {
        if (materiales.size() < 3 && material.prestar()) {
            materiales.add(material);
            return true;
        }
        return false;
    }

    public void devolverMaterial(Material material) {
        if (materiales.contains(material)) {
            material.devolver();
            materiales.remove(material);
            fechaDevolucion = new Date();
        }
    }

    public void mostrarInfo() {
        System.out.println("Cliente: " + persona.getNombre());
        System.out.println("Fecha solicitud: " + fechaSolicitud);
        System.out.println("Materiales:");

        for (Material m : materiales) {
            System.out.println("- " + m.getTitulo() + " (" + m.getEstado() + ")");
        }

        if (fechaDevolucion != null) {
            System.out.println("Fecha devolución: " + fechaDevolucion);
        }
    }
}