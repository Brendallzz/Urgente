/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import modelo.PaginaActividad;
import modelo.PaginaInformativa;
import vista.GUI_Lectura2;
import vista.GUI_Resultados;
import modelo.ProgresoLibro;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ControladorCapitulo2 implements ActionListener {

    private GUI_Lectura2 vista = new GUI_Lectura2();
    private ProgresoLibro progreso;

    private GUI_Resultados vistaResultados;

    private PaginaInformativa pagina;
    private PaginaActividad actividad;

    private int posicionPregunta = -1;
    private int respuesta = 0;
    private boolean preguntaRespondida = false;

    private int intentosRealizados = 0;

    private String historialIntentos = "";

    private String[] explicaciones;

    public ControladorCapitulo2() {
        this(new ProgresoLibro());
    }

    public ControladorCapitulo2(ProgresoLibro progreso) {

        this.progreso = progreso;

        vista.addButtonListener(this);

        cargarLectura();
        cargarActividad();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            case "VERDADERO":
                seleccionarRespuesta(1);
                break;

            case "FALSO":
                seleccionarRespuesta(2);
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
                mostrarHistorial();
                break;

            case "SALIR":
                System.exit(0);
                break;

            case "MENU":
                volverMenu();
                break;
        }
    }

    // CARGAR LECTURA
    public void cargarLectura() {

        String contenido
                = "Objetivo de aprendizaje: reconocer alertas oficiales "
                + "y evacuar con seguridad.\n\n"
                + "Si recibís un aviso de alerta o amenaza "
                + "que todavía no está confirmado, no actués por tu cuenta "
                + "ni reenviés el mensaje: mantené la calma, consultá "
                + "Alertas UCR y los canales oficiales, y seguí sus instrucciones.\n\n"
                + "Una evacuación es una movilización organizada de personas "
                + "hacia un sitio seguro. La ruta debe estar señalizada, "
                + "tener una salida de fácil acceso, orientar hacia un sitio "
                + "seguro, ser la de menor distancia y no tener obstáculos; "
                + "por eso pasillos, puertas y aceras deben mantenerse libres.\n\n"
                + "Si se indica evacuar, seguí la ruta señalizada "
                + "(o la alterna, si la principal está bloqueada) "
                + "hasta el punto de encuentro, y prestá atención a niños, "
                + "adultos mayores y personas con discapacidad. "
                + "Ahí se verifica que todos hayan llegado y se espera "
                + "hasta que las autoridades indiquen que es seguro regresar.";

        pagina = new PaginaInformativa(
                "Alertas y evacuación",
                2,
                contenido
        );
    }

    // CARGAR ACTIVIDAD
    public void cargarActividad() {

        String[] preguntas = {
            "Si recibís una alerta de amenaza que todavía no está "
            + "confirmada, debés mantener la calma y consultar los "
            + "canales oficiales antes de actuar.",
            "Si recibís un aviso de alerta que todavía no está "
            + "confirmado, lo correcto es reenviarlo a tus contactos "
            + "para que todos estén prevenidos.",
            "Una evacuación es una movilización organizada de "
            + "personas hacia un sitio seguro.",
            "Una ruta de evacuación debe ser la más larga posible "
            + "y puede tener obstáculos siempre que esté señalizada.",
            "Durante una evacuación se debe prestar atención a niños, "
            + "adultos mayores y personas con discapacidad."

        };

        String[][] opciones = {
            {"Verdadero", "Falso"},
            {"Verdadero", "Falso"},
            {"Verdadero", "Falso"},
            {"Verdadero", "Falso"},
            {"Verdadero", "Falso"}

        };

        int[] respuestasCorrectas = {1, 2, 1, 2, 1};

        explicaciones = new String[]{
            "Consultá Alertas UCR y los canales oficiales.",
            "No reenviés alertas que no estén confirmadas.",
            "La evacuación es organizada hacia un sitio seguro.",
            "La ruta debe ser corta y estar libre de obstáculos.",
            "Prestá atención a quienes necesitan apoyo."

        };

        actividad = new PaginaActividad(
                "Actividad capítulo 2",
                2,
                "",
                preguntas,
                opciones,
                respuestasCorrectas
        );

    }

    // ABRIR LECTURA
    public void abrirLectura() {

        posicionPregunta = -1;
        respuesta = 0;
        preguntaRespondida = false;

        vista.mostrarPagina(pagina.mostrarContenido());

        vista.setLocationRelativeTo(null);
        vista.setVisible(true);

    }

    // SELECCIONAR RESPUESTA
    public void seleccionarRespuesta(int opcion) {

        if (posicionPregunta >= 0 && !preguntaRespondida) {

            respuesta = opcion;

            vista.marcarRespuesta(opcion);

        }

    }

    // VOLVER A LA LECTURA
    public void anterior() {

        if (posicionPregunta >= 0) {

            posicionPregunta = -1;
            respuesta = 0;
            preguntaRespondida = false;

            vista.mostrarPagina(pagina.mostrarContenido());

        }

    }

    // ACTUALIZAR PREGUNTA EN LA VISTA
    public void actualizarVista() {

        vista.mostrarPregunta(
                posicionPregunta + 1,
                actividad.getPregunta(posicionPregunta),
                actividad.getOpcion(posicionPregunta, 0),
                actividad.getOpcion(posicionPregunta, 1)
        );

    }

    public void siguiente() {

        // PASAR DE LECTURA A PREGUNTAS
        if (posicionPregunta == -1) {

            if (!actividad.puedeRealizarIntento()) {

                vista.mostrarAviso(
                        "Ya alcanzaste el máximo de intentos.");

                return;
            }

            actividad.limpiarRespuestas();

            posicionPregunta = 0;
            respuesta = 0;
            preguntaRespondida = false;

            actualizarVista();

            return;
        }

        // COMPROBAR RESPUESTA
        if (!preguntaRespondida) {

            if (respuesta == 0) {

                vista.mostrarAviso(
                        "Elegí Verdadero o Falso.");

                return;
            }

            actividad.registrarRespuesta(
                    posicionPregunta,
                    respuesta
            );

            boolean correcta = actividad.verificarRespuesta(
                    posicionPregunta,
                    respuesta
            );

            vista.mostrarRetroalimentacion(
                    correcta,
                    explicaciones[posicionPregunta]
            );

            // REPRODUCIR SONIDO SEGUN LA RESPUESTA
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

            // GUARDAR EL INTENTO DE LA PAGINA 2
            actividad.guardarIntento();

            // GUARDAR LOS ACIERTOS DE LA PAGINA 2
            progreso.guardarResultado(
                    2,
                    actividad.calcularRespuestasCorrectas(),
                    actividad.getCantidadPreguntas()
            );

            // ABRIR LA PAGINA 3 CON EL MISMO PROGRESO
            ControladorCapitulo3 capitulo3
                    = new ControladorCapitulo3(progreso);

            vista.dispose();

            capitulo3.abrirLectura();
        }
    }

    // MOSTRAR RESULTADOS
    public void mostrarResultados() {

        int correctas = actividad.calcularRespuestasCorrectas();

        int total = actividad.getCantidadPreguntas();

        int intentoActual = actividad.getCantidadIntentos();

        historialIntentos += "Intento " + intentoActual
                + ": " + correctas + " de " + total
                + " respuestas correctas.\n";

        vista.setVisible(false);

        vistaResultados = new GUI_Resultados();

        vistaResultados.addButtonListener(this);

        vistaResultados.mostrarResultado(correctas, total);

        vistaResultados.mostrarIntentos(
                intentoActual,
                actividad.puedeRealizarIntento()
        );

        vistaResultados.setLocationRelativeTo(null);

        vistaResultados.setVisible(true);

    }

    // CONSULTAR HISTORIAL
    public void mostrarHistorial() {

        vistaResultados.mostrarHistorial(historialIntentos);

    }

    // REINTENTAR ACTIVIDAD
    public void reintentar() {

        if (actividad.puedeRealizarIntento()) {

            vistaResultados.dispose();

            posicionPregunta = -1;
            respuesta = 0;
            preguntaRespondida = false;

            abrirLectura();

        }

    }

    public void volverMenu() {

        int opcion = javax.swing.JOptionPane.showConfirmDialog(
                vista,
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
