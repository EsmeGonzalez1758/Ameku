package com.example.ameku;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel41Binding;

public class nivel4_1 extends BaseDrawer {

    private ActivityNivel41Binding binding;

    private final String SUBTEMA_ID = "subtema4_1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel41Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);

        ImageView botonAtras = obtenerBotonAtras();
        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel4_1.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar41.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel4_1.this, adivinanzas.class);
                intent.putExtra("subtema", SUBTEMA_ID);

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
            Intent intent = new Intent(nivel4_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}