package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel52Binding;
import android.annotation.SuppressLint;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

public class nivel5_2 extends BaseDrawer {

    private ActivityNivel52Binding binding;

    private final String SUBTEMA_ID = "subtema5_2";
    private ViewFlipper carrouselTipos;
    private RadioGroup indicadorTipos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel52Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        carrouselTipos = binding.carrouselTipos;
        indicadorTipos= binding.indicadorTipos;

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel5_2.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar52.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel5_2.this, rcolumnas.class);

                intent.putExtra("subtemaId", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorTipos.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselTipos.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoTip1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoTip2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoTip3) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoTip4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carrouselTipos.setInAnimation(this, R.anim.slide_in_right);
                carrouselTipos.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselTipos.setInAnimation(this, R.anim.slide_in_left);
                carrouselTipos.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselTipos.setDisplayedChild(paginaNueva);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel5_2.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}