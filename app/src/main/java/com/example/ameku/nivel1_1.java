package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.transition.AutoTransition;
import androidx.transition.TransitionManager;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel11Binding;
import android.annotation.SuppressLint;

public class nivel1_1 extends BaseDrawer {

    private ActivityNivel11Binding binding;
    private ViewFlipper carruselPaginas;
    private RadioGroup indicadorPaginas;
    private ViewFlipper carruselTexto;
    private RadioGroup indicadorTexto;
    private ViewFlipper carruselTiposInstrucciones;
    private RadioGroup indicadorTiposInstrucciones;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel11Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        carruselPaginas = binding.carruselPaginas;
        indicadorPaginas = binding.indicadorPaginas;
        carruselTexto = binding.carruselTexto;
        indicadorTexto = binding.indicadorTexto;
        carruselTiposInstrucciones = binding.carruselTiposInstrucciones;
        indicadorTiposInstrucciones = binding.indicadorTiposInstrucciones;


        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras= obtenerBotonAtras();

        if (botonAtras!= null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel1_1.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }


        indicadorPaginas.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carruselPaginas.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.punto1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.punto2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.punto3) {
                paginaNueva = 2;
            } else if (idSeleccionado == R.id.punto4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carruselPaginas.setInAnimation(this, R.anim.slide_in_right);
                carruselPaginas.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carruselPaginas.setInAnimation(this, R.anim.slide_in_left);
                carruselPaginas.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carruselPaginas.setDisplayedChild(paginaNueva);
            }
        });

        indicadorTexto.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaActual = carruselTexto.getDisplayedChild();
            int paginaNueva = 0;

            if (checkedId == R.id.puntoTexto1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoTexto2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoTexto3) {
                paginaNueva = 2;
            } else if (checkedId == R.id.puntoTexto4) {
                paginaNueva = 3;
            } else if (checkedId == R.id.puntoTexto5) {
                paginaNueva = 4;
            } else if (checkedId == R.id.puntoTexto6) {
                paginaNueva = 5;
            }

            if (paginaNueva > paginaActual) {
                carruselTexto.setInAnimation(this, R.anim.slide_in_right);
                carruselTexto.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carruselTexto.setInAnimation(this, R.anim.slide_in_left);
                carruselTexto.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carruselTexto.setDisplayedChild(paginaNueva);
            }
        });

        indicadorTiposInstrucciones.setOnCheckedChangeListener((group, checkedId) -> {
            int paginaActual = carruselTiposInstrucciones.getDisplayedChild();
            int paginaNueva = 0;

            if (checkedId == R.id.puntoInstruccion1) {
                paginaNueva = 0;
            } else if (checkedId == R.id.puntoInstruccion2) {
                paginaNueva = 1;
            } else if (checkedId == R.id.puntoInstruccion3) {
                paginaNueva = 2;
            } else if (checkedId == R.id.puntoInstruccion4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carruselTiposInstrucciones.setInAnimation(this, R.anim.slide_in_right);
                carruselTiposInstrucciones.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carruselTiposInstrucciones.setInAnimation(this, R.anim.slide_in_left);
                carruselTiposInstrucciones.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carruselTiposInstrucciones.setDisplayedChild(paginaNueva);
            }
        });

        setupBotonExpandible(binding.botonExpandible1.getRoot(), "Primero",
                "Tendrá que realizar las operaciones aritméticas elementales muy frecuentemente (+,-,*,/). Es decir es considerada parte de aritmética central que construye la primera parte específica: CA (Central Arithmetical).");

        setupBotonExpandible(binding.botonExpandible2.getRoot(), "Segundo",
                "La secuenciación adecuada de las operaciones, debe ser realizado por un órgano de control central. El dispositivo tiene que ser versátil, es decir, lo más cercano posible a servir para todo uso, entonces hay una distinción entre las instrucciones específicas que se dan y definir un problema particular. Las primeras deben almacenarse en algún lugar; las otras deben representarse definiendo partes operativas del dispositivo. Con el control central nos referimos solo a esta última función, y los órganos que la realizan forman la segunda parte específica: CC (Central Control).");

        setupBotonExpandible(binding.botonExpandible3.getRoot(), "Tercero",
                "Cualquier dispositivo que realice secuencias largas y complicadas de operaciones (Concretamente de cálculo) deben tener una memoria considerable. Esto es considerado como la memoria total la cual es la tercera parte específica del dispositivo: M (Memoria).\n" +
                        "Estas son las tres partes específicas CA, CC y M corresponden a las neuronas asociativas del sistema nervioso humano. Queda por discutir los equivalentes a las neuronas sensoriales o aferentes y las motoras o eferentes. Estos son los órganos del dispositivo de entrada y salida.\\n\n" +
                        "El dispositivo tiene que estar dotado con la habilidad de mantener contacto de E/S (sensorial y motor) con medios específicos de este tipo: Este medio es llamado medio de grabación exterior del dispositivo: R (Recording)" );

        setupBotonExpandible(binding.botonExpandible4.getRoot(), "Cuarto",
                "El dispositivo debe tener órganos para transferir información a partir de R a sus partes específicas C y M. Estos órganos forman su entrada, la cuarta parte específica: I (Input).");

        setupBotonExpandible(binding.botonExpandible5.getRoot(), "Quinto",
                "El dispositivo debe tener órganos para transferir información a partir de sus partes específicas C y M hacia R. Estos órganos forman su salida, la quinta parte específica: O (Output).");

        binding.btncontinuar11.setOnClickListener(v -> {
            Intent intent = new Intent(nivel1_1.this, nivel1_1_2.class);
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
            Intent intent = new Intent(nivel1_1.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}