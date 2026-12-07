package com.example.ameku;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.text.Html;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import com.example.ameku.data.BancoRelaciones;
import com.example.ameku.data.EsqueletoRelacion;
import java.util.*;

public class rcolumnas extends BaseDrawer {
    private TextView textViewTimer;
    private final List<Button> btnIzq = new ArrayList<>();
    private final List<Button> btnDer = new ArrayList<>();
    private final Map<Button, String> paresTextoCorrecto = new HashMap<>();
    private final Map<Button, Button> respuestasUsuario = new HashMap<>();
    private final Map<Button, Integer> colorPorBotonDerecho = new HashMap<>();
    private Button seleccionadoIzq, seleccionadoDer;
    private CountDownTimer timer;
    private final int TIEMPO_TOTAL = 10 * 60 * 1000;
    private final int[] colores = {
            Color.parseColor("#FF5722"),
            Color.parseColor("#4CAF50"),
            Color.parseColor("#9C27B0"),
            Color.parseColor("#FFEB3B"),
            Color.parseColor("#E91E63"),
            Color.parseColor("#FF9800"),
            Color.parseColor("#CDDC39"),
            Color.parseColor("#F44336"),
            Color.parseColor("#673AB7"),
            Color.parseColor("#795548")
    };
    private final int COLOR_SELECCION_TEMPORAL = Color.parseColor("#FFA07A");
    private final int COLOR_DEFAULT_FONDO = Color.WHITE;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        View rootView = getLayoutInflater().inflate(R.layout.activity_rcolumnas, null, false);
        inyectarLayoutContenido(rootView);

        establecerVisibilidadBotonAtras(false);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        textViewTimer = findViewById(R.id.textViewTimer);

        String subtemaId = getIntent().getStringExtra("subtemaId");
        List<EsqueletoRelacion> relaciones = BancoRelaciones.obtenerRelaciones(subtemaId);

        inicializarBotones();
        asignarContenido(relaciones);
        iniciarTimer();

        findViewById(R.id.button_continuar).setOnClickListener(v -> irAResultados());
    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


    @SuppressWarnings("DiscouragedApi")
    private void inicializarBotones() {
        for (int i = 1; i <= 10; i++) {
            btnIzq.add(findViewById(getResources().getIdentifier("columna1_" + i, "id", getPackageName())));
            btnDer.add(findViewById(getResources().getIdentifier("columna2_" + i, "id", getPackageName())));
        }
    }

    private void asignarContenido(List<EsqueletoRelacion> listaOriginal) {
        List<EsqueletoRelacion> definiciones = new ArrayList<>(listaOriginal);
        List<EsqueletoRelacion> conceptos = new ArrayList<>(listaOriginal);
        Collections.shuffle(definiciones);
        Collections.shuffle(conceptos);

        for (int i = 0; i < 10; i++) {
            Button izq = btnIzq.get(i);
            Button der = btnDer.get(i);

            String defTexto = formatearTexto(definiciones.get(i).getDefinicion());
            String conTexto = formatearTexto(conceptos.get(i).getConcepto());

            izq.setText(defTexto);

            String conceptoFormateado = "<b>" + conTexto + "</b>";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                der.setText(Html.fromHtml(conceptoFormateado, Html.FROM_HTML_MODE_COMPACT));
            } else {
                der.setText(Html.fromHtml(conceptoFormateado));
            }
            resetearColor(izq);
            resetearColor(der);
            izq.setTextColor(Color.BLACK);
            der.setTextColor(Color.BLACK);

            izq.setOnClickListener(v -> seleccionarIzquierda(izq));
            der.setOnClickListener(v -> seleccionarDerecha(der));
        }

