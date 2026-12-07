package com.example.ameku.data;

public class BancoPreguntas {

    public static String[][] preguntasSubtema2_1_3 = {
            {"Soy el método donde el CPU lo controla todo; si no me da una orden directa, ninguna transferencia de datos empieza o termina.",
                    "La Entrada/Salida Programada", "La Entrada/Salida Asincrónica", "La Entrada/Salida por Interrupción", "El Acceso Directo a Memoria (DMA)", "La Entrada/Salida Programada"},
            {"Actúo como un procesador independiente para mover grandes volúmenes de información, permitiendo que los datos viajen a la memoria sin usar al CPU.",
                    "La Transferencia de Datos", "La Sincronización", "El Acceso Directo a Memoria (DMA)", "El Protocolo de Comunicaciones", "El Acceso Directo a Memoria (DMA)"},
            {"Soy la señal que un dispositivo le envía al CPU para decirle \"¡Hey, ya terminé!\". Así el CPU puede hacer otras cosas sin tener que esperarme.",
                    "Un Aviso de Estado", "Una Interrupción", "Un Mensaje de Confirmación", "Una Señal de Listo", "Una Interrupción"},
            {"Funcionamos como los traductores y porteros del computador. Tomamos la información del exterior y la convertimos en algo que el CPU pueda entender.",
                    "Los Módulos de Entrada/Salida", "Los Controladores de Dispositivo", "La Interfaz de Usuario", "Los Adaptadores de Red", "Los Módulos de Entrada/Salida"},
            {"Soy la función principal de todo dispositivo de E/S, el simple acto de mover señales y datos desde el exterior hacia el interior del computador, o viceversa.",
                    "La Comunicación Serial", "La Transferencia de Datos", "La Conversión de Datos", "La Sincronización", "La Transferencia de Datos"},
            {"Soy la evolución del manejo de E/S. Soy tan complejo que funciono como mi propio pequeño procesador, liberando aún más al CPU de tareas pesadas.",
                    "Un Canal o Procesador de Entrada/Salida", "Un Controlador de Periféricos", "Un Bus de Datos", "Un Módulo de Comunicación", "Un Canal o Procesador de Entrada/Salida"},
            {"Somos el conjunto de todos los aparatos que le permiten a la computadora comunicarse con el mundo exterior.",
                    "Los Módulos de Conexión", "Los Dispositivos de Entrada y Salida (Periféricos)", "Las Interfaces de Comunicación", "Los Adaptadores de Red", "Los Dispositivos de Entrada y Salida (Periféricos)"},
            {"Soy el lenguaje y las reglas que un módulo y un periférico deben seguir para poder comunicarse y entender el estado del otro.",
                    "El Protocolo de Comunicaciones", "El Lenguaje de Programación", "El Sistema Operativo", "La Interfaz de Usuario", "El Protocolo de Comunicaciones"},
            {"Soy una de las tareas clave de los subsistemas de E/S. Me aseguro de que los datos se envíen en el momento justo para que no haya conflictos entre la CPU y la memoria.",
                    "La Gestión de Recursos", "La Transferencia de Datos", "La Sincronización", "La Planificación de Tareas", "La Sincronización"},
            {"Soy la información del mundo real, a menudo desordenada y no digital. Un módulo de E/S debe verificarme, interpretarme y traducirme.",
                    "Un Dato Digital", "Una señal asíncrona y analógica", "Una Señal de Control", "Un Mensaje de Error", "Una señal asíncrona y analógica"}
    };

