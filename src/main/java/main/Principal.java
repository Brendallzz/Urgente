package main;

import modelo.Capitulo;
import modelo.Libro;

public class Principal {
    public static void main(String[] args) {
        Libro libro = new Libro();
        libro.agregarContenido(new Capitulo("Introducción", "Tema del libro"));
        System.out.println(libro.getContenidos().size());
    }
}
