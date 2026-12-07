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
import com.example.ameku.databinding.ActivityNivel23Binding;
import android.annotation.SuppressLint;

public class nivel2_3 extends BaseDrawer {

    private ActivityNivel23Binding binding;
    private final String SUBTEMA_ID = "subtema2_1_2";
    private ViewFlipper carruselInfoAdicional;
    private RadioGroup indicadorInfoAdicional;


    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        binding = ActivityNivel23Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel2_3.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }


        carruselInfoAdicional = binding.carruselInfoAdicional;
        indicadorInfoAdicional = binding.indicadorInfoAdicional;

        indicadorInfoAdicional.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = 0;
            if (checkedId == R.id.puntoInfo1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoInfo2) {
                paginaNueva = 1;
            }
            cambiarPaginaConAnimacion(carruselInfoAdicional, paginaNueva);
        });

        setupBotonExpandible(
                binding.botonExpandibleCache1.getRoot(),
                getString(R.string.cache1),
                getString(R.string.infocache1)
        );

        setupBotonExpandible(
                binding.botonExpandibleCache2.getRoot(),
                getString(R.string.cache2),
                getString(R.string.infocache2)
        );

        setupBotonExpandible(
                binding.botonExpandibleCache3.getRoot(),
                getString(R.string.cache3),
                getString(R.string.infocache3)
        );

        binding.btncontinuar23.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel2_3.this, ComPalabra.class);
                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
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

    private void setupBotonExpandible(View botonView, String titulo, String contenido) {
        if (botonView == null) return;

        TextView tituloBoton = botonView.findViewById(R.id.tituloBoton);
        TextView textoContenido = botonView.findViewById(R.id.textoContenido);
        ImageView iconoFlecha = botonView.findViewById(R.id.iconoFlecha);
        LinearLayout contenidoExpandible = botonView.findViewById(R.id.contenidoExpandible);
        LinearLayout cabeceraBoton = botonView.findViewById(R.id.cabeceraBoton);

        if (tituloBoton == null || textoContenido == null || cabeceraBoton == null || contenidoExpandible == null) return;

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
            Intent intent = new Intent(nivel2_3.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}
