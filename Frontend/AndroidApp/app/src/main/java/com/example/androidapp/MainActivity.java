package com.example.androidapp;

import androidx.appcompat.app.AppCompatActivity;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.os.Handler;

import java.util.Random;

/**
 * Class that implements the title screen and a flow to all the other activities.
 */
public class MainActivity extends AppCompatActivity {

    private RelativeLayout mainLayout;
    private Random random = new Random();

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

        mainLayout = findViewById(R.id.mainLayout);
        TextView titleTextView = findViewById(R.id.main_msg_txt);
        animateTitleColor(titleTextView);
        startFallingPixels();

        playButton = findViewById(R.id.play_Button);
        creditsButton = findViewById(R.id.credits_Button);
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

    }

    /**
     * Method that game title with different colors
     * @param textView - title in the activity
     */
    private void animateTitleColor(final TextView textView) {
        int[] colors = new int[]{Color.RED, Color.GREEN, Color.BLUE, Color.CYAN, Color.MAGENTA, Color.YELLOW};
        ValueAnimator colorAnimator = ValueAnimator.ofArgb(colors);
        colorAnimator.setDuration(3000);
        colorAnimator.setRepeatCount(ValueAnimator.INFINITE);
        colorAnimator.addUpdateListener(animation -> textView.setTextColor((Integer) animation.getAnimatedValue()));
        colorAnimator.start();
    }

    /**
     * Method used to handle the pixels.
     */
    private void startFallingPixels() {
        final Handler handler = new Handler();
        mainLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() {
            @Override
            public void onGlobalLayout() {
                // Ensure we only call this once by removing the listener after being called
                mainLayout.getViewTreeObserver().removeOnGlobalLayoutListener(this);

                final Runnable runnable = new Runnable() {
                    @Override
                    public void run() {
                        if (mainLayout.getWidth() > 0) {  // Ensure the width is greater than zero
                            createAndAnimatePixel();
                        }
                        handler.postDelayed(this, 100 + random.nextInt(500)); // Create a new pixel every 100 to 600 milliseconds.
                    }
                };
                handler.post(runnable);
            }
        });
    }

    /**
     * Method to make the pixels
     */
    private void createAndAnimatePixel() {
        View pixel = new View(this);
        pixel.setBackgroundColor(Color.WHITE);
        int pixelSize = 4; // size in dp
        RelativeLayout.LayoutParams params = new RelativeLayout.LayoutParams(pixelSize, pixelSize);
        params.leftMargin = random.nextInt(mainLayout.getWidth()); // random horizontal start position
        pixel.setLayoutParams(params);
        mainLayout.addView(pixel);
        animateFallingPixel(pixel);
    }

    /**
     * Method to animate falling pixels
     * @param pixel - item that floats on screen
     */
    private void animateFallingPixel(View pixel) {
        int screenHeight = getResources().getDisplayMetrics().heightPixels;
        ValueAnimator fallAnimator = ValueAnimator.ofFloat(-10, screenHeight + 10);
        fallAnimator.setDuration(1000 + random.nextInt(2000));
        fallAnimator.addUpdateListener(animation -> pixel.setTranslationY((Float) animation.getAnimatedValue()));
        fallAnimator.start();
    }
}
