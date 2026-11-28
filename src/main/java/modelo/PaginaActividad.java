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

        private int[] respuestasCorrectas;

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

            if (preguntas.length != 3
                    || opciones.length != 3
                    || respuestasCorrectas.length != 3) {

                throw new IllegalArgumentException(
                        "la actividad debe contener 3 preguntas");

            }

            for (int i = 0; i < opciones.length; i++) {

                if (opciones[i].length != 3) {

                    throw new IllegalArgumentException(
                            "cada pregunta tiene que tener 3 opciones"
                    );
                }

            }

            this.preguntas = preguntas;

            this.opciones = opciones;

            this.respuestasCorrectas = respuestasCorrectas;

            this.respuestasSeleccionadas = new int[3];

            this.historial = new int[3][3];

            this.cantidadIntentos = 0;

        }

        @Override
        public String mostrarContenido() {
            return getTitulo()
                    + "\n\n"
                    + getContenido();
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
                int posicionOpcion
        ) {
            if (posicionPregunta < 0
                    || posicionPregunta >= opciones.length) {

                throw new IndexOutOfBoundsException(
                        "La pregunta solicitada no existe."
                );

            }

            if (posicionOpcion < 0
                    || posicionOpcion >= opciones[posicionPregunta].length) {

                throw new IndexOutOfBoundsException(
                        "La opción solicitada no existe.");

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
            if (respuesta < 1 || respuesta > 3) {

                throw new IllegalArgumentException(
                        "La respuesta debe estar entre 1 y 3."
                );
            }
            respuestasSeleccionadas[posicionPregunta] = respuesta;
        }

        public int calcularRespuestasCorrectas() {

            int correctas = 0;

            for (int i = 0;
                    i < respuestasCorrectas.length;
                    i++) {

                if (respuestasSeleccionadas[i]
                        == respuestasCorrectas[i]) {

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

            for (int i = 0;
                    i < respuestasSeleccionadas.length;
                    i++) {

                if (respuestasSeleccionadas[i] == 0) {

                    throw new IllegalStateException(
                            "Debe contestar las tres preguntas."
                    );
                }
            }

            for (int i = 0;
                    i < respuestasSeleccionadas.length;
                    i++) {

                historial[cantidadIntentos][i]
                        = respuestasSeleccionadas[i];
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

            int[] intentoConsultado = new int[3];

            for (int i = 0;
                    i < intentoConsultado.length;
                    i++) {

                intentoConsultado[i]
                        = historial[numeroIntento - 1][i];
            }

            return intentoConsultado;
        }

        public void limpiarRespuestas() {

            for (int i = 0;
                    i < respuestasSeleccionadas.length;
                    i++) {

                respuestasSeleccionadas[i] = 0;
            }
        }

        public int getCantidadIntentos() {
            return cantidadIntentos;
        }

        public boolean puedeRealizarIntento() {
            return cantidadIntentos < 3;
        }
    }