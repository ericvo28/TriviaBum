package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class LoginSignupActivity extends AppCompatActivity {
    EditText usernameEntry, passwordEntry;
    TextView errorText;
    Button loginButton, signupButton;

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
                String usernameText = usernameEntry.getText().toString();
                String passwordText = passwordEntry.getText().toString();

                Boolean successfulLogin = false;
                Boolean usernameExists = false;
                Boolean isAdmin = false;
                //Do the functionality for checking the username and password

                if(!successfulLogin && usernameExists){
                    errorText.setText("Incorrect password");
                }
                else if(!successfulLogin && !usernameExists){
                    errorText.setText("Username not found");
                }
                else if(isAdmin){
                    //Intent intent = new Intent(LoginSignupActivity.this, AdminActivity.class);
                    //startActivity(intent);
                }
                else if(successfulLogin){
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
}
