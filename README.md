Tarea 4 - U-rgente

U-rgente es un minilibro interactivo que hicimos en Java para Fundamentos de Programación. Sirve para repasar qué hacer ante una amenaza o un ataque en el campus. Primero se lee una página informativa, después se responden tres preguntas y al final se muestran los aciertos y los intentos realizados.

Cómo ejecutarlo

Abrí en NetBeans la carpeta que contiene el archivo pom.xml. El proyecto está configurado para Java 25. Ejecutá la clase main.Principal para abrir la portada.

Clases principales

Libro guarda las páginas. PaginaInformativa contiene la lectura y PaginaActividad maneja las preguntas, las respuestas y los intentos. ControladorUrgente conecta esas clases con las pantallas.

Navegación y validaciones

Anterior regresa desde la página de actividad a la lectura. Al volver a ingresar
se empieza la actividad desde la primera pregunta, sin contar las respuestas
incompletas como intento. Los intentos ya finalizados se conservan.
La colección se recorre para localizar la actividad y su cantidad limita la navegación.
El controlador captura respuestas o posiciones inválidas y muestra el mensaje.
Se conserva una página educativa, según la aclaración de la profesora comunicada
por el equipo; el documento original indica tres páginas educativas.
