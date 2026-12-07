package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel112Binding;
import android.annotation.SuppressLint;

public class nivel1_1_2 extends BaseDrawer {

    private ActivityNivel112Binding binding;
    private final String SUBTEMA_ID = "subtema1_1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityNivel112Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        setupNavigationAndContinue();

        setupCarrusel(binding.carruselInfoAdicional, binding.indicadorInfoAdicional, 5,
                new int[]{R.id.puntoInfo1, R.id.puntoInfo2, R.id.puntoInfo3, R.id.puntoInfo4, R.id.puntoInfo5});

        setupCarrusel(binding.segundocarrucel, binding.semiconductora, 4,
                new int[]{R.id.semiconductora1, R.id.semiconductora2, R.id.semiconductora3, R.id.semiconductora4});

        setupCarrusel(binding.tercerCarrucel, binding.indicadorMicroprocesadorl, 3,
                new int[]{R.id.microprocesador1, R.id.microprocesador2, R.id.microprocesador3});

        setupAllBotonesExpandibles();
    }

    private void setupNavigationAndContinue() {
        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel1_1_2.this, nivel1_1.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar112.setOnClickListener(v -> {
            Intent intent = new Intent(nivel1_1_2.this, ComPalabra.class);
            intent.putExtra("subtema", SUBTEMA_ID);
            startActivity(intent);
        });
    }

    private void setupCarrusel(ViewFlipper flipper, RadioGroup radioGroup, int totalPaginas, final int[] radioIds) {
        if (flipper == null || radioGroup == null || radioIds.length != totalPaginas) return;

        radioGroup.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = -1;

            for (int i = 0; i < radioIds.length; i++) {
                if (checkedId == radioIds[i]) {
                    paginaNueva = i;
                    break;
                }
            }

            if (paginaNueva != -1) {
                cambiarPaginaConAnimacion(flipper, paginaNueva);
            }
        });
    }

    private void cambiarPaginaConAnimacion(ViewFlipper flipper, int paginaNueva) {
        int paginaActual = flipper.getDisplayedChild();
        if (paginaActual == paginaNueva) {
            return;
        }

        if (paginaNueva > paginaActual) {
            flipper.setInAnimation(this, R.anim.slide_in_right);
            flipper.setOutAnimation(this, R.anim.slide_out_left);
        } else {
            flipper.setInAnimation(this, R.anim.slide_in_left);
            flipper.setOutAnimation(this, R.anim.slide_out_right);
        }
        flipper.setDisplayedChild(paginaNueva);
    }


    private void setupAllBotonesExpandibles() {
        setupBotonExpandible(findViewById(R.id.botonExpandible1), "Almacén de datos",
                "Proporcionado por las celdas de memoria.");

        setupBotonExpandible(findViewById(R.id.botonExpandible2), "Procesamiento de datos",
                "Proporcionado por las puertas.");

        setupBotonExpandible(findViewById(R.id.botonExpandible3), "Transferencia de datos",
                "Los caminos entre componentes se usan para llevar datos de memoria a memoria y de memoria, a treves de las puertas, a memoria.");

        setupBotonExpandible(findViewById(R.id.botonExpandible4), "Control",
                "Los caminos entre componentes pueden llevar las señales de control.");

        setupBotonExpandible(findViewById(R.id.botonExpandible5), "Conjunto de instrucciones similar o idéntico:",
                "El computador más bajo de la familia tiene un conjunto de instrucciones que es un subconjunto del computador más alto de la familia.");

        setupBotonExpandible(findViewById(R.id.botonExpandible6), "Sistemas operativos similares o idénticos:",
                "En algunos casos, se añaden características complementarias a los miembros más altos.");

        setupBotonExpandible(findViewById(R.id.botonExpandible7), "Sistemas operativos similares o idénticos:",
                "En algunos casos, se añaden características complementarias a los miembros más altos.");

        setupBotonExpandible(findViewById(R.id.botonExpandible8), "Velocidad creciente:",
                "La velocidad aumenta conforme los miembros.");

        setupBotonExpandible(findViewById(R.id.botonExpandible9), "Número creciente de puertos de E/S: ",
                "Conforme se va desde lo más bajo a lo más alto de la familia.");

        setupBotonExpandible(findViewById(R.id.botonExpandible10), "Tamaño de memoria creciente:",
                "Se va de lo más bajo a lo más alto de la familia.");
    }

    private void setupBotonExpandible(View botonView, String titulo, String contenido) {
        if (botonView == null) return;
        TextView tituloBoton = botonView.findViewById(R.id.tituloBoton);
        TextView textoContenido = botonView.findViewById(R.id.textoContenido);
        ImageView iconoFlecha = botonView.findViewById(R.id.iconoFlecha);
        LinearLayout contenidoExpandible = botonView.findViewById(R.id.contenidoExpandible);
        LinearLayout cabeceraBoton = botonView.findViewById(R.id.cabeceraBoton);

        if (tituloBoton == null || textoContenido == null || cabeceraBoton == null) return;
        tituloBoton.setText(titulo);
        textoContenido.setText(contenido);
        cabeceraBoton.setOnClickListener(v -> {
            TransitionManager.beginDelayedTransition((ViewGroup) botonView.getParent(), new AutoTransition());

            if (contenidoExpandible.getVisibility() == View.GONE) {
                contenidoExpandible.setVisibility(View.VISIBLE);
                if (iconoFlecha != null) {
                    iconoFlecha.setImageResource(android.R.drawable.arrow_up_float);
                }

            } else {
                contenidoExpandible.setVisibility(View.GONE);
                if (iconoFlecha != null) {
                    iconoFlecha.setImageResource(android.R.drawable.arrow_down_float);
                }
            }
        });
    }


    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel1_1_2.this, nivel1_1.class);
            startActivity(intent);
            finish();
        }
    }
}