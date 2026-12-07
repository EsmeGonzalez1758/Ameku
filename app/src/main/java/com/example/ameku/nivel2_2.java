package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel22Binding;
import android.annotation.SuppressLint;

public class nivel2_2 extends BaseDrawer {
    private ActivityNivel22Binding binding;
    private final String SUBTEMA_ID = "subtema2_1_1";

    private ViewFlipper carruselComponentes;
    private RadioGroup indicadorComponentes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel22Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        carruselComponentes = binding.carruselComponentes;
        indicadorComponentes = binding.indicadorComponentes;

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel2_2.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }


        indicadorComponentes.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaNueva = 0;
            if (checkedId == R.id.puntoComp1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoComp2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoComp3) {
                paginaNueva = 2;
            } else if (checkedId == R.id.puntoComp4) {
                paginaNueva = 3;
            }
            cambiarPaginaConAnimacion(carruselComponentes, paginaNueva);
        });


        binding.btncontinuar22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(nivel2_2.this, RGrupos.class);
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
            Intent intent = new Intent(nivel2_2.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}
