package com.example.simplegame;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

public class SettingsActivity extends AppCompatActivity {
    TextView tvLanguage, tvDifficulty;
    RadioGroup radioLanguage, radioDifficulty;
    Button btnSave;
    String language, difficulty;
    RadioButton rbEasy, rbMedium, rbHard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
        tvLanguage = findViewById(R.id.tv_language);
        tvDifficulty = findViewById(R.id.tv_difficulty);
        radioLanguage = findViewById(R.id.radio_language);
        radioDifficulty = findViewById(R.id.radio_difficulty);
        rbEasy = findViewById(R.id.rb_easy);
        rbMedium = findViewById(R.id.rb_medium);
        rbHard = findViewById(R.id.rb_hard);
        btnSave = findViewById(R.id.btnSave);

        loadCurrentPreferences();

        btnSave.setOnClickListener(v -> savePreferences());
    }

    private void loadCurrentPreferences() {

        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String savedLanguage = prefs.getString("language", "English");

        String savedDifficulty = prefs.getString("difficulty", "Easy");

        if (savedLanguage.equals("English")) {
            radioLanguage.check(R.id.rb_english);
        } else {
            radioLanguage.check(R.id.rb_arabic);
            applyLanguage();
        }

        if (savedDifficulty.equals("Easy")) {
            radioDifficulty.check(R.id.rb_easy);
        } else if (savedDifficulty.equals("Medium")) {
            radioDifficulty.check(R.id.rb_medium);
        } else {
            radioDifficulty.check(R.id.rb_hard);
        }
    }

    private void savePreferences() {
        int selectedDifficulty = radioDifficulty.getCheckedRadioButtonId();

        if (selectedDifficulty == R.id.rb_easy) {
            difficulty = "Easy";
        }
        else if (selectedDifficulty == R.id.rb_medium) {
            difficulty = "Medium";
        }
        else {
            difficulty = "Hard";
        }
        int selectedLanguage = radioLanguage.getCheckedRadioButtonId();

        if (selectedLanguage == R.id.rb_english) {
            language = "English";
        }
        else {
            language = "Arabic";
        }

        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        SharedPreferences.Editor editor = prefs.edit();

        editor.putString("language", language);
        editor.putString("difficulty", difficulty);
        editor.apply();
        finish();
    }
    private void applyLanguage() {
        tvLanguage.setText("اختر اللغة");
        tvDifficulty.setText("اختر الصعوبة");
        rbEasy.setText("سهل");
        rbMedium.setText("متوسط");
        rbHard.setText("صعب");
        btnSave.setText("حفظ");
    }
}