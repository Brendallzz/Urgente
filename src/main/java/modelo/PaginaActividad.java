/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author brendallnuevo
 */
public class PaginaActividad extends Pagina {

    private String[] preguntas;

    private String[][] opciones;

    private Evaluable[] evaluadores;

    private int[] respuestasSeleccionadas;

    private int[][] historial;

    private int cantidadIntentos;

    public PaginaActividad(
            String titulo,
            int numeroPagina,
            String contenido,
            String[] preguntas,
            String[][] opciones,
            int[] respuestasCorrectas) {

        super(titulo, numeroPagina, contenido);

        if (preguntas.length == 0
                || preguntas.length != opciones.length
                || preguntas.length != respuestasCorrectas.length) {

            throw new IllegalArgumentException(
                    "La cantidad de preguntas, opciones y respuestas debe coincidir."
            );
        }

        for (int i = 0; i < opciones.length; i++) {

            if (opciones[i].length != 2
                    && opciones[i].length != 3) {

                throw new IllegalArgumentException(
                        "Cada pregunta tiene que tener 2 o 3 opciones."
                );
            }

            if (respuestasCorrectas[i] < 1
                    || respuestasCorrectas[i] > opciones[i].length) {

                throw new IllegalArgumentException(
                        "La respuesta correcta no es válida."
                );
            }
        }

        this.preguntas = preguntas;

        this.opciones = opciones;

        // Cada pregunta tiene un evaluador que conoce su opción correcta.
        this.evaluadores = new Evaluable[preguntas.length];

        for (int i = 0; i < preguntas.length; i++) {
            this.evaluadores[i] = new PreguntaOpcion(respuestasCorrectas[i]);
        }

        this.respuestasSeleccionadas = new int[preguntas.length];

        this.historial = new int[3][preguntas.length];

        this.cantidadIntentos = 0;
    }

    @Override
    public String mostrarContenido() {
        return getContenido();
    }

    @Override
    public String mostrarContenido(int posicionPregunta) {
        return getPregunta(posicionPregunta);
    }

    public String getPregunta(int posicion) {

        if (posicion < 0 || posicion >= preguntas.length) {

            throw new IndexOutOfBoundsException(
                    "La pregunta solicitada no existe."
            );
        }

        return preguntas[posicion];
    }

    public String getOpcion(
            int posicionPregunta,
            int posicionOpcion) {

        if (posicionPregunta < 0
                || posicionPregunta >= opciones.length) {

            throw new IndexOutOfBoundsException(
                    "La pregunta solicitada no existe."
            );
        }

        if (posicionOpcion < 0
                || posicionOpcion >= opciones[posicionPregunta].length) {

            throw new IndexOutOfBoundsException(
                    "La opción solicitada no existe."
            );
        }

        return opciones[posicionPregunta][posicionOpcion];
    }

    public void registrarRespuesta(
            int posicionPregunta,
            int respuesta) {

        if (posicionPregunta < 0
                || posicionPregunta >= respuestasSeleccionadas.length) {

            throw new IndexOutOfBoundsException(
                    "La pregunta indicada no existe."
            );
        }

        if (respuesta < 1
                || respuesta > opciones[posicionPregunta].length) {

            throw new IllegalArgumentException(
                    "La respuesta seleccionada no es válida."
            );
        }

        respuestasSeleccionadas[posicionPregunta] = respuesta;
    }

    public int calcularRespuestasCorrectas() {

        int correctas = 0;

        for (int i = 0; i < respuestasSeleccionadas.length; i++) {

            // Contamos con la misma regla que se usa al confirmar la respuesta.
            if (verificarRespuesta(i, respuestasSeleccionadas[i])) {
                correctas++;
            }
        }

        return correctas;
    }

    public void guardarIntento() {

        if (cantidadIntentos >= historial.length) {

            throw new IllegalStateException(
                    "Ya se realizaron los tres intentos."
            );
        }

        for (int i = 0; i < respuestasSeleccionadas.length; i++) {

            if (respuestasSeleccionadas[i] == 0) {

                throw new IllegalStateException(
                        "Debe contestar todas las preguntas."
                );
            }
        }

        for (int i = 0; i < respuestasSeleccionadas.length; i++) {

            historial[cantidadIntentos][i] = respuestasSeleccionadas[i];
        }

        cantidadIntentos++;
    }

    public int[] consultarIntento(int numeroIntento) {

        if (numeroIntento < 1
                || numeroIntento > cantidadIntentos) {

            throw new IndexOutOfBoundsException(
                    "El intento solicitado no existe."
            );
        }

        int[] intentoConsultado = new int[preguntas.length];

        for (int i = 0; i < intentoConsultado.length; i++) {
            intentoConsultado[i] = historial[numeroIntento - 1][i];
        }

        return intentoConsultado;
    }

    public void limpiarRespuestas() {

        for (int i = 0; i < respuestasSeleccionadas.length; i++) {
            respuestasSeleccionadas[i] = 0;
        }
    }

    public int getCantidadIntentos() {
        return cantidadIntentos;
    }

    public boolean puedeRealizarIntento() {
        return cantidadIntentos < 3;
    }

    public int getCantidadPreguntas() {
        return preguntas.length;
    }

    public boolean verificarRespuesta(int posicionPregunta, int respuesta) {

        // La posición indica cuál evaluador debe revisar la respuesta.
        return evaluadores[posicionPregunta].evaluar(respuesta);
    }
}
