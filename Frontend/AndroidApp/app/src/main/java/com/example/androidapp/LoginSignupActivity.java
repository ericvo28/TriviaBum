package com.example.androidapp;//Types of widgets
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

//For JSON Importing to check username/passwords
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;


import org.json.JSONException;
import org.json.JSONObject;

import androidx.appcompat.app.AppCompatActivity;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 * The class that binds and dictates the fucntionality of xml design elements
 * to login or signup users using Volley CRUDL requests.
 */
public class LoginSignupActivity extends AppCompatActivity {
    /**
     * The text entry box for the username for login/signup
     */
    EditText usernameEntry;
    /**
     * The text entry box for the password for login/signup
     */
    EditText passwordEntry;
    /**
     * The text box to display any Volley errors for login/signup
     */
    private static TextView errorText;
    /**
     * The string set to hold the value placed in the username text entry box
     */
    String usernameText;
    /**
     * The string set to hold the value placed in the password text entry box
     */
    String passwordText;

    /**
     * The Volley request queue to help perform CRUDL operations
     */
    private RequestQueue requestQueue;


    /**
     * The creation and binding of xml design elements to manage buttons and text boxes
     * with functionality of a login/signup page.
     *
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     *
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loginsignup);

        Button loginButton = (Button) findViewById(R.id.Login_Button);
        Button signupButton = (Button) findViewById(R.id.Signup_Button);
        usernameEntry = (EditText) findViewById(R.id.Username_Entry);
        passwordEntry = (EditText) findViewById(R.id.Password_Entry);
        Button backButton = (Button) findViewById(R.id.Back_Button1);
        errorText = (TextView) findViewById(R.id.Error_Text);
        requestQueue = Volley.newRequestQueue(this);
        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                usernameText = usernameEntry.getText().toString();
                passwordText = passwordEntry.getText().toString();

                //Do the functionality for checking the username and password
                VolleyCallback callback1 = new VolleyCallback() {
                    @Override
                    public void onSuccess(JSONObject result) throws JSONException {
                        if(result == null){
                            errorText.setText("Username not found");
                        }
                        else{

                            if(result.getString("playerUsername").equals(usernameText) && result.getString("playerHashedPassword").equals(hashString(passwordText))) {
                                errorText.setText("Success");
                                Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                                intent.putExtra("playerObject", result.toString());
                                startActivity(intent);
                            }
                            else{
                                errorText.setText("Incorrect Password");
                            }
                        }
                    }

                    @Override
                    public void onError(String error) {
                        errorText.setText(error);
                    }
                };

                //grab the json object of the user with volley
                loginUser(requestQueue, usernameText,  callback1);

            }
        });
        signupButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usernameText = usernameEntry.getText().toString();
                String passwordText = passwordEntry.getText().toString();

                VolleyCallback callback = new VolleyCallback() {
                    @Override
                public void onSuccess(JSONObject result) {
                        errorText.setText("Success: New user "+ usernameText + "added");
                        Intent intent = new Intent(LoginSignupActivity.this, GameMenuActivity.class);
                        intent.putExtra("playerObject", result.toString());
                        startActivity(intent);
                }

                    @Override
                    public void onError(String error) {
                        errorText.setText(error);;
                    }
                };

                //Add a new user with volley
                signupUser(requestQueue, usernameText, passwordText, callback);

            }
        });
        backButton.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent intent = new Intent(LoginSignupActivity.this, MainActivity.class);
                startActivity(intent);
            }

        });
    }

    /**
     * Hashes a string input with encryption
     * @param input The String you would like hashed
     * @return The hashed string of the String input
     */
    public static String hashString(String input) {
        try {
            // Create a MessageDigest instance for SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");

            // Update the digest with the input string
            md.update(input.getBytes());

            // Get the hash bytes
            byte[] hashBytes = md.digest();

            // Convert the hash bytes to a hexadecimal string
            StringBuilder hashStringBuilder = new StringBuilder();
            for (byte b : hashBytes) {
                hashStringBuilder.append(String.format("%02x", b));
            }

            return hashStringBuilder.toString();
        } catch (NoSuchAlgorithmException e) {
            // Handle the exception (e.g., print an error message)
            e.printStackTrace();
            return null;
        }
    }

    /**
     * Performs the GET CRUDL operation that gets object of an existing user
     * @param requestQueue The volley request queue to run CRUDL operations
     * @param username The JSON player object's username with the account's username
     * @param callback The defined function to run after a response or error was made by Volley
     */
    // Make a GET request to retrieve user data
    public static void loginUser(RequestQueue requestQueue, String username, final VolleyCallback callback) {
        String url = "http://coms-309-041.class.las.iastate.edu:8080/users/" + username;

        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the JSON response
                        try {
                            callback.onSuccess(response);
                        } catch (JSONException e) {
                            errorText.setText(e.toString());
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

    /**
     * The POST CRUDL operation that creates a new user object in the database and logs you in
     * @param requestQueue The Volley Request Queue that helps perform the CRUDL operation.
     * @param username The username of the user, found from the text entry
     * @param password The hashed password of the user, found and hashed from the text entry
     * @param callback The defined function to run after a response or error was made by Volley
     */
    public static void signupUser(RequestQueue requestQueue, String username, String password, final VolleyCallback callback){
        //url bad
        String url = "http://coms-309-041.class.las.iastate.edu:8080/users/post/" + username + '/' + hashString(password);
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.POST,
                url,
                //json body request
                null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        // Handle the JSON response
                        try {
                            callback.onSuccess(response);
                        } catch (JSONException e) {
                            errorText.setText(e.toString());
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

    // Define a callback interface for handling the response
    public interface VolleyCallback {
        void onSuccess(JSONObject result) throws JSONException;
        void onError(String error);
    }
}
