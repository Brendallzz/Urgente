
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.PaginaActividad;
import modelo.PaginaInformativa;
import vista.GUI_Lectura3;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.ProgresoLibro;
import vista.GUI_Resultados;

/**
 *
 * @author brendallnuevo
 */
public class ControladorCapitulo3 implements ActionListener {

    private GUI_Lectura3 vista = new GUI_Lectura3();
    private ProgresoLibro progreso;
    private GUI_Resultados vistaResultados;
    private PaginaInformativa pagina;
    private PaginaActividad actividad;

    private int posicionPregunta = -1;
    private int respuesta = 0;
    private boolean preguntaRespondida = false;

    private String[] imagenes;
    private String[] explicaciones;

    public ControladorCapitulo3() {
        this(new ProgresoLibro());
    }

    public ControladorCapitulo3(ProgresoLibro progreso) {

        this.progreso = progreso;

        vista.addButtonListener(this);
        cargarActividad();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            case "MENU":
                volverMenu();
                break;

            case "SALIR":
                System.exit(0);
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
                vistaResultados.mostrarHistorial(
                        progreso.obtenerHistorial()
                );
                break;
        }
    }

    public void cargarActividad() {

        String contenido
                = "Objetivo de aprendizaje: comunicar una emergencia "
                + "correctamente desde un lugar seguro.\n\n"
                + "Ante una emergencia universitaria, "
                + "identificá el peligro y buscá un lugar seguro "
                + "desde el cual solicitar ayuda.\n\n"
                + "Utilizá la línea 2511-4911 cuando exista "
                + "un peligro inmediato para las personas.\n\n"
                + "Para situaciones no urgentes, como problemas "
                + "de estacionamiento, utilizá el 2511-4444.\n\n"
                + "Al comunicar una emergencia, indicá la sede, "
                + "el edificio, el piso, el aula y puntos de referencia.\n\n"
                + "Respondé con claridad las preguntas del operador "
                + "y seguí sus instrucciones.\n\n"
                + "También podés solicitar ayuda al Sistema "
                + "de Emergencias 9-1-1.";

        pagina = new PaginaInformativa(
                "Comunicación y atención de emergencias",
                3, contenido);

        String[] preguntas = {
            "Durante una clase, un compañero pierde el conocimiento. "
            + "¿A cuál línea institucional debés comunicarte?",
            "Un vehículo está estacionado indebidamente en un espacio "
            + "reservado para personas con discapacidad. "
            + "¿Dónde debés reportarlo?",
            "Un estudiante se lesiona dentro de un edificio. "
            + "¿Qué información sobre su ubicación debés proporcionar?",
            "Observás un cable eléctrico caído. "
            + "¿Desde dónde deberías solicitar ayuda?",
            "El operador de emergencias te solicita información. "
            + "¿Cómo debés actuar?"
        };

        String[][] opciones = {
            {"2511-4444, línea de asistencia.",
                "2511-4911, línea de emergencias.",
                "Oficina de asuntos estudiantiles."},
            {"Línea de emergencias 2511-4911.",
                "Sistema de Emergencias 9-1-1.",
                "Línea de asistencia 2511-4444."},
            {"Sede, edificio, piso y aula.",
                "Solo el nombre de la universidad.",
                "Solo el nombre del lesionado."},
            {"Desde un lugar cercano al cable.",
                "Desde un sitio alejado del peligro.",
                "Desde donde está el cable."},
            {"Colgar después de indicar la ubicación.",
                "Hablar rápido para finalizar la llamada.",
                "Responder con claridad y seguir instrucciones."}
        };

        int[] respuestasCorrectas = {2, 3, 1, 2, 3};

        imagenes = new String[]{
            "/imagenes/Caso3Pregunta1.png",
            "/imagenes/Caso3Pregunta2.png",
            "/imagenes/Caso3Pregunta3.png",
            "/imagenes/Caso3Pregunta4.png",
            "/imagenes/Caso3Pregunta5.png"
        };

        explicaciones = new String[]{
            "La pérdida del conocimiento requiere atención inmediata.",
            "Los reportes no urgentes corresponden a la línea de asistencia.",
            "Una ubicación precisa facilita la atención de la emergencia.",
            "Mantenete alejado del cable para evitar una electrocución.",
            "Escuchá al operador y seguí sus instrucciones."
        };

        actividad = new PaginaActividad(
                "Actividad capítulo 3",
                3, "", preguntas, opciones, respuestasCorrectas);
    }

    public void seleccionarRespuesta(int opcion) {

        if (posicionPregunta >= 0 && !preguntaRespondida) {

            respuesta = opcion;
            vista.marcarRespuesta(opcion);
        }
    }

    public void abrirLectura() {

        posicionPregunta = -1;
        respuesta = 0;
        preguntaRespondida = false;

        vista.mostrarPagina(pagina.mostrarContenido());

        vista.habilitarBotones(false, true);

        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    public void anterior() {

        if (posicionPregunta >= 0) {

            posicionPregunta = -1;
            respuesta = 0;
            preguntaRespondida = false;

            vista.mostrarPagina(pagina.mostrarContenido());

            vista.habilitarBotones(false, true);
        }
    }

    public void actualizarVista() {

        vista.habilitarBotones(true, true);

        vista.mostrarPregunta(
                posicionPregunta + 1,
                actividad.getPregunta(posicionPregunta),
                actividad.getOpcion(posicionPregunta, 0),
                actividad.getOpcion(posicionPregunta, 1),
                actividad.getOpcion(posicionPregunta, 2));

        vista.mostrarImagen(imagenes[posicionPregunta]);
    }

    public void siguiente() {

        if (posicionPregunta == -1) {

            if (!actividad.puedeRealizarIntento()) {
                mostrarResultados();
                return;
            }

            actividad.limpiarRespuestas();
            posicionPregunta = 0;
            respuesta = 0;
            preguntaRespondida = false;

            actualizarVista();
            return;
        }

        if (!preguntaRespondida) {

            if (respuesta == 0) {
                vista.mostrarAviso("Elegí una opción");
                return;
            }

            actividad.registrarRespuesta(
                    posicionPregunta, respuesta);

            boolean correcta = actividad.verificarRespuesta(
                    posicionPregunta, respuesta);

            vista.mostrarRetroalimentacion(
                    correcta, explicaciones[posicionPregunta]);

            if (correcta) {
                ReproductorSonido.reproducir("correcto.mp3");
            } else {
                ReproductorSonido.reproducir("incorrecto.mp3");
            }

            preguntaRespondida = true;

            return;
        }

        respuesta = 0;
        preguntaRespondida = false;

        if (posicionPregunta < actividad.getCantidadPreguntas() - 1) {

            posicionPregunta++;
            actualizarVista();

        } else {

            // GUARDAR EL INTENTO DE LA PAGINA 3
            actividad.guardarIntento();

            // GUARDAR LOS RESULTADOS DE LA PAGINA 3
            progreso.guardarResultado(
                    3,
                    actividad.calcularRespuestasCorrectas(),
                    actividad.getCantidadPreguntas()
            );

            // GUARDAR EL INTENTO COMPLETO DE LAS 15 PREGUNTAS
            progreso.guardarIntentoLibro();

            // MOSTRAR LOS RESULTADOS GENERALES
            mostrarResultados();
        }
    }

    public void mostrarResultados() {

        // CREAR LA VENTANA DE RESULTADOS
        vistaResultados = new GUI_Resultados();
        vistaResultados.addButtonListener(this);

        // CALCULAR EL RESULTADO DE LAS 15 PREGUNTAS
        int totalAciertos = progreso.calcularTotalAciertos();
        int totalPreguntas = progreso.calcularTotalRespondidas();

        // MOSTRAR ACIERTOS Y PORCENTAJE GENERAL
        vistaResultados.mostrarResultado(
                totalAciertos,
                totalPreguntas
        );

        // MOSTRAR RESULTADOS DE CADA PAGINA
        vistaResultados.mostrarResultadosPaginas(
                progreso.obtenerAciertosPagina(1),
                progreso.obtenerAciertosPagina(2),
                progreso.obtenerAciertosPagina(3)
        );

        // MOSTRAR INTENTOS Y HABILITAR REINTENTAR
        vistaResultados.mostrarIntentos(
                progreso.getCantidadIntentos(),
                progreso.puedeReintentar()
        );

        // CERRAR LA PAGINA 3
        vista.dispose();

        // MOSTRAR LA VENTANA FINAL
        vistaResultados.setLocationRelativeTo(null);
        vistaResultados.setVisible(true);
    }

    // REPETIR EL LIBRO COMPLETO
    public void reintentar() {

        // COMPROBAR SI QUEDAN INTENTOS
        if (!progreso.puedeReintentar()) {
            return;
        }

        // LIMPIAR RESULTADOS SIN BORRAR EL HISTORIAL
        progreso.prepararNuevoIntento();

        // CERRAR LA VENTANA DE RESULTADOS
        vistaResultados.dispose();

        // VOLVER A LA PAGINA 1 CON EL MISMO PROGRESO
        ControladorUrgente control
                = new ControladorUrgente(progreso);

        control.abrirLectura();
    }

    public void volverMenu() {

        int opcion = javax.swing.JOptionPane.showConfirmDialog(
                vistaResultados != null && vistaResultados.isVisible()
                ? vistaResultados : vista,
                "Volver al menú inicia una sesión nueva.\n"
                + "El avance y el historial actual no se conservarán.\n"
                + "¿Querés continuar?",
                "Volver al menú",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (opcion == javax.swing.JOptionPane.YES_OPTION) {

            vista.dispose();

            if (vistaResultados != null) {
                vistaResultados.dispose();
            }

            ControladorUrgente control = new ControladorUrgente();
            control.inicioMenu();
        }
    }

}
