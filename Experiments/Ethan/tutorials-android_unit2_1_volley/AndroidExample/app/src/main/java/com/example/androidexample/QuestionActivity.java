package com.example.androidexample;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.ImageRequest;

public class QuestionActivity extends AppCompatActivity implements View.OnClickListener{
    private Button btnAnswer1, btnAnswer2, btnAnswer3, btnAnswer4;
    private TextView answermessage;

    private ImageView imageView;
    public static final String URL_IMAGE = "https://www.weareteachers.com/wp-content/uploads/Super-Bowl-Trivia-Feature.jpg";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_question_req);


        imageView = (ImageView) findViewById(R.id.questionImg);
        btnAnswer1 = (Button) findViewById(R.id.answer1);
        btnAnswer2 = (Button) findViewById(R.id.answer2);
        btnAnswer3 = (Button) findViewById(R.id.answer3);
        btnAnswer4 = (Button) findViewById(R.id.answer4);
        answermessage = (TextView) findViewById(R.id.answermessage);

        btnAnswer1.setOnClickListener(this);
        btnAnswer2.setOnClickListener(this);
        btnAnswer3.setOnClickListener(this);
        btnAnswer4.setOnClickListener(this);

        makeImageRequest();


    }

    private void makeImageRequest() {

        ImageRequest imageRequest = new ImageRequest(
                URL_IMAGE,
                new Response.Listener<Bitmap>() {
                    @Override
                    public void onResponse(Bitmap response) {
                        // Display the image in the ImageView
                        imageView.setImageBitmap(response);
                    }
                },
                0, // Width, set to 0 to get the original width
                0, // Height, set to 0 to get the original height
                ImageView.ScaleType.FIT_XY, // ScaleType
                Bitmap.Config.RGB_565, // Bitmap config

                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors here
                        Log.e("Volley Error", error.toString());
                    }
                }
        );

        // Adding request to request queue
        VolleySingleton.getInstance(getApplicationContext()).addToRequestQueue(imageRequest);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.answer1) {
            answermessage.setText("You selected A, that's correct");
        } else if (id == R.id.answer2) {
            answermessage.setText("You selected B, that's incorrect");
        } else if (id == R.id.answer3) {
            answermessage.setText("You selected C, that's incorrect");
        } else if (id == R.id.answer4) {
            answermessage.setText("You selected D, that's incorrect");

        }
    }
}
