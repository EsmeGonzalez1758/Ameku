package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel42Binding;
import android.annotation.SuppressLint;

public class nivel4_2 extends BaseDrawer {

    private ActivityNivel42Binding binding;

    private final String SUBTEMA_ID = "subtema4_2";

    private ViewFlipper carruselDirectivas;
    private RadioGroup indicadorDirectivas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel42Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        carruselDirectivas = binding.carruselDirectivas;
        indicadorDirectivas = binding.indicadorDirectivas;

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel4_2.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        indicadorDirectivas.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = 0;
            if (checkedId == R.id.puntoDirectiva1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoDirectiva2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoDirectiva3) {
                paginaNueva = 2;
            }
            else if (checkedId == R.id.puntoDirectiva4) {
                paginaNueva = 3;
            }
            cambiarPaginaConAnimacion(carruselDirectivas, paginaNueva);
        });

        binding.btncontinuar42.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(nivel4_2.this, nivel4_2_1.class);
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

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel4_2.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}