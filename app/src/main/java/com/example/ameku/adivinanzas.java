package com.example.ameku;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.GravityCompat;
import com.example.ameku.data.BancoPreguntas;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class adivinanzas extends BaseDrawer {

    TextView textViewPregunta;
    TextView textoTiempoRestante;
    AppCompatButton btn1, btn2, btn3, btn4;

    String[][] preguntas;
    int preguntaActual = 0;
    int respuestasCorrectas = 0;

    private static final long LIMITE_TIEMPO_MS = 10 * 60 * 1000;
    CountDownTimer timer;

    private String subtemaActual;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        View rootLayout = getLayoutInflater().inflate(R.layout.activity_adivinanzas, null);
        inyectarLayoutContenido(rootLayout);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        establecerVisibilidadBotonAtras(false);


        textViewPregunta = rootLayout.findViewById(R.id.textView16);
        textoTiempoRestante = rootLayout.findViewById(R.id.textView3);
        btn1 = rootLayout.findViewById(R.id.radivinanza1);
        btn2 = rootLayout.findViewById(R.id.radivinanza2);
        btn3 = rootLayout.findViewById(R.id.radivinanza3);
        btn4 = rootLayout.findViewById(R.id.radivinanza4);

        textViewPregunta.setTextColor(Color.BLACK);

        String subtema = getIntent().getStringExtra("subtema");
        if (subtema == null) {
            subtema = "";
        }
        subtemaActual = subtema;

        preguntas = BancoPreguntas.getPreguntas(subtema);
        mezclarPreguntas();


        iniciarCuentaRegresiva();
        mostrarPregunta();
        configurarListeners();
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {

        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);

        }
    }


    private void mezclarPreguntas() {
        if (preguntas == null || preguntas.length == 0) return;

        List<String[]> listaPreguntas = new ArrayList<>();
        Collections.addAll(listaPreguntas, preguntas);
        Collections.shuffle(listaPreguntas);
        preguntas = listaPreguntas.toArray(new String[0][]);
    }

    private String[][] mezclarOpciones(String[][] preguntasOriginal) {
        for (String[] pregunta : preguntasOriginal) {
            List<String> opciones = new ArrayList<>();
            opciones.add(pregunta[1]);
            opciones.add(pregunta[2]);
            opciones.add(pregunta[3]);
            opciones.add(pregunta[4]);

            Collections.shuffle(opciones);

            pregunta[1] = opciones.get(0);
            pregunta[2] = opciones.get(1);
            pregunta[3] = opciones.get(2);
            pregunta[4] = opciones.get(3);
        }
        return preguntasOriginal;
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) return "";
        return texto.substring(0,1).toUpperCase() + texto.substring(1).toLowerCase();
    }

    private void iniciarCuentaRegresiva() {
        timer = new CountDownTimer(LIMITE_TIEMPO_MS, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int minutos = (int) (millisUntilFinished / 1000) / 60;
                int segundos = (int) (millisUntilFinished / 1000) % 60;

                String tiempoRestante = String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos);

                String textoCompleto = getString(R.string.puedes_ganarle_al_reloj, tiempoRestante);
                textoTiempoRestante.setText(textoCompleto);
            }

            @Override
            public void onFinish() {
                String tiempoCero = getString(R.string.puedes_ganarle_al_reloj, "00:00");
                textoTiempoRestante.setText(tiempoCero);
                mostrarResultados();
            }
        }.start();
    }

    private void mostrarPregunta() {
        if (preguntaActual < preguntas.length) {
            preguntas = mezclarOpciones(preguntas);

            btn1.setSelected(false);
            btn2.setSelected(false);
            btn3.setSelected(false);
            btn4.setSelected(false);

            textViewPregunta.setText(preguntas[preguntaActual][0]);

            btn1.setText(preguntas[preguntaActual][1]);
            btn2.setText(preguntas[preguntaActual][2]);
            btn3.setText(preguntas[preguntaActual][3]);
            btn4.setText(preguntas[preguntaActual][4]);
        } else {
            mostrarResultados();
        }
    }

    private void configurarListeners() {
        View.OnClickListener listener = v -> {
            AppCompatButton boton = (AppCompatButton) v;

            btn1.setSelected(false);
            btn2.setSelected(false);
            btn3.setSelected(false);
            btn4.setSelected(false);

            boton.setSelected(true);

            String seleccionada = boton.getText().toString();
            String correcta = preguntas[preguntaActual][5];

            if (seleccionada.equalsIgnoreCase(correcta.trim())) {
                respuestasCorrectas++;
            }

            boton.postDelayed(() -> {
                preguntaActual++;
                mostrarPregunta();
            }, 300);
        };

        btn1.setOnClickListener(listener);
        btn2.setOnClickListener(listener);
        btn3.setOnClickListener(listener);
        btn4.setOnClickListener(listener);
    }

    private void mostrarResultados() {
        if (timer != null) timer.cancel();

        int totalPreguntas = preguntas.length;

        Intent intent = new Intent(adivinanzas.this, resultados.class);

        intent.putExtra("aciertos", respuestasCorrectas);
        intent.putExtra("total", totalPreguntas);

        String subtemaRecibido = subtemaActual;

        if (subtemaRecibido != null) {
            String claveLimpia = subtemaRecibido.trim();

            if (claveLimpia.startsWith("subtema")) {
                claveLimpia = claveLimpia.substring("subtema".length());
            }

            intent.putExtra("currentActivity", "adivinanzas_subtema" + claveLimpia);

        } else {
            intent.putExtra("currentActivity", "adivinanzas_default");
        }

        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) timer.cancel();
    }
}