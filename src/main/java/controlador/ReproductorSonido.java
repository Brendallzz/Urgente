/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.io.InputStream;
import javazoom.jl.player.Player;

/**
 *
 * @author brendallnuevo
 */
public class ReproductorSonido {

    public static void reproducir(String archivo) {

        Runnable sonido = new Runnable() {

            @Override
            public void run() {

                try (InputStream audio = ReproductorSonido.class
                        .getResourceAsStream("/Sonidos/" + archivo)) {

                    if (audio == null) {
                        System.out.println("Sonido no encontrado: " + archivo);
                        return;
                    }

                    Player reproductor = new Player(audio);
                    reproductor.play();

                } catch (Exception e) {
                    System.out.println("Error de sonido: " + e.getMessage());
                }
            }
        };

        Thread hilo = new Thread(sonido);
        hilo.start();
    }
}
