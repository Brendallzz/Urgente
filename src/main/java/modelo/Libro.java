package modelo;

import java.util.ArrayList;

public class Libro {
    private ArrayList<Contenido> contenidos = new ArrayList<>();

    public void agregarContenido(Contenido nuevo) {
        contenidos.add(nuevo);
    }

    public ArrayList<Contenido> getContenidos() {
        return contenidos;
    }
}
