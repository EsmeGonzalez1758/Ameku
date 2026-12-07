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

import com.example.ameku.databinding.ActivityNivel44Binding;
import android.annotation.SuppressLint;
import android.widget.LinearLayout;
import android.widget.TextView;

public class nivel4_4 extends BaseDrawer {

    private ActivityNivel44Binding binding;

    private final String SUBTEMA_ID = "subtema4_4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel44Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel4_4.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar44.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel4_4.this, ComPalabra.class);

                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        setupBotonExpandible(binding.botonExpandible1.getRoot(), "Lectura de Archivos",
                "Permite que un programa lea datos desde un archivo.");

        setupBotonExpandible(binding.botonExpandible2.getRoot(), "Escritura de Archivos",
                "Permite que un programa escriba datos en un archivo.");

        setupBotonExpandible(binding.botonExpandible3.getRoot(), "Gestión de Procesos",
                "Permite crear, terminar o manipular procesos." );

        setupBotonExpandible(binding.botonExpandible4.getRoot(), "Acceso a Dispositivos",
                "Permite la interacción con dispositivos de hardware como teclados, ratones y pantallas.");

        setupBotonExpandible(binding.botonExpandible5.getRoot(), "Reservar Memoria",
                "Usar funciones específicas del sistema operativo para solicitar memoria dinámica" );

        setupBotonExpandible(binding.botonExpandible6.getRoot(), "Liberar Memoria",
                "Devolver la memoria al sistema operativo cuando ya no se necesita.");

        setupBotonExpandible(binding.botonExpandible7.getRoot(), "Verificación de Códigos de Retorno",
                "Después de realizar una llamada al sistema, se debe verificar el código de retorno para determinar si la operación fue exitosa." );

        setupBotonExpandible(binding.botonExpandible8.getRoot(), "Manejo de Excepciones",
                "Implementar rutinas para gestionar excepciones o errores inesperados.");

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
            Intent intent = new Intent(nivel4_4.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}