/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import modelo.PaginaActividad;
import modelo.PaginaInformativa;
import vista.GUI_Lectura;
import vista.GUI_Portada;
import vista.GUI_Resultados;
import modelo.ProgresoLibro;

public class ControladorUrgente implements ActionListener {

    private GUI_Portada vista = new GUI_Portada();
    private GUI_Lectura lectura;
    private GUI_Resultados resultados;
    private Libro libro = new Libro();
    private ProgresoLibro progreso;
    private PaginaActividad actividad;
    private int paginaActual = 0;
    private int posicionActividad = -1;
    private int posicionPregunta = -1;
    private int respuesta = 0;
    private String[][] imagenes;
    private boolean preguntaRespondida = false;
    private String[] explicaciones;

    public ControladorUrgente() {
        this(new ProgresoLibro());
    }

    public ControladorUrgente(ProgresoLibro progreso) {

        this.progreso = progreso;

        vista.addPortadaListener(this);
        cargarActividad();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {
            case "INICIO":
                abrirLectura();
                break;

            case "OP1":
                seleccionarRespuesta(1);
                break;

            case "OP2":
                seleccionarRespuesta(2);
                break;

            case "OP3":
                seleccionarRespuesta(3);
                break;

            case "ANTERIOR":
                anterior();
                break;

            case "SIGUIENTE":
                siguiente();
                break;

            case "REINTENTAR":
                reintentar();
                break;

            case "INTENTOS":
                consultarIntentos();
                break;

            case "MENU":
                volverMenu();
                break;

            case "SALIR":
                if (resultados != null) {
                    resultados.dispose();
                }
                vista.dispose();
                break;
        }
    }

