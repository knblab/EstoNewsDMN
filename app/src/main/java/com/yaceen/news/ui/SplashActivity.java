package com.yaceen.news.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import com.yaceen.news.R;

public class SplashActivity extends AppCompatActivity {
    private static final int SPLASH_DURATION = 3000; // 3 secondes

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Masquer la barre d'action si elle existe
        if (getSupportActionBar() != null) {
            getSupportActionBar().hide();
        }

        // Rediriger vers HomeActivity après le délai
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, HomeActivity.class);
            startActivity(intent);
            finish(); // Fermer SplashActivity pour qu'on ne puisse pas y revenir avec le bouton retour
        }, SPLASH_DURATION);
    }
}

