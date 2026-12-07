package com.example.ameku.data;

public class EsqueletoRelacion {
    private String concepto;
    private String definicion;

    public EsqueletoRelacion(String concepto, String definicion) {
        this.concepto = concepto;
        this.definicion = definicion;
    }

    public String getConcepto() {
        return concepto;
    }

    public String getDefinicion() {
        return definicion;
    }
}

