package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel21Binding;
import android.annotation.SuppressLint;

public class nivel2_1 extends BaseDrawer {

    private ActivityNivel21Binding binding;
    private final String SUBTEMA_ID = "subtema2_1";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel21Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel2_1.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        setupBotonExpandible(binding.botonExpandible1T2.getRoot(), "Paralelismo",
                "Mejora el desempeño realizando paralelamente varias etapas del ciclo al mismo tiempo. Un ciclo de instrucción está formado por uno o más ciclos máquina.");

        setupBotonExpandible(binding.botonExpandible2T2.getRoot(), "Ventajas",
                "El tamaño de las instrucciones no está relacionado con el de los datos. El tiempo de acceso de las instrucciones puede suponerse con el de los datos, logrando una mayor velocidad en cada operación.");

        setupBotonExpandible(binding.botonExpandible3T2.getRoot(), "Desventajas",
                "El hardware no puede manejar la combinación de las instrucciones del mismo ciclo, esto es llamado como riego estructural.");

        setupBotonExpandible(binding.botonExpandible41T2.getRoot(), "Dependencias",
                "Las instrucciones dependen de los resultados de otra instrucción previa, esto es llamado como riego de datos.");

        binding.btncontinuar21.setOnClickListener(v -> {
            Intent intent = new Intent(nivel2_1.this, RGrupos.class);
            intent.putExtra("subtemaId", SUBTEMA_ID);
            startActivity(intent);
        });
    }

    private void setupBotonExpandible(View botonView, String titulo, String contenido) {
        TextView tituloBoton = botonView.findViewById(R.id.tituloBoton);
        TextView textoContenido = botonView.findViewById(R.id.textoContenido);
        ImageView iconoFlecha = botonView.findViewById(R.id.iconoFlecha);
        LinearLayout contenidoExpandible = botonView.findViewById(R.id.contenidoExpandible);
        LinearLayout cabeceraBoton = botonView.findViewById(R.id.cabeceraBoton);

        tituloBoton.setText(titulo);
        textoContenido.setText(contenido);

        cabeceraBoton.setOnClickListener(v -> {
            TransitionManager.beginDelayedTransition((ViewGroup) botonView.getParent(), new AutoTransition());

            if (contenidoExpandible.getVisibility() == View.GONE) {
                contenidoExpandible.setVisibility(View.VISIBLE);
                iconoFlecha.setImageResource(android.R.drawable.arrow_up_float);
            } else {
                contenidoExpandible.setVisibility(View.GONE);
                iconoFlecha.setImageResource(android.R.drawable.arrow_down_float);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel2_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}