package com.example.androidapp;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Random;
import java.util.Collections;
import java.util.List;

import android.os.Handler;

import org.java_websocket.handshake.ServerHandshake;

/**
 * Class that implements all of the aspects of the "trivia game" allowing users to answer questions and receive feedback with their answers.
 */
public class PlayActivity extends AppCompatActivity implements WebSocketScoreListener{

    private WebSocketScore webSocketScoreManager;

    /**
     * Selectable button on screen for question.
     */
    private Button choice1Button;

    /**
     * Selectable button on screen for question.
     */
    private Button choice2Button;

    /**
     * Selectable button on screen for question.
     */

    private Button choice3Button;

    /**
     * Selectable button on screen for question.
     */
    private Button choice4Button;

    /**
     * Displays the current question message.
     */
    private TextView questionTextbox;

    /**
     * Displays Fill in the Blank area
     */
    private EditText fillBlank;

    /**
     * used to submit an answer
     */
    private Button enterButton;

    /**
     * Progress Bar object to keep track of remaining time in a question.
     */
    private ProgressBar timerProgressBar;

    /**
     * variable used to countdown the timer.
     */
    private static final long COUNTDOWN_TIME = 60000; // 60 seconds

    /**
     * CountdownTimer object.
     */
    private CountDownTimer countDownTimer;

    /**
     * stores the text of the correct Answer.
     */
    public String correctAnswer;

    /**
     * queue object to run one volley request at a time.
     */
    private RequestQueue requestQueue;

    /**
     * used to increment through the list of question ids.
     */
    private int questionIndex = -1;  // To keep track of the current question index

    /**
     * object that stores players information
     */
    public JSONObject playerObject;

    /**
     * Url for the connection to the server.
     */
    private static final String BASE_URL = "http://coms-309-041.class.las.iastate.edu:8080";

    public boolean isMultipleChoiceQuestion;
    public boolean isTrueFalseQuestion;
    public boolean isFillBlankQuestion;
    public boolean isSelectQuestion;

    /** select question items */
    private CompoundButton checkboxOption1;
    private CompoundButton checkboxOption2;
    private CompoundButton checkboxOption3;
    private CompoundButton checkboxOption4;
    private Button submitButton;
    public boolean isChecked1;
    public boolean isChecked2;
    public boolean isChecked3;
    public boolean isChecked4;
    public String check1, check2, check3, check4;


    /** score websocket */
    public String serverUrl;
    private int currentScore;
    private EditText scoreBox;


    /** powerup related items */
    private int questionsAnswered;
    private int freezeAmount;
    private int doublePointsAmount;
    private int trollAmount;

    /**
     * adds 10 secs to timer
     */
    private Button freeze;

    /**
     * doubles points scored for question
     */
    private Button doublePoints;
    private boolean isDouble = false;

    /**
     * funny powerup ....
     */
    private Button troll;
    private boolean istroll = false;

    /**
     * Holds true if the user is a guest, false otherwise
     */
    private boolean isGuest;

