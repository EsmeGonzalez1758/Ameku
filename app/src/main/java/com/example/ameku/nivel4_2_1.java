package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel421Binding;
import android.annotation.SuppressLint;

public class nivel4_2_1 extends BaseDrawer {

    private ActivityNivel421Binding binding;

    private ViewFlipper carruselPasos;
    private RadioGroup indicadorPasos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel421Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        carruselPasos = binding.carruselPasos;
        indicadorPasos = binding.indicadorPasos;


        establecerVisibilidadBotonAtras(false);


        indicadorPasos.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaActual = carruselPasos.getDisplayedChild();
            int paginaNueva = 0;

            if (checkedId == R.id.puntoPaso1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoPaso2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoPaso3) {
                paginaNueva = 2;
            }else if (checkedId == R.id.puntoPaso4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carruselPasos.setInAnimation(this, R.anim.slide_in_right);
                carruselPasos.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carruselPasos.setInAnimation(this, R.anim.slide_in_left);
                carruselPasos.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carruselPasos.setDisplayedChild(paginaNueva);
            }
        });


        binding.btncontinuar421.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(nivel4_2_1.this, nivel4_2_2.class);
                startActivity(intent);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {

            super.onBackPressed();
        }
    }
}