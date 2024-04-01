package com.example.androidapp;//Types of widgets
import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;
import com.example.androidapp.LoginSignupActivity;



import org.json.JSONException;
import org.json.JSONObject;


import androidx.appcompat.app.AppCompatActivity;

/**
 * The class linking xlm elements to display a user's stats using
 * the user's object.
 */
public class StatsActivity extends AppCompatActivity{

    /**
     * The JSON object of a user, containing its stats information.
     */
    private JSONObject playerObject;

    /**
     * The request queue for volley get request
     */
    private RequestQueue requestQueue;

    /**
     * The Volley request queue to help perform CRUDL operations
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);
        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        String title = null;
        String currStreak = null;
        String longStreak = null;
        String totQuestions = null;
        String totCorr = null;
        String corrRatio = null;
        String username = null;
        requestQueue = Volley.newRequestQueue(this);

        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                username = playerObject.getString("playerUsername");
                getPlayer(username);
                if(username.charAt(username.length() - 1) == 's'){
                    title = username + "' Statistics";
                }
                else {
                    title = username + "'s Statistics";
                }
                currStreak = "Current Streak: " + playerObject.getInt("currentStreak");
                longStreak = "Longest Streak: " + playerObject.getInt("longestStreak");
                totQuestions="Total Questions: " + playerObject.getInt("totalQuestions");
                totCorr =    "Total Correct: " + playerObject.getInt("totalCorrect");
                corrRatio =  "Correct Ratio: " + playerObject.getDouble("correctRatio");
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Button backButton = (Button) findViewById(R.id.backButton);
        ((TextView)findViewById(R.id.statsTitle)).setText(title);
        ((TextView)findViewById(R.id.currentStreak)).setText(currStreak);
        ((TextView)findViewById(R.id.longestStreak)).setText(longStreak);
        ((TextView)findViewById(R.id.totalQuestions)).setText(totQuestions);
        ((TextView)findViewById(R.id.totalCorrect)).setText(totCorr);
        ((TextView)findViewById(R.id.correctRatio)).setText(corrRatio);


        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the Game Menu with the player object
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StatsActivity.this, GameMenuActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
    }
    private void getPlayer(String username){
        String url = "http://coms-309-041.class.las.iastate.edu:8080/users/" + username;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    /**
                     * Sets the instance variable of the playerObject on a valid Volley response
                     * @param response
                     */
                    @Override
                    public void onResponse(JSONObject response) {
                        playerObject = response;
                    }
                },
                /**
                 * Displays an error that the player could not be updated
                 */
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(StatsActivity.this, "Could not update user's statistical data", Toast.LENGTH_SHORT).show();


                    }
                }
                );
        requestQueue.add(jsonObjectRequest);
    }

}
