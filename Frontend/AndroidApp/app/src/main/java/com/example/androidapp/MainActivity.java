package com.example.androidapp;

import androidx.appcompat.app.AppCompatActivity;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import java.util.Random;

/**
 * Class that implements the title screen and a flow to all the other activities.
 */
public class MainActivity extends AppCompatActivity {

    private RelativeLayout mainLayout;
    private Random random = new Random();

    /**
     * button to start login signup page
     */
    private Button playButton;

    /**
     * button to start credits page
     */
    private Button creditsButton;

    /**
     * Makes page layout
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     */

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        TextView titleTextView = findViewById(R.id.main_msg_txt);

        playButton = findViewById(R.id.play_Button);
        creditsButton = findViewById(R.id.credits_Button);

        /**
         * loads login signup activity
         */
        playButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginSignupActivity.class);
            startActivity(intent);
        });

        /**
         * loads credits activity
         */
        creditsButton.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CreditsActivity.class);
            startActivity(intent);
        });
    }
}
