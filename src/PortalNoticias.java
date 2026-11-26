public class PortalNoticias {
    private String[] categorias = new String[20];
    private ObservadorNoticia[][] suscriptores = new ObservadorNoticia[20][20];
    private int[] cantidades = new int[20];
    private int totalCategorias = 0;

    public void suscribir(String categoria, ObservadorNoticia observador) {
        if (categoria == null || observador == null) {
            return;
        }
        int indice = obtenerOCrearCategoria(categoria);
        if (indice == -1 || cantidades[indice] >= suscriptores[indice].length) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (suscriptores[indice][i] == observador) {
                return;
            }
        }
        suscriptores[indice][cantidades[indice]] = observador;
        cantidades[indice]++;
    }

    public void desuscribir(String categoria, ObservadorNoticia observador) {
        int indice = buscarCategoria(categoria);
        if (indice == -1 || observador == null) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            if (suscriptores[indice][i] == observador) {
                for (int j = i; j < cantidades[indice] - 1; j++) {
                    suscriptores[indice][j] = suscriptores[indice][j + 1];
                }
                suscriptores[indice][cantidades[indice] - 1] = null;
                cantidades[indice]--;
                return;
            }
        }
    }

    public void publicarNoticia(Noticia noticia) {
        if (noticia == null) {
            return;
        }
        int indice = buscarCategoria(noticia.getCategoria());
        if (indice == -1) {
            return;
        }
        for (int i = 0; i < cantidades[indice]; i++) {
            suscriptores[indice][i].alPublicarNoticia(noticia);
        }
    }

    private int buscarCategoria(String categoria) {
        if (categoria == null) {
            return -1;
        }
        for (int i = 0; i < totalCategorias; i++) {
            if (categorias[i].equals(categoria)) {
                return i;
            }
        }
        return -1;
    }

    private int obtenerOCrearCategoria(String categoria) {
        int indice = buscarCategoria(categoria);
        if (indice != -1) {
            return indice;
        }
        if (totalCategorias >= categorias.length) {
            return -1;
        }
        categorias[totalCategorias] = categoria;
        cantidades[totalCategorias] = 0;
        totalCategorias++;
        return totalCategorias - 1;
    }
}