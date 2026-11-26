public class Main {
    public static void main(String[] args) {
        PortalNoticias portal = new PortalNoticias();

        ObservadorNoticia lector1 = new LectorNoticia("Lucía");
        ObservadorNoticia lector2 = new LectorNoticia("Mateo");

        portal.suscribir("Tecnología", lector1);
        portal.suscribir("Deportes", lector1);
        portal.suscribir("Tecnología", lector2);

        portal.publicarNoticia(new Noticia("Tecnología", "Nuevo procesador lanzado"));
        portal.publicarNoticia(new Noticia("Deportes", "Resultado de la fecha"));

        portal.desuscribir("Tecnología", lector1);
        portal.publicarNoticia(new Noticia("Tecnología", "Actualización de seguridad"));
    }
}