package com.tunisguide.activities;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.tunisguide.R;
import com.tunisguide.utils.SessionManager;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION = 1800; // ms

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        LinearLayout layoutContent = findViewById(R.id.layoutSplashContent);
        if (layoutContent != null) {
            Animation anim = AnimationUtils.loadAnimation(this, R.anim.anim_splash_fade_in);
            layoutContent.startAnimation(anim);
        }

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Class<?> targetActivity = SessionManager.isLoggedIn(SplashActivity.this)
                    ? MainActivity.class
                    : AuthActivity.class;
            Intent intent = new Intent(SplashActivity.this, targetActivity);
            startActivity(intent);
            finish();
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
        }, SPLASH_DURATION);
    }
}
