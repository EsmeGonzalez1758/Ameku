package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.transition.TransitionSet;

import com.example.ameku.databinding.ActivityNivel43Binding;
import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import android.widget.TextView;

public class nivel4_3 extends BaseDrawer {

    private ActivityNivel43Binding binding;

    private final String SUBTEMA_ID = "subtema4_3";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel43Binding.inflate(getLayoutInflater());

       inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel4_3.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar43.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel4_3.this, V_F.class);

                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        setupBotonExpandible(binding.botonExpandible1.getRoot(), "Operaciones",
                "Son los tipos de acciones que el procesador debe realizar, como operaciones aritméticas, lógicas o de control.");

        setupBotonExpandible(binding.botonExpandible2.getRoot(), "Comandos",
                "También conocidos como operandos, son los datos o ubicaciones de memoria sobre los cuales se ejecutan las operaciones. Pueden ser valores directos, direcciones de memoria o registros específicos del procesador.");
    }

    private void setupBotonExpandible(View botonView, String titulo, String contenido) {
        if (botonView == null) return;

        TextView tituloBoton = botonView.findViewById(R.id.tituloBoton);
        TextView textoContenido = botonView.findViewById(R.id.textoContenido);
        ImageView iconoFlecha = botonView.findViewById(R.id.iconoFlecha);
        LinearLayout contenidoExpandible = botonView.findViewById(R.id.contenidoExpandible);
        LinearLayout cabeceraBoton = botonView.findViewById(R.id.cabeceraBoton);

        if (tituloBoton == null || textoContenido == null || cabeceraBoton == null || contenidoExpandible == null) return;

        tituloBoton.setText(titulo);
        textoContenido.setText(contenido);

        cabeceraBoton.setOnClickListener(v -> {
            AutoTransition transition = new AutoTransition();
            transition.setOrdering(TransitionSet.ORDERING_SEQUENTIAL);
            transition.setDuration(200);

            TransitionManager.beginDelayedTransition((ViewGroup) botonView.getParent(), transition);

            if (contenidoExpandible.getVisibility() == View.GONE) {
                contenidoExpandible.setVisibility(View.VISIBLE);
                if (iconoFlecha != null) {
                    iconoFlecha.setImageResource(android.R.drawable.arrow_up_float);
                }
            } else {
                contenidoExpandible.setVisibility(View.GONE);
                if (iconoFlecha != null) {
                    iconoFlecha.setImageResource(android.R.drawable.arrow_down_float);
                }
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel4_3.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}