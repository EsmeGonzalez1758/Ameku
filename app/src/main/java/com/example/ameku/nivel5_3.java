package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel53Binding;
import android.annotation.SuppressLint;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

public class nivel5_3 extends BaseDrawer {

    private ActivityNivel53Binding binding;

    private final String SUBTEMA_ID = "subtema5_3";
    private ViewFlipper carrouselProc;
    private RadioGroup indicadorProc;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel53Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        carrouselProc = binding.carrouselProc;
        indicadorProc= binding.indicadorProc;

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel5_3.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar53.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel5_3.this, memorama.class);

                intent.putExtra("subtemaId", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorProc.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselProc.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoProce1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoProce2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoProce3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselProc.setInAnimation(this, R.anim.slide_in_right);
                carrouselProc.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselProc.setInAnimation(this, R.anim.slide_in_left);
                carrouselProc.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselProc.setDisplayedChild(paginaNueva);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel5_3.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}