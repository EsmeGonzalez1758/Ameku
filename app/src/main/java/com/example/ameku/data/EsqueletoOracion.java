package com.example.ameku.data;

public class EsqueletoOracion {
    private String parte1;
    private String respuesta;
    private String parte2;
    private String subtema;

    public EsqueletoOracion(String parte1, String respuesta, String parte2, String subtema) {
        this.parte1 = parte1;
        this.respuesta = respuesta;
        this.parte2 = parte2;
        this.subtema = subtema;
    }


    public String getParte1() {
        return parte1; }
    public String getRespuesta() {
        return respuesta; }
    public String getParte2() {
        return parte2; }
    public String getSubtema() {
        return subtema; }
}

