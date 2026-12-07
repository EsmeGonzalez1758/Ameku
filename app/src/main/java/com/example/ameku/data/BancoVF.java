package com.example.ameku.data;

public class BancoVF {

    public static String[][] preguntasSubtema4_3 = {
            {"El Lenguaje Máquina es la representación binaria (0 y 1) de las instrucciones que el procesador ejecuta directamente.", "Verdadero"},
            {"El Lenguaje Máquina es un nivel de programación más alto que el lenguaje ensamblador.", "Falso"},
            {"Las operaciones en Lenguaje Máquina incluyen acciones aritméticas, lógicas y de control.", "Verdadero"},
            {"Los comandos en Lenguaje Máquina son datos o direcciones sobre los que actúan las operaciones.", "Verdadero"},
            {"El Lenguaje Máquina es independiente de la arquitectura del procesador.", "Falso"},
            {"Los microprocesadores CISC suelen ser más lentos que los RISC debido a su mayor cantidad de funciones.", "Verdadero"},
            {"El Lenguaje Máquina permite que un programa diseñado para Intel x86 funcione sin modificaciones en un procesador Power PC.", "Falso"},
            {"Las microoperaciones en Lenguaje Máquina son predeterminadas y pueden incluir operaciones aritméticas y lógicas.", "Verdadero"},
            {"El Lenguaje Máquina utiliza símbolos y palabras clave para representar instrucciones.", "Falso"},
            {"El Lenguaje Máquina es el nivel más básico de programación, donde el hardware interpreta las órdenes sin traducción.", "Verdadero"}
    };

    public static String[][] getPreguntas(String subtema) {
        switch (subtema) {
            case "subtema4_3":
                return preguntasSubtema4_3;
            default:
                return new String[0][0];
        }
    }
}