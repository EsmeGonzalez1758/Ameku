package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentManager;

import com.bumptech.glide.Glide;

import com.example.ameku.data.BancoExamen;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;


public class examen extends AppCompatActivity implements alerta_ef.AccionDialogo {


    public static final String EXTRA_NIVEL = "EXTRA_NIVEL";
    private TextView textViewPregunta;
    private TextView textViewTiempo;
    private AppCompatButton[] botonesRespuesta = new AppCompatButton[4];


    private String[][] preguntasDelNivel;
    private int indicePreguntaActual = 0;
    private int respuestasCorrectas = 0;
    private int nivelActual = 0;


    private CountDownTimer timer;
    private long limiteTiempoMS;

    private int indiceAlertaActual = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_examen);

        textViewPregunta = findViewById(R.id.textView10);
        textViewTiempo = findViewById(R.id.textView3);


        botonesRespuesta[0] = findViewById(R.id.Respuesta1Examen);
        botonesRespuesta[1] = findViewById(R.id.Respuesta2Examen);
        botonesRespuesta[2] = findViewById(R.id.Respuesta3Examen);
        botonesRespuesta[3] = findViewById(R.id.Respuesta4Examen);


        ImageView imageViewReloj = findViewById(R.id.imageView5);
        Glide.with(this)
                .asGif()
                .load(R.drawable.tiempo)
                .into(imageViewReloj);

        ocultarVistasExamen(true);

        cargarPreguntasYMezclar();

        mostrarAlerta(indiceAlertaActual);
    }

    private void ocultarVistasExamen(boolean ocultar) {
        int visibility = ocultar ? View.INVISIBLE : View.VISIBLE;

        View viewPregunta = findViewById(R.id.viewpregunta);
        if (viewPregunta != null) viewPregunta.setVisibility(visibility);

        View imageTime = findViewById(R.id.imageView5);
        if (imageTime != null) imageTime.setVisibility(visibility);

        if (textViewTiempo != null) {
            textViewTiempo.setVisibility(visibility);
        }

        for (AppCompatButton btn : botonesRespuesta) {
            btn.setVisibility(visibility);
        }
    }

    private void mostrarAlerta(int indice) {
        String titulo = "Comenzar Examen";
        String tiempoStr = (nivelActual == 7) ? "1 hora" : "25 minutos";

        String tipoExamenTexto = (nivelActual == 7) ? "Examen Final" : "Examen del Nivel " + nivelActual;

        String objetivoTema =
                "Estás a punto de abrir el:\n" +
                        tipoExamenTexto +
                        "\n ⏳ Tiempo estimado:" + "\n"+ tiempoStr + "\n" +
                        "✅ Mínimo aprobatorio:\n 70\n" +
                        "Asegúrate de estar preparado antes de comenzar. Una vez iniciado, el tiempo no se podrá pausar.";

        String btnPositivo = "Empezar";
        String btnNegativo = "Regresar";

        alerta_ef alert = alerta_ef.nuevaInstancia(
                titulo,
                objetivoTema,
                R.drawable.libelula_examen,
                btnPositivo,
                btnNegativo
        );
        alert.setCancelable(false);
        alert.setDialogActionListener(this);

        FragmentManager fm = getSupportFragmentManager();
        alert.show(fm, alerta_ef.TAG);
    }


    @Override
    public void botonAvanzar() {
        iniciarExamenReal();
    }

    @Override
    public void botonRegresar() {
        if (nivelActual == 7){
            Intent intent = new Intent(examen.this, Niveles.class);
            startActivity(intent);
            finish();
        } else {
            regresarAFichas();
        }

    }

    private void iniciarExamenReal() {
        ocultarVistasExamen(false);
        configurarListeners();
        iniciarCuentaRegresiva();
        mostrarPreguntaActual();
    }

    private void regresarAFichas() {

        Intent intent = new Intent(examen.this, fichas.class);

        intent.putExtra(fichas.EXTRA_NIVEL, nivelActual);

        startActivity(intent);

        finish();
    }

    private void cargarPreguntasYMezclar() {
        Intent intent = getIntent();
        this.nivelActual = intent.getIntExtra(EXTRA_NIVEL, 0);

        if (this.nivelActual == 7) {
            preguntasDelNivel = BancoExamen.getPreguntas("examen_final");
            limiteTiempoMS = 60 * 60 * 1000;
        } else if (this.nivelActual >= 1 && this.nivelActual <= 6) {
            String nivelStr= "nivel" + nivelActual;
            preguntasDelNivel = BancoExamen.getPreguntas(nivelStr);
            limiteTiempoMS  = 25 * 60 * 1000;
        } else {
            preguntasDelNivel = new String[0][0];
            limiteTiempoMS = 0;

            Intent errorIntent = new Intent(examen.this, Niveles.class);
            startActivity(errorIntent);
            finish();
            return;
        }

        if (preguntasDelNivel.length > 0) {
            List<String[]> listaPreguntas = new ArrayList<>(Arrays.asList(preguntasDelNivel));
            Collections.shuffle(listaPreguntas);
            preguntasDelNivel = listaPreguntas.toArray(new String[0][]);
        }
    }

    private void iniciarCuentaRegresiva() {
        if (textViewTiempo == null || limiteTiempoMS <= 0) return;

        timer = new CountDownTimer(limiteTiempoMS, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {

                long totalSegundos = millisUntilFinished / 1000;
                long horas = totalSegundos / 3600;
                long minutos = (totalSegundos % 3600) / 60;
                long segundos = totalSegundos % 60;

                String tiempoRestante;


                if (horas > 0 || limiteTiempoMS > 3600000) {
                    tiempoRestante = String.format(Locale.getDefault(), "%01d:%02d:%02d", horas, minutos, segundos);
                } else {

                    tiempoRestante = String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos);
                }

                textViewTiempo.setText(tiempoRestante);
            }

            @Override
            public void onFinish() {

                if (nivelActual == 7) {
                    textViewTiempo.setText("00:00:00");
                } else {
                    textViewTiempo.setText("00:00");
                }

                finalizarExamen();
            }
        }.start();
    }

    private void mostrarPreguntaActual() {
        if (indicePreguntaActual < preguntasDelNivel.length) {
            String[] preguntaData = preguntasDelNivel[indicePreguntaActual];


            textViewPregunta.setText(preguntaData[0]);

            List<String> opciones = obtenerOpcionesMezcladas(preguntaData);

            for (int i = 0; i < 4; i++) {
                botonesRespuesta[i].setText(opciones.get(i));
                botonesRespuesta[i].setBackgroundTintList(ContextCompat.getColorStateList(this, android.R.color.white));
                botonesRespuesta[i].setEnabled(true);
            }
        } else {
            finalizarExamen();
        }
    }

    private List<String> obtenerOpcionesMezcladas(String[] preguntaData) {
        List<String> opciones = new ArrayList<>(Arrays.asList(
                preguntaData[1], preguntaData[2], preguntaData[3], preguntaData[4]
        ));
        Collections.shuffle(opciones);
        return opciones;
    }

    private void configurarListeners() {
        View.OnClickListener listener = v -> {
            for (AppCompatButton btn : botonesRespuesta) {
                btn.setEnabled(false);
            }

            AppCompatButton botonSeleccionado = (AppCompatButton) v;

            botonSeleccionado.setBackgroundTintList(ContextCompat.getColorStateList(this, R.color.azulc));

            String respuestaUsuario = botonSeleccionado.getText().toString();
            String respuestaCorrecta = preguntasDelNivel[indicePreguntaActual][5];

            if (respuestaUsuario.equalsIgnoreCase(respuestaCorrecta)) {
                respuestasCorrectas++;
            }

            botonSeleccionado.postDelayed(() -> {
                indicePreguntaActual++;
                mostrarPreguntaActual();
            }, 500);
        };

        for (AppCompatButton boton : botonesRespuesta) {
            boton.setOnClickListener(listener);
        }
    }

    private void finalizarExamen() {
        if (timer != null) timer.cancel();

        int totalPreguntas = preguntasDelNivel.length;

        Intent intentResultados = new Intent(examen.this, resultados.class);

        intentResultados.putExtra("aciertos", respuestasCorrectas);
        intentResultados.putExtra("total", totalPreguntas);
        intentResultados.putExtra(EXTRA_NIVEL, nivelActual);

        startActivity(intentResultados);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) timer.cancel();
    }
}