    public static String[][] preguntasSubtema4_1 = {
            {"Soy un lenguaje de programación muy cercano al hardware, ¿qué tipo de nivel tengo?",
                    "Alto nivel", "Bajo nivel", "Lenguaje natural", "Lenguaje de marcado", "Bajo nivel"},
            {"Soy leal y me especializo, ¿para qué arquitecturas soy usualmente específico?",
                    "x86 y ARM", "Java y Python", "HTML y CSS", "C++ y Ruby", "x86 y ARM"},
            {"Soy un programa que transforma mi código directamente en código máquina, ¿quién soy?",
                    "Un compilador", "Un intérprete", "Un ensamblador", "Un depurador", "Un ensamblador"},
            {"Dicen que soy complicado, pero mi mayor atributo es un gran beneficio en el rendimiento, ¿cuál es mi ventaja?",
                    "Facilidad de uso", "Velocidad", "Portabilidad", "Abstracción", "Velocidad"},
            {"Al usarme, obtienes la mano en los componentes más internos del sistema, ¿qué te permito controlar?",
                    "Control sobre la memoria y el hardware", "Control sobre el diseño gráfico", "Control sobre la interfaz de usuario", "Control sobre el almacenamiento en la nube", "Control sobre la memoria y el hardware"},
            {"Aunque doy poder, mi complejidad es una carga. ¿Cuál es una de mis grandes desventajas?",
                    "Es fácil de aprender", "Dificultad para escribir y depurar", "Es muy legible", "Es independiente de la arquitectura", "Dificultad para escribir y depurar"},
            {"Dado que soy tan específico de la máquina, ¿qué tipo de programas se crean conmigo?",
                    "Programas extensos y complejos", "Programas específicos para una arquitectura", "Programas de alto nivel", "Aplicaciones web", "Programas específicos para una arquitectura"},
            {"Mi código es eficiente y pequeño. ¿Qué característica me hace más compacto?",
                    "Uso de bibliotecas externas", "Menor abstracción", "Sintaxis compleja", "Uso de gráficos", "Menor abstracción"},
            {"Para darle vida a mi código y que la máquina lo entienda, necesito un transformador dedicado. ¿Qué se necesita para ejecutar un programa hecho en mí?",
                    "Un sistema operativo", "Un ensamblador", "Un compilador", "Un intérprete", "Un ensamblador"},
            {"Mi forma de ser, tan cercana al hardware, hace que entenderme después sea un desafío. ¿Por qué es más difícil mantenerme?",
                    "Porque son muy largos", "Por la falta de sintaxis de alto nivel", "Porque son muy fáciles de entender", "Porque son muy flexibles", "Por la falta de sintaxis de alto nivel"}
    };

    public static String[][] preguntasSubtema6_3 = {
            {"Soy esencial en el ordenador, conecto y comunico todos los componentes. ¿Qué soy?",
                    "Procesador", "Placa base", "Memoria RAM", "Disco duro", "Placa base"},
            {"Controla la comunicación entre la CPU y la memoria, y sin mí, el ordenador no funciona bien. ¿Qué soy?",
                    "Chipset", "Disco duro", "Placa de expansión", "Tarjeta gráfica", "Chipset"},
            {"En mí se encuentran los circuitos que gestionan los periféricos. ¿Qué soy?",
                    "Puente Norte", "Puente Sur", "Placa madre", "Memoria RAM", "Puente Sur"},
            {"Soy el componente que permite que la CPU se comunique con la tarjeta gráfica. ¿Qué soy?",
                    "Chipset", "Placa base", "Fuente de alimentación", "Memoria RAM", "Chipset"},
            {"Aunque tengo menos circuitos, ofrezco más funciones que antes. ¿Quién soy?",
                    "Chipset moderno", "Procesador antiguo", "Tarjeta de sonido", "Placa de expansión", "Chipset moderno"},
            {"Soy un dispositivo que almacena datos y se considera el \"cerebro\" del ordenador. ¿Qué soy?",
                    "Memoria RAM", "Procesador", "Disco duro", "Placa base", "Procesador"},
            {"Sin mí, el ordenador no puede encenderse, ya que suministro la energía necesaria. ¿Qué soy?",
                    "Placa madre", "Fuente de alimentación", "Chipset", "Ventilador", "Fuente de alimentación"},
            {"Conecto la CPU con la memoria y la tarjeta gráfica. ¿Quién soy?",
                    "Puente Norte", "Puente Sur", "Chipset", "Tarjeta madre", "Puente Norte"},
            {"Soy un componente que permite la expansión de capacidades del ordenador, como añadir más puertos. ¿Qué soy?",
                    "Placa base", "Tarjeta de expansión", "Chipset", "Disco duro", "Tarjeta de expansión"},
            {"Soy un conjunto de componentes que trabaja para gestionar el flujo de información en el sistema. ¿Qué soy?",
                    "Placa madre", "Chipset", "Memoria RAM", "Procesador", "Chipset"}
    };

    public static String[][] getPreguntas(String subtema) {
        switch (subtema) {
            case "subtema2_1_3":
                return preguntasSubtema2_1_3;
            case "subtema4_1":
                return preguntasSubtema4_1;
            case "subtema6_3":
                return preguntasSubtema6_3;
            default:
                return new String[0][0];
        }
    }
}


