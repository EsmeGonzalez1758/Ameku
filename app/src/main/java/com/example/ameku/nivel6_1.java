package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel61Binding;
import android.annotation.SuppressLint;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

public class nivel6_1 extends BaseDrawer {

    private ActivityNivel61Binding binding;

    private final String SUBTEMA_ID = "subtema6_1";
    private ViewFlipper carrouselImportancia;
    private RadioGroup indicadorImpo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel61Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());
        carrouselImportancia = binding.carrouselImportancia;
        indicadorImpo = binding.indicadorImpo;

        establecerVisibilidadBotonAtras(true);

        ImageView botonAtras = obtenerBotonAtras();
        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel6_1.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar61.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel6_1.this, rcolumnas.class);

                intent.putExtra("subtemaId", SUBTEMA_ID);

                startActivity(intent);
            }
        });

        indicadorImpo.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = 0;
            if (checkedId == R.id.puntoImpo1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoImpo2) {
                paginaNueva = 1;
            }
            cambiarPaginaConAnimacion(carrouselImportancia, paginaNueva);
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
            Intent intent = new Intent(nivel6_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}