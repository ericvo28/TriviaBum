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

public class LeaderboardActivity extends AppCompatActivity{
    private JSONObject playerObject;
    private static JSONArray topPlayers;
    private static RequestQueue requestQueue;
    private static TextView errorBox;
    private Button backButton;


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
        backButton = (Button) findViewById(R.id.backButton);
        errorBox = (TextView)findViewById(R.id.errorBox);
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LeaderboardActivity.this, GameMenuActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        requestQueue = Volley.newRequestQueue(this);
        //get the JSON Array
        try {
            getTopPlayers((int)playerObject.get("orgId"));
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        //fill the leaderboard with the players and their stats
        ArrayList<String> leaderboardContents = new ArrayList<String>();

        if(topPlayers != null){
            for(int i = 0; i < 5; i++) {
                try {
                    if (topPlayers.get(i) == null) {
                        leaderboardContents.add(i, "Not enough players");
                    } else {
                        JSONObject player = new JSONObject(topPlayers.get(i).toString());
                        leaderboardContents.add(i, "#1\n" + player.get("playerUsername") + "\n" + "Correct Ratio: " + player.get("correctRatio"));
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

    public static void getTopPlayers(int orgId){
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                "http://coms-309-041.class.las.iastate.edu:8080/leaderboard/" + orgId,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        topPlayers = response;
                    }
                },
                new Response.ErrorListener() {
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
