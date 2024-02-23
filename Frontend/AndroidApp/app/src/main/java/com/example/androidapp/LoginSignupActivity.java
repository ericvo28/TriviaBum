package com.example.androidapp;

//Types of widgets
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

//For JSON Importing to check username/passwords
import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.VolleyLog;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;


import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

    public class LoginSignupActivity extends AppCompatActivity {

        // UI elements
        EditText usernameEntry, passwordEntry;
        TextView errorText;
        Button loginButton, signupButton;

        // User input
        String usernameText, passwordText;

        // Tag for logging
        private static final String TAG = LoginSignupActivity.class.getSimpleName();

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_loginsignup);

            // Initialize UI elements
            loginButton = findViewById(R.id.Login_Button);
            signupButton = findViewById(R.id.Signup_Button);
            usernameEntry = findViewById(R.id.Username_Entry);
            passwordEntry = findViewById(R.id.Password_Entry);
            errorText = findViewById(R.id.Error_Text);

            // Set click listeners for login and signup buttons
            loginButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    usernameText = usernameEntry.getText().toString();
                    passwordText = passwordEntry.getText().toString();
                    loginUser();
                }
            });

            signupButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    usernameText = usernameEntry.getText().toString();
                    passwordText = passwordEntry.getText().toString();
                    signupUser();
                }
            });
        }

        // Initiates login process
        private void loginUser() {
            // Replace with your actual URL
            String url = "https://your-postman-mock-server-url/login";

            // Prepare parameters for the request
            Map<String, String> params = new HashMap<>();
            params.put("username", usernameText);
            params.put("password", passwordText);

            // Create a request using Volley library
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, new JSONObject(params),
                    response -> handleLoginResponse(response.toString()),
                    error -> handleErrorResponse(error));

            // Add the request to the Volley request queue
            Volley.newRequestQueue(this).add(jsonObjectRequest);
        }

        // Initiates signup process
        // Initiates signup process
        private void signupUser() {
            // Replace with your actual URL
            String url = "https://your-postman-mock-server-url/signup";

            // Prepare parameters for the request
            Map<String, String> params = new HashMap<>();
            params.put("username", usernameText);
            params.put("password", passwordText);

            // Create a request using Volley library
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.POST, url, new JSONObject(params),
                    response -> handleSignupResponse(response.toString()),
                    error -> handleErrorResponse(error));

            // Add the request to the Volley request queue
            Volley.newRequestQueue(this).add(jsonObjectRequest);
        }

        // Handles the response after a successful login
        private void handleLoginResponse(String response) {
            Log.d(TAG, "Login Response: " + response);
            try {
                // Parse the JSON response
                JSONObject jsonResponse = new JSONObject(response);
                String status = jsonResponse.getString("status");

                // Check if the login was successful
                if ("success".equals(status)) {
                    // Start the GameMenuActivity
                    Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                    startActivity(intent);
                } else {
                    // Display an error message
                    String message = jsonResponse.optString("message", "Login failed");
                    errorText.setText(String.format("Login error: %s", message));
                }
            } catch (Exception e) {
                Log.e(TAG, "Error parsing login response", e);
                errorText.setText("Error parsing response");
            }
        }

            // Handles the response after a successful signup
            private void handleSignupResponse(String response) {
                Log.d(TAG, "Signup Response: " + response);
                try {
                    // Parse the JSON response
                    JSONObject jsonResponse = new JSONObject(response);
                    String status = jsonResponse.getString("status");

                    // Check if the signup was successful
                    if ("success".equals(status)) {
                        // Start the GameMenuActivity
                        Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                        startActivity(intent);
                    } else {
                        // Display an error message
                        String message = jsonResponse.optString("message", "Signup failed");
                        errorText.setText(String.format("Signup error: %s", message));
                    }
                } catch (Exception e) {
                    Log.e(TAG, "Error parsing signup response", e);
                    errorText.setText("Error parsing response");
                }
            }

        // Handles errors in the network request
        private void handleErrorResponse(VolleyError error) {
            Log.e(TAG, "Network Error: ", error);

            // Check if error.getMessage() is not null before using it
            String errorMessage = (error.getMessage() != null) ? error.getMessage() : "Unknown error";

            // Use String.format to concatenate strings
            errorText.setText(String.format("Network error: %s", errorMessage));
        }

        //starts the game menu activity after a successfull login
        private void startGameMenuActivity() {
            Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
            startActivity(intent);
        }
    }
