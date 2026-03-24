public class Libro extends Material {
    private String genero;
    private String editorial;

    public Libro(String codigo, String titulo, String autor, int anio, int paginas,
                 String genero, String editorial) {
        super(codigo, titulo, autor, anio, paginas);
        this.genero = genero;
        this.editorial = editorial;
    }
}