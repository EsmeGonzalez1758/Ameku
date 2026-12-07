package com.example.ameku.data;

public class EsqueletoFicha {

    private String subtema;
    private String infoClave;
    private int imagenRecurso;

    public EsqueletoFicha(String subtema, String infoClave, int imagenRecurso) {
        this.subtema = subtema;
        this.infoClave = infoClave;
        this.imagenRecurso = imagenRecurso;
    }

    public String getSubtema() {
        return subtema;
    }

    public String getInfoClave() {
        return infoClave;
    }

    public int getImagenResourceId() {
        return imagenRecurso;
    }
}
