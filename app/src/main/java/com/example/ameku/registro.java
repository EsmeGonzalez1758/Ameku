package com.example.ameku;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Patterns;
import android.view.View;
import android.widget.ImageView;
import android.graphics.Color;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.bumptech.glide.Glide;
import com.example.ameku.databinding.ActivityRegistroBinding;
import com.example.ameku.ui.login.LoginActivity;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class registro extends AppCompatActivity {

    private ActivityRegistroBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityRegistroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        ViewCompat.setOnApplyWindowInsetsListener(binding.getRoot(), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ImageView gifImageView = binding.nuevoUsuario;
        Glide.with(this)
                .asGif()
                .load(R.drawable.nuevousuario)
                .into(gifImageView);

        binding.confirmarR.setOnClickListener(v -> validarYRegistrar());
    }

    private void validarYRegistrar() {
        String nombre = binding.nombrec.getEditText().getText().toString().trim();
        String correo = binding.correoe.getEditText().getText().toString().trim();
        String contrasena = binding.cotrasena.getEditText().getText().toString().trim();
        String confirmar = binding.confirmar.getEditText().getText().toString().trim();

        boolean valido = true;

        binding.nombrec.setError(null);
        binding.correoe.setError(null);
        binding.cotrasena.setError(null);
        binding.confirmar.setError(null);

        if (TextUtils.isEmpty(nombre)) {
            binding.nombrec.setError("El nombre no puede estar vacío");
            valido = false;
        } else if (!nombre.contains(" ")) {
            binding.nombrec.setError("Debes ingresar nombre y apellido");
            valido = false;
        }


        if (TextUtils.isEmpty(correo)) {
            binding.correoe.setError("El correo no puede estar vacío");
            valido = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(correo).matches()) {
            binding.correoe.setError("Correo inválido");
            valido = false;
        } else if (!correo.endsWith("@gmail.com") && !correo.endsWith("@outlook.com") && !correo.endsWith("@hotmail.com")) {
            binding.correoe.setError("Usa Gmail, Outlook o Hotmail");
            valido = false;
        }

        if (TextUtils.isEmpty(contrasena)) {
            binding.cotrasena.setError("La contraseña no puede estar vacía");
            valido = false;
        } else if (contrasena.length() < 6) {
            binding.cotrasena.setError("Debe tener al menos 6 caracteres");
            valido = false;
        }

        if (TextUtils.isEmpty(confirmar)) {
            binding.confirmar.setError("Confirma tu contraseña");
            valido = false;
        } else if (!confirmar.equals(contrasena)) {
            binding.confirmar.setError("Las contraseñas no coinciden");
            valido = false;
        }

        if (!valido) return;

        SharedPreferences preferences = getSharedPreferences("RegistroPrefs", MODE_PRIVATE);
        String usuariosStr = preferences.getString("usuarios", "[]");

        try {
            JSONArray usuarios = new JSONArray(usuariosStr);


            for (int i = 0; i < usuarios.length(); i++) {
                JSONObject u = usuarios.getJSONObject(i);
                if (u.getString("correo").equalsIgnoreCase(correo)) {
                    binding.correoe.setError("Este correo ya está registrado");
                    return;
                }
            }

            JSONObject nuevoUsuario = new JSONObject();
            nuevoUsuario.put("nombre", nombre);
            nuevoUsuario.put("correo", correo);
            nuevoUsuario.put("contrasena", contrasena);

            usuarios.put(nuevoUsuario);

            SharedPreferences.Editor editor = preferences.edit();
            editor.putString("usuarios", usuarios.toString());
            editor.apply();

            mostrarDialogoExito();

        } catch (JSONException e) {
            e.printStackTrace();
            Toast.makeText(this, "Error interno al guardar datos.", Toast.LENGTH_SHORT).show();
        }
    }


    private void mostrarDialogoExito() {
        AlertDialog.Builder builder = new AlertDialog.Builder(registro.this, R.style.DialogTheme);

        View dialogoView = getLayoutInflater().inflate(R.layout.dialogo_registro_exitoso, null);
        builder.setView(dialogoView);

        ImageView gifImageView = dialogoView.findViewById(R.id.dialogoGif);
        Glide.with(this)
                .asGif()
                .load(R.drawable.registro)
                .into(gifImageView);


        final AlertDialog dialogo = builder.create();
        dialogo.show();

        dialogo.setCanceledOnTouchOutside(false);
        dialogo.setCancelable(false);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (dialogo.isShowing()) {
                dialogo.dismiss();
            }

            Intent intent = new Intent(registro.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }, 2000);
    }
}