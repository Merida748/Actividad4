public class Persona {
    private String nombre;
    private String identificacion;
    private String celular;
    private String direccion;

    public Persona(String nombre, String identificacion, String celular, String direccion) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.celular = celular;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }
}