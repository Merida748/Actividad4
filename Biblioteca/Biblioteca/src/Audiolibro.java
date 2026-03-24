public class Audiolibro extends Material {
    private int duracionMin;
    private String narrador;
    private String formato;

    public Audiolibro(String codigo, String titulo, String autor, int anio, int paginas,
                      int duracionMin, String narrador, String formato) {
        super(codigo, titulo, autor, anio, paginas);
        this.duracionMin = duracionMin;
        this.narrador = narrador;
        this.formato = formato;
    }
}