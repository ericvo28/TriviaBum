package com.example.androidapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    private Button playButton, creditsButton;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playButton = findViewById(R.id.play_Button);
        creditsButton = findViewById(R.id.credits_Button);
        Button skipper = findViewById(R.id.skipSignin);

        playButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick (View v){
                Intent intent = new Intent(MainActivity.this, LoginSignupActivity.class);
                startActivity(intent);
            }
        });
        creditsButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CreditsActivity.class); //changed for testing
                startActivity(intent);
            }
        });
        skipper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GameMenuActivity.class); //changed for testing
                String fakeAccount = "{ \"playerUsername\": \"ethan\",\"playerHashedPassword\":\"password\", \"isAdmin\" : \"True\", \"isQuestionCreator\" : \"True\"}";
                intent.putExtra("playerObject", fakeAccount);
                startActivity(intent);
            }
        });

    }
}
