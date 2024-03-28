package com.example.androidapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

/**
 * Class that implements the title screen and a flow to all the other activities.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * button that loads the game menu activity
     */
    private Button playButton;

    /**
     * button that loads the credits activity page.
     */
    private Button creditsButton;

    /**
     * creates and loads the activity and view from the xml file and manifest.
     *
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        playButton = findViewById(R.id.play_Button);
        creditsButton = findViewById(R.id.credits_Button);
        Button skipper = findViewById(R.id.skipSignin);

        playButton.setOnClickListener(new View.OnClickListener() {
            /**
             * loads the gamemenu activity page
             * @param v The view that was clicked.
             */
            @Override
            public void onClick (View v){
                Intent intent = new Intent(MainActivity.this, LoginSignupActivity.class);
                startActivity(intent);
            }
        });
        creditsButton.setOnClickListener(new View.OnClickListener() {
            /**
             * loads the credits activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, CreditsActivity.class); //changed for testing
                startActivity(intent);
            }
        });
        skipper.setOnClickListener(new View.OnClickListener() {
            /**
             * used to skip activities for debugging.
             * @param v The view that was clicked.
             */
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