    public void inicioMenu() {
        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    public void abrirLectura() {

        lectura = new GUI_Lectura();
        lectura.addButtonListener(this);

        paginaActual = 0;
        posicionPregunta = -1;
        respuesta = 0;

        mostrarPagina();

        vista.dispose();

        lectura.setLocationRelativeTo(null);
        lectura.setVisible(true);
    }

    public void cargarActividad() {

        String contenido
                = "Objetivo de aprendizaje: identificar medidas de protección "
                + "ante una amenaza.\n\n"
                + "Si recibís un aviso sin verificar y no hay indicios de ataque, "
                + "permanecé resguardado y seguí las instrucciones oficiales de la UCR.\n\n"
                + "Si hay un ataque en curso y podés salir por una ruta segura, alejate del peligro. "
                + "Si la salida te expone, buscá un lugar que se pueda cerrar y resguardate.\n\n"
                + "Consultá Alertas UCR y los canales oficiales de la Universidad.\n\n"
                + "Si estás resguardado durante un ataque, mantené el silencio y silenciá tu celular.\n\n"
                + "Después de una evacuación, no regresés a las instalaciones hasta recibir autorización oficial.";

        libro.agregarPagina(new PaginaInformativa(
                "Amenaza o ataque en curso", 1, contenido));

        String[] preguntas = {
            "¿Qué hacés si llega un aviso sin verificar y no hay indicios de ataque?",
            "¿Qué hacés si la única salida disponible te acerca al peligro?",
            "¿Dónde consultás las instrucciones de la Universidad?",
            "¿Qué debés hacer con tu celular si estás resguardado durante un ataque en curso?",
            "¿Cuándo podés regresar a las instalaciones universitarias después de una evacuación por amenaza?"
        };

        String[][] opciones = {
            {"Resguardarme y consultar avisos", "Salir por mi cuenta", "Reenviar el mensaje"},
            {"Buscar un lugar que se pueda cerrar", "Usar esa salida", "Acercarme a observar"},
            {"En Alertas UCR", "En chats aleatorios", "En comentarios de redes"},
            {"Silenciar el celular", "Hablar en voz alta por teléfono", "Activar el sonido"},
            {"Regresar por mi cuenta", "Esperar la autorización oficial", "Ingresar sin permiso"}
        };

        imagenes = new String[][]{
            {"/imagenes/RespuestaA.png", "/imagenes/RespuestaB.png"},
            {"/imagenes/Pregunta2A.png", "/imagenes/Pregunta2B.png"},
            {"/imagenes/Pregunta3A.png", "/imagenes/Pregunta3B.png"},
            {"/imagenes/Pregunta4A.png", "/imagenes/Pregunta4B.png"},
            {"/imagenes/Pregunta5A.png", "/imagenes/Pregunta5B.png"}
        };

        int[] respuestasCorrectas = {1, 1, 1, 1, 2};

        explicaciones = new String[]{
            "Verificá los avisos mediante los canales oficiales de la UCR.",
            "Si la salida no es segura, permanecé resguardado.",
            "Consultá Alertas UCR y los canales oficiales.",
            "Mantené el silencio y silenciá tu celular.",
            "Esperá la autorización oficial antes de regresar."
        };

        actividad = new PaginaActividad(
                "Actividad", 2, "",
                preguntas, opciones, respuestasCorrectas);

        libro.agregarPagina(actividad);

        // Recorremos las páginas para localizar la actividad dentro del libro.
        for (int i = 0; i < libro.obtenerCantidadPaginas(); i++) {
            if (libro.obtenerPagina(i) instanceof PaginaActividad) {
                posicionActividad = i;
            }
        }
    }

    public void seleccionarRespuesta(int opcion) {

        if (posicionPregunta >= 0 && !preguntaRespondida) {
            respuesta = opcion;
            lectura.marcarRespuesta(opcion);
        }
    }

    private void mostrarPagina() {

        lectura.mostrarPagina("U-rgente",
                libro.obtenerPagina(paginaActual).mostrarContenido(posicionPregunta),
                actividad.puedeRealizarIntento(),
                paginaActual / 2 + 1);

        lectura.habilitarBotones(paginaActual > 0,
                paginaActual < libro.obtenerCantidadPaginas() - 1);
    }

    public void anterior() {
        if (paginaActual > 0) {
            paginaActual--;
            posicionPregunta = -1;
            respuesta = 0;
            mostrarPagina();
        }
    }

    public void siguiente() {

        // PASAR DE LECTURA A PREGUNTAS
        if (posicionPregunta == -1) {

            if (paginaActual < libro.obtenerCantidadPaginas() - 1) {
                paginaActual++;
            } else {
                return;
            }

            if (paginaActual == posicionActividad) {

                if (!actividad.puedeRealizarIntento()) {
                    mostrarResultados();
                    return;
                }

                actividad.limpiarRespuestas();
                posicionPregunta = 0;
                respuesta = 0;
                preguntaRespondida = false;
                actualizarVista();

            } else {
                mostrarPagina();
            }

            return;
        }

        // COMPROBAR RESPUESTA
        if (!preguntaRespondida) {

            if (respuesta == 0) {
                lectura.mostrarAviso("Elegí una opción");
                return;
            }

            actividad.registrarRespuesta(
                    posicionPregunta, respuesta);

            boolean correcta = actividad.verificarRespuesta(
                    posicionPregunta, respuesta);

            lectura.mostrarRetroalimentacion(
                    correcta, explicaciones[posicionPregunta]);

            // REPRODUCIR SONIDO
            if (correcta) {
                ReproductorSonido.reproducir("correcto.mp3");
            } else {
                ReproductorSonido.reproducir("incorrecto.mp3");
            }

            preguntaRespondida = true;

            return;
        }

        // AVANZAR A LA SIGUIENTE PREGUNTA
        respuesta = 0;
        preguntaRespondida = false;

        if (posicionPregunta
                < actividad.getCantidadPreguntas() - 1) {

            posicionPregunta++;
            actualizarVista();

        } else {

            // GUARDAR EL INTENTO DE LA PAGINA 1
            actividad.guardarIntento();

            // GUARDAR LOS ACIERTOS EN PROGRESOLIBRO
            progreso.guardarResultado(
                    1,
                    actividad.calcularRespuestasCorrectas(),
                    actividad.getCantidadPreguntas()
            );

            // ABRIR LA PAGINA 2 COMPARTIENDO EL PROGRESO
            ControladorCapitulo2 capitulo2
                    = new ControladorCapitulo2(progreso);

            lectura.dispose();

            capitulo2.abrirLectura();
        }
    }

    public void actualizarVista() {

        lectura.habilitarBotones(paginaActual > 0, true);

        lectura.mostrarPregunta(
                posicionPregunta + 1,
                libro.obtenerPagina(paginaActual).mostrarContenido(posicionPregunta),
                actividad.getOpcion(posicionPregunta, 0),
                actividad.getOpcion(posicionPregunta, 1),
                actividad.getOpcion(posicionPregunta, 2),
                actividad.getCantidadPreguntas());

        lectura.mostrarImagenes(
                imagenes[posicionPregunta][0],
                imagenes[posicionPregunta][1]);
    }

    public void mostrarResultados() {

        resultados = new GUI_Resultados();
        resultados.addButtonListener(this);

        int aciertosPagina1 = actividad.calcularRespuestasCorrectas();

        resultados.mostrarResultado(
                aciertosPagina1,
                actividad.getCantidadPreguntas());

        resultados.mostrarResultadosPaginas(
                aciertosPagina1, 0, 0);

        resultados.mostrarIntentos(
                actividad.getCantidadIntentos(),
                actividad.puedeRealizarIntento());

        lectura.dispose();
        resultados.setLocationRelativeTo(null);
        resultados.setVisible(true);
    }

    public void reintentar() {
        if (actividad.puedeRealizarIntento()) {
            resultados.dispose();
            abrirLectura();
            siguiente();
        }
    }

    public void consultarIntentos() {

        String[] opciones = {"A", "B", "C"};
        String mensaje = "";

        for (int i = 1; i <= actividad.getCantidadIntentos(); i++) {

            int[] intento = actividad.consultarIntento(i);
            mensaje = mensaje + "Intento " + i + ": ";

            for (int j = 0; j < intento.length; j++) {
                mensaje = mensaje + opciones[intento[j] - 1] + " ";
            }

            mensaje = mensaje + "\n";
        }

        resultados.mostrarHistorial(mensaje);
    }

    public void volverMenu() {

        int opcion = javax.swing.JOptionPane.showConfirmDialog(
                lectura != null && lectura.isVisible() ? lectura : resultados,
                "Volver al menú inicia una sesión nueva.\n"
                + "El avance y el historial actual no se conservarán.\n"
                + "¿Querés continuar?",
                "Volver al menú",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (opcion == javax.swing.JOptionPane.YES_OPTION) {

            if (lectura != null) {
                lectura.dispose();
            }

            if (resultados != null) {
                resultados.dispose();
            }

            vista.dispose();

            ControladorUrgente control = new ControladorUrgente();
            control.inicioMenu();
        }
    }

}
