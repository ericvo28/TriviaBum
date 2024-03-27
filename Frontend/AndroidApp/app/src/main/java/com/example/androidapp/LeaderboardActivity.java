package com.example.androidapp;//Types of widgets
import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Map;

/**
 * Controller for the Leaderboard screen to display the top 5 scoring
 * players on the leaderboard by using xml object design.
 */
public class LeaderboardActivity extends AppCompatActivity{
    /**
     * The JSON object of the user, holding its information
     */
    private JSONObject playerObject;
    /**
     * The JSON Array that is set with the top 5 scoring players
     */
    private static JSONArray topPlayers;
    /**
     * The Volley request queue to perform the CRUDL operations
     */
    private static RequestQueue requestQueue;
    /**
     * The error text box to display any Volley errors
     */
    private static TextView errorBox;


    /**
     * Method to create and bind xml design units to the Leaderboard screen
     * to view, press, and set display.
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     *
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);
        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);

                // Now you can use the receivedJsonObject as needed

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        Button backButton = (Button) findViewById(R.id.backButton);
        errorBox = (TextView)findViewById(R.id.errorBox);
        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the GameMenu page with their info
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LeaderboardActivity.this, GameMenuActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        requestQueue = Volley.newRequestQueue(this);
        //get the JSON Array
        getTopPlayers();

        //fill the leaderboard with the players and their stats
        ArrayList<String> leaderboardContents = new ArrayList<String>();

        if(topPlayers != null){
            for(int i = 0; i < 5; i++) {
                try {
                    if (topPlayers.get(i) == null) {
                        leaderboardContents.add(i, "Not enough players");
                    } else {
                        JSONObject player = new JSONObject(topPlayers.get(i).toString());
                        leaderboardContents.add(i, "#" + i + "\n" + player.get("playerUsername") + "\n" + "Correct Ratio: " + player.get("correctRatio"));
                    }
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                ((TextView) findViewById(R.id.player1)).setText(leaderboardContents.get(0));
                ((TextView) findViewById(R.id.player2)).setText(leaderboardContents.get(1));
                ((TextView) findViewById(R.id.player3)).setText(leaderboardContents.get(2));
                ((TextView) findViewById(R.id.player4)).setText(leaderboardContents.get(3));
                ((TextView) findViewById(R.id.player5)).setText(leaderboardContents.get(4));
            }
        }
    }

    /**
     * The Get request to get a JSON Array of the top scoring 5 players and set them to topPlayers
     */
    public static void getTopPlayers(){
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                "http://coms-309-041.class.las.iastate.edu:8080/leaderboard/top",
                null,
                new Response.Listener<JSONArray>() {
                    /**
                     * On a successful GET request, the topPlayers instance variable is set to the response
                     * @param response The JSONArray object from the Volley GET request
                     */
                    @Override
                    public void onResponse(JSONArray response) {
                        topPlayers = response;
                        errorBox.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    /**
                     * On an unsuccessful GET request, the error message is displayed
                     * @param error THe Volley error causing the request to fail
                     */
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        errorBox.setText(error.toString());
                        topPlayers = null;
                    }
                }


        );
        requestQueue.add(jsonArrayRequest);
    }

}
