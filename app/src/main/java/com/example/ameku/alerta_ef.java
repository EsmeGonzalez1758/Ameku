package com.example.ameku;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class alerta_ef extends DialogFragment {

    public static final String TAG = "etiqueta_dialogo";
    public interface AccionDialogo {
        void botonAvanzar();
        void botonRegresar();
    }

    private static final String ARG_TITULO = "titulo_dialogo";
    private static final String ARG_MENSAJE = "mensaje_dialogo";
    private static final String ARG_ID_RECURSO_ICONO = "id_recurso_icono_dialogo";
    private static final String ARG_TEXTO_AVANZAR = "texto_boton_avanzar";
    private static final String ARG_TEXTO_REGRESAR = "texto_boton_regresar";

    private AccionDialogo actionListener;

    public alerta_ef() {}

    public static alerta_ef nuevaInstancia(
            @NonNull String titulo,
            @NonNull String mensaje,
            @DrawableRes int idRecursoIcono,
            @Nullable String textoAvanzar,
            @Nullable String textoRegresar) {
        alerta_ef fragmento = new alerta_ef();
        Bundle argumentos = new Bundle();
        argumentos.putString(ARG_TITULO, titulo);
        argumentos.putString(ARG_MENSAJE, mensaje);
        argumentos.putInt(ARG_ID_RECURSO_ICONO, idRecursoIcono);
        argumentos.putString(ARG_TEXTO_AVANZAR,textoAvanzar);
        argumentos.putString(ARG_TEXTO_REGRESAR, textoRegresar);
        fragmento.setArguments(argumentos);
        return fragmento;
    }

    public void setDialogActionListener(AccionDialogo listener) {
        this.actionListener = listener;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        setStyle(DialogFragment.STYLE_NO_FRAME, androidx.appcompat.R.style.Theme_AppCompat_Light_Dialog_MinWidth);
    }

    @Nullable
    @Override
    public View onCreateView (@NonNull LayoutInflater inflador,@Nullable ViewGroup contenedor,
                              @Nullable Bundle savedInstanceState){
        if (getDialog()!= null && getDialog().getWindow()!= null){
            getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            getDialog().getWindow().setDimAmount(0.6f);
        }
        return inflador.inflate(R.layout.alerta_ef,contenedor,false);
    }


    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            int anchopantalla = getResources().getDisplayMetrics().widthPixels;


            float fraccion = 0.8f;
            int ancho = (int) (anchopantalla * fraccion);
            int alto = ViewGroup.LayoutParams.WRAP_CONTENT;

            getDialog().getWindow().setLayout(ancho, alto);
        }
    }

    @Override
    public void onViewCreated(@NonNull View vista, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(vista, savedInstanceState);

        Bundle argumentos = getArguments();
        if (argumentos == null) return;

        final String titulo = argumentos.getString(ARG_TITULO, "");
        final String mensaje = argumentos.getString(ARG_MENSAJE, "");
        final int idRecursoIcono= argumentos.getInt(ARG_ID_RECURSO_ICONO, 0);
        final String textoBotonAvanzar = argumentos.getString(ARG_TEXTO_AVANZAR);
        final String textoBotonRegresar = argumentos.getString(ARG_TEXTO_REGRESAR);


        TextView vistaTitulo = vista.findViewById(R.id.dialog_alerta);
        TextView vistaMensaje = vista.findViewById(R.id.infoInstrucciones);
        ImageView vistaIcono = vista.findViewById(R.id.dialog_icon);


        LinearLayout contenedorBotones = vista.findViewById(R.id.button_container);
        Button btnRegresar = vista.findViewById(R.id.btn_regresar);
        Button btnContinuar = vista.findViewById(R.id.btn_continuar);
        View separador = vista.findViewById(R.id.button_separator);



        if (titulo != null && !titulo.isEmpty()) {
            vistaTitulo.setText(titulo);
            vistaTitulo.setVisibility(View.VISIBLE);
        } else {
            vistaTitulo.setVisibility(View.GONE);
        }

        if (mensaje != null && !mensaje.isEmpty()) {
            vistaMensaje.setText(mensaje);
            vistaMensaje.setVisibility(View.VISIBLE);
        } else {
            vistaMensaje.setVisibility(View.GONE);
        }

        if (idRecursoIcono != 0) {
            vistaIcono.setImageResource(idRecursoIcono);
            vistaIcono.setVisibility(View.VISIBLE);
        } else {
            vistaIcono.setVisibility(View.GONE);
        }

        boolean mostrarRegresar = textoBotonRegresar != null;
        boolean mostrarAvanzar = textoBotonAvanzar != null;


        if (mostrarRegresar) {
            btnRegresar.setText(textoBotonRegresar);
            btnRegresar.setOnClickListener(v -> {
                if (actionListener != null) actionListener.botonRegresar();
                dismiss();
            });
            btnRegresar.setVisibility(View.VISIBLE);
        } else {
            btnRegresar.setVisibility(View.GONE);
        }


        if (mostrarAvanzar) {
            btnContinuar.setText(textoBotonAvanzar);
            btnContinuar.setOnClickListener(v -> {
                if (actionListener != null) actionListener.botonAvanzar();
                dismiss();
            });
            btnContinuar.setVisibility(View.VISIBLE);
        } else {
            btnContinuar.setVisibility(View.GONE);
        }

        if (mostrarRegresar || mostrarAvanzar) {
            if (contenedorBotones != null) {
                contenedorBotones.setVisibility(View.VISIBLE);
            }

            if (separador != null) {
                separador.setVisibility(mostrarRegresar && mostrarAvanzar? View.VISIBLE : View.GONE);
            }
        } else {
            if (contenedorBotones != null) {
                contenedorBotones.setVisibility(View.GONE);
            }
            if (separador != null) {
                separador.setVisibility(View.GONE);
            }
        }
    }
}
