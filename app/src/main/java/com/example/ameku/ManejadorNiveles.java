package com.example.ameku;

import android.content.Context;
import android.content.SharedPreferences;

public class ManejadorNiveles {
    private static final String PREFS_NAME = "ProgresoNiveles";
    private SharedPreferences sharedPreferences;
    public static final String CLAVE_USUARIO_ACTIVO = "usuario_activo_id";
    public static final String CLAVE_NOMBRE = "nombre_usuario";
    public static final String CLAVE_CORREO = "correo_usuario";

    public ManejadorNiveles(Context context) {
        sharedPreferences = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
    }

    public String obtenerUsuarioActivoId() {
        return sharedPreferences.getString(CLAVE_USUARIO_ACTIVO, "");
    }

    public void setUsuarioActivoId(String userId) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(CLAVE_USUARIO_ACTIVO, userId);
        editor.apply();
    }

    private String generarClaveDeProgreso(String claveOriginal) {
        String userId = obtenerUsuarioActivoId();
        if (userId.isEmpty()) {
            return claveOriginal;
        }
        return  claveOriginal+ "_" + userId;
    }


    public void guardarString(String key, String value) {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(key, value);
        editor.apply();
    }

    public String obtenerString(String key, String defaultValue) {
        return sharedPreferences.getString(key, defaultValue);
    }

    public void guardarBooleano(String clave, boolean valor) {
        String claveunica = generarClaveDeProgreso(clave);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean(claveunica, valor);
        editor.apply();
    }

    public boolean obtenerBooleano(String clave, boolean valorDefault) {
        String claveUnica = generarClaveDeProgreso(clave);
        return sharedPreferences.getBoolean(claveUnica, valorDefault);
    }
    public void cerrarSesion() {
        setUsuarioActivoId("");
    }
}