package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RadioGroup;
import android.widget.ViewFlipper;

import androidx.core.view.GravityCompat;
import com.example.ameku.databinding.ActivityNivel422Binding;

public class nivel4_2_2 extends BaseDrawer {

    private ActivityNivel422Binding binding;

    private ViewFlipper carrouselID;
    private RadioGroup indicadorID;

    private ViewFlipper carruselAdd;
    private RadioGroup indicadorAdd;
    private ViewFlipper carrouselsub;
    private RadioGroup indicadorSub;
    private ViewFlipper carrouselneg;
    private RadioGroup indicadorNeg;
    private ViewFlipper carrouselMul;
    private RadioGroup indicadorMul;
    private ViewFlipper carrouselDiv;
    private RadioGroup indicadorDiv;

    private ViewFlipper carrouselAnd;
    private RadioGroup indicadorAnd;
    private ViewFlipper carrouselOr_Part1;
    private RadioGroup indicadorOr_Part1;
    private ViewFlipper carrouselOr_Part2;
    private RadioGroup indicadorOr_Part2;
    private ViewFlipper carrouselXor;
    private RadioGroup indicadorXor;
    private ViewFlipper carrouselNot;
    private RadioGroup indicadorNot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityNivel422Binding.inflate(getLayoutInflater());
        inyectarLayoutContenido(binding.getRoot());

        carrouselID = binding.carrouselID;
        indicadorID = binding.indicadorID;
        carruselAdd = binding.carruselAdd;
        indicadorAdd = binding.indicadorAdd;
        carrouselsub = binding.carrouselsub;
        indicadorSub = binding.indicadorSub;
        carrouselneg = binding.carrouselneg;
        indicadorNeg = binding.indicadorNeg;
        carrouselMul = binding.carrouselMul;
        indicadorMul = binding.indicadorMul;

        carrouselDiv = binding.carrouselDiv;
        indicadorDiv = binding.indicadorDiv;
        carrouselAnd = binding.carrouselAnd;
        indicadorAnd = binding.indicadorAnd;
        carrouselOr_Part1 = binding.carrouselOrPart1;
        indicadorOr_Part1 = binding.indicadorOrPart1;
        carrouselOr_Part2 = binding.carrouselOrPart2;
        indicadorOr_Part2 = binding.indicadorOrPart2;
        carrouselXor = binding.carrouselXor;
        indicadorXor = binding.indicadorXor;
        carrouselNot = binding.carrouselNot;
        indicadorNot = binding.indicadorNot;

        establecerVisibilidadBotonAtras(false);

