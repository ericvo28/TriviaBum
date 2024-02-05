package com.example.androidexample;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class CounterActivity extends AppCompatActivity {

    private TextView answerTxt; // define number textview variable
    private Button trueBtn; // define true button variable
    private Button falseBtn; // define false button variable
    private Button backBtn;     // define back button variable
    private String answer;    // counter variable

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counter);

        /* initialize UI elements */
        answerTxt = findViewById(R.id.answer);
        trueBtn = findViewById(R.id.true_btn);
        falseBtn = findViewById(R.id.false_btn);
        backBtn = findViewById(R.id.back_btn);

        /* when increase btn is pressed, counter++, reset number textview */
        trueBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                answerTxt.setText(String.valueOf(answer = "True"));
            }
        });

        /* when decrease btn is pressed, counter--, reset number textview */
        falseBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                answerTxt.setText(String.valueOf(answer = "False"));
            }
        });

        /* when back btn is pressed, switch back to MainActivity */
        backBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(CounterActivity.this, MainActivity.class);
                intent.putExtra("NUM", String.valueOf(answer));  // key-value to pass to the MainActivity
                startActivity(intent);
            }
        });

    }
}