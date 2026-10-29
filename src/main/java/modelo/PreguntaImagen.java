package modelo;

public class PreguntaImagen extends Contenido implements Evaluable {
    private String imagenUno;
    private String imagenDos;
    private int respuestaCorrecta;
    private String explicacion;

    public PreguntaImagen(String titulo, String descripcion, String imagenUno,
            String imagenDos, int respuestaCorrecta, String explicacion) {
        super(titulo, descripcion);
        this.imagenUno = imagenUno;
        this.imagenDos = imagenDos;
        this.respuestaCorrecta = respuestaCorrecta;
        this.explicacion = explicacion;
    }

    public String getImagenUno() {
        return imagenUno;
    }

    public String getImagenDos() {
        return imagenDos;
    }

    public String getExplicacion() {
        return explicacion;
    }

    @Override
    public boolean evaluar(int respuesta) {
        return respuesta == respuestaCorrecta;
    }
}
