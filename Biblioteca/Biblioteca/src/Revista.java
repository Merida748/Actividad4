public class Revista extends Material {
    private int numeroEdicion;
    private String mesPublicacion;

    public Revista(String codigo, String titulo, String autor, int anio, int paginas,
                   int numeroEdicion, String mesPublicacion) {
        super(codigo, titulo, autor, anio, paginas);
        this.numeroEdicion = numeroEdicion;
        this.mesPublicacion = mesPublicacion;
    }
}