        for (EsqueletoRelacion par : listaOriginal) {
            String definicionBuscada = formatearTexto(par.getDefinicion());
            Button bIzq = null;
            for(Button b : btnIzq) {
                if (formatearTexto(b.getText().toString()).equals(definicionBuscada)) {
                    bIzq = b;
                    break;
                }
            }
            if (bIzq != null) {
                paresTextoCorrecto.put(bIzq, formatearTexto(par.getConcepto()));
            }
        }
    }

    private String formatearTexto(String texto) {
        if (texto == null || texto.isEmpty()) return "";
        texto = texto.replaceAll("<.*?>", "");
        texto = texto.trim();
        return texto;
    }

    private void resetearColor(Button b) {
        b.setBackgroundResource(R.drawable.boton_borde_azul);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            b.setBackgroundTintList(null);
        } else {
            b.getBackground().clearColorFilter();
        }
    }

    private void aplicarColorSolido(Button b, int color) {
        b.setBackgroundResource(R.drawable.boton_borde_azul);
        b.setBackgroundTintList(ColorStateList.valueOf(color));
    }
    private Button findPairedButtonRight(Button leftButton) {
        for (Map.Entry<Button, Button> entry : respuestasUsuario.entrySet()) {
            if (entry.getValue().equals(leftButton)) {
                return entry.getKey();
            }
        }
        return null;
    }

    private Button findPairedButtonLeft(Button rightButton) {
        return respuestasUsuario.get(rightButton);
    }


    private void desvincularPar(Button bDer) {
        Button bIzqEmparejado = findPairedButtonLeft(bDer);

        if (bIzqEmparejado != null) {
            resetearColor(bIzqEmparejado);
            respuestasUsuario.remove(bDer);
            colorPorBotonDerecho.remove(bDer);
        }
        resetearColor(bDer);
    }


    private void seleccionarIzquierda(Button b) {
        if (!b.isEnabled()) return;

        if (seleccionadoIzq != null && seleccionadoIzq != b) {
            Button pairedDer = findPairedButtonRight(seleccionadoIzq);
            if (pairedDer != null) {
                aplicarColorSolido(seleccionadoIzq, colorPorBotonDerecho.get(pairedDer));
            } else {
                resetearColor(seleccionadoIzq);
            }
        }

        if (seleccionadoIzq == b) {
            Button pairedDer = findPairedButtonRight(b);
            if (pairedDer != null) {
                desvincularPar(pairedDer);
            } else {
                resetearColor(b);
            }
            seleccionadoIzq = null;
            return;
        }


        Button parDerAnterior = findPairedButtonRight(b);
        if (parDerAnterior != null) {
            desvincularPar(parDerAnterior);
        }

        seleccionadoIzq = b;
        aplicarColorSolido(b, COLOR_SELECCION_TEMPORAL);

        registrarPar();
    }

    private void seleccionarDerecha(Button b) {
        if (!b.isEnabled()) return;

        if (seleccionadoDer != null && seleccionadoDer != b) {
            Integer assignedColor = colorPorBotonDerecho.get(seleccionadoDer);
            if (assignedColor != null) {
                aplicarColorSolido(seleccionadoDer, assignedColor);
            } else {
                resetearColor(seleccionadoDer);
            }
        }

        if (seleccionadoDer == b) {
            desvincularPar(b);
            seleccionadoDer = null;
            return;
        }

        if (respuestasUsuario.containsKey(b)) {
            desvincularPar(b);
        }

        seleccionadoDer = b;
        aplicarColorSolido(b, COLOR_SELECCION_TEMPORAL);

        registrarPar();
    }


    private void registrarPar() {
        if (seleccionadoIzq != null && seleccionadoDer != null) {

            final Button bIzq = seleccionadoIzq;
            final Button bDer = seleccionadoDer;

            Integer colorExistente = colorPorBotonDerecho.get(bDer);
            int colorFinal;

            if (colorExistente == null) {
                colorFinal = colores[colorPorBotonDerecho.size() % colores.length];
            } else {
                colorFinal = colorExistente;
            }

            respuestasUsuario.put(bDer, bIzq);
            colorPorBotonDerecho.put(bDer, colorFinal);

            new Handler().postDelayed(() -> {
                aplicarColorSolido(bIzq, colorFinal);
                aplicarColorSolido(bDer, colorFinal);
            }, 50);

            seleccionadoIzq = null;
            seleccionadoDer = null;
        }
    }

    private void iniciarTimer() {
        timer = new CountDownTimer(TIEMPO_TOTAL, 1000) {
            @Override
            public void onTick(long ms) {
                int min = (int) (ms / 1000) / 60;
                int seg = (int) (ms / 1000) % 60;
                String tiempoFormateado = String.format(Locale.getDefault(), "%02d:%02d", min, seg);

                textViewTimer.setText(getString(R.string.puedes_ganarle_al_reloj, tiempoFormateado));
            }

            @Override
            public void onFinish() {
                irAResultados();
            }
        }.start();
    }

    private void irAResultados() {
        if (timer != null) timer.cancel();

        int aciertosFinales = 0;
        int totalPreguntas = 10;

        for (Map.Entry<Button, Button> entry : respuestasUsuario.entrySet()) {
            Button botonDerechoSeleccionado = entry.getKey();
            Button botonIzquierdoSeleccionado = entry.getValue();

            String conceptoSeleccionadoTexto = formatearTexto(botonDerechoSeleccionado.getText().toString());
            String conceptoEsperado = paresTextoCorrecto.get(botonIzquierdoSeleccionado);

            if (conceptoEsperado != null && conceptoEsperado.equals(conceptoSeleccionadoTexto)) {
                aciertosFinales++;
            }
        }

        Intent intent = new Intent(this, resultados.class);
        intent.putExtra("aciertos", aciertosFinales);
        intent.putExtra("total", totalPreguntas);

        String subtemaId = getIntent().getStringExtra("subtemaId");

        if (subtemaId != null) {
            String claveLimpia = subtemaId.trim();

            if (!claveLimpia.startsWith("subtema")) {
                claveLimpia = "subtema" + claveLimpia;
            }

            intent.putExtra("currentActivity", "rcolumnas_" + claveLimpia);
        } else {
            intent.putExtra("currentActivity", "rcolumnas_default");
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