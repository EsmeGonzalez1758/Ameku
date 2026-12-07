package com.example.ameku;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;


public class resultados extends AppCompatActivity {

    private TextView textViewCalificacion;
    private TextView textViewFelicidades;
    private ImageView imageViewResultados;
    private ManejadorNiveles manejadorNiveles;
    private final int MIN_PASS_SCORE = 70;
    private int porcentaje = 0;
    private int nivelExamenSource = 0;
    private String currentActivityId = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_resultados);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }
        manejadorNiveles = new ManejadorNiveles(this);
        textViewCalificacion = findViewById(R.id.textView13);
        textViewFelicidades = findViewById(R.id.textView12);
        imageViewResultados = findViewById(R.id.imageView7);

        Glide.with(this)
                .asGif()
                .load(R.drawable.resultados)
                .into(imageViewResultados);

        int aciertos = getIntent().getIntExtra("aciertos", 0);
        int total = getIntent().getIntExtra("total", 1);

        this.currentActivityId = getIntent().getStringExtra("currentActivity");
        this.nivelExamenSource = getIntent().getIntExtra(examen.EXTRA_NIVEL, 0);

        if (total > 0) {
            this.porcentaje = (int) (((double) aciertos / total) * 100);
        }
        textViewCalificacion.setText(String.valueOf(this.porcentaje));
        if (porcentaje < MIN_PASS_SCORE) {
            String mensajeReprobado = "¡Vuelve A Intentarlo!";
            textViewFelicidades.setText(mensajeReprobado);
        }

        new Handler().postDelayed(() -> {
            if (porcentaje < MIN_PASS_SCORE) {
                redirigirParaRepetir(currentActivityId);
            } else {
                avanzarAlSiguienteSubtema(currentActivityId);
            }
            resultados.this.finish();
        }, 3000);
    }

    private Class<?> determinarSubtemaAnterior(String currentActivity) {
        if (nivelExamenSource > 0) {
            return examen.class;
        }
        if (currentActivity == null) return Niveles.class;

        switch (currentActivity.trim()) {
            case "ComPalabra_subtema1_1": return nivel1_1.class;
            case "rcolumnas_subtema1_2": return nivel1_2.class;
            case "rgrupos_subtema2_1": return nivel2_1.class;
            case "rgrupos_subtema2_1_1": return nivel2_2.class;
            case "ComPalabra_subtema2_1_2": return nivel2_3.class;
            case "adivinanzas_subtema2_1_3": return nivel2_4.class;
            case "memorama_subtema2_1_4": return nivel2_5.class;
            case "ComPalabra_subtema3_1": return nivel3_1.class;
            case "adivinanzas_subtema4_1": return nivel4_1.class;
            case "rgrupos_subtema4_2": return nivel4_2.class;
            case "quiz_vf_subtema4_3": return nivel4_3.class;
            case "ComPalabra_subtema4_4": return nivel4_4.class;
            case "ComPalabra_subtema5_1": return nivel5_1.class;
            case "rcolumnas_subtema5_2": return nivel5_2.class;
            case "memorama_subtema5_3": return nivel5_3.class;
            case "rcolumnas_subtema6_1": return nivel6_1.class;
            case "ComPalabra_subtema6_2": return nivel6_2.class;
            case "adivinanzas_subtema6_3": return nivel6_3.class;
            case "memorama_subtema6_4": return nivel6_4.class;

            default:
                return Niveles.class;
        }
    }
    private void redirigirParaRepetir(String currentActivity) {
        Class<?> activityToReturn = determinarSubtemaAnterior(currentActivity);
        Intent repeatIntent = new Intent(resultados.this, activityToReturn);
        if (activityToReturn == examen.class && nivelExamenSource > 0) {
            repeatIntent.putExtra(examen.EXTRA_NIVEL, nivelExamenSource);
        }
        repeatIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(repeatIntent);
    }


    private void avanzarAlSiguienteSubtema(String currentActivity) {

        Intent intent;
        Class<?> nextActivityClass = null;
        int nivelParaFichas = 0;
        String claveSubtemaCompletado = null;

        if (nivelExamenSource > 0) {
            String claveNivel = (nivelExamenSource <= 6) ? "nivel_" + nivelExamenSource : "examen_final";
            manejadorNiveles.guardarBooleano(claveNivel, true);
            intent = new Intent(resultados.this, Niveles.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            return;
        }

        if (currentActivity != null) {
            Class<?> fichasClass = fichas.class;
            switch (currentActivity.trim()) {
                case "ComPalabra_subtema1_1":
                    nextActivityClass = nivel1_2.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_1_1; break;
                case "rcolumnas_subtema1_2":
                    nextActivityClass = fichasClass;
                    nivelParaFichas = 1;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_1_2;
                    break;
                case "rgrupos_subtema2_1":
                    nextActivityClass = nivel2_2.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_2_1;
                    break;
                case "rgrupos_subtema2_1_1":
                    nextActivityClass = nivel2_3.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_2_1_1;
                break;
                case "ComPalabra_subtema2_1_2":
                    nextActivityClass = nivel2_4.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_2_1_2;
                    break;
                case "adivinanzas_subtema2_1_3":
                    nextActivityClass = nivel2_5.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_2_1_3;
                    break;
                case "memorama_subtema2_1_4":
                    nextActivityClass = fichasClass;
                    nivelParaFichas = 2;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_2_1_4;
                    break;
                case "ComPalabra_subtema3_1":
                    if (manejadorNiveles.obtenerBooleano("nivel_3",false)){
                        nextActivityClass = Niveles.class;
                        nivelParaFichas=0;
                    }else {
                    nextActivityClass = fichasClass;
                    nivelParaFichas=3;
                    }
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_3_1;
                    break;
                case "adivinanzas_subtema4_1":
                    nextActivityClass = nivel4_2.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_4_1;
                    break;
                case "rgrupos_subtema4_2":
                    nextActivityClass = nivel4_3.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_4_2;
                    break;
                case "quiz_vf_subtema4_3":
                    nextActivityClass = nivel4_4.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_4_3;
                    break;
                case "ComPalabra_subtema4_4":
                    nextActivityClass = fichasClass;
                    nivelParaFichas = 4;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_4_4;
                    break;
                case "ComPalabra_subtema5_1":
                    nextActivityClass = nivel5_2.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_5_1;
                    break;
                case "rcolumnas_subtema5_2":
                    nextActivityClass = nivel5_3.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_5_2;
                    break;
                case "memorama_subtema5_3":
                    nextActivityClass = fichasClass;
                    nivelParaFichas = 5;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_5_3;
                    break;
                case "rcolumnas_subtema6_1":
                    nextActivityClass = nivel6_2.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_6_1;
                    break;
                case "ComPalabra_subtema6_2":
                    nextActivityClass = nivel6_3.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_6_2;
                    break;
                case "adivinanzas_subtema6_3":
                    nextActivityClass = nivel6_4.class;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_6_3;
                    break;
                case "memorama_subtema6_4":
                    nextActivityClass = fichasClass;
                    nivelParaFichas = 6;
                    claveSubtemaCompletado = Niveles.CLAVE_SUBTEMA_6_4;
                    break;
                default:
                    nextActivityClass = Niveles.class;
                break;
            }

            if (claveSubtemaCompletado != null) {
                manejadorNiveles.guardarBooleano(claveSubtemaCompletado, true);
            }

            intent = new Intent(resultados.this, nextActivityClass);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);

            if (nextActivityClass == fichasClass && nivelParaFichas > 0) {
                intent.putExtra(fichas.EXTRA_NIVEL, nivelParaFichas);
            }

            startActivity(intent);
        }
    }
}
