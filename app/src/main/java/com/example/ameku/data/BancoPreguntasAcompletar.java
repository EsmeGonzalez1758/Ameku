package com.example.ameku.data;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class BancoPreguntasAcompletar {
    private static Map<String, List<EsqueletoOracion>> questionsBySubtheme;

    public static Map<String, List<EsqueletoOracion>> getQuestionsBySubtheme() {
        if (questionsBySubtheme == null) {
            initializeQuestions();
        }
        return questionsBySubtheme;
    }


    private static void initializeQuestions() {
        questionsBySubtheme = new HashMap<>();

        List<EsqueletoOracion> subtema11 = new ArrayList<>();
        subtema11.add(new EsqueletoOracion("El", "ENIAC", " ,diseñado por John Mauchly y John Presper Eckert, fue el primer computador electrónico de propósito general.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("En 1946, ", "John Von Neumann", " y sus colegas empezaron a diseñar un nuevo computador de programa almacenado, conocido como IAS.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("La arquitectura IAS se compone de una memoria principal, una unidad aritmético-lógica (ALU), una unidad de control y un equipo de", "Entrada/Salida", ".", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("La primera máquina comercialmente exitosa de Eckert y Mauchly fue la  ", "UNIVAC I", ",que se empleó en 1950.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("El primer cambio importante en la computación, que dio inicio a la segunda generación, fue la sustitución de los tubos de vacío por", "Transistores", ".", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("La invención del", "Circuito integrado", " en 1958 marcó el comienzo de la era de la microelectrónica y la tercera generación de computadoras.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("En 1964,", "IBM", "anunció el Sistema/360, una nueva familia de productos de computadores compatibles entre sí.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("El registro del IAS conocido como  ", "Contador de Programa", "contiene la dirección de la próxima pareja de instrucciones que van a ser captadas de la memoria.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("En 1970, Fairchild produjo la primera  ", "Memoria semiconductora", "con una capacidad de 256 bits en un solo chip.", "subtema1_1"));
        subtema11.add(new EsqueletoOracion("El primer chip diseñado para construir un procesador fue el", "Intel 4004", "desarrollado por Intel en 1971.", "subtema1_1"));
        questionsBySubtheme.put("subtema1_1", subtema11);

        List<EsqueletoOracion> subtema212 = new ArrayList<>();
        subtema212.add(new EsqueletoOracion("La memoria", "secundaria", "tiene como función almacenar datos de manera indefinida.", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("La memoria principal semiconductora, que guarda temporalmente datos y programas, está realizada con chips de", "silicio", ".", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("La memoria", "caché", "es altamente rápida y sirve para que el microprocesador no tenga que acudir a la memoria RAM, reduciendo el tiempo de espera.", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("Los dos tipos de memoria principal semiconductora mencionados en el texto son la RAM y la", "ROM", ".", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("La memoria caché de nivel L1 es la más", "cercana", "al procesador.", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("En la memoria caché se almacenan datos e instrucciones que se completarán en un ", "corto", "plazo.", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("La", "memoria", "principal almacena datos y programas que son ejecutados por el procesador.", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("El caché de nivel L3, aunque es inferior en velocidad a las otras, tiene mayor", "capacidad", ".", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("El tipo de memoria que sirve como apoyo al procesador y tiene la capacidad de trabajar a grandes velocidades es la memoria", "caché", ".", "subtema2_1_2"));
        subtema212.add(new EsqueletoOracion("El caché de nivel", "L2", "es la intermedia y tiene un equilibrio entre capacidad y velocidad.", "subtema2_1_2"));
        questionsBySubtheme.put("subtema2_1_2", subtema212);

        List<EsqueletoOracion> subtema31 = new ArrayList<>();
        subtema31.add(new EsqueletoOracion("Las palabras del lenguaje que una máquina puede entender, y que forman su vocabulario, se conocen como", "instrucciones", ".", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("El código binario (o patrón de bits) que define la operación que se va a realizar en una instrucción de máquina se llama", "opcode", ".", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("Para cambiar el orden de ejecución secuencial de un programa, se utilizan instrucciones como", "jump", " (saltar) o Branch (bifurcación).", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("La arquitectura de computadoras con un conjunto de instrucciones reducido, diseñada para ejecutar operaciones de uso frecuente rápidamente, se conoce como", "RISC", ".", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("En las instrucciones de tipo R, el campo ", "función", "(fn) sirve como una extensión del código de operación para definir más operaciones.", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("Para las instrucciones load o store, un valor de 16 bits llamado", "offset", "(desplazamiento) se suma a un registro base para calcular una dirección de memoria.", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("Las instrucciones load y store se utilizan para transferir palabras completas de", "32", "bits entre la memoria y los registros.", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("La instrucción", "lui", "es útil para cargar un valor de 16 bits en la mitad superior de un registro, mientras que la mitad inferior se establece en cero.", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("La instrucción jump register, o", "jr", ", especifica un registro que contiene la dirección de memoria a la que el programa debe saltar.", "subtema3_1"));
        subtema31.add(new EsqueletoOracion("La técnica que usan los CPU para ejecutar instrucciones de manera más rápida, procesándolas en diferentes etapas de forma simultánea, se llama", "pipeline", "de instrucciones. ", "subtema3_1"));
        questionsBySubtheme.put("subtema3_1", subtema31);

        List<EsqueletoOracion> subtema44 = new ArrayList<>();
        subtema44.add(new EsqueletoOracion("Un programa en lenguaje ensamblador interactúa con el sistema operativo para gestionar", "memoria", " entrada/salida y procesos.", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("Las principales formas de interacción son las", "llamadas", " al Sistema (System Calls).", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("La lectura de archivos permite ", "leer", " datos desde un archivo.", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("La escritura de archivos permite ", "escribir", " datos en un archivo.", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("La gestión de procesos permite crear, terminar o", "manipular", "procesos.", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("El acceso a dispositivos facilita la interacción con hardware como ", "teclados", ",ratones y pantallas.", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("La gestión de memoria permite a los programas solicitar y liberar bloques de ", "memoria", ".", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("Reservar memoria implica usar funciones del sistema operativo para obtener memoria", "dinámica", ".", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("Liberar memoria significa devolver la memoria al sistema cuando ya no se  ", "requiere", ".", "subtema4_4"));
        subtema44.add(new EsqueletoOracion("El manejo de errores incluye la verificación de", "códigos", "de retorno para comprobar si una llamada al sistema fue exitosa.", "subtema4_4"));
        questionsBySubtheme.put("subtema4_4", subtema44);


        List<EsqueletoOracion> subtema51 = new ArrayList<>();
        subtema51.add(new EsqueletoOracion("El microprocesador, o procesador, es el componente principal de la computadora y actúa como su  ", "cerebro", ".", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("El microprocesador ejecuta instrucciones en lenguaje de bajo nivel, realizando operaciones", "aritméticas", ",lógicas y accediendo a la memoria.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("La", "memoria", "cache almacena datos de uso frecuente para evitar acceder a la RAM.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("La memoria cache se clasifica en niveles: L1 (más rápida), L2 y", "L3", "(mayor capacidad, pero más lentas).", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("El coprocesador matemático realiza cálculos con números ", "decimales", "y forma parte de la unidad lógica del microprocesador.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("Los", "registros", "son pequeñas memorias internas, algunas controladas por el programador y otras por la CPU.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("Los registros permiten al procesador almacenar instrucciones y datos que necesita para ejecutar", "programas", ".", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("El encapsulado protege el chip de silicio contra ", "daños", "y facilita su conexión a la placa base.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("Los", "puertos", "permiten la comunicación del procesador con el exterior; cada componente tiene un número de puerto asignado.", "subtema5_1"));
        subtema51.add(new EsqueletoOracion("El microprocesador es clave en la fabricación de ", "calculadoras", "y otros dispositivos.", "subtema5_1"));
        questionsBySubtheme.put("subtema5_1", subtema51);


        List<EsqueletoOracion> subtema62 = new ArrayList<>();
        subtema62.add(new EsqueletoOracion("El", "ALI Aladdin V", "es compatible con procesadores AMD K6-2 y K6-3, integra memoria caché L2, controladoras IDE UltraDMA y soporte para teclado y ratón PS/2.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("El", "SiS 530", "es un chipset para Socket 7 que soporta hasta 2 MB de caché L2 y 256 MB de RAM, incluyendo un acelerador gráfico básico y controladoras IDE UltraDMA.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("El", "Intel 440BX", "fue el primer chipset para Pentium II con bus a 100 MHz y soporte para configuraciones biprocesador.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("El", "Intel 450NX", "está diseñado para sistemas multiprocesador con hasta cuatro Xeon, permitiendo buses de direcciones extendidas.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("El ", "VIA Apollo Pro Plus", "es compatible con Pentium II, soporta bus a 100 MHz y controladoras IDE.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("Los chipsets Intel 810 y 810E introducen la arquitectura", "Accelerated Hub", "combinando el controlador de memoria y gráfico en un solo chip.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("El", "Chipset Intel E8500", "es una plataforma de alto rendimiento para procesadores Xeon de 64 bits, soportando hasta cuatro vías.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("Los chipsets han mejorado el rendimiento, compatibilidad y costo de las computadoras, destacándose por su", "soporte para USB", ".", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("La inclusión de ", "soporte para USB", "ha permitido una mejor conectividad en los chipsets modernos.", "subtema6_2"));
        subtema62.add(new EsqueletoOracion("Entre los chipsets importantes también se encuentran el VIA VP3, VIA MVP3, y", "VIA Apollo Pro", ".", "subtema6_2"));
        questionsBySubtheme.put("subtema6_2", subtema62);
    }
}
