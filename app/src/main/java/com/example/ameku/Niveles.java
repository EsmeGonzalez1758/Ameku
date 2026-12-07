package com.example.ameku;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;

import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.ameku.databinding.ActivityNivelesBinding;

public class Niveles extends BaseDrawer {

    private ActivityNivelesBinding binding;
    private ManejadorNiveles manejadorNiveles;
    private static final String CLAVE_NIVEL_1 = "nivel_1";
    private static final String CLAVE_NIVEL_2 = "nivel_2";
    private static final String CLAVE_NIVEL_3 = "nivel_3";
    private static final String CLAVE_NIVEL_4 = "nivel_4";
    private static final String CLAVE_NIVEL_5 = "nivel_5";
    private static final String CLAVE_NIVEL_6 = "nivel_6";
    private static final String CLAVE_EXAMEN = "examen_final";
    private static final String CLAVE_FELICITADO = "felicitaciones_mostradas";
    private static final String PREFS_ALERTS = "AlertsPrefs";


    public static final String CLAVE_SUBTEMA_1_1 = "nivel_1_1_completo";
    public static final String CLAVE_SUBTEMA_1_2 = "nivel_1_2_completo";

    public static final String CLAVE_SUBTEMA_2_1 = "nivel_2_1_completo";
    public static final String CLAVE_SUBTEMA_2_1_1 = "nivel_2_2_completo";
    public static final String CLAVE_SUBTEMA_2_1_2 = "nivel_2_3_completo";
    public static final String CLAVE_SUBTEMA_2_1_3 = "nivel_2_4_completo";
    public static final String CLAVE_SUBTEMA_2_1_4 = "nivel_2_5_completo";

    public static final String CLAVE_SUBTEMA_3_1 = "nivel_3_1_completo";

    public static final String CLAVE_SUBTEMA_4_1 = "nivel_4_1_completo";
    public static final String CLAVE_SUBTEMA_4_2 = "nivel_4_2_completo";
    public static final String CLAVE_SUBTEMA_4_3 = "nivel_4_3_completo";
    public static final String CLAVE_SUBTEMA_4_4 = "nivel_4_4_completo";

    public static final String CLAVE_SUBTEMA_5_1 = "nivel_5_1_completo";
    public static final String CLAVE_SUBTEMA_5_2 = "nivel_5_2_completo";
    public static final String CLAVE_SUBTEMA_5_3 = "nivel_5_3_completo";

    public static final String CLAVE_SUBTEMA_6_1 = "nivel_6_1_completo";
    public static final String CLAVE_SUBTEMA_6_2 = "nivel_6_2_completo";
    public static final String CLAVE_SUBTEMA_6_3 = "nivel_6_3_completo";
    public static final String CLAVE_SUBTEMA_6_4 = "nivel_6_4_completo";


    private static class DatosObjetivo {
        String titulo;
        String mensaje;
        Class<?> primerDestino;
        DatosObjetivo(String t, String m, Class<?> d) {
            this.titulo = t;
            this.mensaje = m;
            this.primerDestino = d;
        }
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivelesBinding.inflate(getLayoutInflater());
            inyectarLayoutContenido(binding.getRoot());


        manejadorNiveles = new ManejadorNiveles(this);
        establecerVisibilidadBotonAtras(false);

        binding.btnNivel1.setOnClickListener(v -> manejarClickNivel(1));
        binding.btnNivel2.setOnClickListener(v -> manejarClickNivel(2));
        binding.btnNivel3.setOnClickListener(v -> manejarClickNivel(3));
        binding.btnNivel4.setOnClickListener(v -> manejarClickNivel(4));
        binding.btnNivel5.setOnClickListener(v -> manejarClickNivel(5));
        binding.btnNivel6.setOnClickListener(v -> manejarClickNivel(6));

        binding.btnPrueba.setOnClickListener(v -> manejarClickExamen());

        actualizarEstadoNiveles();
    }

    @Override
    protected void onResume() {
        super.onResume();
        verificarYMostrarFelicidades();
        actualizarEstadoNiveles();
    }

