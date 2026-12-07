package com.example.ameku;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel51Binding;

public class nivel5_1 extends BaseDrawer {

    private ActivityNivel51Binding binding;

    private final String SUBTEMA_ID = "subtema5_1";
    private ViewFlipper carrouselmemorica;
    private RadioGroup indicadorMemorica;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel51Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);

        carrouselmemorica = binding.carrouselmemorica;
        indicadorMemorica = binding.indicadorMemorica;

        ImageView botonAtras = obtenerBotonAtras();
        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel5_1.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar51.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel5_1.this, ComPalabra.class);

                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorMemorica.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselmemorica.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntocache1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntocache2) {
                paginaNueva = 1;
            }

            if (paginaNueva > paginaActual) {
                carrouselmemorica.setInAnimation(this, R.anim.slide_in_right);
                carrouselmemorica.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselmemorica.setInAnimation(this, R.anim.slide_in_left);
                carrouselmemorica.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselmemorica.setDisplayedChild(paginaNueva);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel5_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}