package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class QuestionCreatorActivity extends AppCompatActivity {

    private EditText editTextQuestion;
    private EditText editTextQuestionId;
    private EditText editTextCorrect;
    private EditText editTextIncorrect1;
    private EditText editTextIncorrect2;
    private EditText editTextIncorrect3;
    private Button buttonSave;
    private Button buttonDelete;
    private Button backButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_creator);

        // Initialize UI elements
        editTextQuestion = findViewById(R.id.editTextQuestion);
        editTextCorrect = findViewById(R.id.editTextCorrect);
        editTextIncorrect1 = findViewById(R.id.editTextIncorrect1);
        editTextIncorrect2 = findViewById(R.id.editTextIncorrect2);
        editTextIncorrect3 = findViewById(R.id.editTextIncorrect3);
        editTextQuestionId = findViewById(R.id.editTextQuestionId);
        buttonSave = findViewById(R.id.buttonSave);
        buttonDelete = findViewById(R.id.buttonDelete);
        backButton = findViewById(R.id.backButton);

        // Set up the click listener for the Save button
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                saveQuestion();
            }
        });

        buttonDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteQuestion();
            }
        });

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(QuestionCreatorActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });
    }

    private void saveQuestion() {
        // Get the text from the EditText views
        String correctAnswer = editTextCorrect.getText().toString();
        String incorrect1 = editTextIncorrect1.getText().toString();
        String incorrect2 = editTextIncorrect2.getText().toString();
        String incorrect3 = editTextIncorrect3.getText().toString();
        String question = editTextQuestion.getText().toString();

        String requestBody = "correct=" + correctAnswer +
                "&inc1=" + incorrect1 +
                "&inc2=" + incorrect2 +
                "&inc3=" + incorrect3 +
                "&question=" + question;

        // Specify the URL of your backend API for creating a multiple-choice question
        String apiUrl = "http://coms-309-041.class.las.iastate.edu:8080/multiplechoicequestion/create";

        // Create a JSON object with the question data
        JSONObject questionObject = new JSONObject();
        try {
            questionObject.put("correct", correctAnswer);
            questionObject.put("inc1", incorrect1);
            questionObject.put("inc2", incorrect2);
            questionObject.put("inc3", incorrect3);
            questionObject.put("question", question);

        } catch (JSONException e) {
            e.printStackTrace();
        }

        // Make a POST request using Volley to send the question data to the server
        RequestQueue queue = Volley.newRequestQueue(this);
        StringRequest stringRequest = new StringRequest(
                Request.Method.POST, apiUrl,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(QuestionCreatorActivity.this, "Question saved successfully", Toast.LENGTH_SHORT).show();
                        finish();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(QuestionCreatorActivity.this, "Error saving question", Toast.LENGTH_SHORT).show();
                        error.printStackTrace();
                    }
                }
        ) {
            @Override
            public byte[] getBody() {
                // Convert the JSON object to a byte array
                return requestBody.getBytes();
            }

            @Override
            public String getBodyContentType() {
                return "application/x-www-form-urlencoded; charset=UTF-8";
            }
        };

        // Add the request to the RequestQueue
        queue.add(stringRequest);
    }

    private void deleteQuestion() {
        // Retrieve the text from the EditText for question ID
        String questionIdText = editTextQuestionId.getText().toString();

        // Check if the entered ID is not empty
        if (!questionIdText.isEmpty()) {
            int questionId = Integer.parseInt(questionIdText);

            // Specify the URL of your backend API for deleting a multiple-choice question
            String apiUrl = "http://coms-309-041.class.las.iastate.edu:8080/multiplechoicequestion/delete/" + questionId;

            // Make a DELETE request using Volley to delete the question
            RequestQueue queue = Volley.newRequestQueue(this);
            StringRequest stringRequest = new StringRequest(
                    Request.Method.DELETE, apiUrl,
                    new Response.Listener<String>() {
                        @Override
                        public void onResponse(String response) {
                            Toast.makeText(QuestionCreatorActivity.this, "Question deleted successfully", Toast.LENGTH_SHORT).show();
                            finish();
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(QuestionCreatorActivity.this, "Error deleting question", Toast.LENGTH_SHORT).show();
                            error.printStackTrace();
                        }
                    }
            );

            // Add the request to the RequestQueue
            queue.add(stringRequest);
        } else {
            Toast.makeText(this, "Please enter a valid Question ID", Toast.LENGTH_SHORT).show();
        }
    }

}