    private void manejarClickNivel(int nivel) {
        String claveNivel = "nivel_" + nivel;
        DatosObjetivo datos = obtenerDatosObjetivos(nivel);
        String claveFelicitadoUsuario = CLAVE_FELICITADO + "_" + manejadorNiveles.obtenerUsuarioActivoId();
        boolean felicitacion = manejadorNiveles.obtenerBooleano(claveFelicitadoUsuario,false);


        if (felicitacion){
            Intent intent = new Intent(Niveles.this,datos.primerDestino);
            startActivity(intent);
            return;
        }
        if (manejadorNiveles.obtenerBooleano(claveNivel,false)) {
            Intent intent = new Intent(Niveles.this, fichas.class);
            intent.putExtra(fichas.EXTRA_NIVEL, nivel);
            startActivity(intent);
            return;
        }

        Class<?> siguienteActividad = obtenerSiguienteSubtema(nivel);

        if (!alertaObjetivoMostrada(nivel)) {

            marcarAlertaObjetivoMostrada(nivel);

            dialobjetivos.mostrarAlertaConBoton(
                    this,
                    R.drawable.alerta_icon,
                    datos.titulo,
                    datos.mensaje,
                    siguienteActividad,
                    nivel
            );
        }
        else {
            Intent intent = new Intent(Niveles.this, siguienteActividad);

            if (siguienteActividad == fichas.class) {
                intent.putExtra(fichas.EXTRA_NIVEL, nivel);
            }

            startActivity(intent);
        }
    }

    private void manejarClickExamen() {
        boolean nivel6Completado= manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_6,false);
        boolean felicitacion = manejadorNiveles.obtenerBooleano(CLAVE_FELICITADO + "_"+ manejadorNiveles.obtenerUsuarioActivoId(),false);
        boolean estaDesbloqueado = nivel6Completado || felicitacion;

