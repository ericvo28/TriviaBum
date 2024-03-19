package com.example.androidapp;

import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.example.androidapp.GameMenuActivity;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.sql.SQLOutput;
import java.util.Random;
import com.example.androidapp.AccountSettingsActivity;

public class PlayActivity extends AppCompatActivity {

    private Button choice1Button;
    private Button choice2Button;
    private Button choice3Button;
    private Button choice4Button;
    private TextView questionTextbox;
    private ProgressBar timerProgressBar;
    private static final long COUNTDOWN_TIME = 30000; // 30 seconds
    private CountDownTimer countDownTimer;

    private String correctAnswer;
    private RequestQueue requestQueue;
    private int questionIndex = -1;  // To keep track of the current question index

    private JSONObject playerObject;

    private static final String BASE_URL = "http://coms-309-041.class.las.iastate.edu:8080";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gamescreen);

        //get the player object
        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            assert jsonString != null;
            try {
                playerObject = new JSONObject(jsonString);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        // Initialize UI elements
        choice1Button = findViewById(R.id.choice1Button);
        choice2Button = findViewById(R.id.choice2Button);
        choice3Button = findViewById(R.id.choice3Button);
        choice4Button = findViewById(R.id.choice4Button);
        questionTextbox = findViewById(R.id.questionTextbox);
        timerProgressBar = findViewById(R.id.timerProgressBar);
        System.out.println("Bruh");
        // Initialize Volley request queue
        requestQueue = Volley.newRequestQueue(this);

        // Initialize click listeners for choice buttons
        choice1Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    handleAnswer(choice1Button.getText().toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        choice2Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    handleAnswer(choice2Button.getText().toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        choice3Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    handleAnswer(choice3Button.getText().toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        choice4Button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    handleAnswer(choice4Button.getText().toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        // Call method to fetch and display the first question
        fetchQuestion();
    }

    private void fetchQuestion() {
        String url = BASE_URL + "/multiplechoicequestions";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Handle the JSON array response and update UI
                        handleQuestionsResponse(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle error response
                        String errorMessage = "Error fetching questions";
                        if (error != null && error.getMessage() != null) {
                            errorMessage += ": " + error.getMessage();
                        }
                        Log.e("PlayActivity", errorMessage);
                        Toast.makeText(PlayActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                });

        // Add the request to the RequestQueue
        requestQueue.add(request);
    }

    private void handleQuestionsResponse(JSONArray questions) {
        runOnUiThread(() -> {
            if (questions.length() > 0) {
                // Set the question index to a random value within the questions array length
                questionIndex = new Random().nextInt(questions.length());

                // Update UI with the new question details
                updateUIWithQuestion(questions.optJSONObject(questionIndex));

                // Reset the timer for the new question
                resetTimer();
            } else {
                Toast.makeText(PlayActivity.this, "No questions available", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void updateUIWithQuestion(JSONObject question) {
        try {
            String questionText = question.getString("question");
            String answer1 = question.getString("answer1");
            String answer2 = question.getString("answer2");
            String answer3 = question.getString("answer3");
            String answer4 = question.getString("answer4");

            questionTextbox.setText(questionText);
            choice1Button.setText(answer1);
            choice2Button.setText(answer2);
            choice3Button.setText(answer3);
            choice4Button.setText(answer4);

            correctAnswer = getCorrectAnswer(question);

        } catch (JSONException e) {
            e.printStackTrace();
            Log.e("PlayActivity", "Error parsing question data: " + e.getMessage());
        }
    }

    private String getCorrectAnswer(JSONObject question) throws JSONException {
        // Implement logic to extract the correct answer based on the question structure
        // Modify this based on your actual JSON structure
        Toast.makeText(PlayActivity.this, "Correct Answer: " + question.getString("answer1"), Toast.LENGTH_SHORT).show();
        return question.getString("answer1");
    }

    private void handleAnswer(String selectedAnswer) throws JSONException {

        //increment total question counter
        playerObject.put("totalQuestions", (int)playerObject.get("totalQuestions") + 1);
        if (selectedAnswer.equals(correctAnswer)) {
            // Correct answer, proceed to the next question with incrementation
            int newTotalCorrect = (int)playerObject.get("totalCorrect") + 1;
            playerObject.put("totalCorrect", newTotalCorrect);

            int newCurrentStreak = (int)playerObject.get("currentStreak") + 1;
            playerObject.put("currentStreak", newCurrentStreak);

            //update longest streak if needed
            if((int)playerObject.get("longestStreak") < (int)playerObject.get("currentStreak")) {
                playerObject.put("longestStreak", (int) playerObject.get("currentStreak"));
            }
            fetchQuestion();
        } else {
            //wrong ends it
            playerObject.put("currentStreak", 0);
            endActivity();
        }
    }

    private void endActivity() throws JSONException {
        //update the player object

        AccountSettingsActivity.editUser(requestQueue, playerObject, null);
        // Navigate back to GameMenuActivity
        Intent intent = new Intent(PlayActivity.this, GameMenuActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        startActivity(intent);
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
                // Time's up, start the leaderboard activity or handle as needed
                try {
                    endActivity();
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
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
