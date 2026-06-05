package com.example.simplegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;


public class SplashScreen extends AppCompatActivity {
    TextView slogan;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        slogan = findViewById(R.id.slogan);
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);
        String language = prefs.getString("language", "English");
        if (language.equals("Arabic")){
            slogan.setText("اختبر ذكاءك");
        }

        new Handler().postDelayed(() ->{
            startActivity(new Intent(SplashScreen.this, MainActivity.class));
            finish();
            },2000);


    }
}