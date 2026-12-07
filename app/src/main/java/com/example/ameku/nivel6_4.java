package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel64Binding;
import android.annotation.SuppressLint;

public class nivel6_4 extends BaseDrawer {

    private ActivityNivel64Binding binding;

    private final String SUBTEMA_ID = "subtema6_4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel64Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

       establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel6_4.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar64.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel6_4.this, memorama.class);

                intent.putExtra("subtemaId", SUBTEMA_ID);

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
            Intent intent = new Intent(nivel6_4.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}