        if (estaDesbloqueado){
            dialobjetivos.mostrarAlertaConBoton(
                    this,
                    R.drawable.alerta_icon,
                    "Objetivos del Examen",
                    "✤ Trazar las generaciones de computadores (tubos de vacío, transistores, CI). 👣\n" +
                            "✤ Diferenciar los modelos Von Neumann y Harvard. 🏛️\n" +
                            "✤ Reconocer los componentes clave:CPU, Memoria, E/S y el sistema de Buses. 🏗️\n" +
                            "✤ Entender la función de la Unidad de Control, la ALU y los registros. 🧠\n" +
                            "✤  Analizar CISC vs. RISC y su evolución multinúcleo. ⚖️\n" +
                            "✤  Describir los niveles de memoria (caché, RAM, secundaria). 🗃️\n" +
                            "✤ Comprender su rol como centro de comunicación en la placa base. ↔️\n" +
                            "✤  Analizar la estructura y formatos de las instrucciones. 📋\n" +
                            "✤  Entender sus fundamentos y relación con el código máquina. ⚙️\n" +
                            "✤: Describir mecanismos como Pipelining y manejo de <b>Interrupciones. 🚀",
                    examen.class,
                    7);
        }
        else  {
            Toast.makeText(this, "completa todos los niveles", Toast.LENGTH_SHORT).show();
            return;
        }
    }

    private DatosObjetivo obtenerDatosObjetivos(int nivel) {
        switch (nivel) {
            case 1:
                return new DatosObjetivo(
                        "Introducción a la Arquitectura de computadoras",
                        "✲ Trazar la evolución tecnológica de los computadores, desde las máquinas de tubos de vacío como el ENIAC hasta la invención del microprocesador. 👣\n" +
                                "✲ Comparar los modelos de arquitectura clásica (Von Neumann y Harvard) con los enfoques basados en paralelismo, como la segmentación y el multiprocesamiento. ⚖️\n" +
                                "✲ Reconocer los diferentes paradigmas de cómputo, incluyendo los sistemas clásicos, de multiprocesamiento y el emergente modelo cuántico. ⚛️",
                        nivel1_1.class
                );

            case 2:
                return new DatosObjetivo(
                        "Arquitectura de Computadoras",
                        "❖ Reconocer los componentes estructurales de un computador: CPU, Memoria, Módulos de E/S y el sistema de Buses que los conecta. 🏗️\n" +
                                "❖ Comprender el funcionamiento interno de la CPU, distinguiendo el papel de la Unidad de Control, la ALU y los registros. 🧠\n" +
                                "❖ Analizar la jerarquía de memoria del sistema, diferenciando entre la memoria caché, la principal (RAM) y la secundaria. 🗃️\n" +
                                "❖ Identificar las diferentes estrategias para la gestión de la Entrada/Salida, como el acceso directo a memoria (DMA). 🔄",
                        nivel2_1.class
                );
            case 3:
                return new DatosObjetivo(
                        "Arquitectura del conjunto de instrucciones",
                        "● Comprender el mecanismo de las interrupciones y su rol en la gestión de eventos del sistema para una respuesta rápida. ⚡\n" +
                                "● Analizar la estructura de las instrucciones de máquina, diferenciando los formatos utilizados para operaciones con registros, acceso a memoria y control de flujo (saltos y bifurcaciones). 📋",
                        nivel3_1.class
                );
            case 4:
                return new DatosObjetivo(
                        "Programación en lenguaje ensamblador",
                        "◉ Comprender los fundamentos del lenguaje ensamblador, su relación directa con el código máquina y las ventajas y desventajas de la programación a bajo nivel. ⚙️\n" +
                                "◉ Reconocer la estructura de un programa en ensamblador, incluyendo el uso de directivas y las principales categorías de instrucciones (aritméticas, lógicas y de control de flujo). 📝\n" +
                                "◉ Describir los mecanismos de interacción con el sistema, como las interrupciones y llamadas al sistema, y el concepto de pipelining para la optimización del rendimiento. 🚀",
                        nivel4_1.class
                );
            case 5:
                return new DatosObjetivo(
                        "El Microprocesador",
                        "➣ Definir qué es un microprocesador, identificando su rol como el cerebro de la computadora y sus componentes funcionales básicos (memoria caché, registros, etc.). 🧠\n" +
                                "➣ Diferenciar las filosofías de diseño de procesadores, principalmente entre las arquitecturas de conjunto de instrucciones CISC y RISC. ⚖️\n" +
                                "➣ Trazar la evolución de los microprocesadores, desde los modelos históricos como el 8086 hasta el desarrollo de la arquitectura multinúcleo moderna. 📈",
                        nivel5_1.class
                );
            case 6:
                return new DatosObjetivo(
                        "El Chipset, su evolución y la capacidad de una computadora.",
                        "✓ Comprender el rol del chipset como el centro de comunicación de la placa base, identificando su estructura fundamental de Puente Norte y Puente Sur. ↔️\n" +
                                "✓ Trazar la evolución de los chipsets, destacando la tendencia hacia una mayor integración de funciones y el cambio de la arquitectura clásica a los modernos \"Hubs\" de controladores. 📈\n" +
                                "✓ Relacionar las características del chipset con el rendimiento general, la capacidad de expansión y la compatibilidad de una computadora. 🚀",
                        nivel6_1.class
                );
            default:
                return new DatosObjetivo("Error", "Información de objetivos no disponible.", Niveles.class);
        }
    }


    private Class<?> obtenerSiguienteSubtema(int nivel) {

        switch (nivel) {
            case 1:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_1_1,false)) return nivel1_1.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_1_2,false)) return nivel1_2.class;
                return fichas.class;

            case 2:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_2_1,false)) return nivel2_1.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_2_1_1,false)) return nivel2_2.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_2_1_2,false)) return nivel2_3.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_2_1_3,false)) return nivel2_4.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_2_1_4,false)) return nivel2_5.class;
                return fichas.class;

            case 3:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_3_1,false)) return nivel3_1.class;
                return fichas.class;

            case 4:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_4_1,false)) return nivel4_1.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_4_2,false)) return nivel4_2.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_4_3,false)) return nivel4_3.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_4_4,false)) return nivel4_4.class;
                return fichas.class;

            case 5:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_5_1,false)) return nivel5_1.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_5_2,false)) return nivel5_2.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_5_3,false)) return nivel5_3.class;
                return fichas.class;

            case 6:
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_6_1,false)) return nivel6_1.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_6_2,false)) return nivel6_2.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_6_3,false)) return nivel6_3.class;
                if (!manejadorNiveles.obtenerBooleano(CLAVE_SUBTEMA_6_4,false)) return nivel6_4.class;
                return fichas.class;

            default:
                return Niveles.class;
        }
    }

    private boolean alertaObjetivoMostrada(int nivel) {
        String clave = "alert_shown_nivel_" + nivel + "_" + manejadorNiveles.obtenerUsuarioActivoId();
        SharedPreferences prefs = getSharedPreferences(PREFS_ALERTS, Context.MODE_PRIVATE);
        return prefs.getBoolean(clave, false);
    }

    private void marcarAlertaObjetivoMostrada(int nivel) {
        String clave = "alert_shown_nivel_" + nivel + "_" + manejadorNiveles.obtenerUsuarioActivoId();
        SharedPreferences prefs = getSharedPreferences(PREFS_ALERTS, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(clave, true).apply();
    }


    private void mostrarAlertaFelicidades() {
        alerta_ef dialog = alerta_ef.nuevaInstancia(
                "¡Felicidades! 🥳",
                "¡Has completado exitosamente todos los niveles y el examen final! Eres un experto en la Arquitectura de Computadoras.",
                R.drawable.libelula_celebrando,
                null,
                null
        );
        dialog.setCancelable(true);
        dialog.show(getSupportFragmentManager(), "FelicidadesDialog");
    }

    private void verificarYMostrarFelicidades() {
        boolean nivel1 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_1,false);
        boolean nivel2 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_2,false);
        boolean nivel3 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_3,false);
        boolean nivel4 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_4,false);
        boolean nivel5 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_5,false);
        boolean nivel6 = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_6,false);
        boolean examen = manejadorNiveles.obtenerBooleano(CLAVE_EXAMEN,false);

        boolean todosCompletados = nivel1 && nivel2 && nivel3 && nivel4 && nivel5 && nivel6 && examen;

        String claveFelicitadoUsuario = CLAVE_FELICITADO + "_" + manejadorNiveles.obtenerUsuarioActivoId();
        boolean yaFelicitado = manejadorNiveles.obtenerBooleano(claveFelicitadoUsuario, false);

        if (todosCompletados && !yaFelicitado) {
            mostrarAlertaFelicidades();
            manejadorNiveles.guardarBooleano(claveFelicitadoUsuario, true);
        }
    }

    private void actualizarEstadoNiveles() {
        boolean nivel1Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_1,false);
        boolean nivel2Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_2,false);
        boolean nivel3Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_3,false);
        boolean nivel4Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_4,false);
        boolean nivel5Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_5,false);
        boolean nivel6Completado = manejadorNiveles.obtenerBooleano(CLAVE_NIVEL_6,false);
        boolean examenCompletado = manejadorNiveles.obtenerBooleano(CLAVE_EXAMEN,false);

        boolean felicitacion = manejadorNiveles.obtenerBooleano(CLAVE_FELICITADO + "_" + manejadorNiveles.obtenerUsuarioActivoId() ,false);
        if (felicitacion){
            establecerEstado(binding.btnNivel1, true);
            establecerEstado(binding.btnNivel2, true);
            establecerEstado(binding.btnNivel3, true);
            establecerEstado(binding.btnNivel4, true);
            establecerEstado(binding.btnNivel5, true);
            establecerEstado(binding.btnNivel6, true);
            establecerEstado(binding.btnPrueba, true);
        }
        else {
            establecerEstado(binding.btnNivel1, !nivel1Completado);

            establecerEstado(binding.btnNivel2, nivel1Completado && !nivel2Completado);
            establecerEstado(binding.btnNivel3, nivel2Completado && !nivel3Completado);
            establecerEstado(binding.btnNivel4, nivel3Completado && !nivel4Completado);
            establecerEstado(binding.btnNivel5, nivel4Completado && !nivel5Completado);
            establecerEstado(binding.btnNivel6, nivel5Completado && !nivel6Completado);
            establecerEstado(binding.btnPrueba, nivel6Completado && !examenCompletado);
        }

    }

    private void establecerEstado(LinearLayout layout, boolean estaDesbloqueado) {

        if (estaDesbloqueado) {
            layout.setAlpha(1.0f);
            layout.setEnabled(true);
            layout.setClickable(true);
        } else {
            layout.setAlpha(0.5f);
            layout.setEnabled(false);
            layout.setClickable(false);
        }
    }
}