public class LectorNoticia implements ObservadorNoticia {
    private String nombre;

    public LectorNoticia(String nombre) {
        this.nombre = nombre;
    }

    public void alPublicarNoticia(Noticia noticia) {
        System.out.println("Lector [" + nombre + "] recibió noticia de " + noticia.getCategoria() + ": " + noticia.getTitulo());
    }
}