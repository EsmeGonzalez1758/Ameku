package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel63Binding;
import android.annotation.SuppressLint;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

public class nivel6_3 extends BaseDrawer {

    private ActivityNivel63Binding binding;

    private final String SUBTEMA_ID = "subtema6_3";
    private ViewFlipper carrouselCaracteristicas;
    private RadioGroup indicadorCaracteristicas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel63Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        carrouselCaracteristicas = binding.carrouselCaracteristicas;
        indicadorCaracteristicas = binding.indicadorCaracteristicas;

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel6_3.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar63.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel6_3.this, adivinanzas.class);

                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorCaracteristicas.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselCaracteristicas.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoCaracteristica1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoCaracteristica2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoCaracteristica3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselCaracteristicas.setInAnimation(this, R.anim.slide_in_right);
                carrouselCaracteristicas.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselCaracteristicas.setInAnimation(this, R.anim.slide_in_left);
                carrouselCaracteristicas.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselCaracteristicas.setDisplayedChild(paginaNueva);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel6_3.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}