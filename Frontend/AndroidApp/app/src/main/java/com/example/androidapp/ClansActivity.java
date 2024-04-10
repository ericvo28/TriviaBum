package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * This class operates the clans page where you can message and add friends from members within the clan
 */
public class ClansActivity extends AppCompatActivity {

    /**
     * Holds the value of the JSON user object and their info
     */
    private JSONObject playerObject;
    /**
     * Volley requeust queue to use to make volley requests for CRUDL operations
     */
    private RequestQueue requestQueue;


    /**
     * Binds the back button to route back to the MainActivity page
     * on creation of the page.
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     *
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_clans);
        Intent intent = getIntent();
        requestQueue = Volley.newRequestQueue(this);
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        Button backButton = findViewById(R.id.backButton);

        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the Main Activity
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ClansActivity.this, MainActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });

    }
}
