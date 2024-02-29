package com.example.androidapp;//Types of widgets
import static com.android.volley.Request.Method.GET;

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
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

import androidx.appcompat.app.AppCompatActivity;

public class AccountSettingsActivity extends AppCompatActivity{

    private Button backButton, deleteButton, usernameButton, passwordButton, orgChangeButton, orgLeaveButton;
    public TextView usernameTitle;
    public static TextView orgTitle;
    public static TextView usernameError;
    public TextView passwordError;
    public static TextView orgError;

    private JSONObject playerObject;

    private EditText usernameTextEntry, passwordTextEntry, passwordTextEntry2, orgTextEntry;

    private String usernameText, passwordText, orgText;
    private static String orgID;
    private RequestQueue requestQueue;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accountsettings);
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

        requestQueue = Volley.newRequestQueue(this);
        backButton = (Button) findViewById(R.id.backButton);
        usernameTitle = (TextView) findViewById(R.id.usernameChangeText);
        usernameTextEntry = (EditText) findViewById(R.id.usernameChangeTextEntry);
        usernameButton = (Button) findViewById(R.id.usernameChangeButton);
        passwordTextEntry = (EditText) findViewById(R.id.passwordChangeTextEntry);
        passwordTextEntry2 = (EditText) findViewById(R.id.passwordChangeTextEntry2);
        passwordButton = (Button) findViewById(R.id.passwordChangeButton);
        orgTitle = (TextView) findViewById(R.id.orgChangeText);
        orgTextEntry = (EditText) findViewById(R.id.orgChangeTextEntry);
        orgChangeButton = (Button) findViewById(R.id.orgChangeButton);
        orgLeaveButton = (Button) findViewById(R.id.orgLeaveButton);
        usernameError = (TextView) findViewById(R.id.usernameChangeResponseText);
        passwordError = (TextView) findViewById(R.id.passwordChangeResponseText);
        orgError = (TextView) findViewById(R.id.orgChangeResponseText);
        deleteButton = (Button) findViewById(R.id.deleteButton);

        try {
            String text = "Username: " + playerObject.getString("playerUsername");
            usernameTitle.setText(text);
        } catch (JSONException e) {
            usernameTitle.setText("Username broken");
        }

        //Edit the Org Title
        try {
            getOrg(requestQueue, playerObject);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }

        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AccountSettingsActivity.this, GameMenuActivity.class);
                intent.putExtra("jsonObject", playerObject.toString());
                startActivity(intent);
            }
        });
        usernameButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                usernameText = usernameTextEntry.getText().toString();
                try {
                    playerObject.put("playerUsername", usernameText);
                } catch (JSONException e) {
                    usernameError.setText("Cannot submit new username");
                }

                AccountSettingsActivity.VolleyCallback callback = new VolleyCallback() {
                    @Override
                    public void onSuccess(JSONObject result) {
                        String text = "Success! Changed to " + usernameText;
                        usernameError.setText(text);
                        text = "Username: " + usernameText;
                        usernameTitle.setText(text);
                    }

                    @Override
                    public void onError(String error) {
                        usernameError.setText(error);
                        ;
                    }
                };
                try {
                    editUser(requestQueue, playerObject, callback);
                } catch (JSONException e) {
                    usernameError.setText(e.toString());
                }

            }
        });
        passwordButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                if (passwordTextEntry.getText().toString().equals(passwordTextEntry2.getText().toString())) {
                    passwordText = passwordTextEntry.getText().toString();
                    try {
                        playerObject.put("playerHashedPassword", passwordText);
                    } catch (JSONException e) {
                        passwordError.setText("Cannot submit new password");
                    }
                    AccountSettingsActivity.VolleyCallback callback = new VolleyCallback() {
                        @Override
                        public void onSuccess(JSONObject result) {
                            String text = "Success! Changed to " + passwordText;
                            passwordError.setText(text);
                        }

                        @Override
                        public void onError(String error) {
                            passwordError.setText(error);
                            ;
                        }
                    };
                    try {
                        editUser(requestQueue, playerObject, callback);
                    } catch (JSONException e) {
                        passwordError.setText(e.toString());
                    }

                } else {
                    passwordError.setText("Passwords do not match");
                }
            }
        });
        deleteButton.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                try {
                    deleteUser(requestQueue, playerObject);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
            }

        });
        orgChangeButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                String orgId = orgTextEntry.getText().toString();
                if (orgID == null){
                    try {
                        postOrg(requestQueue, playerObject, orgId);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
                else{
                    try{
                        editOrg(requestQueue, playerObject, orgId);
                    } catch (JSONException e) {
                        throw new RuntimeException(e);
                    }
                }
                orgTitle.setText("Organization: " + orgID);
            }
        });
        orgLeaveButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v) {
                try {
                    deleteOrg(requestQueue, playerObject);
                } catch (JSONException e) {
                    throw new RuntimeException(e);
                }
                orgTitle.setText("Organization: None");

            }
        });

    }
    public static void editUser(RequestQueue requestQueue, JSONObject player, final VolleyCallback callback) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/users/";
        int id = player.getInt("playerId");
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the JSON response
                        try {
                            callback.onSuccess(response);
                        } catch (JSONException e) {
                            usernameError.setText(e.toString());
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        callback.onError(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }
    public void deleteUser(RequestQueue requestQueue, JSONObject player) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/users/";
        int id = player.getInt("playerId");
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        Intent intent = new Intent(AccountSettingsActivity.this, LoginSignupActivity.class);
                        startActivity(intent);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        usernameError.setText(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }

    public void getOrg(RequestQueue requestQueue, JSONObject player) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/userorg/";
        int id = player.getInt("playerId");
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            orgID = String.valueOf(response.getInt("orgId"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        orgError.setText(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }
    public void deleteOrg(RequestQueue requestQueue, JSONObject player) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/userorg/";
        int id = player.getInt("playerId");
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.DELETE,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        orgError.setText("Removed Organization Link");
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        orgError.setText(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }
    public static void postOrg(RequestQueue requestQueue, JSONObject player, String orgId) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/userorg/";
        String id = player.getInt("playerId") + '/' + orgId;
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the JSON response
                        try {
                            orgID = String.valueOf(response.getInt("orgID"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        orgError.setText("Successfully added Organization");
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        orgError.setText(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }
    public static void editOrg(RequestQueue requestQueue, JSONObject player, String orgId) throws JSONException {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/userorg/";
        String id = player.getString("playerUsername") + "/" + orgID;
        url += id;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.PUT,
                url,
                player,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the JSON response
                        try {
                            orgID = String.valueOf(response.getInt("orgID"));
                        } catch (JSONException e) {
                            throw new RuntimeException(e);
                        }
                        orgError.setText("Successfully updated Org");
                        orgTitle.setText("Organization: " + orgID);

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        // Handle errors
                        orgError.setText(error.toString());
                    }
                }
        );

        // Add the request to the provided Volley queue
        requestQueue.add(jsonObjectRequest);
    }

    // Define a callback interface for handling the response
    public interface VolleyCallback {
        void onSuccess(JSONObject result) throws JSONException;
        void onError(String error);
    }
}
