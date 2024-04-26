package com.example.androidapp;//Types of widgets
import android.accounts.Account;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.androidapp.LoginSignupActivity;



import org.json.JSONException;
import org.json.JSONObject;


import androidx.appcompat.app.AppCompatActivity;

import java.util.Arrays;

/**
 * The class linking xlm elements to display a user's profile using
 * the user's profile object
 */
public class ProfileActivity extends AppCompatActivity{

    /**
     * The JSON object of a user, containing its stats information.
     */
    private JSONObject playerObject;

    /**
     * The JSON object of the user to display its stats information.
     */
    private JSONObject profileObject;

    /**
     * The request queue for volley get request
     */
    private RequestQueue requestQueue;
    /**
     * Where to route to when pressing the back button. 0 = GameMenu, 1 = Clan Page
     */
    private int backRouter;
    /**
     * Holds the error or success messages during volley requests
     */
    private TextView errorBox;

    /**
     * The string name of the clan of the profile's user.
     */
    private String clanName;

    /**
     * The Volley request queue to help perform CRUDL operations
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_stats);
        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        String picture_url = null;
        String bio = null;
        String name = null;
        String username = null;
        String[] friends = null;
        clanName = null;
        requestQueue = Volley.newRequestQueue(this);
        errorBox = (TextView) findViewById(R.id.errorBox);

        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");
            String profileUsername = intent.getStringExtra("profileUsername");
            backRouter = intent.getIntExtra("routeTo", 0);

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                username = playerObject.getString("playerUsername");
                if (!profileUsername.equals(username)) {
                    //TODO HIDE THE EDIT PROFILE BUTTON
                }

                //Get the profile object
                JsonObjectRequest profileRequest = new JsonObjectRequest(
                        //TODO Get the real name
                        "http://coms-309-041.class.las.iastate.edu/profile/" + profileUsername,
                        new Response.Listener<JSONObject>() {
                            /**
                             * Sets the instance variable of the profile Object on a valid Volley response
                             *
                             * @param response the profile object of the given player
                             */
                            @Override
                            public void onResponse(JSONObject response) {
                                profileObject = response;
                            }
                        },
                        /**
                         * Displays an error that the player could not be updated
                         */
                        new Response.ErrorListener() {
                            @Override
                            public void onErrorResponse(VolleyError error) {
                                errorBox.setText("Unable to retrieve user's profile");
                            }
                        }
                );
                // Add the request to the RequestQueue
                requestQueue.add(profileRequest);
                //TODO Add the actual names of the attributes

                picture_url = profileObject.getString("picture_url");
                //TODO add the picture from url
                bio = profileObject.getString("bio");
                ((TextView)findViewById(R.id.bioText)).setText("Bio: \n" + bio);
                name = profileObject.getString("name");
                ((TextView)findViewById(R.id.main_msg_txt)).setText(name);
                friends = profileObject.getString("friends").split(" ");
                ((TextView)findViewById(R.id.friendsText)).setText(Arrays.toString(friends));
                ((TextView)findViewById(R.id.clanText)).setText(clanName);

                errorBox.setText("Retrieved Profile Successfully");
            } catch (JSONException e) {
                errorBox.setText("Unable to retrieve profile");
            }
        }
        Button backButton = (Button) findViewById(R.id.backButton);
        Button editProfile = (Button) findViewById(R.id.editProfile);

        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the Game Menu or Clan page with the with the player object
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = null;
                if (backRouter == 0) {
                    intent = new Intent(ProfileActivity.this, GameMenuActivity.class);
                } else {
                    intent = new Intent(ProfileActivity.this, ClansActivity.class);
                }
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        editProfile.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user to the edit profile page
             *
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
    }
}
