package com.example.simplegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {
    TextView txtScore, txtLevel,txtResultTitle;
    Button btnRestart;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);
        txtScore = findViewById(R.id.txtScore);
        txtLevel = findViewById(R.id.txtLevel);
        btnRestart = findViewById(R.id.btnRestart);
        txtResultTitle = findViewById(R.id.txtResultTitle);
        int score = getIntent().getIntExtra("score", 0);
        int total = getIntent().getIntExtra("total", 0);
        String level;
        double percentage = ((double) score / total) * 100;
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String savedLanguage = prefs.getString("language", "English");

        if (savedLanguage.equals("Arabic")){
            txtResultTitle.setText("نتيجة الاختبار");
            btnRestart.setText("اعد الاختبار");
            txtScore.setText("نتيجتك: " + score + " / " + total);
            if (percentage >= 90) {
                level = "متميز";
            }
            else if (percentage >= 70) {
                level = "أعلى من المتوسط";
            }
            else if (percentage >= 50) {
                level = "متوسط";
            }
            else {
                level = "يحتاج الى تحسين";
            }

            txtLevel.setText("مستوى ذكاؤك: " + level);
        }else {
            txtScore.setText("Your Score: " + score + " / " + total);
            if (percentage >= 90) {
                level = "Outstanding";
            }
            else if (percentage >= 70) {
                level = "Above Average";
            }
            else if (percentage >= 50) {
                level = "Average";
            }
            else {
                level = "Needs Improvement";
            }

            txtLevel.setText("IQ Level: " + level);
        }

        btnRestart.setOnClickListener(v -> {

            Intent intent = new Intent(ResultActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}