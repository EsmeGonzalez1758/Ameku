package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.example.ameku.ui.login.LoginActivity;

public abstract class BaseDrawer extends AppCompatActivity {

    private FrameLayout marcoContenido;
    private DrawerLayout contenedorDrawer;
    private NavigationView vistaNavegacion;
    private ImageView botonAtras;

    private ManejadorNiveles manejadorNiveles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        super.setContentView(R.layout.activity_base_drawer);

        marcoContenido = findViewById(R.id.content_frame);
        contenedorDrawer = findViewById(R.id.drawer_layout);
        vistaNavegacion = findViewById(R.id.nav_view);

        manejadorNiveles = new ManejadorNiveles(this);

        configurarDraweryBarra();

        actualizarDatosCabeceraDrawer();
    }

    @Override
    protected void onResume() {
        super.onResume();
        actualizarDatosCabeceraDrawer();
    }

    @Override
    public void setContentView(int layoutResID) {
        if (marcoContenido != null) {
            getLayoutInflater().inflate(layoutResID,marcoContenido, true);
        } else {
            super.setContentView(layoutResID);
        }
    }

    protected void inyectarLayoutContenido(View vistaContenido) {
        if (marcoContenido != null) {
            marcoContenido.removeAllViews();
            marcoContenido.addView(vistaContenido);
        }
    }

    protected void establecerVisibilidadBotonAtras(boolean visible) {
        if (botonAtras != null) {
            botonAtras.setVisibility(visible ? View.VISIBLE : View.GONE);
        }
    }

    private void configurarDraweryBarra() {
        View menuSuperior = findViewById(R.id.menu_superior_reutilizable);

        ImageView menuButton = menuSuperior.findViewById(R.id.menu_button);
        if (menuButton != null) {
            menuButton.setOnClickListener(v -> contenedorDrawer.openDrawer(GravityCompat.START));
        }

        botonAtras = menuSuperior.findViewById(R.id.imageButton3);
        if (botonAtras != null) {
            botonAtras.setOnClickListener(v -> onBackPressed());
        }

        vistaNavegacion.post(() -> {
            DisplayMetrics metricasPantalla = getResources().getDisplayMetrics();


            int desiredWidth = (int) (metricasPantalla.widthPixels * 0.75);

            ViewGroup.LayoutParams layoutParams = vistaNavegacion.getLayoutParams();
            layoutParams.width = desiredWidth;
            vistaNavegacion.setLayoutParams(layoutParams);

            ajustarEspaciador();
        });

        View vistaCabecera = vistaNavegacion.getHeaderView(0);
        if (vistaCabecera != null) {
            TextView logoutButton = vistaCabecera.findViewById(R.id.cerrarSesion);

            if (logoutButton != null) {
                logoutButton.setOnClickListener(v -> {
                    contenedorDrawer.closeDrawer(GravityCompat.START);


                    Intent intent = new Intent(this, LoginActivity.class);
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                });
            }
        }
    }

    private void ajustarEspaciador() {
        if (vistaNavegacion == null) return;
        View vistaCabecera = vistaNavegacion.getHeaderView(0);
        if (vistaCabecera == null) return;

        View espaciador = vistaCabecera.findViewById(R.id.espaciador);
        View vistaCorreo = vistaCabecera.findViewById(R.id.txtCorreo);
        View vistaLogout = vistaCabecera.findViewById(R.id.cerrarSesion);

        if (espaciador == null || vistaCorreo == null || vistaLogout == null) {
            return;
        }

        vistaCabecera.post(() -> {
            DisplayMetrics metricasPantalla = getResources().getDisplayMetrics();
            int alturaPantalla = metricasPantalla.heightPixels;

            int fondoCorreo = vistaCorreo.getBottom();

            int alturaLogout = vistaLogout.getHeight();
            int margenInferiorLogout = (int) (20 * metricasPantalla.density);

            int paddingSuperiorCabecera = (int) (10 * metricasPantalla.density);


            int alturaEspacio = alturaPantalla - fondoCorreo - alturaLogout - margenInferiorLogout - paddingSuperiorCabecera;

            if (alturaEspacio > 0) {
                ViewGroup.LayoutParams params = espaciador.getLayoutParams();
                params.height = alturaEspacio;
                espaciador.setLayoutParams(params);
            }
        });
    }

    private void actualizarDatosCabeceraDrawer() {
        if (vistaNavegacion == null || manejadorNiveles == null) return;

        View headerView = vistaNavegacion.getHeaderView(0);
        if (headerView == null) return;

        TextView tvNombre = headerView.findViewById(R.id.txtNombre);
        TextView tvCorreo = headerView.findViewById(R.id.txtCorreo);

        String usuarioActivoId = manejadorNiveles.obtenerUsuarioActivoId();
        String CLAVE_NOMBRE_UNICA = manejadorNiveles.CLAVE_NOMBRE + "_" + usuarioActivoId;
        String CLAVE_CORREO_UNICA = manejadorNiveles.CLAVE_CORREO + "_" + usuarioActivoId;

        String nombre = manejadorNiveles.obtenerString(CLAVE_NOMBRE_UNICA, "Usuario Invitado");
        String correo = manejadorNiveles.obtenerString(CLAVE_CORREO_UNICA, "correo@ameku.com");


        if (tvNombre != null) {
            tvNombre.setText(nombre);
        }
        if (tvCorreo != null) {
            tvCorreo.setText(correo);
        }
    }

    public ImageView obtenerBotonAtras() {
        return botonAtras;
    }

    @Override
    public void onBackPressed() {
        if (contenedorDrawer != null && contenedorDrawer.isDrawerOpen(GravityCompat.START)) {
            contenedorDrawer.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    public DrawerLayout obtenerContenedorDrawer() {
        return contenedorDrawer;
    }
}