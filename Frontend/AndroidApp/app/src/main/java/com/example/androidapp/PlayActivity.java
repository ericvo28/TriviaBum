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
import org.json.JSONArray;
import com.android.volley.toolbox.JsonArrayRequest;

import androidx.appcompat.app.AppCompatActivity;

public class PlayActivity extends AppCompatActivity {

    private Button choice1Button;
    private Button choice2Button;
    private Button choice3Button;
    private Button choice4Button;
    private TextView questionTextbox;
    private ProgressBar timerProgressBar;
    private int currentQuestionIndex = 0;  // To keep track of the current question
    private static final long COUNTDOWN_TIME = 30000; // 30 seconds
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

        // Specify the URL of your backend API that fetches multiple-choice questions
        String apiUrl = "https://coms-309-041.class.las.iastate.edu:8080/multiplechoicequestion/" + "1"; // for now only loads ID 1 related multiple choice question

        // Make a GET request using Volley to fetch the question data
        RequestQueue queue = Volley.newRequestQueue(this);
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET, apiUrl, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        try {
                            // Check if there are questions available
                            if (currentQuestionIndex < response.length()) {
                                // Get the current question from the JSON array
                                JSONObject questionObject = response.getJSONObject(currentQuestionIndex);

                                // Extract question and answer choices from the JSON object
                                String question = questionObject.getString("question");
                                String choice1 = questionObject.getString("choice1");
                                String choice2 = questionObject.getString("choice2");
                                String choice3 = questionObject.getString("choice3");
                                String choice4 = questionObject.getString("choice4");

                                // Display the question and answer choices
                                questionTextbox.setText(question);
                                choice1Button.setText(choice1);
                                choice2Button.setText(choice2);
                                choice3Button.setText(choice3);
                                choice4Button.setText(choice4);

                                // Increment the current question index for the next question
                                currentQuestionIndex++;
                            } else {
                                // No more questions, navigate to the leaderboard activity
                                startActivity(new Intent(PlayActivity.this, LeaderboardActivity.class));
                                finish();  // Close the current activity
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error responses here
                        error.printStackTrace();
                    }
                }
        );

        // Add the request to the RequestQueue
        queue.add(jsonArrayRequest);
    }

    private void checkAnswer(int selectedChoice) {
        // Fetch the correct answer from the server or use a local variable
        // For demonstration purposes, assuming you have a global variable named "correctAnswer"
        // that stores the correct answer index (1, 2, 3, or 4).
        int correctAnswer = getCorrectAnswerFromServer(); // Replace with your logic

        if (selectedChoice == correctAnswer) {
            // Correct answer logic (you can update score, etc.)

            // Load the next question
            loadQuestion();
        } else {
            // Incorrect answer logic

            // Start the leaderboard activity
            startActivity(new Intent(PlayActivity.this, LeaderboardActivity.class));
            finish();  // Close the current activity
        }
    }

    // Replace this method with actual logic to fetch the correct answer from the server
    private int getCorrectAnswerFromServer() {
        // Example: Assume correct answer index is stored in the server response
        // Modify this based on your actual server response structure
        return 2; // Replace with actual correct answer index (1, 2, 3, or 4)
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

