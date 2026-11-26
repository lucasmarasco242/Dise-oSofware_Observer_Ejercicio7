Ejercicio 7 - Sistema de Suscripción a Canales de Noticias Digitales

Explicación del programa

En este ejercicio se implementó el patrón de diseño Observer con filtrado por categoría para notificar noticias solo a los lectores suscritos al tema correspondiente, sin utilizar librerías externas ni imports.
El programa cuenta con:
- Una clase Noticia que almacena la categoría y el título del artículo.
- Una interfaz ObservadorNoticia con el método alPublicarNoticia(Noticia noticia).
- Una clase LectorNoticia que implementa ObservadorNoticia y muestra el aviso recibido.
- Una clase PortalNoticias que gestiona suscripciones y desuscripciones por categoría y notifica solo a los suscriptores de ese tema al publicar una noticia.

Luego, dentro del método main, se suscriben lectores a categorías, se publican noticias, se desuscribe un lector de una categoría y se publica otra noticia.

Lógica utilizada

La lógica del programa consiste en:
- Representar cada publicación mediante el objeto Noticia.
- Definir una interfaz común ObservadorNoticia para recibir las notificaciones.
- Agrupar los observadores por categoría dentro de PortalNoticias para filtrar las entregas por tópico.

Resultado de la ejecución

La ejecución del programa muestra en la consola lo siguiente:
Lector [Lucía] recibió noticia de Tecnología: Nuevo procesador lanzado
Lector [Mateo] recibió noticia de Tecnología: Nuevo procesador lanzado
Lector [Lucía] recibió noticia de Deportes: Resultado de la fecha
Lector [Mateo] recibió noticia de Tecnología: Actualización de seguridad

Captura de pantalla

<img width="608" height="193" alt="image" src="https://github.com/user-attachments/assets/a917491e-c67c-46b0-8de9-fcbb217909f0" />