        binding.btncontinuar422.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(nivel4_2_2.this, nivel4_2_3.class);
                startActivity(intent);
            }
        });

        indicadorID.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselID.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoID1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoID2) {
                paginaNueva = 1;
            }else if (idSeleccionado == R.id.puntoID3) {
                paginaNueva = 2;
            }

            if (paginaNueva > paginaActual) {
                carrouselID.setInAnimation(this, R.anim.slide_in_right);
                carrouselID.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselID.setInAnimation(this, R.anim.slide_in_left);
                carrouselID.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselID.setDisplayedChild(paginaNueva);
            }
        });
        indicadorAdd.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carruselAdd.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoAdd1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoAdd2) {
                paginaNueva = 1;
            }  else if (idSeleccionado == R.id.puntoAdd3) {
                paginaNueva = 2;
            }  else if (idSeleccionado == R.id.puntoAdd4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carruselAdd.setInAnimation(this, R.anim.slide_in_right);
                carruselAdd.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carruselAdd.setInAnimation(this, R.anim.slide_in_left);
                carruselAdd.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carruselAdd.setDisplayedChild(paginaNueva);
            }
        });
        indicadorSub.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselsub.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoSub1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoSub2) {
                paginaNueva = 1;
            }

            if (paginaNueva > paginaActual) {
                carrouselsub.setInAnimation(this, R.anim.slide_in_right);
                carrouselsub.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselsub.setInAnimation(this, R.anim.slide_in_left);
                carrouselsub.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselsub.setDisplayedChild(paginaNueva);
            }
        });
        indicadorNeg.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselneg.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoNeg1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoNeg2) {
                paginaNueva = 1;
            }

            if (paginaNueva > paginaActual) {
                carrouselneg.setInAnimation(this, R.anim.slide_in_right);
                carrouselneg.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselneg.setInAnimation(this, R.anim.slide_in_left);
                carrouselneg.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselneg.setDisplayedChild(paginaNueva);
            }
        });
        indicadorMul.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselMul.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoMul1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoMul2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoMul3) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoMul4) {
                paginaNueva = 3;
            }
            if (paginaNueva > paginaActual) {
                carrouselMul.setInAnimation(this, R.anim.slide_in_right);
                carrouselMul.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselMul.setInAnimation(this, R.anim.slide_in_left);
                carrouselMul.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselMul.setDisplayedChild(paginaNueva);
            }
        });
        indicadorDiv.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselDiv.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoDiv1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoDiv2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoDiv3) {
                paginaNueva = 2;
            } else if (idSeleccionado == R.id.puntoDiv4) {
                paginaNueva = 3;
            }

            if (paginaNueva > paginaActual) {
                carrouselDiv.setInAnimation(this, R.anim.slide_in_right);
                carrouselDiv.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselDiv.setInAnimation(this, R.anim.slide_in_left);
                carrouselDiv.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselDiv.setDisplayedChild(paginaNueva);
            }
        });
        indicadorAnd.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselAnd.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoAnd1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoAnd2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoAnd3) {
                paginaNueva = 2;
            } else if (idSeleccionado == R.id.puntoAnd4) {
                paginaNueva = 3;
            } else if (idSeleccionado == R.id.puntoAnd5) {
                paginaNueva = 4;
            } else if (idSeleccionado == R.id.puntoAnd6) {
                paginaNueva = 5;
            }


            if (paginaNueva > paginaActual) {
                carrouselAnd.setInAnimation(this, R.anim.slide_in_right);
                carrouselAnd.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselAnd.setInAnimation(this, R.anim.slide_in_left);
                carrouselAnd.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselAnd.setDisplayedChild(paginaNueva);
            }
        });
        indicadorOr_Part1.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselOr_Part1.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoOr1_1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoOr2_1) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoOr3_1) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoOr4_1) {
                paginaNueva = 3;
            } else if (idSeleccionado == R.id.puntoOr5_1) {
                paginaNueva = 4;
            }else if (idSeleccionado == R.id.puntoOr6_1) {
                paginaNueva = 5;
            }

            if (paginaNueva > paginaActual) {
                carrouselOr_Part1.setInAnimation(this, R.anim.slide_in_right);
                carrouselOr_Part1.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselOr_Part1.setInAnimation(this, R.anim.slide_in_left);
                carrouselOr_Part1.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselOr_Part1.setDisplayedChild(paginaNueva);
            }
        });
        indicadorOr_Part2.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselOr_Part2.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoOr1_2) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoOr2_2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoOr3_2) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoOr4_2) {
                paginaNueva = 3;
            } else if (idSeleccionado == R.id.puntoOr5_2) {
                paginaNueva = 4;
            }

            if (paginaNueva > paginaActual) {
                carrouselOr_Part2.setInAnimation(this, R.anim.slide_in_right);
                carrouselOr_Part2.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselOr_Part2.setInAnimation(this, R.anim.slide_in_left);
                carrouselOr_Part2.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselOr_Part2.setDisplayedChild(paginaNueva);
            }
        });
        indicadorXor.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselXor.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoXor1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoXor2) {
                paginaNueva = 1;
            } else if (idSeleccionado == R.id.puntoXor3) {
                paginaNueva = 2;
            }else if (idSeleccionado == R.id.puntoXor4) {
                paginaNueva = 3;
            } else if (idSeleccionado == R.id.puntoXor5) {
                paginaNueva = 4;
            }
            if (paginaNueva > paginaActual) {
                carrouselXor.setInAnimation(this, R.anim.slide_in_right);
                carrouselXor.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselXor.setInAnimation(this, R.anim.slide_in_left);
                carrouselXor.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselXor.setDisplayedChild(paginaNueva);
            }
        });
        indicadorNot.setOnCheckedChangeListener((grupo, idSeleccionado) -> {
            int paginaActual = carrouselNot.getDisplayedChild();
            int paginaNueva = 0;

            if (idSeleccionado == R.id.puntoNot1) {
                paginaNueva = 0;
            } else if (idSeleccionado == R.id.puntoNot2) {
                paginaNueva = 1;
            }

            if (paginaNueva > paginaActual) {
                carrouselNot.setInAnimation(this, R.anim.slide_in_right);
                carrouselNot.setOutAnimation(this, R.anim.slide_out_left);
            } else if (paginaNueva < paginaActual) {
                carrouselNot.setInAnimation(this, R.anim.slide_in_left);
                carrouselNot.setOutAnimation(this, R.anim.slide_out_right);
            }

            if (paginaActual != paginaNueva) {
                carrouselNot.setDisplayedChild(paginaNueva);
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