package modelo;

public class ProgresoLibro {

    private int[] aciertos = new int[3];
    private int[] respondidas = new int[3];

    // HISTORIAL DE LOS TRES INTENTOS
    private int[][] historialAciertos = new int[3][3];
    private int[][] historialRespondidas = new int[3][3];

    private int cantidadIntentos = 0;

    // GUARDAR RESULTADO DE UNA PAGINA
    public void guardarResultado(int pagina, int correctas, int total) {

        if (pagina < 1 || pagina > 3) {
            throw new IllegalArgumentException(
                    "La página no existe.");
        }

        if (total < 0 || correctas < 0 || correctas > total) {
            throw new IllegalArgumentException(
                    "El resultado no es válido.");
        }

        aciertos[pagina - 1] = correctas;
        respondidas[pagina - 1] = total;
    }

    public int obtenerAciertosPagina(int pagina) {

        if (pagina < 1 || pagina > 3) {
            throw new IllegalArgumentException(
                    "La página no existe.");
        }

        return aciertos[pagina - 1];
    }

    // CALCULAR RESULTADOS GENERALES
    public int calcularTotalAciertos() {

        int total = 0;

        for (int i = 0; i < aciertos.length; i++) {
            total += aciertos[i];
        }

        return total;
    }

    public int calcularTotalRespondidas() {

        int total = 0;

        for (int i = 0; i < respondidas.length; i++) {
            total += respondidas[i];
        }

        return total;
    }

    public int calcularTotalErrores() {

        return calcularTotalRespondidas()
                - calcularTotalAciertos();
    }

    public int calcularPorcentaje() {
        return calcularPorcentaje(calcularTotalAciertos(), calcularTotalRespondidas());
    }

    public static int calcularPorcentaje(int aciertos, int respondidas) {
        if (respondidas == 0) {
            return 0;
        }

        return (int) Math.round(aciertos * 100.0 / respondidas);
    }

    // GUARDAR UN INTENTO COMPLETO DE LAS 15 PREGUNTAS
    public void guardarIntentoLibro() {

        if (cantidadIntentos >= 3) {
            throw new IllegalStateException(
                    "Ya se realizaron los tres intentos.");
        }

        for (int i = 0; i < respondidas.length; i++) {

            if (respondidas[i] == 0) {
                throw new IllegalStateException(
                        "Primero debés completar las tres páginas.");
            }
        }

        for (int i = 0; i < aciertos.length; i++) {

            historialAciertos[cantidadIntentos][i] = aciertos[i];

            historialRespondidas[cantidadIntentos][i]
                    = respondidas[i];
        }

        cantidadIntentos++;
    }

    // CONSULTAR CANTIDAD DE INTENTOS
    public int getCantidadIntentos() {
        return cantidadIntentos;
    }

    // COMPROBAR SI SE PUEDE REINTENTAR
    public boolean puedeReintentar() {
        return cantidadIntentos < 3;
    }

    // LIMPIAR RESULTADOS PARA EL SIGUIENTE INTENTO
    public void prepararNuevoIntento() {

        if (cantidadIntentos == 0 || !puedeReintentar()) {
            throw new IllegalStateException(
                    "No se puede iniciar otro intento.");
        }

        for (int i = 0; i < aciertos.length; i++) {
            aciertos[i] = 0;
            respondidas[i] = 0;
        }
    }

    // CONSULTAR EL HISTORIAL COMPLETO
    public String obtenerHistorial() {

        if (cantidadIntentos == 0) {
            return "Todavía no hay intentos registrados.";
        }

        String mensaje = "";

        for (int i = 0; i < cantidadIntentos; i++) {

            int totalAciertos = 0;
            int totalPreguntas = 0;

            mensaje += "Intento " + (i + 1) + "\n";

            for (int j = 0; j < 3; j++) {

                mensaje += "Página " + (j + 1) + ": "
                        + historialAciertos[i][j] + " / "
                        + historialRespondidas[i][j] + "\n";

                totalAciertos += historialAciertos[i][j];
                totalPreguntas += historialRespondidas[i][j];
            }

            mensaje += "Total: " + totalAciertos
                    + " / " + totalPreguntas + "\n\n";
        }

        return mensaje;
    }
}
