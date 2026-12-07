package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import com.example.ameku.data.BancoVF;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class V_F extends BaseDrawer {

    TextView textoVF;
    TextView textoTiempo;
    ImageButton botonVerdadero;
    ImageButton botonFalso;

    String[][] preguntas;
    int indicePreguntaActual = 0;
    int respuestasCorrectas = 0;

    private static final long LIMITE_TIEMPO_MS = 10 * 60 * 1000;
    CountDownTimer tiempo;

    private String subtemaOriginal = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        View rootView = getLayoutInflater().inflate(R.layout.activity_vf, null, false);
        inyectarLayoutContenido(rootView);
        establecerVisibilidadBotonAtras(false);

        textoVF = findViewById(R.id.textoVF);
        textoTiempo = findViewById(R.id.txtTiempo);
        botonVerdadero = findViewById(R.id.botonVerdadero);
        botonFalso = findViewById(R.id.botonFalso);

        String subtema = getIntent().getStringExtra("subtema");
        if (subtema == null || subtema.isEmpty()) {
            subtema = "subtema4_3";
        }

        subtemaOriginal = subtema;

        preguntas = BancoVF.getPreguntas(subtema);

        if (preguntas == null || preguntas.length == 0) {
            Toast.makeText(this, "Error: No se cargaron preguntas.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        mezclarPreguntas();
        iniciarCuentaRegresiva();
        mostrarPreguntaActual();
        configurarListeners();
    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


    private void mezclarPreguntas() {
        if (preguntas == null || preguntas.length == 0) return;

        List<String[]> listaPreguntas = new ArrayList<>();
        Collections.addAll(listaPreguntas, preguntas);
        Collections.shuffle(listaPreguntas);
        preguntas = listaPreguntas.toArray(new String[0][]);
    }


    private void iniciarCuentaRegresiva() {

        tiempo = new CountDownTimer(LIMITE_TIEMPO_MS, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int minutos = (int) (millisUntilFinished / 1000) / 60;
                int segundos = (int) (millisUntilFinished / 1000) % 60;


                String tiempoRestante = String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos);


                String textoCompleto = getString(R.string.puedes_ganarle_al_reloj, tiempoRestante);
                textoTiempo.setText(textoCompleto);
            }

            @Override
            public void onFinish() {
                String tiempoCero = getString(R.string.puedes_ganarle_al_reloj, "00:00");
                textoTiempo.setText(tiempoCero);
                mostrarResultados();
            }
        }.start();
    }

    private void mostrarPreguntaActual() {
        if (indicePreguntaActual < preguntas.length) {
            textoVF.setText(preguntas[indicePreguntaActual][0]);

            botonVerdadero.setEnabled(true);
            botonFalso.setEnabled(true);
        } else {
            mostrarResultados();
        }
    }

    private void configurarListeners() {

        botonVerdadero.setOnClickListener(v -> verificarRespuesta("Verdadero"));

        botonFalso.setOnClickListener(v -> verificarRespuesta("Falso"));
    }

    private void verificarRespuesta(String respuestaUsuario) {
        if (indicePreguntaActual >= preguntas.length) return;

        botonVerdadero.setEnabled(false);
        botonFalso.setEnabled(false);

        String respuestaCorrecta = preguntas[indicePreguntaActual][1];

        if (respuestaUsuario.equals(respuestaCorrecta)) {
            respuestasCorrectas++;
        }

        botonVerdadero.postDelayed(() -> {
            indicePreguntaActual++;
            mostrarPreguntaActual();
        }, 300);
    }

    private void mostrarResultados() {
        if (tiempo != null) tiempo.cancel();

        int totalPreguntas = preguntas.length;

        Intent intent = new Intent(V_F.this, resultados.class);

        intent.putExtra("aciertos", respuestasCorrectas);
        intent.putExtra("total", totalPreguntas);

        String claveLimpia = (subtemaOriginal != null) ? subtemaOriginal.trim() : "subtema4_3";

        if (claveLimpia.startsWith("subtema")) {
            claveLimpia = claveLimpia.substring("subtema".length());
        }

        intent.putExtra("currentActivity", "quiz_vf_subtema" + claveLimpia);

        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (tiempo != null) tiempo.cancel();
    }
}