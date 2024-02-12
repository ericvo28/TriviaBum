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
    EditText usernameEntry, passwordEntry;
    TextView errorText;
    Button loginButton, signupButton;
    String usernameText, passwordText;
    private static final String TAG = LoginSignupActivity.class.getSimpleName();


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginsignup);

        loginButton = (Button) findViewById(R.id.Login_Button);
        signupButton = (Button) findViewById(R.id.Signup_Button);
        usernameEntry = (EditText) findViewById(R.id.Username_Entry);
        passwordEntry = (EditText) findViewById(R.id.Password_Entry);
        errorText = (TextView) findViewById(R.id.Error_Text);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                usernameText = usernameEntry.getText().toString();
                passwordText = passwordEntry.getText().toString();

                Boolean successfulLogin = false;
                Boolean usernameExists = false;
                Boolean isAdmin = false;
                //Do the functionality for checking the username and password
                loginUser();
                if (!successfulLogin && usernameExists) {
                    errorText.setText("Incorrect password");
                } else if (!successfulLogin && !usernameExists) {
                    errorText.setText("Username not found");
                } else if (isAdmin) {
                    //Intent intent = new Intent(LoginSignupActivity.this, AdminActivity.class);
                    //startActivity(intent);
                } else if (successfulLogin) {
                    //Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                    //startActivity(intent);
                }
            }
        });
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usernameText = usernameEntry.getText().toString();
                String passwordText = passwordEntry.getText().toString();

                //Do the functionality to create a new account
                //Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                //startActivity(intent);
            }
        });
    }
    private void loginUser() {

        // Specify your server URL
        String url = "http://your_mysql_server_url/login.php";

        // Make a request using Volley
        StringRequest stringRequest = new StringRequest(Request.Method.GET, url,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        // Handle the server response
                        Log.d(TAG, "Response: " + response);

                        // Add your logic for handling the response here
                        errorText.setText(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        Log.e(TAG, "Error: " + error.getMessage());
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                // Add parameters to the request
                Map<String, String> params = new HashMap<>();
                params.put("username", usernameText);
                params.put("password", passwordText);
                return params;
            }
        };

        // Add the request to the RequestQueue
        Volley.newRequestQueue(this).add(stringRequest);
    }
}
