package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel423Binding;

public class nivel4_2_3 extends BaseDrawer {

    private ActivityNivel423Binding binding;
    private ViewFlipper carrouselJmp;
    private RadioGroup indicadorJmp;
    private ViewFlipper carrouselLoop;
    private RadioGroup indicadorLoop;
    private ViewFlipper carrouselMov;
    private RadioGroup indicadorMov;
    private ViewFlipper carrouselCall;
    private RadioGroup indicadorCall;
    private ViewFlipper carrouselRet;
    private RadioGroup indicadorRet;
    private final String SUBTEMA_ID = "subtema4_2";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel423Binding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());
        establecerVisibilidadBotonAtras(false);
        carrouselJmp = binding.carrouselJmp;
        indicadorJmp = binding.indicadorJmp;
        carrouselLoop = binding.carrouselLoop;
        indicadorLoop = binding.indicadorLoop;
        carrouselMov = binding.carrouselMov;
        indicadorMov = binding.indicadorMov;
        carrouselCall = binding.carrouselCall;
        indicadorCall = binding.indicadorCall;
        carrouselRet = binding.carrouselRet;
        indicadorRet = binding.indicadorRet;

        binding.btncontinuar423.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(nivel4_2_3.this, RGrupos.class);

                intent.putExtra("subtemaId", SUBTEMA_ID);

                startActivity(intent);
            }
        });
        indicadorJmp.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselJmp.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoJmp1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoJmp2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoJmp3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselJmp.setInAnimation(this, R.anim.slide_in_right);
                carrouselJmp.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselJmp.setInAnimation(this, R.anim.slide_in_left);
                carrouselJmp.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselJmp.setDisplayedChild(paginaNueva);
            }
        });
        indicadorLoop.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselLoop.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoLoop1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoLoop2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoLoop3) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoLoop4) {
                paginaNueva = 3;
            }else if (idSeleccionado == R.id.puntoLoop5) {
                paginaNueva = 4;
            }

            if (paginaNueva > paginaActual) {
                carrouselLoop.setInAnimation(this, R.anim.slide_in_right);
                carrouselLoop.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselLoop.setInAnimation(this, R.anim.slide_in_left);
                carrouselLoop.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselLoop.setDisplayedChild(paginaNueva);
            }
        });
        indicadorMov.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselMov.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoMov1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoMov2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoMov3) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoMov4) {
                paginaNueva = 3;
            }else if (idSeleccionado == R.id.puntoMov5) {
                paginaNueva = 4;
            }else if (idSeleccionado == R.id.puntoMov6) {
                paginaNueva = 5;
            }

            if (paginaNueva > paginaActual) {
                carrouselMov.setInAnimation(this, R.anim.slide_in_right);
                carrouselLoop.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselMov.setInAnimation(this, R.anim.slide_in_left);
                carrouselMov.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselMov.setDisplayedChild(paginaNueva);
            }
        });
        indicadorCall.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselCall.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoCall1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoCall2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoCall3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselCall.setInAnimation(this, R.anim.slide_in_right);
                carrouselCall.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselCall.setInAnimation(this, R.anim.slide_in_left);
                carrouselCall.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselCall.setDisplayedChild(paginaNueva);
            }
        });
        indicadorRet.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselRet.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoRet1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoRet2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoRet3) {
                paginaNueva = 2;
            } else if (idSeleccionado == R.id.puntoRet4) {
                paginaNueva = 3;
            } else if (idSeleccionado == R.id.puntoRet5) {
                paginaNueva = 4;
            }


            if (paginaNueva > paginaActual) {
                carrouselRet.setInAnimation(this, R.anim.slide_in_right);
                carrouselRet.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselRet.setInAnimation(this, R.anim.slide_in_left);
                carrouselRet.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselRet.setDisplayedChild(paginaNueva);
            }
        });



    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }
}