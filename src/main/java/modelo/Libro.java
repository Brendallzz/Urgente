/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;

public class Libro {

    private ArrayList<Pagina> paginas = new ArrayList<>();

    public void agregarPagina(Pagina pagina) {

        paginas.add(pagina);
    }

    public Pagina obtenerPagina(int posicion) {

        if (posicion < 0 || posicion >= paginas.size()) {

            throw new IndexOutOfBoundsException(
                    "La página solicitada no existe."
            );
        }

        return paginas.get(posicion);
    }

    public int obtenerCantidadPaginas() {

        return paginas.size();
    }
}