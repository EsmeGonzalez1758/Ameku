package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel62Binding;
import android.annotation.SuppressLint;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

public class nivel6_2 extends BaseDrawer {

    private ActivityNivel62Binding binding;

    private final String SUBTEMA_ID = "subtema6_2";
    private ViewFlipper carrouselALI;
    private RadioGroup indicadorALI;
    private ViewFlipper carrouselSIS;
    private RadioGroup indicadorSIS;
    private ViewFlipper carrouselIntel;
    private RadioGroup indicadorIntel;

    private ViewFlipper carrouselNX;
    private RadioGroup indicadorNX;
    private ViewFlipper carrouselApollo;
    private RadioGroup indicadorApollo;
    private ViewFlipper carrouselIntelE;
    private RadioGroup indicadorIntelE;
    private ViewFlipper carrouselChipset;
    private RadioGroup indicadorChipset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel62Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        carrouselALI = binding.carrouselALI;
        indicadorALI = binding.indicadorALI;
        carrouselSIS = binding.carrouselSIS;
        indicadorSIS = binding.indicadorSIS;
        carrouselIntel = binding.carrouselIntel;
        indicadorIntel = binding.indicadorIntel;
        carrouselNX = binding.carrouselNX;
        indicadorNX = binding.indicadorNX;
        carrouselApollo = binding.carrouselApollo;
        indicadorApollo = binding.indicadorApollo;
        carrouselIntelE = binding.carrouselIntelE;
        indicadorIntelE = binding.indicadorIntelE;
        carrouselChipset = binding.carrouselChipset;
        indicadorChipset = binding.indicadorChipset;

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {
                Intent intent = new Intent(nivel6_2.this, Niveles.class);
                startActivity(intent);
                finish();
            });
        }

        binding.btncontinuar62.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel6_2.this, ComPalabra.class);

                intent.putExtra("subtema", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorALI.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselALI.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoALI1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoALI2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoALI3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                    carrouselALI.setInAnimation(this, R.anim.slide_in_right);
                carrouselALI.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselALI.setInAnimation(this, R.anim.slide_in_left);
                carrouselALI.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselALI.setDisplayedChild(paginaNueva);
            }
        });
        indicadorSIS.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselSIS.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoSIS1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoSIS2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoSIS3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselSIS.setInAnimation(this, R.anim.slide_in_right);
                carrouselSIS.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselSIS.setInAnimation(this, R.anim.slide_in_left);
                carrouselSIS.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselSIS.setDisplayedChild(paginaNueva);
            }
        });
        indicadorIntel.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselIntel.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoIntel1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoIntel2) {
                paginaNueva = 1;
            }
            if (paginaNueva > paginaActual) {
                carrouselIntel.setInAnimation(this, R.anim.slide_in_right);
                carrouselIntel.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselIntel.setInAnimation(this, R.anim.slide_in_left);
                carrouselIntel.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselIntel.setDisplayedChild(paginaNueva);
            }
        });
        indicadorNX.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselNX.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoNX1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoNX2) {
                paginaNueva = 1;
            }
            if (paginaNueva > paginaActual) {
                carrouselNX.setInAnimation(this, R.anim.slide_in_right);
                carrouselNX.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselNX.setInAnimation(this, R.anim.slide_in_left);
                carrouselNX.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselNX.setDisplayedChild(paginaNueva);
            }
        });
        indicadorApollo.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselApollo.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoApollo1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoApollo2) {
                paginaNueva = 1;
            }
            if (paginaNueva > paginaActual) {
                carrouselApollo.setInAnimation(this, R.anim.slide_in_right);
                carrouselApollo.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselApollo.setInAnimation(this, R.anim.slide_in_left);
                carrouselApollo.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselApollo.setDisplayedChild(paginaNueva);
            }
        });
        indicadorIntelE.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselIntelE.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoIntelE1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoIntelE2) {
                paginaNueva = 1;
            }
            if (paginaNueva > paginaActual) {
                carrouselIntelE.setInAnimation(this, R.anim.slide_in_right);
                carrouselIntelE.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselIntelE.setInAnimation(this, R.anim.slide_in_left);
                carrouselIntelE.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselIntelE.setDisplayedChild(paginaNueva);
            }
        });
        indicadorChipset.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselChipset.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoChipset1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoChipset2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoChipset3) {
                paginaNueva = 2;
            }
            if (paginaNueva > paginaActual) {
                carrouselChipset.setInAnimation(this, R.anim.slide_in_right);
                carrouselChipset.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselChipset.setInAnimation(this, R.anim.slide_in_left);
                carrouselChipset.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselChipset.setDisplayedChild(paginaNueva);
            }
        });
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            Intent intent = new Intent(nivel6_2.this, Niveles.class);
            startActivity(intent);
            finish();
        }
    }
}