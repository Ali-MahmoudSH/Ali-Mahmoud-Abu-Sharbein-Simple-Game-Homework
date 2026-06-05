package com.example.simplegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.simplegame.models.Question;

public class GameScreen extends AppCompatActivity {
    TextView txtQuestionNumber, txtQuestion;

    RadioGroup radioGroup;

    RadioButton rb1, rb2, rb3, rb4;

    Button btnNext;

    Question[] questions;

    int currentQuestionIndex = 0;
    int score = 0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game_screen);
        txtQuestionNumber = findViewById(R.id.txtQuestionNumber);
        txtQuestion = findViewById(R.id.txtQuestion);

        radioGroup = findViewById(R.id.radioGroup);

        rb1 = findViewById(R.id.rb1);
        rb2 = findViewById(R.id.rb2);
        rb3 = findViewById(R.id.rb3);
        rb4 = findViewById(R.id.rb4);

        btnNext = findViewById(R.id.btnNext);

        createQuestions();

        loadQuestion();

        btnNext.setOnClickListener(v -> {

            int selectedId = radioGroup.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(GameScreen.this, "Please select an answer", Toast.LENGTH_SHORT).show();
                return;
            }

            int selectedAnswer = radioGroup.indexOfChild(findViewById(selectedId));

            if (selectedAnswer == questions[currentQuestionIndex].getCorrectAnswer()) {
                score++;
            }

            currentQuestionIndex++;

            if (currentQuestionIndex < questions.length) {
                loadQuestion();
                radioGroup.clearCheck();

            } else {

                Intent intent =
                        new Intent(GameScreen.this, ResultActivity.class);

                intent.putExtra("score", score);
                intent.putExtra("total", questions.length);

                startActivity(intent);
                finish();
            }
        });
    }

    private void loadQuestion() {
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String savedDifficulty = prefs.getString("difficulty", "Easy");
        String savedLanguage = prefs.getString("language", "English");
        Question q = questions[currentQuestionIndex];
        if (savedLanguage.equals("Arabic")){
            btnNext.setText("التالي");
            if (savedDifficulty.equals("Easy")){
                txtQuestionNumber.setText("السؤال " + (currentQuestionIndex + 1) + ": سهل");
            } else if (savedDifficulty.equals("Medium")) {
                txtQuestionNumber.setText("السؤال " + (currentQuestionIndex + 1) + ": متوسط");
            }else {
                txtQuestionNumber.setText("السؤال " + (currentQuestionIndex + 1) + ": صعب");
            }
        }else {
            if (savedDifficulty.equals("Easy")){
                txtQuestionNumber.setText("Question " + (currentQuestionIndex + 1) + ": Easy");
            } else if (savedDifficulty.equals("Medium")) {
                txtQuestionNumber.setText("Question " + (currentQuestionIndex + 1) + ": Medium");
            }else {
                txtQuestionNumber.setText("Question " + (currentQuestionIndex + 1) + ": Hard");
            }
        }



        txtQuestion.setText(q.getQuestion());

        rb1.setText(q.getOptions()[0]);
        rb2.setText(q.getOptions()[1]);
        rb3.setText(q.getOptions()[2]);
        rb4.setText(q.getOptions()[3]);
    }

    private void createQuestions() {
        SharedPreferences prefs = getSharedPreferences("GamePrefs", MODE_PRIVATE);

        String savedDifficulty = prefs.getString("difficulty", "Easy");
        String savedLanguage = prefs.getString("language","English");
        if (savedLanguage.equals("Arabic")) {
            if (savedDifficulty.equals("Easy")) {
                questions = new Question[]{

                        new Question(
                                "2, 4, 8, 16, ?",
                                new String[]{
                                        "24",
                                        "32",
                                        "18",
                                        "20"
                                },
                                1
                        ),

                        new Question(
                                "5, 10, 20, 40, ?",
                                new String[]{
                                        "45",
                                        "60",
                                        "80",
                                        "100"
                                },
                                2
                        ),
                        new Question(
                                "ما الرقم المختلف ؟",
                                new String[]{
                                        "3",
                                        "5",
                                        "7",
                                        "8"
                                },
                                3
                        ),

                        new Question(
                                "10 + 15 = ?",
                                new String[]{
                                        "20",
                                        "25",
                                        "30",
                                        "35"
                                },
                                1
                        ),

                        new Question(
                                "2, 4, 6, 8, ?",
                                new String[]{
                                        "10",
                                        "12",
                                        "14",
                                        "16"
                                },
                                0
                        )
                };
            } else if (savedDifficulty.equals("Medium")) {
                questions = new Question[]{

                        new Question(
                                "3, 6, 12, 24, ?",
                                new String[]{
                                        "36",
                                        "42",
                                        "48",
                                        "60"
                                },
                                2
                        ),

                        new Question(
                                "إذا كانت كل الزهور ورود وكل الورود نباتات, \n" +
                                        "فإن كل الزهور:",
                                new String[]{
                                        "أشجار",
                                        "نباتات",
                                        "حيوانات",
                                        "بذور"
                                },
                                1
                        ),

                        new Question(
                                "جد المختلف:",
                                new String[]{
                                        "مثلث",
                                        "مربع",
                                        "دائرة",
                                        "كتاب"
                                },
                                3
                        ),

                        new Question(
                                "20, 18, 16, 14, ?",
                                new String[]{
                                        "12",
                                        "10",
                                        "8",
                                        "15"
                                },
                                0
                        ),

                        new Question(
                                "1, 4, 9, 16, ?",
                                new String[]{
                                        "20",
                                        "24",
                                        "25",
                                        "36"
                                },
                                2
                        )
                };
            } else {
                questions = new Question[]{

                        new Question(
                                "1, 1, 2, 3, 5, 8, ?",
                                new String[]{
                                        "10",
                                        "11",
                                        "13",
                                        "15"
                                },
                                2
                        ),

                        new Question(
                                "2, 6, 12, 20, 30, ?",
                                new String[]{
                                        "40",
                                        "42",
                                        "44",
                                        "48"
                                },
                                1
                        ),

                        new Question(
                                "إذا كانت الساعة 3:15.\n" +
                                        "ما الزاوية بين عقرب الساعات وعقرب الدقائق؟",
                                new String[]{
                                        "0°",
                                        "7.5°",
                                        "15°",
                                        "22.5°"
                                },
                                1
                        ),

                        new Question(
                                "إذا كانت cat = 24,\n" +
                                        "DOG = 26,\n" +
                                        "\n" +
                                        "فإن BIRD = ?",
                                new String[]{
                                        "30",
                                        "31",
                                        "32",
                                        "33"
                                },
                                3
                        ),

                        new Question(
                                "ما العدد المناسب مكان علامة الاستفهام؟\n" +
                                        "\n" +
                                        "2 → 4\n" +
                                        "3 → 9\n" +
                                        "4 → 16\n" +
                                        "5 → ?",
                                new String[]{
                                        "20",
                                        "25",
                                        "30",
                                        "36"
                                },
                                1
                        )
                };
            }
        }else {
            if (savedDifficulty.equals("Easy")) {
                questions = new Question[]{

                        new Question(
                                "2, 4, 8, 16, ?",
                                new String[]{
                                        "24",
                                        "32",
                                        "18",
                                        "20"
                                },
                                1
                        ),

                        new Question(
                                "5, 10, 20, 40, ?",
                                new String[]{
                                        "45",
                                        "60",
                                        "80",
                                        "100"
                                },
                                2
                        ),
                        new Question(
                                "Which number is different?",
                                new String[]{
                                        "3",
                                        "5",
                                        "7",
                                        "8"
                                },
                                3
                        ),

                        new Question(
                                "10 + 15 = ?",
                                new String[]{
                                        "20",
                                        "25",
                                        "30",
                                        "35"
                                },
                                1
                        ),

                        new Question(
                                "2, 4, 6, 8, ?",
                                new String[]{
                                        "10",
                                        "12",
                                        "14",
                                        "16"
                                },
                                0
                        )
                };
            } else if (savedDifficulty.equals("Medium")) {
                questions = new Question[]{

                        new Question(
                                "3, 6, 12, 24, ?",
                                new String[]{
                                        "36",
                                        "42",
                                        "48",
                                        "60"
                                },
                                2
                        ),

                        new Question(
                                "If all roses are flowers and all flowers are plants,\n" +
                                        "then all roses are:",
                                new String[]{
                                        "Trees",
                                        "Plants",
                                        "Animals",
                                        "Seeds"
                                },
                                1
                        ),

                        new Question(
                                "Find the odd one out:",
                                new String[]{
                                        "Triangle",
                                        "Square",
                                        "Circle",
                                        "Book"
                                },
                                3
                        ),

                        new Question(
                                "20, 18, 16, 14, ?",
                                new String[]{
                                        "12",
                                        "10",
                                        "8",
                                        "15"
                                },
                                0
                        ),

                        new Question(
                                "1, 4, 9, 16, ?",
                                new String[]{
                                        "20",
                                        "24",
                                        "25",
                                        "36"
                                },
                                2
                        )
                };
            } else {
                questions = new Question[]{

                        new Question(
                                "1, 1, 2, 3, 5, 8, ?",
                                new String[]{
                                        "10",
                                        "11",
                                        "13",
                                        "15"
                                },
                                2
                        ),

                        new Question(
                                "2, 6, 12, 20, 30, ?",
                                new String[]{
                                        "40",
                                        "42",
                                        "44",
                                        "48"
                                },
                                1
                        ),

                        new Question(
                                "A clock shows 3:15.\n" +
                                        "What is the angle between the hour and minute hands?",
                                new String[]{
                                        "0°",
                                        "7.5°",
                                        "15°",
                                        "22.5°"
                                },
                                1
                        ),

                        new Question(
                                "If CAT = 24,\n" +
                                        "DOG = 26,\n" +
                                        "\n" +
                                        "then BIRD = ?",
                                new String[]{
                                        "30",
                                        "31",
                                        "32",
                                        "33"
                                },
                                3
                        ),

                        new Question(
                                "Which number replaces the question mark?\n" +
                                        "\n" +
                                        "2 → 4\n" +
                                        "3 → 9\n" +
                                        "4 → 16\n" +
                                        "5 → ?",
                                new String[]{
                                        "20",
                                        "25",
                                        "30",
                                        "36"
                                },
                                1
                        )
                };
            }
        }


    }
}