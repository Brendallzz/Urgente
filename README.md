# U-rgente

Proyecto programado de Fundamentos de Programación (TM-2100)

Universidad de Costa Rica, Sede Regional del Pacífico  
II semestre, 2026

## Integrantes

Brendall Rodríguez  
Gianfranco Barahona López

## ¿De qué trata nuestro proyecto?

U-rgente es un libro interactivo que desarrollamos en Java con la intención de enseñar a los estudiantes cómo actuar ante diferentes situaciones de emergencia dentro de la universidad.

La idea es que el usuario aprenda mediante pequeñas lecturas y preguntas acompañadas de imágenes que representan situaciones que podrían ocurrir dentro del campus. Al responder, el programa le indica si acertó o no y le explica el motivo.

Buscamos que el contenido sea fácil de entender y que el estudiante pueda aprender de una manera más interactiva.

## Contenido del libro

El libro está dividido en tres capítulos, cada uno con una lectura informativa y cinco preguntas.

En el primer capítulo se trabaja el tema de amenazas o ataques en curso, donde el usuario debe escoger entre dos imágenes. El segundo capítulo se encuentra en desarrollo. En el tercero se trabaja la comunicación y atención de emergencias mediante una imagen que representa una situación y tres posibles respuestas.

En total, el libro tendrá 15 preguntas.

## Cómo ejecutarlo

El proyecto fue desarrollado en NetBeans utilizando Java 25 y Maven. Para ejecutarlo se debe descargar o clonar el repositorio de GitHub y abrir desde NetBeans la carpeta que contiene el archivo `pom.xml`.

Una vez abierto, se recomienda realizar un Clean and Build y posteriormente ejecutar la clase `main.Principal` o presionar F6.

Es necesario tener instalado el JDK 25. Durante la primera compilación, Maven descargará las dependencias necesarias para el funcionamiento del programa.

## Organización del código

Para organizar el proyecto utilizamos la arquitectura MVC, separando el código en los paquetes modelo, vista, controlador y main.

En el modelo manejamos la información del libro, las páginas, las preguntas, las respuestas y los intentos. En la vista tenemos las interfaces gráficas que realizamos con el diseñador de NetBeans. El controlador se encarga de comunicar el modelo con la vista y manejar las acciones que realiza el usuario.

Por último, en el paquete main tenemos la clase Principal, desde donde se inicia el programa.

## Clases principales

La clase Libro guarda las páginas mediante un ArrayList. Tenemos una clase abstracta llamada Pagina, de la cual heredan PaginaInformativa y PaginaActividad.

PaginaInformativa contiene las lecturas del libro, mientras que PaginaActividad se encarga de manejar las preguntas, las opciones, las respuestas correctas y los intentos realizados.

ControladorUrgente maneja actualmente el primer capítulo y ControladorCapitulo3 se encarga del tercero. Las clases GUI_Portada, GUI_Lectura, GUI_Lectura3 y GUI_Resultados corresponden a las diferentes pantallas del programa.

También contamos con la clase ReproductorSonido, que utilizamos para reproducir los sonidos de las respuestas.

## Conceptos utilizados en el proyecto

Durante el desarrollo hemos utilizado diferentes temas vistos en clase, como encapsulamiento, herencia, clases abstractas, arreglos, ArrayList, manejo de excepciones y eventos mediante ActionListener.

Utilizamos arreglos unidimensionales para guardar las preguntas, las respuestas correctas y las explicaciones. Las opciones de respuesta se almacenan en un arreglo bidimensional y utilizamos un ArrayList para guardar las páginas del libro.

También incorporamos la concurrencia mediante Runnable y Thread para reproducir los sonidos sin detener el funcionamiento de la interfaz.

## Imágenes y sonidos

Para las actividades utilizamos ilustraciones que representan diferentes situaciones de emergencia. Tratamos de mantener el mismo personaje y estilo gráfico durante todo el libro.

Agregamos un sonido para las respuestas correctas y otro para las incorrectas. Para reproducirlos utilizamos la biblioteca JLayer, siguiendo como referencia el proyecto realizado por la profesora en clase.

Las imágenes y los sonidos se encuentran dentro de la carpeta `src/main/resources`.

## Navegación y validaciones

El usuario puede leer el contenido, seleccionar una respuesta y avanzar entre las preguntas. Si intenta continuar sin seleccionar ninguna opción, el programa muestra un aviso.

Una vez confirmada la respuesta, se muestra una explicación indicando si es correcta o incorrecta. También se controla que una misma pregunta no se contabilice varias veces al presionar repetidamente el botón.

Al terminar las actividades se muestran los resultados obtenidos.

## Fuentes consultadas

Para desarrollar las lecturas y las preguntas utilizamos información publicada por la Universidad de Costa Rica relacionada con la seguridad universitaria y la atención de emergencias.

Universidad de Costa Rica: https://www.ucr.ac.cr/

Vicerrectoría de Administración: https://vra.ucr.ac.cr/

Sede Regional del Pacífico: https://srp.ucr.ac.cr/

Oficina de Bienestar y Salud: https://obs.ucr.ac.cr/

Circular VRA-9-2025 sobre las líneas de emergencia y asistencia: https://vra.ucr.ac.cr/wp-content/uploads/2025/03/Circular-VRA-9-2025.pdf

## Documentación

Como parte de la entrega final se incorporará al repositorio el manual de usuario, la documentación técnica, el diagrama UML actualizado y los casos de prueba realizados durante el desarrollo.

## Estado actual del proyecto

Actualmente tenemos desarrollados los capítulos 1 y 3. Nos encontramos trabajando en el segundo capítulo, la integración de los tres capítulos y los resultados generales del libro.
