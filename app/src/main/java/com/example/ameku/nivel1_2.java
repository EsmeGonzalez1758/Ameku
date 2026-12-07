package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel12Binding;
import android.annotation.SuppressLint;

public class nivel1_2 extends BaseDrawer {

    private ActivityNivel12Binding binding;
    private ViewFlipper carruselInfoAdicional;
    private RadioGroup indicadorInfoAdicional;

    private final String SUBTEMA_ID = "subtema1_2";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel12Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        carruselInfoAdicional = binding.carruselInfoAdicional;
        indicadorInfoAdicional = binding.indicadorInfoAdicional;


        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel1_2.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        indicadorInfoAdicional.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = 0;
            if (checkedId == R.id.puntoInfo1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoInfo2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoInfo3) {
                paginaNueva = 2;
            } else if (checkedId == R.id.puntoInfo4) {
                paginaNueva = 3;
            } else if (checkedId == R.id.puntoInfo5) {
                paginaNueva = 4;
            }
            cambiarPaginaConAnimacion(carruselInfoAdicional, paginaNueva);
        });

        binding.btncontinuar12.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(nivel1_2.this, rcolumnas.class);
                intent.putExtra("subtemaId", SUBTEMA_ID);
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
            Intent intent = new Intent(nivel1_2.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}