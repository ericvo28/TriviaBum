package com.example.androidapp;//Types of widgets
import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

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
        requestQueue = Volley.newRequestQueue(this);
        Button backButton = (Button) findViewById(R.id.backButton);
        Button orgsButton = (Button) findViewById(R.id.orgsButton);
        Button myOrgButton = (Button) findViewById(R.id.myOrgButton);
        Button allPlayersButton = (Button) findViewById(R.id.allPlayersButton);
        errorBox = (TextView) findViewById(R.id.errorBox);

        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                if(playerObject.getBoolean("admin") || playerObject.getBoolean("questionMaster")){
                    myOrgButton.setVisibility(View.INVISIBLE);
                    myOrgButton.setClickable(false);
                }

                // Now you can use the receivedJsonObject as needed

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the GameMenu page with their info
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LeaderboardActivity.this, GameMenuActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        allPlayersButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the GameMenu page with their info
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                getTopPlayers();
            }
        });
        orgsButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the GameMenu page with their info
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                getTopOrgs();
            }
        });
        myOrgButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the GameMenu page with their info
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {

                try {
                    getTopInOrg(playerObject.getString("playerUsername"));
                } catch (JSONException e) {
                    Toast.makeText(LeaderboardActivity.this, "Can't load leaderboard bitch be broke", Toast.LENGTH_SHORT).show();
                };
            }
        });
        //default by getting the top players out of total pool of players
        getTopPlayers();
    }

    /**
     * Places a list of data from the topPlayer's instance variable into the leaderboard display
     */
    public void placeInData(boolean players){

        //fill the leaderboard with the players and their stats
        ArrayList<String> leaderboardContents = new ArrayList<>();

        if(players){
            for(int i = 0; i < 5; i++) {
                try {
                    if (topPlayers.getJSONObject(i) == null) {
                        leaderboardContents.add(i, "Not enough data");
                    } else {
                        JSONObject player = topPlayers.getJSONObject(i);
                        String message = "#" + (i + 1) + ": " + player.getString("playerUsername") + "\n" + "Correct Ratio: " + player.getDouble("correctRatio");
                        leaderboardContents.add(i, message);
                    }
                } catch (JSONException e) {
                    Toast.makeText(LeaderboardActivity.this, "Can't load leaderboard", Toast.LENGTH_SHORT).show();
                }
            }
            ((TextView)findViewById(R.id.player1)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player2)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player3)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player4)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player5)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player1)).setText(leaderboardContents.get(0));
            ((TextView)findViewById(R.id.player2)).setText(leaderboardContents.get(1));
            ((TextView)findViewById(R.id.player3)).setText(leaderboardContents.get(2));
            ((TextView)findViewById(R.id.player4)).setText(leaderboardContents.get(3));
            ((TextView)findViewById(R.id.player5)).setText(leaderboardContents.get(4));
        }
        else{
            for(int i = 0; i < 5; i++) {
                try {
                    if (topPlayers.getJSONObject(i) == null) {
                        leaderboardContents.add(i, "Not enough data");
                    } else {
                        JSONObject org = topPlayers.getJSONObject(i);
                        String message = "#" + (i+1) + "\n" + org.getString("orgName");
                        leaderboardContents.add(i, message);
                    }
                } catch (JSONException e) {
                    Toast.makeText(LeaderboardActivity.this, "Can't load leaderboard", Toast.LENGTH_SHORT).show();
                }
            }
            ((TextView)findViewById(R.id.player1)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player2)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player3)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player4)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player5)).setText("Not Enough Data");
            ((TextView)findViewById(R.id.player1)).setText(leaderboardContents.get(0));
            ((TextView)findViewById(R.id.player2)).setText(leaderboardContents.get(1));
            ((TextView)findViewById(R.id.player3)).setText(leaderboardContents.get(2));
            ((TextView)findViewById(R.id.player4)).setText(leaderboardContents.get(3));
            ((TextView)findViewById(R.id.player5)).setText(leaderboardContents.get(4));
        }
    }

    /**
     * The Get request to get a JSON Array of the top scoring 5 players and set them to topPlayers
     */
    private void getTopPlayers(){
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
                        placeInData(true);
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

    /**
     * Gets the top organizations to display onto the leaderboard
     */
    private void getTopOrgs(){
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                "http://coms-309-041.class.las.iastate.edu:8080/leaderboard/top/orgs",
                null,
                new Response.Listener<JSONArray>() {
                    /**
                     * On a successful GET request, the topPlayers instance variable is set to the response
                     * @param response The JSONArray object from the Volley GET request
                     */
                    @Override
                    public void onResponse(JSONArray response) {
                        topPlayers = response;
                        try {
                            placeInData(false);
                        }
                        catch(Exception e){
                            errorBox.setText(e.toString());
                        }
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

    /**
     * Gets the top 5 players within an organization
     */
    private void getTopInOrg(String username){
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                "http://coms-309-041.class.las.iastate.edu:8080/leaderboard/top/org/" + username,
                null,
                new Response.Listener<JSONArray>() {
                    /**
                     * On a successful GET request, the topPlayers instance variable is set to the response
                     * @param response The JSONArray object from the Volley GET request
                     */
                    @Override
                    public void onResponse(JSONArray response) {
                        topPlayers = response;
                        placeInData(true);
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
