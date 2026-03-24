public abstract class Material {
    private String codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private int numeroPaginas;
    private String estado; 

    public Material(String codigo, String titulo, String autor, int anioPublicacion, int numeroPaginas) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.numeroPaginas = numeroPaginas;
        this.estado = "Disponible";
    }

    public boolean prestar() {
        if (estado.equalsIgnoreCase("Disponible")) {
            estado = "Prestado";
            return true;
        }
        return false;
    }

    public void devolver() {
        estado = "Disponible";
    }

    public String getEstado() {
        return estado;
    }

    public String getTitulo() {
        return titulo;
    }
}