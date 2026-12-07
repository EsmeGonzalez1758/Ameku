package com.example.ameku.data;

import com.example.ameku.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class BancoPreguntasGrupos {

    public static class Grupo {
        public String subtemaPrincipalId;
        public String nombreCategoria;
        public List<Integer> imagenesOriginales;
        public List<Integer> indicesCorrectosOriginales;

        public Grupo(String subtemaId, String nombreCategoria, List<Integer> imagenes, List<Integer> indicesCorrectos) {
            this.subtemaPrincipalId = subtemaId;
            this.nombreCategoria = nombreCategoria;
            this.imagenesOriginales = imagenes;
            this.indicesCorrectosOriginales = indicesCorrectos;
        }

        public Grupo mezclarImagenes() {
            List<Integer> imagenesMezcladas = new ArrayList<>(this.imagenesOriginales);
            List<Integer> indicesOriginales = new ArrayList<>();
            for (int i = 0; i < 9; i++) indicesOriginales.add(i);

            Map<Integer, Integer> originalMap = indicesOriginales.stream()
                    .collect(Collectors.toMap(i -> i, i -> this.imagenesOriginales.get(i)));

            Collections.shuffle(imagenesMezcladas);

            List<Integer> nuevosIndicesCorrectos = new ArrayList<>();
            for (int nuevoIndice = 0; nuevoIndice < 9; nuevoIndice++) {
                int imagenIdEnNuevoIndice = imagenesMezcladas.get(nuevoIndice);

                for (int originalIndice : this.indicesCorrectosOriginales) {
                    if (originalMap.get(originalIndice).equals(imagenIdEnNuevoIndice)) {
                        nuevosIndicesCorrectos.add(nuevoIndice);
                        break;
                    }
                }
            }

            return new Grupo(this.subtemaPrincipalId, this.nombreCategoria, imagenesMezcladas, nuevosIndicesCorrectos);
        }
    }

    private static final List<Grupo> GRUPOS = Arrays.asList(
            new Grupo("subtema2_1",
                    "Procesamiento de datos",
                    Arrays.asList(R.drawable.procesamientocorrecto01,
                            R.drawable.procesamientoincorrrecto02, R.drawable.procesamientocorrecto03,
                            R.drawable.procesamientoincorrrecto04, R.drawable.procesamientoincorrrecto01,
                            R.drawable.procesamientocorrecto02, R.drawable.procesamientoincorrrecto03,
                            R.drawable.procesamientocorrecto04, R.drawable.procesamientoincorrrecto05),
                    Arrays.asList(0, 2, 5, 7)),
            new Grupo("subtema2_1",
                    "Almacenamiento de datos",
                    Arrays.asList(R.drawable.almacenamientoincorrecto01,
                            R.drawable.almacenamientocorrecto02, R.drawable.almacenamientoincorrecto03,
                            R.drawable.almacenamientocorrecto01, R.drawable.almacenamientoincorrecto02,
                            R.drawable.almacenamientocorrecto03, R.drawable.almacenamientoincorrecto04,
                            R.drawable.almacenamientoincorrecto05, R.drawable.almacenamientoincorrecto06),
                    Arrays.asList(1, 3, 5)),
            new Grupo("subtema2_1",
                    "Transferencia de Datos (E/S)",
                    Arrays.asList(R.drawable.transferenciaincorrecto03,
                            R.drawable.transferenciacorrecto01, R.drawable.transferenciaincorrecto02,
                            R.drawable.transferenciaincorrecto04, R.drawable.transferenciaincorrecto01,
                            R.drawable.transferenciacorrecto03, R.drawable.transferenciaincorrecto05,
                            R.drawable.transferenciacorrecto02, R.drawable.transferenciaincorrecto06),
                    Arrays.asList(1, 5, 7)),

            new Grupo("subtema2_1_1",
                    "CPU (Procesador)",
                    Arrays.asList(R.drawable.procesamientoincorrrecto05,
                            R.drawable.procesamientoincorrrecto01, R.drawable.procesamientoincorrrecto04,
                            R.drawable.procesamientocorrecto02, R.drawable.procesamientocorrecto03,
                            R.drawable.procesamientoincorrrecto03, R.drawable.procesamientocorrecto01,
                            R.drawable.procesamientocorrecto04, R.drawable.procesamientoincorrrecto02),
                    Arrays.asList(3, 4, 6, 7)),
            new Grupo("subtema2_1_1",
                    "Unidad de Control",
                    Arrays.asList(R.drawable.unidadcorrecto01, R.drawable.unidadcorrecto03,
                            R.drawable.unidadincorrecto01, R.drawable.unidadincorrecto03,
                            R.drawable.unidadincorrecto05, R.drawable.unidadincorrecto04,
                            R.drawable.unidadincorrecto02, R.drawable.unidadcorrecto04,
                            R.drawable.unidadcorrecto02),
                    Arrays.asList(0, 1, 7, 8)),
            new Grupo("subtema2_1_1",
                    "ALU (Unidad Aritmético-Lógica)",
                    Arrays.asList(R.drawable.aluincorrecto01, R.drawable.aluincorrecto02,
                            R.drawable.alucorrecto01, R.drawable.alucorrecto02,
                            R.drawable.aluincorrecto03, R.drawable.alucorrecto03,
                            R.drawable.alucorrecto04, R.drawable.aluincorrecto04,
                            R.drawable.aluincorrecto05),
                    Arrays.asList(2, 3, 5, 6)),
            new Grupo("subtema2_1_1",
                    "Operaciones aritméticas",
                    Arrays.asList(R.drawable.operacionescorrecto01, R.drawable.operacionescorrecto02,
                            R.drawable.operacionescorrecto03, R.drawable.operacionescorrecto04,
                            R.drawable.operacionesincorrecto01, R.drawable.operacionesincorrecto02,
                            R.drawable.operacionesincorrecto03, R.drawable.operacionesincorrecto04,
                            R.drawable.operacionesincorrecto05),
                    Arrays.asList(0, 1, 2, 3)),

            new Grupo("subtema4_2",
                    "Instrucciones Aritméticas",
                    Arrays.asList(R.drawable.aritmeticacorrecto01, R.drawable.aritmeticacorrecto02,
                            R.drawable.aritmeticacorrecto03, R.drawable.aritmeticacorrecto04,
                            R.drawable.aritmeticaincorrecto01, R.drawable.aritmeticaincorrecto02,
                            R.drawable.aritmeticaincorrecto03, R.drawable.aritmeticaincorrecto04,
                            R.drawable.aritmeticaincorrecto05),
                    Arrays.asList(0, 1, 2, 3)),
            new Grupo("subtema4_2",
                    "Instrucciones lógicas",
                    Arrays.asList(R.drawable.logicacorrecto01, R.drawable.logicacorrecto02,
                            R.drawable.logicacorrecto03, R.drawable.logicacorrecto04,
                            R.drawable.logicaincorrecto01, R.drawable.logicaincorrecto02,
                            R.drawable.logicaincorrecto03, R.drawable.logicaincorrecto04,
                            R.drawable.logicaincorrecto05),
                    Arrays.asList(0, 1, 2, 3)),
            new Grupo("subtema4_2",
                    "Instrucciones de control",
                    Arrays.asList(R.drawable.controlcorrecto01, R.drawable.controlcorrecto02,
                            R.drawable.controlcorrecto03, R.drawable.controlcorrecto04,
                            R.drawable.controlincorrecto01, R.drawable.controlincorrecto02,
                            R.drawable.controlincorrecto03, R.drawable.controlincorrecto04,
                            R.drawable.controlincorrecto05),
                    Arrays.asList(0, 1, 2, 3))
    );

    public static List<Grupo> getGruposPorSubtema(String subtemaId) {

        List<Grupo> gruposFiltrados = GRUPOS.stream()
                .filter(grupo -> grupo.subtemaPrincipalId.equals(subtemaId))
                .collect(Collectors.toList());

        Collections.shuffle(gruposFiltrados);

        List<Grupo> gruposMezclados = new ArrayList<>();
        for (Grupo grupo : gruposFiltrados) {
            gruposMezclados.add(grupo.mezclarImagenes());
        }

        return gruposMezclados;
    }
}
