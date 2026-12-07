package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel31Binding;
import android.annotation.SuppressLint;

public class nivel3_1 extends BaseDrawer {

    private ActivityNivel31Binding binding;
    private final String SUBTEMA_ID = "subtema3_1";
    private ViewFlipper carruselInfoAdicional;
    private RadioGroup indicadorInfoAdicional;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel31Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        carruselInfoAdicional = binding.carruselInfoAdicional;
        indicadorInfoAdicional = binding.indicadorInfoAdicional;

        establecerVisibilidadBotonAtras(true);

        ImageView botonAtras = obtenerBotonAtras();
        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel3_1.this, Niveles.class);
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
            }
            cambiarPaginaConAnimacion(carruselInfoAdicional, paginaNueva);
        });

        binding.btncontinuar31.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel3_1.this, ComPalabra.class);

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

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel3_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}