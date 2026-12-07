package com.example.ameku;

import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Handler;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.core.view.GravityCompat;
import com.bumptech.glide.Glide;
import com.example.ameku.data.BancoMemorama;
import com.example.ameku.databinding.ActivityMemoramaBinding;
import java.util.ArrayList;
import java.util.List;

public class memorama extends BaseDrawer {
    private ActivityMemoramaBinding binding;
    private List<ImageView> cards = new ArrayList<>();
    private CountDownTimer countDownTimer;
    private long timeLeftInMillis = 15000;
    private String currentSubtemaId;
    private List<Integer> cardImages;
    private ImageView firstCard = null;
    private ImageView secondCard = null;
    private int matchesFound = 0;
    private final int totalPairs = 4;
    private boolean isBusy = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMemoramaBinding.inflate(getLayoutInflater());

        inyectarLayoutContenido(binding.getRoot());
        establecerVisibilidadBotonAtras(false);

        currentSubtemaId = getIntent().getStringExtra("subtemaId");
        if (currentSubtemaId == null || currentSubtemaId.isEmpty()) {
            Toast.makeText(this, "ERROR: No se especificó el subtema para Memorama.", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        Glide.with(this)
                .asGif()
                .load(R.drawable.ojos)
                .into(binding.imageViewEyes);

        try {
            cardImages = BancoMemorama.generarCartasParaJuego(currentSubtemaId);

            if (cardImages.size() != binding.gridMemorama.getChildCount() || cardImages.size() == 0) {
                throw new IllegalStateException("El banco de imágenes no devolvió 8 cartas para el subtema: " + currentSubtemaId);
            }
        } catch (Exception e) {
            Toast.makeText(this, "Error al cargar imágenes para el subtema. Asegúrese de que el ID existe: " + currentSubtemaId, Toast.LENGTH_LONG).show();
            e.printStackTrace();
            finish();
            return;
        }

        for (int i = 0; i < binding.gridMemorama.getChildCount(); i++) {
            ImageView card = (ImageView) binding.gridMemorama.getChildAt(i);
            cards.add(card);

            card.setTag(cardImages.get(i));
            card.setOnClickListener(this::onCardClick);

            card.setImageResource(R.drawable.card_back);

            card.setTag(R.id.tag_card_matched, null);
        }

        startTimer();
    }

    @Override
    public void onBackPressed() {
        if (obtenerContenedorDrawer() != null && obtenerContenedorDrawer().isDrawerOpen(GravityCompat.START)) {
           obtenerContenedorDrawer().closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }


    private void onCardClick(View view) {
        if (isBusy) {
            return;
        }

        ImageView currentCard = (ImageView) view;

        if (currentCard == firstCard) {
            return;
        }

        if (currentCard.getTag(R.id.tag_card_matched) != null) {
            return;
        }

        int imageId = (Integer) currentCard.getTag();
        currentCard.setImageResource(imageId);

        if (firstCard == null) {
            firstCard = currentCard;
        } else {
            secondCard = currentCard;
            isBusy = true;
            checkForMatch();
        }
    }

    private void checkForMatch() {
        if (firstCard.getTag().equals(secondCard.getTag())) {
            matchesFound++;

            firstCard.setTag(R.id.tag_card_matched, true);
            secondCard.setTag(R.id.tag_card_matched, true);

            firstCard = null;
            secondCard = null;
            isBusy = false;

            if (matchesFound == totalPairs) {
                gameOver(true);
            }

        } else {
            new Handler().postDelayed(() -> {
                if (firstCard != null) firstCard.setImageResource(R.drawable.card_back);
                if (secondCard != null) secondCard.setImageResource(R.drawable.card_back);

                firstCard = null;
                secondCard = null;
                isBusy = false;
            }, 1000);
        }
    }


    private void startTimer() {
        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                updateTimerText();
            }

            @Override
            public void onFinish() {
                timeLeftInMillis = 0;
                updateTimerText();
                gameOver(false);
            }
        }.start();
    }

    private void updateTimerText() {
        int minutes = (int) (timeLeftInMillis / 1000) / 60;
        int seconds = (int) (timeLeftInMillis / 1000) % 60;

        String timeFormatted = String.format("%02d:%02d", minutes, seconds);
        String textoCompleto = getString(R.string.puedes_ganarle_al_reloj, timeFormatted);

        binding.textViewTimer.setText(textoCompleto);
    }


    private void gameOver(boolean win) {
        mostrarResultados();
    }

    private void mostrarResultados() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        Intent intent = new Intent(memorama.this, resultados.class);

        intent.putExtra("aciertos", matchesFound);
        intent.putExtra("total", totalPairs);

        if (currentSubtemaId != null) {
            String claveLimpia = currentSubtemaId.trim();

            if (claveLimpia.startsWith("subtema")) {
                claveLimpia = claveLimpia.substring("subtema".length());
            }

            String activityKey = "memorama_subtema" + claveLimpia;
            intent.putExtra("currentActivity", activityKey);

        } else {
            intent.putExtra("currentActivity", "memorama_default");
        }

        startActivity(intent);
        finish();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }
}