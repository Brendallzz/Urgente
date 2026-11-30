# U-rgente

**Libro interactivo de seguridad universitaria**

Proyecto de Fundamentos de Programación (TM-2100), Universidad de Costa Rica, Sede Regional del Pacífico. II semestre de 2026.

## ¿Qué es U-rgente?

U-rgente es un libro interactivo dirigido a estudiantes universitarios. Su objetivo es ayudar a repasar cómo actuar ante diferentes situaciones de emergencia dentro de la universidad por medio de lecturas, imágenes y preguntas.

El programa contiene tres capítulos:

1. Amenaza o ataque en curso.
2. Alertas y evacuación.
3. Comunicación y atención de emergencias.

Cada capítulo incluye cinco preguntas, para un total de quince. Después de responder, el sistema indica si la respuesta fue correcta o incorrecta y muestra una explicación.

## Integrantes

- Brendall Rodríguez Villalobos.
- Gianfranco Barahona López.

## Herramientas utilizadas

- Java (JDK 25).
- Apache NetBeans.
- Maven.
- Java Swing para las ventanas y los botones.
- Arquitectura MVC (modelo, vista y controlador).

## Cómo descargar y ejecutar el proyecto

1. Entrar al repositorio de GitHub y seleccionar **Code > Download ZIP**.
2. Descomprimir el archivo descargado.
3. Abrir Apache NetBeans y seleccionar la carpeta del proyecto que contiene el archivo `pom.xml`.
4. Ejecutar **Clean and Build** para compilar el proyecto. Maven puede necesitar conexión a Internet para descargar dependencias.
5. Ejecutar el proyecto con **F6** o desde la clase `main.Principal`.

## Funciones del programa

- Iniciar el libro desde la portada.
- Leer los tres capítulos y responder sus actividades.
- Resolver preguntas con imágenes, de verdadero o falso y de selección de opciones.
- Recibir una explicación y un sonido al confirmar cada respuesta.
- Consultar el total de aciertos, errores, porcentaje y resultados por capítulo.
- Ver el historial de intentos y realizar hasta tres intentos durante la sesión.
- Volver al menú y salir del programa.

## Organización del código

- `src/main/java/main/`: clase principal para iniciar el programa.
- `src/main/java/modelo/`: clases del libro, preguntas y registro de resultados.
- `src/main/java/vista/`: formularios gráficos de Swing.
- `src/main/java/controlador/`: manejo de botones, navegación y coordinación con el modelo.
- `src/main/resources/imagenes/`: imágenes utilizadas en las pantallas y las preguntas.
- `src/main/resources/Sonidos/`: sonidos de las respuestas.
- `pom.xml`: configuración del proyecto Maven.

## Documentación 

- [Manual de usuario](Documentacion/Manual.pdf)
- [Documentación técnica](Documentacion/DocumentacionTecnical.pdf)
- [Matriz de casos de prueba](Documentacion/Matriz.pdf)

La documentación técnica contiene los diagramas UML del modelo y de la organización MVC.

## Sobre el contenido

U-rgente es un recurso educativo. No envía alertas en tiempo real ni sustituye los comunicados oficiales o las instrucciones de las autoridades universitarias y de emergencia.
