package com.example.ameku;

import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import com.example.ameku.data.BancoPreguntasAcompletar;
import com.example.ameku.data.EsqueletoOracion;
import com.example.ameku.databinding.ActivityComPalabraBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;


public class ComPalabra extends BaseDrawer {

    private ActivityComPalabraBinding binding;
    private List<EsqueletoOracion> currentEsqueletoOracions;
    private int currentQuestionIndex = 0;
    private int correctAnswers = 0;
    private CountDownTimer timer;
    private long timeLeftInMillis = 10 * 60 * 1000;
    private String currentSubtheme = "4_4";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            getWindow().setStatusBarColor(Color.TRANSPARENT);
        }

        binding = ActivityComPalabraBinding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());

        establecerVisibilidadBotonAtras(false);

        String initialSubtheme = getIntent().getStringExtra("subtema");
        if (initialSubtheme != null) {
            currentSubtheme = initialSubtheme;
        }

        initViews();
        loadSubtheme(currentSubtheme);
        loadCurrentQuestion();
        startTimer();
        setupListeners();
    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
            obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    private void initViews() {
    }

    private void loadSubtheme(String subthemeName) {
        String searchKey = subthemeName;
        if (!searchKey.startsWith("subtema")) {
            searchKey = "subtema" + searchKey;
        }

        Map<String, List<EsqueletoOracion>> questionsBySubtheme = BancoPreguntasAcompletar.getQuestionsBySubtheme();

        if (questionsBySubtheme.containsKey(searchKey)) {
            currentEsqueletoOracions = new ArrayList<>(questionsBySubtheme.get(searchKey));
        } else if (questionsBySubtheme.containsKey("subtema4_4")) {
            currentEsqueletoOracions = new ArrayList<>(questionsBySubtheme.get("subtema4_4"));
            Toast.makeText(this, "Subtema no encontrado. Usando 'subtema4_4'.", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Subtema no encontrado y no hay fallback.", Toast.LENGTH_SHORT).show();
            currentEsqueletoOracions = new ArrayList<>();
        }

        java.util.Collections.shuffle(currentEsqueletoOracions);

        currentQuestionIndex = 0;
        correctAnswers = 0;
    }

    private void loadCurrentQuestion() {
        if (currentEsqueletoOracions == null || currentEsqueletoOracions.isEmpty() || currentQuestionIndex >= currentEsqueletoOracions.size()) {
            goToResults();
            return;
        }

        EsqueletoOracion current = currentEsqueletoOracions.get(currentQuestionIndex);
        binding.textoParte1.setText(current.getParte1());
        binding.respuestaUsuario.setText("");
        binding.textoParte2.setText(current.getParte2());
        binding.button2.setEnabled(false);
    }

    private void setupListeners() {
        binding.button2.setOnClickListener(v -> checkAnswer());

        binding.respuestaUsuario.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}

            @Override
            public void afterTextChanged(Editable s) {
                binding.button2.setEnabled(!s.toString().trim().isEmpty());
            }
        });
    }

    private void checkAnswer() {
        String userAnswer = binding.respuestaUsuario.getText().toString().trim().toLowerCase(Locale.getDefault());

        if (userAnswer.isEmpty()) {
            Toast.makeText(this, "Por favor, introduce una respuesta.", Toast.LENGTH_SHORT).show();
            return;
        }

        if (currentEsqueletoOracions == null || currentQuestionIndex >= currentEsqueletoOracions.size()) {
            goToResults();
            return;
        }

        EsqueletoOracion current = currentEsqueletoOracions.get(currentQuestionIndex);
        String correctAnswer = current.getRespuesta().trim().toLowerCase(Locale.getDefault());

        String normalizedUser = removeAccents(userAnswer);
        String normalizedCorrect = removeAccents(correctAnswer);

        if (normalizedUser.equals(normalizedCorrect)) {
            correctAnswers++;
        }

        currentQuestionIndex++;
        loadCurrentQuestion();
    }

    private String removeAccents(String input) {
        if (input == null || input.isEmpty()) {
            return "";
        }

        String processed = input.toLowerCase(Locale.getDefault());
        String normalized = java.text.Normalizer.normalize(processed, java.text.Normalizer.Form.NFD);

        normalized = normalized.replaceAll("\\p{M}", "");
        normalized = normalized.replaceAll("[()\\[\\]{}.,;:!?¡¿'\"/-]", "");
        normalized = normalized.replaceAll("\\s+", " ").trim();
        normalized = normalized.replaceAll("[^a-z0-9 ]", "");

        return normalized.trim();
    }


    private void startTimer() {
        timer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                int minutes = (int) (millisUntilFinished / 1000) / 60;
                int seconds = (int) (millisUntilFinished / 1000) % 60;

                String timeFormatted = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds);

                String textoCompleto = getString(R.string.puedes_ganarle_al_reloj, timeFormatted);
                binding.textView3.setText(textoCompleto);
            }

            @Override
            public void onFinish() {
                goToResults();
            }
        }.start();
    }
    private void goToResults() {
        if (timer != null) {
            timer.cancel();
        }

        Intent intent = new Intent(ComPalabra.this, resultados.class);

        intent.putExtra("aciertos", correctAnswers);
        intent.putExtra("total", currentEsqueletoOracions != null ? currentEsqueletoOracions.size() : 10);

        String subtemaRecibido = currentSubtheme;
        String claveLimpia = subtemaRecibido.trim();

        if (claveLimpia.startsWith("subtema")) {
            claveLimpia = claveLimpia.substring("subtema".length());
        }

        String activityKey = "ComPalabra_subtema" + claveLimpia;
        intent.putExtra("currentActivity", activityKey);

        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}