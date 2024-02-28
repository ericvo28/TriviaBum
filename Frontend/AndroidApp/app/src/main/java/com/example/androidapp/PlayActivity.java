package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ProgressBar;

import android.os.CountDownTimer;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;

public class PlayActivity extends AppCompatActivity {

    private Button choice1Button;
    private Button choice2Button;
    private Button choice3Button;
    private Button choice4Button;
    private TextView questionTextbox;
    private ProgressBar timerProgressBar;
    private int currentQuestionIndex = 0;  // To keep track of the current question
    private static final long COUNTDOWN_TIME = 15000; // 15 seconds
    private CountDownTimer countDownTimer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gamescreen);

        // Initialize UI elements
        choice1Button = findViewById(R.id.choice1Button);
        choice2Button = findViewById(R.id.choice2Button);
        choice3Button = findViewById(R.id.choice3Button);
        choice4Button = findViewById(R.id.choice4Button);
        questionTextbox = findViewById(R.id.questionTextbox);
        timerProgressBar = findViewById(R.id.timerProgressBar);

        choice1Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(1);
            }
        });

        choice2Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(2);
            }
        });

        choice3Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(3);
            }
        });

        choice4Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                checkAnswer(4);
            }
        });

        // Load the first question and start the timer
        loadQuestion();
        startTimer();
    }

    private void loadQuestion() {
        // Reset the timer and progress bar
        resetTimer();

        // Fetch question data from your data source
        //String[] questions = getResources().getStringArray(R.array.trivia_questions);

//        if (currentQuestionIndex < questions.length) {
//            // Display the question
//           // questionTextbox.setText(questions[currentQuestionIndex]);
//
//            // Fetch and display answer choices based on the current question index
//
//            // Increment the current question index for the next question
//            currentQuestionIndex++;
//        } else {
//            // No more questions, navigate to the leaderboard activity
//            startActivity(new Intent(PlayActivity.this, LeaderboardActivity.class));
//            finish();  // Close the current activity
//        }
    }

    private void checkAnswer(int selectedChoice) {
        // Implement logic to check if the selected choice is correct

        // Load the next question
        loadQuestion();
    }

    private void startTimer() {
        countDownTimer = new CountDownTimer(COUNTDOWN_TIME, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                // Update the progress bar based on the remaining time
                int progress = (int) (millisUntilFinished / 1000);
                timerProgressBar.setProgress(progress);
            }

            @Override
            public void onFinish() {
                // Time's up, start the leaderboard activity
                startActivity(new Intent(PlayActivity.this, LeaderboardActivity.class));
                finish();  // Close the current activity
            }
        }.start();
    }

    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        // Reset progress bar to max
        timerProgressBar.setProgress(timerProgressBar.getMax());

        // Start the timer again
        startTimer();
    }

    @Override
    protected void onDestroy() {
        // Cancel the timer to avoid memory leaks
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.onDestroy();
    }


}

