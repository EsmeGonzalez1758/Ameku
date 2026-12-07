package com.example.ameku.data;
import java.util.*;

public class BancoRelaciones {

    public static List<EsqueletoRelacion> obtenerRelaciones(String subtemaId) {
        List<EsqueletoRelacion> lista = new ArrayList<>();

        switch (subtemaId) {
            case "subtema1_2":
                lista.add(new EsqueletoRelacion("Arquitectura de Von Neumann ", "Conecta la CPU a una única memoria principal para datos e instrucciones a través de un solo sistema de buses."));
                lista.add(new EsqueletoRelacion("Arquitectura Harvard", "Conecta la CPU a dos memorias independientes (una para datos y otra para instrucciones) mediante buses separados."));
                lista.add(new EsqueletoRelacion("Arquitectura Segmentada ", "Técnica que optimiza el trabajo de la CPU ejecutando múltiples instrucciones en etapas conectadas que operan en paralelo."));
                lista.add(new EsqueletoRelacion("Multiprocesamiento", "Se refiere a computadoras que tienen memoria compartida, con modelos de organización como UMA y NUMA."));
                lista.add(new EsqueletoRelacion("UMA (Uniform Memory Access)", "Modelo de multiprocesamiento donde los accesos a la memoria tardan el mismo tiempo, sin importar el procesador o el módulo de memoria."));
                lista.add(new EsqueletoRelacion("NUMA (Nonuniform Memory Access)", "Modelo de multiprocesamiento donde los accesos a memoria pueden tener tiempos distintos."));
                lista.add(new EsqueletoRelacion("Riesgo de datos ", "Se presenta cuando una instrucción depende de los resultados de otra instrucción previa que aún no ha terminado."));
                lista.add(new EsqueletoRelacion("Riesgo estructural", "Desventaja de la segmentación que ocurre cuando el hardware no puede manejar la combinación de instrucciones en el mismo ciclo."));
                lista.add(new EsqueletoRelacion("Computación Cuántica", "Utiliza qubits en lugar de bits y equivale a una máquina de Turing cuántica."));
                lista.add(new EsqueletoRelacion("Cuello de botella", "Limitación causada por un único bus para datos e instrucciones, obligando a que todos los accesos sean secuenciales."));
                break;

            case "subtema5_2":
                lista.add(new EsqueletoRelacion("CISC", "Permite realizar más operaciones en menos líneas de código."));
                lista.add(new EsqueletoRelacion("RISC", "Conjunto reducido de instrucciones simples."));
                lista.add(new EsqueletoRelacion("8086", "Microprocesador de 16 bits con bus de datos de 16 bits."));
                lista.add(new EsqueletoRelacion("8088", "Versión más accesible del 8086 con bus de 8 bits."));
                lista.add(new EsqueletoRelacion("80287", "Mejora el cálculo del 80286."));
                lista.add(new EsqueletoRelacion("Microprogramación", "Técnica utilizada en arquitecturas CISC."));
                lista.add(new EsqueletoRelacion("Registros", "Almacenan datos temporales dentro del microprocesador."));
                lista.add(new EsqueletoRelacion("Arquitectura de CPU", "Diseño que impacta en la eficiencia de procesamiento."));
                lista.add(new EsqueletoRelacion("Instrucciones complejas", "Característica principal de CISC."));
                lista.add(new EsqueletoRelacion("Eficiencia", "Beneficio principal de RISC por su diseño simplificado."));
                break;

            case "subtema6_1":
                lista.add(new EsqueletoRelacion("Chipsets", "Importancia en el rendimiento del procesador."));
                lista.add(new EsqueletoRelacion("Puente Norte", "Gestión de RAM, gráficos y comunicación con el procesador."));
                lista.add(new EsqueletoRelacion("Puente Sur", "Controla los puertos y conectores de entrada/salida de datos."));
                lista.add(new EsqueletoRelacion("Funciones sencillas", "Característica de los primeros chipsets."));
                lista.add(new EsqueletoRelacion("Complejidad", "Aumento en procesadores, memorias y periféricos."));
                lista.add(new EsqueletoRelacion("Refrigeración", "Necesaria para el Puente Norte."));
                lista.add(new EsqueletoRelacion("Actualizaciones", "Posibilidad que ofrece un buen chipset."));
                lista.add(new EsqueletoRelacion("Tecnologías avanzadas", "Facilitadas por un chipset de calidad."));
                lista.add(new EsqueletoRelacion("Rendimiento", "Maximizado por un buen chipset."));
                lista.add(new EsqueletoRelacion("Importancia del chipset", "Ha aumentado con la complejidad de los sistemas."));
                break;
        }

        return lista;
    }
}

