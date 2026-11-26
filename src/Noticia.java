public class Noticia {
    private String categoria;
    private String titulo;

    public Noticia(String categoria, String titulo) {
        this.categoria = categoria;
        this.titulo = titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getTitulo() {
        return titulo;
    }
}