package com.example.ameku;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;
import android.text.Html;
import android.os.Build;
import com.example.ameku.databinding.ActivityFichasBinding;
import androidx.core.view.GravityCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentManager;
import com.example.ameku.data.BancoFichas;
import com.example.ameku.data.EsqueletoFicha;


public class fichas extends BaseDrawer implements alerta_ef.AccionDialogo {

    public static final String EXTRA_NIVEL = "EXTRA_NIVEL";
    private int nivelActual = 0;

    private List<EsqueletoFicha> listaFichas;
    private int indiceFichaActual = 0;

    private ActivityFichasBinding binding;
    private ManejadorNiveles manejadorNiveles;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityFichasBinding.inflate(getLayoutInflater());
        View rootView = binding.getRoot();
        inyectarLayoutContenido(rootView);


        manejadorNiveles = new ManejadorNiveles(this);


        establecerVisibilidadBotonAtras(true);
        ImageView botonAtras = obtenerBotonAtras();

        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> {

                navegarANiveles();
            });
        }

        binding.fichastema.setVisibility(View.GONE);
        binding.imageButton2.setOnClickListener(v -> siguienteFicha());

        binding.textView11.setMovementMethod(null);
        binding.textView11.setVerticalScrollBarEnabled(false);
        binding.textView11.setScrollContainer(false);
        binding.textView11.setFocusable(false);
        binding.textView11.setClickable(false);
        binding.textView11.setLongClickable(false);


        ViewCompat.setOnApplyWindowInsetsListener(binding.fichastema, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, v.getPaddingTop(), systemBars.right, systemBars.bottom);
            return insets;
        });


        nivelActual = getIntent().getIntExtra(EXTRA_NIVEL, 0);

        validarProgresoONavigar();
    }

    private Class<?> obtenerSubtemaPendiente(int nivel) {


        switch (nivel) {
            case 1:
                if (!manejadorNiveles.obtenerBooleano (Niveles.CLAVE_SUBTEMA_1_1,false)) return nivel1_1.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_1_2,false)) return nivel1_2.class;
                return null;

            case 2:
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_2_1,false)) return nivel2_1.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_2_1_1,false)) return nivel2_2.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_2_1_2,false)) return nivel2_3.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_2_1_3,false)) return nivel2_4.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_2_1_4,false)) return nivel2_5.class;
                return null;

            case 3:
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_3_1,false)) return nivel3_1.class;
                return null;

            case 4:
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_4_1,false)) return nivel4_1.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_4_2,false)) return nivel4_2.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_4_3,false)) return nivel4_3.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_4_4,false)) return nivel4_4.class;
                return null;

            case 5:
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_5_1,false)) return nivel5_1.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_5_2,false)) return nivel5_2.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_5_3,false)) return nivel5_3.class;
                return null;

            case 6:
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_6_1,false)) return nivel6_1.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_6_2,false)) return nivel6_2.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_6_3,false)) return nivel6_3.class;
                if (!manejadorNiveles.obtenerBooleano(Niveles.CLAVE_SUBTEMA_6_4,false)) return nivel6_4.class;
                return null;

            default:
                return null;
        }
    }

    private void validarProgresoONavigar() {
        if (nivelActual == 0) {
            Toast.makeText(this, "Error: Nivel no válido. Volviendo a niveles.", Toast.LENGTH_LONG).show();
            navegarANiveles();
            return;
        }
        if (nivelActual == 7) {
            iniciarExamen();
            return;
        }

        Class<?> subtemaPendiente = obtenerSubtemaPendiente(nivelActual);

        if (subtemaPendiente != null) {
            Toast.makeText(this, "Continuando la lección pendiente...", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(fichas.this, subtemaPendiente);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        } else {
            mostrarAlertaConfirmacion();
        }
    }

    @SuppressLint("MissingSuperCall")
    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else if (binding.fichastema.getVisibility() == View.VISIBLE) {
            binding.fichastema.setVisibility(View.GONE);
            mostrarAlertaConfirmacion();
        } else {
            navegarANiveles();
        }
    }

    private void navegarANiveles() {
        Intent intent = new Intent(fichas.this, Niveles.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        startActivity(intent);
        finish();
    }


    private void mostrarAlertaConfirmacion() {
        String mensaje = "¡Felicidades! Has completado\nla lección. ¿Te gustaría repasar\ncon fichas antes de comenzar\nla prueba final?";

        alerta_ef alert = alerta_ef.nuevaInstancia(
                null,
                mensaje,
                R.drawable.libelula_ficha,
                "Repasar",
                "Examen"
        );
        alert.setCancelable(false);
        alert.setDialogActionListener(this);

        FragmentManager fm = getSupportFragmentManager();
        if (fm.findFragmentByTag(alerta_ef.TAG) == null) {
            alert.show(fm, alerta_ef.TAG);
        }
    }

    @Override
    public void botonAvanzar() {
        cargarFichasPorNivel(nivelActual);

        if (binding.fichastema != null) {
            binding.fichastema.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void botonRegresar() {
        iniciarExamen();
    }


    private void iniciarExamen() {
        Intent intent = new Intent(fichas.this, examen.class);
        intent.putExtra(examen.EXTRA_NIVEL, nivelActual);
        startActivity(intent);
        finish();
    }


    private void cargarFichasPorNivel(int nivel) {
        if (nivel == 0) {
            Toast.makeText(this, "Error: Nivel no válido.", Toast.LENGTH_LONG).show();
            return;
        }

        switch (nivel) {
            case 1: listaFichas = BancoFichas.getFichasNivel1(); break;
            case 2: listaFichas = BancoFichas.getFichasNivel2(); break;
            case 3: listaFichas = BancoFichas.getFichasNivel3(); break;
            case 4: listaFichas = BancoFichas.getFichasNivel4(); break;
            case 5: listaFichas = BancoFichas.getFichasNivel5(); break;
            case 6: listaFichas = BancoFichas.getFichasNivel6(); break;
            default:
                listaFichas = new ArrayList<>();
                Toast.makeText(this, "Nivel " + nivel + " de fichas no encontrado.", Toast.LENGTH_LONG).show();
                iniciarExamen();
                return;
        }

        if (listaFichas.isEmpty()) {
            Toast.makeText(this, "No hay fichas disponibles para el Nivel " + nivel, Toast.LENGTH_LONG).show();
            iniciarExamen();
        } else {
            indiceFichaActual = 0;
            cargarFichaActual();
        }
    }

    private void cargarFichaActual() {
        if (listaFichas != null && indiceFichaActual < listaFichas.size()) {
            EsqueletoFicha ficha = listaFichas.get(indiceFichaActual);

            binding.textView5.setText(ficha.getSubtema());

            String infoClave = ficha.getInfoClave();

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                binding.textView11.setText(Html.fromHtml(infoClave, Html.FROM_HTML_MODE_COMPACT));
            } else {
                binding.textView11.setText(Html.fromHtml(infoClave));
            }

            binding.imageView6.setImageResource(ficha.getImagenResourceId());
        }
    }

    private void siguienteFicha() {
        if (listaFichas == null || listaFichas.isEmpty()) {
            iniciarExamen();
            return;
        }

        if (indiceFichaActual < listaFichas.size() - 1) {
            indiceFichaActual++;
            cargarFichaActual();
        } else {
            iniciarExamen();
        }
    }
}