    /**
     * loads the activity xml and view on creation.
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_gamescreen);

        questionsAnswered = 0;
        currentScore = 0;

        //get the player object
        Intent intent = getIntent();

        isGuest = intent.getBooleanExtra("isGuest", false);

        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        if(!isGuest) {
            try {
                getUserPowerups(this, playerObject.getString("playerUsername"));

                if(timesTwoCount == null){
                    doublePoints.setText(0);
                } else if(freezeCount == null){
                    freeze.setText(0);
                } else if(trollCount == null){
                    troll.setText(0);
                }

                else {
                    doublePoints.setText(timesTwoCount);
                    freeze.setText(freezeCount);
                    troll.setText(trollCount);
                }

            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } else{
            doublePoints.setText("0");
            freeze.setText("0");
            troll.setText("0");
        }

        webSocketScoreManager = WebSocketScore.getInstance();
        webSocketScoreManager.setWebSocketScoreListener(this);

        try {
            serverUrl = "ws://coms-309-041.class.las.iastate.edu:8080/score/" + playerObject.getString("playerUsername");
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
        webSocketScoreManager.connectWebSocket(serverUrl);

        // Initialize UI elements
        choice1Button = findViewById(R.id.choice1Button);
        choice2Button = findViewById(R.id.choice2Button);
        choice3Button = findViewById(R.id.choice3Button);
        choice4Button = findViewById(R.id.choice4Button);

        questionTextbox = findViewById(R.id.questionTextbox);
        timerProgressBar = findViewById(R.id.timerProgressBar);

        fillBlank = findViewById(R.id.editTextFillBlank);
        enterButton = findViewById(R.id.enterButton);

        checkboxOption1 = findViewById(R.id.checkboxOption1);
        checkboxOption2 = findViewById(R.id.checkboxOption2);
        checkboxOption3 = findViewById(R.id.checkboxOption3);
        checkboxOption4 = findViewById(R.id.checkboxOption4);
        submitButton = findViewById(R.id.submitBtn);

        scoreBox = findViewById(R.id.ScoreBox);

        freeze = findViewById(R.id.freeze);
        doublePoints = findViewById(R.id.doublePoints);
        troll = findViewById(R.id.troll);

        // Initialize Volley request queue
        requestQueue = Volley.newRequestQueue(this);

        // Initialize click listeners for choice buttons
        choice1Button.setOnClickListener(new View.OnClickListener() {
            /**
             * selects the first question option.
             * @param v The view that was clicked.
             */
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
            /**
             * selects the second question option.
             * @param v The view that was clicked.
             */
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
            /**
             * selects the third question option.
             * @param v The view that was clicked.
             */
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
            /**
             * selects the fourth question option.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                try {
                    handleAnswer(choice4Button.getText().toString());
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        enterButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try{
                    handleAnswer(fillBlank.getText().toString());
                } catch (JSONException e){
                    throw new RuntimeException(e);
                }
            }
        });

        checkboxOption1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isChecked1){
                    isChecked1 = false;
                }else{
                    isChecked1 = true;
                }
            }
        });

        checkboxOption2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isChecked2){
                    isChecked2 = false;
                }else{
                    isChecked2 = true;
                }
            }
        });

        checkboxOption3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isChecked3){
                    isChecked3 = false;
                }else{
                    isChecked3 = true;
                }
            }
        });

        checkboxOption4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(isChecked4){
                    isChecked4 = false;
                }else{
                    isChecked4 = true;
                }
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {

                if(isChecked1){
                    check1 = "true";
                }else{
                    check1 = "false";
                }

                if(isChecked2){
                    check2 = "true";
                }else{
                    check2 = "false";
                }

                if(isChecked3){
                    check3 = "true";
                }else{
                    check3 = "false";
                }

                if(isChecked4){
                    check4 = "true";
                }else{
                    check4 = "false";
                }

               String selectedAnswers = check1 + check2 + check3 + check4;

                try{
                    handleAnswer(selectedAnswers);

                    isChecked1 = false;
                    isChecked2 = false;
                    isChecked3 = false;
                    isChecked4 = false;

                    checkboxOption1.setChecked(false);
                    checkboxOption2.setChecked(false);
                    checkboxOption3.setChecked(false);
                    checkboxOption4.setChecked(false);

                } catch (JSONException e){
                    throw new RuntimeException(e);
                }
            }
        });

        /** powerup buttons */

        freeze.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                if (freezeAmount > 0) {

                    try {
                        usefreezePowerup(PlayActivity.this, playerObject.getString("playerUsername"), freezeAmount);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                } else {
                    Toast.makeText(PlayActivity.this, "No freeze powerups left!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        doublePoints.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                if (doublePointsAmount > 0) {
                    isDouble = true;

                    try {
                        usetwoTimesPowerup(PlayActivity.this, playerObject.getString("playerUsername"), doublePointsAmount);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                } else {
                    Toast.makeText(PlayActivity.this, "No double point powerups left!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        troll.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                if (trollAmount > 0) {
                    istroll = true;

                    try {
                        usetrollPowerup(PlayActivity.this, playerObject.getString("playerUsername"), trollAmount);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }

                } else {
                    Toast.makeText(PlayActivity.this, "No trolls left!", Toast.LENGTH_SHORT).show();
                }
            }
        });

        fetchQuestion();
    }

