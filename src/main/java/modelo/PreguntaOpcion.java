/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author brendallnuevo
 */
public class PreguntaOpcion implements Evaluable {

    private int respuestaCorrecta;

    public PreguntaOpcion(int respuestaCorrecta) {
        // Guardamos el número de la opción correcta.
        this.respuestaCorrecta = respuestaCorrecta;
    }

    @Override
    public boolean evaluar(int respuesta) {
        // Devuelve true cuando la opción elegida coincide con la correcta.
        return respuesta == respuestaCorrecta;
    }
}
