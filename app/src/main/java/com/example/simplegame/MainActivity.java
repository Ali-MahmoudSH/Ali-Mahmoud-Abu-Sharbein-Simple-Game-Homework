package com.example.simplegame;

import android.content.Intent;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;


public class MainActivity extends AppCompatActivity {


    Button SettingsBtn,StartGameBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        StartGameBtn = findViewById(R.id.btn_startGame);
        SettingsBtn = findViewById(R.id.btn_settings);
        applyLanguage();
        StartGameBtn.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, GameScreen.class);
            startActivity(i);
        });

        SettingsBtn.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, SettingsActivity.class);
            startActivity(intent);
        });
    }
    private void applyLanguage() {
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String savedLanguage = prefs.getString("language", "English");

        if (savedLanguage.equals("Arabic")){
            StartGameBtn.setText("ابدأ اللعبة");
            SettingsBtn.setText("الإعدادات");
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        applyLanguage();
    }
}