    /**
     * selects the question from the database using volley
     */
    public void fetchQuestion() {
        fillBlank.setText("");

        // Get the selected question type from the intent
        int questionType = getIntent().getIntExtra("selectedQuestionType", 0); // Default to 0 which is Random

        // Handle random separately
        if (questionType == 0) { // Assuming Random is at index 0
            Random random = new Random();
            questionType = random.nextInt(5) + 1; // Generate a random number between 1 and 4
        }

        // Adjusted to account for 'Random' being index 0
        switch (questionType) {
            case 1:
                isMultipleChoiceQuestion = true;
                isTrueFalseQuestion = false;
                isFillBlankQuestion = false;
                isSelectQuestion = false;
                fetchMultipleChoiceQuestion();
                break;
            case 2:
                isMultipleChoiceQuestion = false;
                isTrueFalseQuestion = false;
                isFillBlankQuestion =false;
                isSelectQuestion = true;
                fetchSelectQuestion();
                break;
            case 3:
                isMultipleChoiceQuestion = false;
                isTrueFalseQuestion = true;
                isSelectQuestion = false;
                isFillBlankQuestion = false;
                fetchTrueFalseQuestion();
                break;
            case 4:
                isMultipleChoiceQuestion = false;
                isTrueFalseQuestion = false;
                isSelectQuestion = false;
                isFillBlankQuestion = true;
                fetchfillBlankQuestion();
                break;
            default:
                throw new IllegalStateException("Unexpected value: " + questionType);
        }
    }

