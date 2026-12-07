package com.example.ameku.ui.login;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;
import com.example.ameku.R;
import com.example.ameku.databinding.ActivityLoginBinding;
import android.os.Build;
import android.graphics.Color;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.Editable;
import com.example.ameku.registro;
import com.example.ameku.Niveles;
import com.example.ameku.ManejadorNiveles;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        if (binding.userImage != null) {
            Glide.with(this)
                    .asGif()
                    .load(R.drawable.user_login)
                    .into(binding.userImage);
        }

        binding.login.setOnClickListener(v -> iniciarSesion());

        binding.Botonregistro.setOnClickListener(v ->
                startActivity(new Intent(LoginActivity.this, registro.class))
        );

        setupButtonEnabling();
    }

    private void setupButtonEnabling() {
        final View loginButton = binding.login;

        TextWatcher textWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                boolean isEmailValid = !binding.username.getText().toString().trim().isEmpty();
                boolean isPasswordValid = !binding.password.getText().toString().trim().isEmpty();

                loginButton.setEnabled(isEmailValid && isPasswordValid);
            }
        };

        binding.username.addTextChangedListener(textWatcher);
        binding.password.addTextChangedListener(textWatcher);
    }


    private void iniciarSesion() {
        binding.login.setEnabled(false);
        binding.loading.setVisibility(View.VISIBLE);

        String correoIngresado = binding.username.getText().toString().trim();
        String contrasenaIngresada = binding.password.getText().toString().trim();
        boolean valido = true;

        binding.username.setError(null);
        binding.password.setError(null);

        if (TextUtils.isEmpty(correoIngresado)) {
            binding.username.setError("El correo no puede estar vacío");
            valido = false;
        }

        if (TextUtils.isEmpty(contrasenaIngresada)) {
            binding.password.setError("La contraseña no puede estar vacía");
            valido = false;
        }

        if (!valido) {
            binding.loading.setVisibility(View.GONE);
            binding.login.setEnabled(true);
            return;
        }

        SharedPreferences preferences = getSharedPreferences("RegistroPrefs", MODE_PRIVATE);
        String usuariosStr = preferences.getString("usuarios", "[]");

        try {
            JSONArray usuarios = new JSONArray(usuariosStr);
            boolean encontrado = false;
            String nombreActivo = "";

            for (int i = 0; i < usuarios.length(); i++) {
                JSONObject u = usuarios.getJSONObject(i);
                if (u.getString("correo").equalsIgnoreCase(correoIngresado) &&
                        u.getString("contrasena").equals(contrasenaIngresada)) {

                    nombreActivo = u.getString("nombre");
                    encontrado = true;
                    break;
                }
            }

            if (encontrado) {
                ManejadorNiveles manejadorNiveles = new ManejadorNiveles(this);
                String usuarioActivoId = correoIngresado;
                manejadorNiveles.setUsuarioActivoId(usuarioActivoId);

                String CLAVE_NOMBRE_UNICA = ManejadorNiveles.CLAVE_NOMBRE + "_" + usuarioActivoId;
                String CLAVE_CORREO_UNICA = ManejadorNiveles.CLAVE_CORREO + "_" + usuarioActivoId;
                manejadorNiveles.guardarString(CLAVE_NOMBRE_UNICA, nombreActivo);
                manejadorNiveles.guardarString(CLAVE_CORREO_UNICA, correoIngresado);

                Intent intent = new Intent(LoginActivity.this, Niveles.class);
                startActivity(intent);
                finish();
            } else {
                String errorMsg = "Correo o contraseña incorrectos ❌";
                binding.username.setError(errorMsg);
                binding.password.setError(errorMsg);

                binding.loading.setVisibility(View.GONE);
                binding.login.setEnabled(true);
            }

        } catch (JSONException e) {
            e.printStackTrace();

            Toast.makeText(this, "Error de datos: contacte a soporte", Toast.LENGTH_LONG).show();

            binding.loading.setVisibility(View.GONE);
            binding.login.setEnabled(true);
        }
    }
}