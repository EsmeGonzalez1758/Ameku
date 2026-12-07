package com.example.ameku;

import static com.example.ameku.examen.EXTRA_NIVEL;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.WindowManager;


import androidx.appcompat.app.AlertDialog;

public class dialobjetivos {

    public static void mostrarAlertaConBoton(
            final Context contexto,
            int idRecursoIcono,
            String titulo,
            String mensaje,
            final Class<?> activityDestino,
            final int nivel
    ) {

        LayoutInflater inflador = LayoutInflater.from(contexto);
        View vistaDialogo = inflador.inflate(R.layout.alerta_objetivos, null);


        AlertDialog.Builder constructor = new AlertDialog.Builder(contexto);
        constructor.setView(vistaDialogo);

        constructor.setCancelable(false);


        ImageView iconoDialogo = vistaDialogo.findViewById(R.id.dialog_icon);
        TextView tituloDialogo = vistaDialogo.findViewById(R.id.dialog_title);
        TextView mensajeDialogo = vistaDialogo.findViewById(R.id.objetivotema);
        Button btnComenzar = vistaDialogo.findViewById(R.id.btnComenzar);

        iconoDialogo.setImageResource(idRecursoIcono);
        tituloDialogo.setText(titulo);
        mensajeDialogo.setText(mensaje);

        final AlertDialog dialogo = constructor.create();

        if (dialogo.getWindow() != null) {

            dialogo.getWindow().setBackgroundDrawableResource(android.R.color.transparent);

            final float scale = contexto.getResources().getDisplayMetrics().density;

            int margenDp = 32;
            int margenPx = (int) (margenDp * scale + 0.5f);

            int ancho = contexto.getResources().getDisplayMetrics().widthPixels - margenPx;
            int alto = WindowManager.LayoutParams.WRAP_CONTENT;
            dialogo.getWindow().setLayout(ancho, alto);
        }

        dialogo.show();

        btnComenzar.setOnClickListener(v -> {
            if (dialogo.isShowing()) {
                dialogo.dismiss();

                Intent intent = new Intent(contexto, activityDestino);
                intent.putExtra(EXTRA_NIVEL,nivel);
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                contexto.startActivity(intent);
            }
        });
    }
}