    public void fetchMultipleChoiceQuestion() {
        String url = BASE_URL + "/multiplechoicequestions";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Handle the JSON array response and update UI
                        handleQuestionsResponse(response, true,false,false,false,false); // Pass true for multiple choice
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMessage = "Error fetching multiple choice questions";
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

    public void fetchTrueFalseQuestion() {
        String url = BASE_URL + "/truefalse";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Handle the JSON array response and update UI
                        handleQuestionsResponse(response, false,false,false,false,true); // Pass false for true/false
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMessage = "Error fetching true/false questions";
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

    public void fetchfillBlankQuestion() {
        String url = BASE_URL + "/fillblanks";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Handle the JSON array response and update UI
                        handleQuestionsResponse(response, false,true,false,false,false); // Pass false for fill in the blank
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMessage = "Error fetching fill in the blank questions";
                        if (error != null && error.getMessage() != null) {
                            errorMessage += ": " + error.getMessage();
                        }
                        Log.e("PlayActivity", errorMessage);
                        Toast.makeText(PlayActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                });
        requestQueue.add(request);
    }

    public void fetchSelectQuestion(){
        String url = BASE_URL + "/select";

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        // Handle the JSON array response and update UI
                        handleQuestionsResponse(response, false,false,true,false,false); // Pass false for fill in the blank
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        String errorMessage = "Error fetching checkbox select questions";
                        if (error != null && error.getMessage() != null) {
                            errorMessage += ": " + error.getMessage();
                        }
                        Log.e("PlayActivity", errorMessage);
                        Toast.makeText(PlayActivity.this, errorMessage, Toast.LENGTH_SHORT).show();
                    }
                });
        requestQueue.add(request);
    }

    /**
     * updates the ui with the loaded questions from the JSON Array.
     * @param questions - Array object of questions fetched from the database.
     */
    public void handleQuestionsResponse(JSONArray questions, boolean isMultipleChoice, boolean isFillBlankQuestion, boolean isSelectQuestion, boolean isPutInOrderQuestion, boolean isTrueFalseQuestion) {
        runOnUiThread(() -> {
            if (questions.length() > 0) {
                // Set the question index to a random value within the questions array length
                questionIndex = new Random().nextInt(questions.length());

                JSONObject questionObject = questions.optJSONObject(questionIndex);

                if (isMultipleChoice) {
                    updateUIWithMultipleChoiceQuestion(questionObject);
                } else if(isTrueFalseQuestion){
                    updateUIWithTrueFalseQuestion(questionObject);
                } else if(isFillBlankQuestion){
                    updateUIWithfillBlankQuestion(questionObject);
                } else if(isSelectQuestion){
                    updateUIWithSelectQuestion(questionObject);
                }
                resetTimer();
            } else {
                Toast.makeText(PlayActivity.this, "No questions available", Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * updates the ui with the collected information from handleQuestionResponse
     * @param question - json object received from handleQuestionResponse
     */
    public void updateUIWithMultipleChoiceQuestion(JSONObject question) {
        try {
            String questionText = question.getString("question");
            String answer1 = question.getString("answer1");
            String answer2 = question.getString("answer2");
            String answer3 = question.getString("answer3");
            String answer4 = question.getString("answer4");

            List<String> choices = new ArrayList<>();
            choices.add(answer1);
            choices.add(answer2);
            choices.add(answer3);
            choices.add(answer4);

            // Shuffle the choices
            Collections.shuffle(choices);

            choice1Button.setVisibility(View.VISIBLE);
            choice2Button.setVisibility(View.VISIBLE);
            choice3Button.setVisibility(View.VISIBLE);
            choice4Button.setVisibility(View.VISIBLE);

            fillBlank.setVisibility(View.INVISIBLE);
            enterButton.setVisibility(View.INVISIBLE);

            checkboxOption1.setVisibility(View.INVISIBLE);
            checkboxOption2.setVisibility(View.INVISIBLE);
            checkboxOption3.setVisibility(View.INVISIBLE);
            checkboxOption4.setVisibility(View.INVISIBLE);
            submitButton.setVisibility(View.INVISIBLE);

            questionTextbox.setText(questionText);
            choice1Button.setText(choices.get(0));
            choice2Button.setText(choices.get(1));
            choice3Button.setText(choices.get(2));
            choice4Button.setText(choices.get(3));

            correctAnswer = getCorrectAnswer(question);

        } catch (JSONException e) {
            e.printStackTrace();
            Log.e("PlayActivity", "Error parsing question data: " + e.getMessage());
        }
    }

    /**
     * updates buttons for true or false questions
     * @param question
     */
    public void updateUIWithTrueFalseQuestion(JSONObject question) {
        try {
            String questionText = question.getString("question");

            questionTextbox.setText(questionText);
            choice1Button.setText("True");
            choice2Button.setText("False");

            // Make sure to make the buttons visible
            choice1Button.setVisibility(View.VISIBLE);
            choice2Button.setVisibility(View.VISIBLE);
            choice3Button.setVisibility(View.INVISIBLE);
            choice4Button.setVisibility(View.INVISIBLE);

            fillBlank.setVisibility(View.INVISIBLE);
            enterButton.setVisibility(View.INVISIBLE);

            checkboxOption1.setVisibility(View.INVISIBLE);
            checkboxOption2.setVisibility(View.INVISIBLE);
            checkboxOption3.setVisibility(View.INVISIBLE);
            checkboxOption4.setVisibility(View.INVISIBLE);
            submitButton.setVisibility(View.INVISIBLE);

            // Store the correct answer
            correctAnswer = question.getBoolean("correctAnswer") ? "True" : "False";

        } catch (JSONException e) {
            e.printStackTrace();
            Log.e("PlayActivity", "Error parsing true/false question data: " + e.getMessage());
        }
    }

    /**
     * updates ui with fill in the blank questions.
     * @param question
     */
    public void updateUIWithfillBlankQuestion(JSONObject question){
        try {
            String questionText = question.getString("question");

            questionTextbox.setText(questionText);
            choice1Button.setVisibility(View.INVISIBLE);
            choice2Button.setVisibility(View.INVISIBLE);
            choice3Button.setVisibility(View.INVISIBLE);
            choice4Button.setVisibility(View.INVISIBLE);

            checkboxOption1.setVisibility(View.INVISIBLE);
            checkboxOption2.setVisibility(View.INVISIBLE);
            checkboxOption3.setVisibility(View.INVISIBLE);
            checkboxOption4.setVisibility(View.INVISIBLE);
            submitButton.setVisibility(View.INVISIBLE);

            fillBlank.setVisibility(View.VISIBLE);
            enterButton.setVisibility(View.VISIBLE);

            // Store the correct answer
            correctAnswer = getCorrectAnswer(question);

        } catch (JSONException e) {
            e.printStackTrace();
            Log.e("PlayActivity", "Error parsing fill in the blank question data: " + e.getMessage());
        }
    }

    /**
     * updates ui with select checkbox questions.
     * @param question
     */
    public void updateUIWithSelectQuestion(JSONObject question){

        choice1Button.setVisibility(View.INVISIBLE);
        choice2Button.setVisibility(View.INVISIBLE);
        choice3Button.setVisibility(View.INVISIBLE);
        choice4Button.setVisibility(View.INVISIBLE);

        fillBlank.setVisibility(View.INVISIBLE);
        enterButton.setVisibility(View.INVISIBLE);

        try {
            String questionText = question.getString("question");
            String answer1 = question.getString("answer1");
            String answer1correct = question.getString("answer1correct");
            String answer2 = question.getString("answer2");
            String answer2correct = question.getString("answer2correct");
            String answer3 = question.getString("answer3");
            String answer3correct = question.getString("answer3correct");
            String answer4 = question.getString("answer4");
            String answer4correct = question.getString("answer4correct");

            questionTextbox.setText(questionText);

            checkboxOption1.setVisibility(View.VISIBLE);
            checkboxOption2.setVisibility(View.VISIBLE);
            checkboxOption3.setVisibility(View.VISIBLE);
            checkboxOption4.setVisibility(View.VISIBLE);

            checkboxOption1.setText(answer1);
            checkboxOption2.setText(answer2);
            checkboxOption3.setText(answer3);
            checkboxOption4.setText(answer4);

            submitButton.setVisibility(View.VISIBLE);

            correctAnswer = answer1correct + answer2correct + answer3correct + answer4correct;

        } catch (JSONException e) {
            e.printStackTrace();
            Log.e("PlayActivity", "Error parsing checkbox select question data: " + e.getMessage());
        }
    }

    /**
     * retrieves the correct answer from the question object
     * @param question - stores the question info in an object
     * @return - displays the correct answer on the screen of the application.
     * @throws JSONException
     */
    public String getCorrectAnswer(JSONObject question) throws JSONException {
        // Implement logic to extract the correct answer based on the question structure
        // Modify this based on your actual JSON structure
        Toast.makeText(PlayActivity.this, "Correct Answer: " + question.getString("answer1"), Toast.LENGTH_SHORT).show();
        return question.getString("answer1");
    }

    /**
     * takes the selectedAnswer from the OnClick listeners when a button is pressed.
     * updates logic with player stats and if incorrect ends the game.
     * @param selectedAnswer - answer button chosen
     * @throws JSONException
     */
    public void handleAnswer(String selectedAnswer) throws JSONException {
        // Convert both selectedAnswer and correctAnswer to lowercase for case-insensitive comparison
        String lowercaseSelectedAnswer = selectedAnswer.toLowerCase();
        String lowercaseCorrectAnswer = correctAnswer.toLowerCase();

        // Increment total question counter
        int newTotalQuestions = (int) playerObject.get("totalQuestions");
        newTotalQuestions += 1;

        //testing for powerUps
        if(questionsAnswered < 5) {
            questionsAnswered += 1;


            givePowerup(this, playerObject.getString("playerUsername"));

            getUserPowerups(this, playerObject.getString("playerUsername"));

            doublePoints.setText(timesTwoCount);
            freeze.setText(freezeCount);
            troll.setText(trollCount);

        }else if (questionsAnswered == 5){

            getUserPowerups(this, playerObject.getString("playerUsername"));

            doublePoints.setText(timesTwoCount);
            freeze.setText(freezeCount);
            troll.setText(trollCount);
        }

        if (lowercaseSelectedAnswer.equals(lowercaseCorrectAnswer) && !isGuest) {
            // Correct answer, proceed to the next question with incrementation
            int newTotalCorrect = (int) playerObject.get("totalCorrect") + 1;
            playerObject.put("totalCorrect", newTotalCorrect);

            int newCurrentStreak = (int) playerObject.get("currentStreak") + 1;
            playerObject.put("currentStreak", newCurrentStreak);

            // Update longest streak if needed
            if ((int) playerObject.get("longestStreak") < (int) playerObject.get("currentStreak")) {
                playerObject.put("longestStreak", (int) playerObject.get("currentStreak"));
            }

            playerObject.put("totalQuestions", newTotalQuestions);

            timeTook();
            fetchQuestion();

        } else if (isGuest){
            try {
                endActivity();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        } else{
            playerObject.put("currentStreak", 0);
            playerObject.put("totalQuestions", newTotalQuestions);
            try {
                endActivity();
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }
        fillBlank.setText("");
    }

    /**
     * ends the activity if the wrong answer is selected or the timer runs out. Does not edit if the user is a guest
     * @throws JSONException
     */
    public void endActivity() throws JSONException {

        currentScore = 0;
        questionsAnswered = 0;
        webSocketScoreManager.disconnectScoreWebSocket();
       
        if(isGuest) {
            AccountSettingsActivity.editUser(requestQueue, playerObject, null);
        }

        Intent intent = new Intent(PlayActivity.this, LeaderboardActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        startActivity(intent);
    }

    /**
     * starts timer on activity creation or on a reset.
     */
    public void startTimer() {

        //changed interval from 1000 to 60000
        countDownTimer = new CountDownTimer(COUNTDOWN_TIME, 60000) {
            /**
             * updates the timer based on ticks, and measures with remaining time.
             * @param millisUntilFinished The amount of time until finished.
             */
            @Override
            public void onTick(long millisUntilFinished) {
                int progress;
                progress = (int) (millisUntilFinished / 1000);
                timerProgressBar.setProgress(progress);
            }

            /**
             * when the timer bar runs out ends the activity
             */
            @Override
            public void onFinish() {
                try {
                    endActivity();
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }
        }.start();
    }

    /**
     * gets the time it took for the player to answer
     */
    public void timeTook(){
        webSocketScoreManager.sendScore(String.valueOf(timerProgressBar.getProgress()));
    }

    /**
     * connects score websocket
     * @param handshakedata
     */
    @Override
    public void onWebSocketScoreOpen(ServerHandshake handshakedata) {
        Log.d("WebSocket", "Connected");
    }

    /**
     * closes the score websocket
     * @param code
     * @param reason
     * @param remote
     */
    @Override
    public void onWebSocketScoreClose(int code, String reason, boolean remote) {
        Log.d("WebSocket", "Closed");
    }


    /**
     * for error handling with the score websocket
     * @param ex - example error
     */
    @Override
    public void onWebSocketScoreError(Exception ex) {
        Log.e("WebSocket", "Error: " + ex.getMessage());
    }

    /**
     * When a player scores
     * @param score - appends to the total score.
     */
    @Override
    public void onWebSocketScore(int score) {

        if(isDouble){
            currentScore += (score * 2);
        }

        currentScore += score;

        runOnUiThread(() ->{
           scoreBox.setText("Score:" + currentScore);
        });
    }

    /**
     * resets the timer bar when a new question is loaded, after a correct answer is selected
     */
    private void resetTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        // Reset progress bar to max
        timerProgressBar.setProgress(timerProgressBar.getMax());

        // Start the timer again
        startTimer();
    }

    private long timeLeftInMillis;

    public void pauseTimer() {
        if (countDownTimer != null) {
            countDownTimer.cancel();
            countDownTimer = null;
        }
    }

    public void resumeTimer() {
        if (timeLeftInMillis > 0) {
            //changed interval from 1000 to 60000
            countDownTimer = new CountDownTimer(timeLeftInMillis, 60000) {
                @Override
                public void onTick(long millisUntilFinished) {
                    timeLeftInMillis = millisUntilFinished;
                    updateTimerUI(millisUntilFinished);
                }

                @Override
                public void onFinish() {
                    try {
                        endActivity();
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
            }.start();
        }
    }

    public void updateTimerUI(long millisUntilFinished) {
        int progress = (int) (millisUntilFinished / 1000);
        timerProgressBar.setProgress(progress);
    }

    /**
     * closes the timer bar when the app is destroyed to prevent memory leaks.
     */
    @Override
    protected void onDestroy() {

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        super.onDestroy();
    }

    /** POWERUPS RELATED SECTION */

    public String url1 = "http://coms-309-041.class.las.iastate.edu:8080/powerup/";

    public String url = "http://coms-309-041.class.las.iastate.edu:8080/powerups/";

    public String timesTwoCount;
    public String freezeCount;
    public String trollCount;


    /**
     * sends server the amount of each powerup the user already has
     *
     * @param username
     * @return
     */
    public void getUserPowerups(Context context, String username){

        String listen = url + username;

        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.GET, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {
                        try {
                            String[] splitResponse = response.split("%3A");
                            if (splitResponse.length >= 3) {
                                timesTwoCount = String.valueOf((Integer.parseInt(splitResponse[0])));
                                freezeCount = String.valueOf((Integer.parseInt(splitResponse[1])));
                                trollCount = String.valueOf((Integer.parseInt(splitResponse[2])));
                            }
                        } catch (NumberFormatException e) {
                            e.printStackTrace(); // Handle parse error or log it
                        }
                    }
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * for user that has never gotten powerups, gives a random one to create a table
     * otherwise gives a powerup
     * @param username - user playing game
     */

    public void givePowerup(Context context, String username){
        String listen = url1 + "new" + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.POST, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response){
                    }
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {};

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * manually sets the amount of powerups a user has.
     * @param username
     */

    public void editPowerups(Context context, String username, int freezeCount, int timesTwoCount, int trollCount){

        String listen = url + username + "/" + freezeCount + "/" + timesTwoCount + "/" + trollCount;

        String requestBody = timesTwoCount + "%3A" +  freezeCount + "%3A" +  trollCount;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.PUT, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {};

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public void deleteUserPowerups(Context context, String username){

        String listen = url + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public void usefreezePowerup(Context context, String username, int freezeCount){

        String listen = url + freezeCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public void usetwoTimesPowerup(Context context, String username, int timesTwoCount){

        String listen = url + timesTwoCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }

    /**
     * when a user plays this powerup it removes 1 from its count
     * @param username
     */
    public void usetrollPowerup(Context context, String username, int trollCount){

        String listen = url + trollCount + "/" + username;

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(context);
        StringRequest stringRequest = new StringRequest(
                Request.Method.DELETE, listen,
                new Response.Listener<String>() {
                    /**
                     * sends a message saying the question saved correctly over volley.
                     * @param response - text displayed on screen.
                     */
                    @Override
                    public void onResponse(String response) {}
                },
                new Response.ErrorListener() {
                    /**
                     * sends an error message if the question doesn't save or send over volley.
                     * @param error - error message text
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {}
                }
        ) {
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);

    }
}
