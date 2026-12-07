package com.example.ameku.data;

import com.example.ameku.R;
import java.util.ArrayList;
import java.util.List;

public class BancoFichas {

    public static List<EsqueletoFicha> getFichasNivel1() {
        List<EsqueletoFicha> fichas = new ArrayList<>();

        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas",
                "✤ <b>ENIAC (1946)</b> fue el primer computador electrónico de propósito general, diseñado por Mauchly y Eckert. Usaba tubos de vacío y operaba en sistema decimal.<br>" +
                        "✤ <b>IAS (1946–47)</b>, propuesto por Von Neumann, introdujo el concepto de programa almacenado: datos e instrucciones en la misma memoria.",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Componentes del modelo IAS",
                "Se compone de cinco partes:<br>" +
                        "⦿ <b>ALU:</b> realiza operaciones aritméticas y lógicas.<br>" +
                        "⦿ <b>Control Central (CC):</b> interpreta y ejecuta instrucciones.<br>" +
                        "⦿ <b>Memoria (M):</b> almacena datos e instrucciones.<br>" +
                        "⦿ <b>Entrada (I):</b> transfiere datos del exterior al sistema.<br>" +
                        "⦿ <b>Salida (O):</b> envía datos del sistema al exterior.<br>",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas",
                "✤ <b>UNIVAC I (1950)</b> fue el primer computador comercial exitoso.<br>" +
                        "✤ <b>IBM 701 (1953)</b> fue el primer computador de IBM con programa almacenado.<br>" +
                        "✤ La serie <b>UNIVAC 1100</b> se enfocó en cálculos científicos complejos.",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas: Segunda Generación (Transistores)",
                "✤ Sustituyó tubos de vacío por <b>transistores</b>, más pequeños y eficientes.<br>" +
                        "✤ Se introdujeron lenguajes de alto nivel (<b>como FORTRAN</b>) y software de sistema.<br>" +
                        "✤ Empresas como <b>DEC</b> surgieron en esta etapa.",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas: Tercera Generación (Circuitos Integrados)",
                "✤ Inició con la invención del <b>circuito integrado</b> (1958), que permitió mayor miniaturización.<br>" +
                        "✤ Los computadores se volvieron <b>más rápidos, pequeños y confiables</b>.<br>" +
                        "✤ Se definieron funciones básicas: <b>almacenamiento, procesamiento, transferencia y control</b>.",
                R.drawable.introduccion
        ));

        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas: Últimas Generaciones",
                "✤ <b>Núcleos Magnéticos:</b> En los 60s, se usaban núcleos magnéticos para representar bits.<br>" +
                        "✤ <b>Primer Chip Semiconductor:</b> En 1970, Fairchild creó el primer chip de memoria semiconductor (<b>256 bits</b>).<br>",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Historia y evolución de las arquitecturas: Evolución de la Memoria",
                "✤ <b>Capacidad:</b> La memoria evolucionó en capacidad: <b>1K, 4K, hasta 1 gigabit</b> por chip.<br>" +
                        "✤ <b>Microprocesadores:</b> En 1971, <b>Intel 4004</b> fue el primer microprocesador; luego vino el <b>8008 en 1972</b>.",
                R.drawable.introduccion
        ));

        fichas.add(new EsqueletoFicha(
                "Modelos y arquitecturas de cómputo: Arquitecturas Clásicas",
                "✤ <b>Von Neumann:</b> una sola memoria para datos e instrucciones; más simple pero más lenta.<br>" +
                        "✤ <b>Harvard:</b> memorias separadas para datos e instrucciones; permite acceso simultáneo y mayor velocidad.",
                R.drawable.introduccion
        ));

        fichas.add(new EsqueletoFicha(
                "Modelos y arquitecturas de cómputo: Pipeline (Segmentación)",
                "✤ Divide el procesamiento en etapas que se ejecutan en paralelo.<br><br>" +
                        "✤ Aumenta la velocidad, pero puede tener riesgos estructurales y de dependencia de datos.",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Modelos y arquitecturas de cómputo: Multiprocesamiento y Modelos",
                "✤ Usa varios procesadores que comparten memoria.<br>" +
                        "Modelos:<br>" +
                        "⦿ <b>UMA:</b> acceso uniforme a la memoria.<br>" +
                        "⦿ <b>NUMA:</b> acceso no uniforme, mejora rendimiento distribuido.<br>" +
                        "⦿ <b>COMA:</b> acceso solo por caché.",
                R.drawable.introduccion
        ));
        fichas.add(new EsqueletoFicha(
                "Modelos y arquitecturas de cómputo: Cuánticas",
                "✤ Usa <b>qubits</b>, que pueden representar 0 y 1 al mismo tiempo.<br>" +
                        "✤ Permite <b>algoritmos más potentes</b> y <b>paralelismo masivo</b>.<br>" +
                        "✤ Se basa en la máquina de <b>Turing cuántica</b>.",
                R.drawable.introduccion
        ));

        return fichas;
    }

    public static List<EsqueletoFicha> getFichasNivel2() {
        List<EsqueletoFicha> fichas = new ArrayList<>();

        fichas.add(new EsqueletoFicha(
                "Análisis de los componentes: Funciones Esenciales",
                "Las 4 funciones esenciales de un computador son:<br>" +
                        "1. <b>Procesamiento de datos</b>: Manipulación de datos en distintas formas.<br>" +
                        "2. <b>Almacenamiento de datos</b>: Guarda datos temporalmente mientras se trabaja.",
                R.drawable.arquitectura
        ));

        fichas.add(new EsqueletoFicha(
                "Análisis de los componentes: Funciones Esenciales",
                "3. <b>Transferencia de datos</b>: Entrada/salida con periféricos o comunicación remota.<br>" +
                        "4. <b>Control</b>: Ejecuta instrucciones proporcionadas por el usuario o programa.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "CPU: Componentes de la CPU",
                "❖ La <b>CPU</b> (Unidad Central de Procesamiento) controla el funcionamiento del computador y procesa datos.<br>" +
                        "❖ Sus componentes principales son:<br>" +
                        "☆ <b>Unidad de Control</b>: Dirige las operaciones.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "CPU: Componentes de la CPU",
                "☆ <b>ALU</b> (Unidad Aritmético-Lógica): Realiza operaciones aritméticas y lógicas.<br>" +
                        "☆ <b>Registros</b>: Almacenan datos temporalmente.<br>" +
                        "☆ <b>Interconexiones</b>: Comunican los datos entre los componentes internos.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "CPU: Funcionamiento Interno (Ciclo)",
                "❖ El procesamiento se centra en el <b>Ciclo de Instrucción</b> ejecutado por la Unidad de Control:<br>" +
                        "1. <b>Fetch</b> (Búsqueda).<br>" +
                        "2. <b>Decodificación</b>.<br>" +
                        "3. <b>Ejecución</b>",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "CPU: Funcionamiento Interno (Ciclo)",
                "❖ La <b>ALU</b> realiza operaciones aritméticas y lógicas (+, −, *, /, AND, OR, NOT), manejando datos de coma fija y coma flotante.<br>" +
                        "❖ Los <b>Registros</b> clave incluyen el contador de programa, el estado y las direcciones de interrupción.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "Memoria: Tipos de Memoria",
                "❖ <b>Memoria Principal (RAM/ROM):</b> Almacena programas y datos de forma temporal.<br>" +
                        "❖ <b>Memoria Secundaria:</b> Almacena datos de forma indefinida.<br>" +
                        "❖ La memoria <b>semiconductora</b> (basada en chips de silicio) engloba tanto la RAM como la ROM, siendo esencial para la arquitectura moderna.",
                R.drawable.arquitectura
        ));

        fichas.add(new EsqueletoFicha(
                "Memoria: Memoria Caché",
                "❖ Memoria <b>rápida</b>, cercana al procesador, que almacena datos/instrucciones de uso inmediato.<br>" +
                        "❖ Jerarquía de velocidad/capacidad:<br>" +
                        "    ☆ <b>L1:</b> Más rápida, menor capacidad.<br>" +
                        "    ☆ <b>L2:</b> Intermedia.<br>" +
                        "    ☆ <b>L3:</b> Más lenta, mayor capacidad.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "Buses",
                "❖ Los <b>Buses</b> son rutas de comunicación entre los componentes del computador.<br>" +
                        "❖ Su estructura está compuesta por <b>50–100 líneas</b> con funciones específicas para la transmisión de datos binarios.",
                R.drawable.arquitectura
        ));
        fichas.add(new EsqueletoFicha(
                "Buses:Tipos",
                "❖ Tipos principales:<br>" +
                        "    ☆ <b>Bus de Datos</b>: Conecta CPU, memoria y dispositivos (ej. 16 o 32 bits).<br>" +
                        "    ☆ <b>Bus de Direcciones</b>: Conecta la CPU con la RAM y define la cantidad de direcciones accesibles.",
                R.drawable.arquitectura
        ));
        return fichas;
    }
    public static List<EsqueletoFicha> getFichasNivel3() {
        List<EsqueletoFicha> fichas = new ArrayList<>();

        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Instrucciones, Opcode y RISC",
                "❖ Las <b>Instrucciones</b> son las palabras del lenguaje que entiende la máquina (vocabulario). Se ejecutan secuencialmente, a menos que se usen <code>jump</code> o <code>branch</code>.<br>" +
                        "    ✔ <b>Instrucción Aritmética/Lógica:</b>Especifica un Opcode, uno o más operandos fuente y un operando de destino.",
                R.drawable.conjunto
        ));

        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Instrucciones, Opcode y RISC",
                "    ✔ <b>Opcode:</b> Código binario (patrón de bits) que define la operación a realizar.<br>" +
                        "    ✔ <b>RISC:</b> Reduced Instruction-Set Computer, cuya meta es ejecutar operaciones de rápido uso.",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Instrucciones Tipo R (Register)",
                "❖ Las instrucciones <b>Tipo R</b> operan sobre <b>dos registros fuente</b> (<b>rs</b> y <b>rt</b>) y almacenan el resultado en un <b>registro destino</b> (<b>rd</b>)." +
                        "<br>Otros campos clave son:<br>" +
                        "    ✔ <b>Campo Función (fn):</b> Sirve como extensión del Opcode para definir más operaciones.",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Instrucciones Tipo I",
                "    ✔ <b>Campo Cantidad de Corrimiento (sh):</b> Se usa específicamente en instrucciones que requieren una cantidad de corrimiento constante.<br>" +
                        "❖ Las instrucciones <b>Tipo I (Inmediato)</b> incluyen <code>load</code>, <code>store</code> o <code>branch</code>.<br>" +
                        "❖ El campo de 16 bits se interpreta como un <b>Offset</b> (desplazamiento).",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Offset, Load y Store",
                "❖ <b>Offset</b>: Se agrega al valor (base) del registro <code>rs</code> (o Contador de Programa) para obtener una dirección de memoria o realizar una transferencia de control.<br>" +
                        "❖ <b>Load y Store</b>: Transfieren <b>palabras completas (32 bits)</b> entre memoria y el registro fuente/destino, especificado en el campo rt.",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Carga de Constantes y Control de Flujo",
                "<b>Carga de Constantes</b>:<br>" +
                        "    ✔ <b>Constante pequeña (≤16 bits)</b>:Se puede cargar con una sola instrucción add usando el registro zero.<br>" +
                        "    ✔ <b>Instrucción lui (Load Upper Immediate)</b>: Carga un valor arbitrario de 16 bits en la mitad <b>superior</b> de un registro, fijando la mitad inferior a 0.",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Formato de instrucciones: Carga de Constantes y Control de Flujo",
                "<b>Control de Flujo (Jump)</b>:<br>" +
                        "    ✔ <b>Jump Simple</b>: Causa que la ejecución proceda a la localidad cuya dirección se ofrece, rompiendo la secuencia.<br>" +
                        "    ✔ <b>Jump Register (jr)</b>: Especifica un registro que retiene la dirección blanco de salto.",
                R.drawable.conjunto
        ));
        fichas.add(new EsqueletoFicha(
                "Pipeline de Instrucciones",
                "❖ El <b>Pipeline de Instrucciones</b> es una técnica de la CPU para ejecutar instrucciones <b>rápidamente</b>.<br>" +
                        "❖ Logra esto mediante la división del procesamiento en <b>etapas</b> y procesándolas <b>simultáneamente</b> (mientras unas se ejecutan, otras se buscan).",
                R.drawable.conjunto
        ));
        return fichas;
    }

    public static List<EsqueletoFicha> getFichasNivel4() {

        List<EsqueletoFicha> fichas = new ArrayList<>();
        fichas.add(new EsqueletoFicha(
                "Introducción al Lenguaje Ensamblador",
                "★ <b>Lenguaje Ensamblador:</b> Lenguaje de <b>bajo nivel</b> diseñado para una arquitectura específica.<br>" +
                        "★ Representación simbólica del código máquina (una instrucción ensamblador → una operación código máquina).<br>" +
                        "★ <b>Ensamblador (Traductor):</b> Programa que traduce el código ensamblador a código máquina ejecutable.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Introducción al lenguaje ensamblador: Traductor (Ensamblador) y Componentes",
                "★ <b>Traductor:</b> Programa que traduce el código ensamblador a código máquina ejecutable.<br>" +
                        "<b>Componentes:</b><br>" +
                        "✦ <b>Etiquetas:</b> Referencias simbólicas a direcciones de instrucciones o datos.<br>" +
                        "✦ <b>Directivas:</b> Instrucciones auxiliares que guían el proceso de ensamblado.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Introducción al lenguaje ensamblador:Componentes",
                "<b>Componentes:</b><br>" +
                        "✦ <b>Comentarios:</b> Texto explicativo (empieza con ;) que no se traduce.<br>" +
                        "✦ <b>Pseudo-instrucciones:</b> Alias que simplifican el uso de instrucciones comunes.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Introducción al lenguaje ensamblador: Ventajas del Ensamblador",
                "<b>VENTAJAS:</b><br>" +
                        "✦ <b>Velocidad:</b> Ejecución más rápida (cerca del código máquina).<br>" +
                        "✦ <b>Control:</b> Permite control detallado sobre la memoria y el hardware (optimización).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Introducción al lenguaje ensamblador: Desventajas del Ensamblador",
                "<b>DESVENTAJAS:</b><br>" +
                        "✦ <b>Dificultad:</b> Falta de sintaxis de alto nivel; más difícil de leer y mantener.<br>" +
                        "✦ <b>Portabilidad:</b> Programas específicos para una arquitectura, lo que limita la portabilidad.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Estructura y Directivas",
                "★ <b>Estructura y Elementos por Línea:</b> La Línea de Código puede contener, como máximo, una <b>Etiqueta</b> (termina con dos puntos), una <b>Instrucción</b> (o pseudo-instrucción) o una <b>Directiva</b>.<br>" +
                        "★ <b>Directiva:</b> Comando integrado en el código fuente que el ensamblador reconoce y procesa.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Directivas",
                "★ <b>Uso de Directivas:</b> Pueden definir variables, macros, procedimientos y asignar nombres a segmentos.<br>" +
                        "★ <b>Sensibilidad:</b> En MASM, las directivas <b>no son sensibles a mayúsculas/minúsculas</b> (.data, .DATA, .Data son equivalentes).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Directivas Clave (.CODE a .DWORD)",
                "★ <b>.CODE:</b> Señala la sección del programa que contiene las <b>instrucciones</b> (código ejecutable).<br>" +
                        "★ <b>.DATA:</b> Indica la sección del programa donde se <b>declaran las variables</b>.<br>" +
                        "★ <b>.DWORD:</b> Instruye al ensamblador a reservar espacio para una variable de tipo <b>doble palabra (32 bits)</b>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Directivas Clave (.CODE a .MODEL)",
                "★ <b>.STACK:</b> Define el área de la pila en tiempo de ejecución y <b>establece su tamaño</b>.<br>" +
                        "★ <b>.MODEL:</b> Define características clave: <b>modelo de memoria</b>, esquema de nomenclatura de procedimientos y convención de paso de parámetros.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Modelos de Memoria (Directiva .MODEL)",
                "★ <b>Tiny (diminuto):</b> Un solo segmento que alberga código y datos. Usado por programas <code>.com</code>.<br>" +
                        "★ <b>Small (pequeño):</b> Un segmento de código y un segmento de datos. Todos los elementos son accesibles de manera <b>cercana</b>.<br>" +
                        "★ <b>Medium (mediano):</b> Permite varios segmentos de código, pero <b>solo un segmento de datos</b>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Modelos de Memoria (Directiva .MODEL)",
                "★ <b>Compact (compacto):</b> Incluye un segmento de código y <b>múltiples segmentos de datos</b>.<br>" +
                        "★ <b>Large (grande):</b> <b>Múltiples segmentos</b> tanto de código como de datos.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Modelos de Memoria (Directiva .MODEL)",
                "★ <b>Huge (enorme):</b> Similar al grande, pero permite que los <b>elementos individuales de datos sean más grandes</b> que un solo segmento.<br>" +
                        "★ <b>Flat (plano):</b> Usado en modo protegido; emplea <b>desplazamientos de 32 bits</b> para código y datos, permitiendo un espacio de dirección más amplio.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Sintaxis de Funciones",
                "★ Se usa una etiqueta (<code>nombre_funcion:</code>), seguida del cuerpo de la función y termina con la instrucción <b><code>ret</code></b>.<br>" +
                        "★ <b>Instrucción ret:</b> Causa el <b>regreso al punto del programa</b> donde fue llamada la función.<br>" +
                        "★ <b>Llamada a la Función:</b> Se utiliza la instrucción <b><code>call</code></b> (<code>call nombre_funcion</code>).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Sintaxis de Interrupciones",
                "★ <b>Interrupción:</b> Evento que interrumpe la ejecución normal de un programa para ejecutar una <b>rutina de servicio especial (ISR)</b>.<br>" +
                        "★ <b>Finalización de Interrupción:</b> Permite que el programa retome la ejecución <b>exactamente desde el punto</b> donde fue interrumpido.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Sintaxis de Interrupciones",
                "★ <b>Instrucción INT:</b> Se utiliza para invocar un procedimiento de interrupción o <b>manejador de interrupciones</b>.<br>" +
                        "★ <b>Parámetros INT:</b> El registro <b>AH</b> debe contener un número que identifique el procedimiento a ejecutar.<br>" +
                        "★ <b>Sintaxis:</b> <code>INT número</code>, donde el número es un entero.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Proceso de Vectorización de Interrupciones",
                "★ <b>Paso 1 (Vector):</b> Multiplica el operando de <b>INT por 4</b> para encontrar la entrada en la tabla de vectores de interrupción.<br>" +
                        "★ <b>Paso 2 (Llamada):</b> La CPU guarda banderas y <b>dirección de retorno (32 bits)</b> en la pila, desactiva interrupciones de hardware y realiza un <code>call</code> a la dirección de la tabla.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Proceso de Vectorización de Interrupciones",
                "★ <b>Paso 3 (Ejecución):</b> Se ejecuta el <b>manejador de interrupciones (ISR)</b> en la dirección especificada.<br>" +
                        "★ <b>Paso 4 (Retorno):</b> La instrucción <b>IRET</b> recupera las banderas y la dirección de retorno de la pila para reanudar la ejecución.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Interrupciones Comunes (BIOS/DOS)",
                "★ <b>INT 10h:</b> Servicios de <b>video</b> (control de cursor, texto a color, gráficos).<br>" +
                        "★ <b>INT 16h:</b> Servicios de <b>teclado</b> (lee la entrada y verifica su estado).<br>" +
                        "★ <b>INT 17h:</b> Servicios de <b>impresora</b> (inicializa, realiza impresiones y devuelve su estado).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Interrupciones Comunes (BIOS/DOS)",
                "★ <b>INT 1Ah:</b> <b>Reloj/Contador</b> (obtiene el conteo de pulsaciones o establece un nuevo valor).<br>" +
                        "★ <b>INT 1Ch:</b> Interrupción de <b>temporizador del usuario</b> (se ejecuta 18.2 veces/segundo).<br>" +
                        "★ <b>INT 21h:</b> Servicios de <b>MS-DOS</b> (E/S, manejo de archivos y administración de memoria).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones INC y DEC",
                "★ <b>INC (Incremento):</b> Suma <b>1</b> al operando único (registro o memoria).<br>" +
                        "★ <b>DEC (Decremento):</b> Resta <b>1</b> del operando único (registro o memoria).<br>" +
                        "★ <b>Sintaxis:</b> <code>INC reg/mem</code> o <code>DEC reg/mem</code>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción ADD (Suma)",
                "★ Suma un operando de origen con uno de destino del <b>mismo tamaño</b>.<br>" +
                        "★ El resultado de la suma se guarda en el <b>operando de destino</b>.<br>" +
                        "★ <b>Operando Origen:</b> <b>No se modifica</b> durante la operación.<br>" +
                        "★ <b>Sintaxis:</b> <code>ADD destino, origen</code>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción SUB (resta)",
                "★ Resta un operando de origen de un operando de destino.<br>" +
                        "★ <b>Posibles Operandos:</b> Los mismos que para las instrucciones <code>ADD</code> y <code>MOV</code>.<br>" +
                        "★ El resultado de la resta se guarda en el <b>operando de destino</b>.<br>" +
                        "★ <b>Sintaxis:</b> <code>SUB destino, origen</code>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción NEG (Negación)",
                "★ Cambia el signo de un número, convirtiéndolo a su <b>complemento a dos</b>.<br>" +
                        "★ <b>Cálculo:</b> Se invierten todos los bits del operando de destino y <b>se suma 1</b>.<br>" +
                        "★ <b>Operandos Aceptados:</b> Registro (<code>reg</code>) o Memoria (<code>mem</code>).<br>" +
                        "★ <b>Sintaxis:</b> <code>NEG reg/mem</code>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción MUL",
                "★ <b>Instrucción MUL:</b> Realiza una multiplicación <b>sin signo</b>.<br>" +
                        "★ <b>Multiplicando Implícito:</b> Se toma automáticamente de <b>AL, AX, o EAX</b> (dependiendo del tamaño del multiplicador).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción MUL",
                "★ <b>Tamaños de Operandos:</b> Multiplicador y multiplicando deben ser del <b>mismo tamaño</b>. El producto es del <b>doble</b> de ese tamaño.<br>" +
                        "★ <b>Operandos Aceptados:</b> Acepta operandos de registro y de memoria, pero <b>no inmediatos</b>.<br>" +
                        "★ <b>Banderas:</b> Las banderas <b>CF y OF</b> se activan si la parte alta del producto no es cero.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción DIV (División Sin Signo)",
                "★ Realiza una división de enteros <b>sin signo</b> (8, 16 o 32 bits).<br>" +
                        "★ <b>Operando Explícito:</b> Es el <b>divisor</b> (registro o memoria).<br>" +
                        "★ <b>Dividendo Implícito:</b> El dividendo se carga en <b>AX, DX:AX o EDX:EAX</b> (dependiendo del tamaño del divisor).<br>" +
                        "★ <b>Formatos:</b> <code>DIV r/m8</code>, <code>DIV r/m16</code>, <code>DIV r/m32</code>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones Lógicas (AND, OR, XOR)",
                "★ <b>AND:</b> Realiza una operación <b>AND booleana</b> entre origen y destino.<br>" +
                        "★ <b>OR:</b> Efectúa una operación <b>OR booleana</b> entre origen y destino.<br>" +
                        "★ <b>XOR:</b> Lleva a cabo una operación <b>OR exclusiva</b> entre origen y destino.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones Lógicas (NOT)",
                "★ <b>NOT:</b> Aplica una operación <b>NOT booleana (inversión de bits)</b> sobre el destino.<br>" +
                        "★ <b>General:</b> Se usan para <b>manipular bits</b> y actualizan las banderas de estado.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones de Control (JMP y LOOP)",
                "★ <b>JMP (Jump):</b> Cambia la ejecución de manera <b>incondicional</b> a una dirección definida por una etiqueta.<br>" +
                        "★ <b>LOOP:</b> Repite un bloque. Usa el registro <b>ECX (o CX)</b> como contador, que se decrementa automáticamente.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones de Control (JMP y LOOP)",
                "★ <b>LOOP Condición:</b> El ciclo continúa si <b>ECX no es igual a cero</b> (y el control pasa a la siguiente instrucción si ECX=0).<br>" +
                        "★ <b>LOOP Restricción:</b> El destino del salto debe estar a una distancia de <b>-128 a +127 bytes</b> del contador actual.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción MOV (Movimiento de Datos)",
                "★ Copia datos de un operando de origen a uno de destino (similar a <code>destino = origen</code>).<br>" +
                        "★ <b>Origen/Destino:</b> El origen <b>permanece sin cambios</b>; el destino se actualiza.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucción MOV (Movimiento de Datos)",
                        "★ <b>Reglas Clave:</b> Ambos operandos deben ser del mismo tamaño. <b>No se permiten dos operandos de memoria</b>.<br>"+
                        "★ <b>Restricción de Destino:</b> Los registros <b>CS, EIP e IP no pueden ser el destino</b>.<br>"+
                        "★ <b>Memoria a Memoria:</b> Requiere <b>dos instrucciones MOV</b> usando un registro intermedio.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Programación básica en ensamblador: Instrucciones CALL y RET (Llamada a Procedimiento)",
                "★ <b>CALL:</b> Invoca un procedimiento. <b>Almacena la dirección de retorno en la pila</b> y carga la dirección del procedimiento en EIP/IP.<br>" +
                        "★ <b>RET:</b> Finaliza un procedimiento. <b>Extrae la dirección de retorno</b> de la pila y la coloca en EIP/IP para reanudar la ejecución.<br>" +
                        "★ <b>Pila:</b> <code>CALL</code> incrementa el puntero de pila (<b>ESP</b>); <code>RET</code> lo decrementa después de recuperar la dirección.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Lenguaje Máquina",
                "★ <b>Lenguaje Máquina:</b> La <b>representación binaria</b> (secuencias de 0 y 1) de las instrucciones que el procesador ejecuta directamente.<br>" +
                        "★ <b>Nivel:</b> Es el nivel <b>más básico</b>; el hardware ejecuta sin necesidad de traducción.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Lenguaje Máquina",
                "★ <b>Componentes:</b> Se compone de <b>Operaciones</b> (tipo de acción) y <b>Comandos/Operandos</b> (datos o ubicaciones).<br>" +
                        "★ <b>Dependencia:</b> Es <b>dependiente de la arquitectura</b> (ej. x86/Power PC).<br>" +
                        "★ <b>Microoperaciones:</b> El lenguaje máquina ejecuta un conjunto de operaciones predeterminadas conocidas como <b>microoperaciones</b>.",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Interacciones con el Sistema Operativo (SO)",
                "★ <b>Llamadas al Sistema (System Calls):</b> La <b>principal forma de interacción</b> entre un programa y el SO (ej. Lectura/Escritura de archivos, Gestión de Procesos).<br>" +
                        "★ <b>Gestión de Memoria:</b> Usar funciones del SO para <b>Reservar Memoria</b> (solicitar bloques) o <b>Liberar Memoria</b> (devolverla).",
                R.drawable.ensamblador
        ));
        fichas.add(new EsqueletoFicha(
                "Interacciones con el Sistema Operativo (SO)",
                "★ <b>Manejo de Errores (Retorno):</b> Verificación de <b>Códigos de Retorno</b> después de una llamada para determinar el éxito de la operación.<br>" +
                        "★ <b>Manejo de Errores (Excepciones):</b> Implementar rutinas para gestionar excepciones o errores inesperados.",
                R.drawable.ensamblador
        ));
        return fichas;
    }

    public static List<EsqueletoFicha> getFichasNivel5() {
        List<EsqueletoFicha> fichas = new ArrayList<>();

        fichas.add(new EsqueletoFicha(
                "Arquitectura básica y sus operaciones: Introducción y Función Principal",
                "➤ <b>Microprocesador (Procesador):</b> Componente electrónico principal y más complejo; el <b>\"cerebro\" de la computadora</b>.<br>" +
                        "➤ Encargado de la <b>ejecución de programas</b> (desde el SO hasta las aplicaciones).",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Arquitectura básica y sus operaciones: Introducción y Función Principal",
                "➤ <b>Operaciones que Procesa:</b> Órdenes en lenguaje de bajo nivel: <b>aritméticas</b> (suma, resta) y <b>lógicas</b> (AND, OR, NOT).<br>" +
                        "➤ <b>Unidad Microprocesadora (MPU):</b> Nombre alternativo para una unidad que ejecuta datos y que fue usada en la CPU.",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Arquitectura Básica y Componentes",
                "➤ <b>Encapsulado:</b> Protege el chip de silicio de la oxidación y facilita su conexión a la placa base.<br>" +
                        "➤ <b>Memoria Caché:</b> Memoria veloz para acceder rápidamente a datos probables, evitando usar la RAM.<br>",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Arquitectura Básica y Componentes",
                "    ➣ <b>Caché L1:</b> Cache de primer nivel, integrada en el microprocesador.<br>" +
                        "➤ <b>Coprocesador Matemático:</b> Especializado en cálculos de <b>punto flotante</b> (números decimales), ahora integrado en la mayoría de los procesadores.",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Arquitectura Básica y Componentes",
                "➤ <b>Registros:</b> Pequeñas memorias internas (<b>32 en total</b>) para propósitos específicos o uso interno de la CPU.<br>" +
                        "➤ <b>Puertos:</b> Medios de comunicación con el mundo externo; cada componente tiene un número de puerto asignado.",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Tipos de arquitecturas en la evolución del CPU: Tipos de Arquitecturas y Evolución",
                "➤ <b>CISC (Complex Instruction Set Computer):</b> A menudo usa <b>microprogramación</b> para interpretar cada instrucción.<br>" +
                        "➤ <b>RISC (Reduced Instruction Set Computer):</b> Utiliza un conjunto de instrucciones muy <b>reducido y simple</b>.<br>" +
                        "➤ <b>8086:</b> Microprocesador de <b>16 bits</b>. Tenía bus de datos de 16 bits y bus de direcciones de 20 bits.",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Tipos de arquitecturas en la evolución del CPU: Tipos de Arquitecturas y Evolución",
                "➤ <b>8088:</b> Similar al 8086, pero con un bus de datos más <b>estrecho (8 bits)</b>, volviéndolo más barato.<br>" +
                        "➤ <b>Arquitectura Multinúcleo:</b> Integra uno o más procesadores independientes en un solo chip para ejecutar tareas simultáneamente.<br>",
                R.drawable.cpu
        ));
        fichas.add(new EsqueletoFicha(
                "Tipos de arquitecturas en la evolución del CPU: Tipos de Arquitecturas y Evolución",
                "  ➣ <i>Innovador:</i> <b>IBM Power 4 (2000)</b>.<br>" +
                        "➤ <b>Evolución Multimedia:</b> <b>Pentium III XEON (1999)</b> - Mejoras enfocadas en videos y fotos.",
                R.drawable.cpu
        ));

        return fichas;
    }

    public static List<EsqueletoFicha> getFichasNivel6() {
        List<EsqueletoFicha> fichas = new ArrayList<>();

        fichas.add(new EsqueletoFicha(
                "Conceptos Fundamentales y Partes del Chipset",
                "● <b>Chipset:</b> Conjunto de circuitos que controlan la <b>comunicación</b> entre el microprocesador, la memoria y otros componentes.<br>" +
                        "● <b>Importancia:</b> Es esencial para <b>maximizar el rendimiento del procesador</b>, permitir actualizaciones y facilitar tecnologías avanzadas.",
                R.drawable.unidadcontrol
        ));
        fichas.add(new EsqueletoFicha(
                "Conceptos Fundamentales y Partes del Chipset",
                "● <b>Puente Norte (Northbridge):</b> Gestiona la <b>RAM</b>, los <b>gráficos</b> y la comunicación con el procesador.<br>" +
                        "● <b>Puente Sur (Southbridge):</b> Controla los puertos y conectores de <b>entrada/salida de datos (E/S)</b>.<br>" +
                        "● <b>Chipsets Modernos:</b> Integran múltiples funciones en pocos circuitos, simplificando el diseño de la placa base.",
                R.drawable.unidadcontrol
        ));
        fichas.add(new EsqueletoFicha(
                "Evolución y Chipsets Clave",
                "● <b>ALI Aladdin V:</b> Compatible con AMD K6-2/K6-3. Integró caché L2, UltraDMA, USB y soporte PS/2.<br>" +
                        "● <b>SiS 530:</b> Para Socket 7. Incluyó <b>acelerador gráfico básico</b> y soportó hasta 2 MB de caché L2.<br>" +
                        "● <b>Intel 440BX:</b> Primer chipset para Pentium II con <b>bus a 100 MHz</b>. Soportó configuraciones biprocesador.",
                R.drawable.unidadcontrol
        ));
        fichas.add(new EsqueletoFicha(
                "Evolución y Chipsets Clave",
                "● <b>Intel 810/810E:</b> Introducen la <b>Arquitectura Accelerated Hub</b>. Combinaron el controlador de memoria y gráfico en un solo chip (GMCH).<br>" +
                        "● <b>Intel 450NX:</b> Diseñado para sistemas <b>multiprocesador</b> (hasta cuatro Xeon), permitiendo buses de direcciones extendidas.",
                R.drawable.unidadcontrol
        ));
        fichas.add(new EsqueletoFicha(
                "Evolución y Chipsets Clave",
                "● <b>VIA Apollo Pro Plus:</b> Compatible con Pentium II. Soportó bus a 100 MHz, AGP, IDE y USB.<br>" +
                        "● <b>Intel ® E8500:</b> Plataforma de alto rendimiento para <b>Xeon de 64 bits</b> (hasta cuatro vías).",
                R.drawable.unidadcontrol
        ));
        fichas.add(new EsqueletoFicha(
                "Desempeño y Rendimiento",
                "● <b>Desempeño del Sistema:</b> Se mide por el tiempo que tarda una computadora en <b>completar tareas</b>.<br>" +
                        "● <b>Tiempo de Ejecución:</b> Es la <b>principal medida del rendimiento</b>.<br>" +
                        "● <b>Usuario vs. Administrador:</b><br>" +
                        "   ◎ <b>Usuario:</b> La mejor es la que ejecuta programas <b>rápido</b>.<br>" +
                        "   ◎ <b>Administrador:</b> La que realiza <b>más tareas en menos tiempo</b>.",
                R.drawable.unidadcontrol
        ));
        return fichas;
    }

    @SuppressWarnings("unused")
    public static List<EsqueletoFicha> getFichas(String nivel) {
        List<EsqueletoFicha> fichas;

        switch (nivel.toLowerCase()) {
            case "nivel 1":
                fichas = getFichasNivel1();
                break;
            case "nivel 2":
                fichas = getFichasNivel2();
                break;
            case "nivel 3":
                fichas = getFichasNivel3();
                break;
            case "nivel 4":
                fichas = getFichasNivel4();
                break;
            case "nivel 5":
                fichas = getFichasNivel5();
                break;
            case "nivel 6":
                fichas = getFichasNivel6();
                break;
            default:
                fichas = new ArrayList<>();
                break;
        }
        return fichas;
    }
}