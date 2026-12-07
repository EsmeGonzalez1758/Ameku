package com.example.ameku;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import android.widget.Toast;
import com.example.ameku.data.BancoPreguntasGrupos;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class RGrupos extends BaseDrawer {

    private static final long LIMITE_TIEMPO_MS = 8 * 60 * 1000;
    private CountDownTimer timer;
    private TextView textViewTiempo;
    private TextView textEncontrar;
    private Button buttonPalabra;
    private Button buttonSiguiente;
    private List<ImageView> imageViews;
    private List<BancoPreguntasGrupos.Grupo> grupos;
    private int grupoActualIndex = 0;
    private int aciertosTotales = 0;
    private int totalRespuestasCorrectas = 0;
    private String subtemaIdOriginal = null;
    private List<Boolean> imagenesSeleccionadas;
    private static final int COLOR_SELECCIONADO_AZUL = Color.parseColor("#42A5F5");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View rootView = getLayoutInflater().inflate(R.layout.activity_rgrupos, null, false);
        inyectarLayoutContenido(rootView);

        establecerVisibilidadBotonAtras(false);

        inicializarVistas();

        String subtemaId = getIntent().getStringExtra("subtemaId");

        if (subtemaId != null && !subtemaId.isEmpty()) {
            this.subtemaIdOriginal = subtemaId;

            grupos = BancoPreguntasGrupos.getGruposPorSubtema(subtemaId);
        } else {
            grupos = new ArrayList<>();
            Toast.makeText(this, "Error: Subtema no especificado.", Toast.LENGTH_LONG).show();
        }

        if (!grupos.isEmpty()) {
            for (BancoPreguntasGrupos.Grupo grupo : grupos) {
                totalRespuestasCorrectas += grupo.indicesCorrectosOriginales.size();
            }

            configurarListeners();
            iniciarCuentaRegresiva();
            cargarGrupoActual();
        } else {
            Toast.makeText(this, "No se encontraron categorías para este subtema.", Toast.LENGTH_LONG).show();
            finish();
        }
    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    private void inicializarVistas() {
        textViewTiempo = findViewById(R.id.textView3);
        textEncontrar = findViewById(R.id.text_encontrar);
        buttonPalabra = findViewById(R.id.button_palabra);
        buttonSiguiente = findViewById(R.id.button1);

        imageViews = new ArrayList<>();
        imageViews.add(findViewById(R.id.imagen1));
        imageViews.add(findViewById(R.id.imagen2));
        imageViews.add(findViewById(R.id.imagen3));
        imageViews.add(findViewById(R.id.imagen4));
        imageViews.add(findViewById(R.id.imagen5));
        imageViews.add(findViewById(R.id.imagen6));
        imageViews.add(findViewById(R.id.imagen7));
        imageViews.add(findViewById(R.id.imagen8));
        imageViews.add(findViewById(R.id.imagen9));
    }

    private void configurarListeners() {
        for (int i = 0; i < imageViews.size(); i++) {
            final int index = i;
            imageViews.get(i).setOnClickListener(v -> toggleSeleccion((ImageView) v, index));
        }
        buttonSiguiente.setOnClickListener(v -> validarYPasarAlSiguiente());
    }

    private void iniciarCuentaRegresiva() {
        timer = new CountDownTimer(LIMITE_TIEMPO_MS, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                int minutos = (int) (millisUntilFinished / 1000) / 60;
                int segundos = (int) (millisUntilFinished / 1000) % 60;
                String tiempoRestante = String.format(Locale.getDefault(), "%02d:%02d", minutos, segundos);

                String textoCompleto = getString(R.string.puedes_ganarle_al_reloj, tiempoRestante);
                textViewTiempo.setText(textoCompleto);
            }

            @Override
            public void onFinish() {
                mostrarResultados();
            }
        }.start();
    }

    private void cargarGrupoActual() {
        if (grupoActualIndex < grupos.size()) {
            BancoPreguntasGrupos.Grupo grupo = grupos.get(grupoActualIndex);

            buttonPalabra.setText(grupo.nombreCategoria);
            textEncontrar.setText("Selecciona las imágenes que corresponden a la categoría:");

            for (int i = 0; i < imageViews.size(); i++) {
                imageViews.get(i).setImageResource(grupo.imagenesOriginales.get(i));
                imageViews.get(i).clearColorFilter();
            }

            imagenesSeleccionadas = new ArrayList<>();
            for (int i = 0; i < 9; i++) {
                imagenesSeleccionadas.add(false);
            }

            if (grupoActualIndex == grupos.size() - 1) {
                buttonSiguiente.setText("ENVIAR");
            } else {
                buttonSiguiente.setText(getString(R.string.continuar));
            }

        } else {
            mostrarResultados();
        }
    }

    private void toggleSeleccion(ImageView imageView, int index) {
        boolean isSelected = imagenesSeleccionadas.get(index);

        if (isSelected) {
            imageView.clearColorFilter();
            imagenesSeleccionadas.set(index, false);
        } else {
            imageView.setColorFilter(COLOR_SELECCIONADO_AZUL, PorterDuff.Mode.SRC_ATOP);
            imagenesSeleccionadas.set(index, true);
        }
    }

    private void validarYPasarAlSiguiente() {
        BancoPreguntasGrupos.Grupo grupo = grupos.get(grupoActualIndex);
        int aciertosEnGrupo = 0;

        for (int i = 0; i < 9; i++) {
            boolean estaSeleccionada = imagenesSeleccionadas.get(i);

            boolean esCorrecta = grupo.indicesCorrectosOriginales.contains(i);

            if (estaSeleccionada && esCorrecta) {
                aciertosEnGrupo++;
            }
        }
        aciertosTotales += aciertosEnGrupo;
        grupoActualIndex++;

        if (grupoActualIndex < grupos.size()) {
            cargarGrupoActual();
        } else {
            mostrarResultados();
        }
    }

    private void mostrarResultados() {
        if (timer != null) timer.cancel();

        Intent intent = new Intent(RGrupos.this, resultados.class);

        intent.putExtra("aciertos", aciertosTotales);
        intent.putExtra("total", totalRespuestasCorrectas);

        if (subtemaIdOriginal != null) {
            intent.putExtra("currentActivity", "rgrupos_" + subtemaIdOriginal);
        } else {
            intent.putExtra("currentActivity", "rgrupos_unknown");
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