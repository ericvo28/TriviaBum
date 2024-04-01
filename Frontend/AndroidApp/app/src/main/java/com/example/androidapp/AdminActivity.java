package com.example.androidapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import org.json.JSONException;
import org.json.JSONObject;


/**
 * Class that implements the admin screen allowing them to fix different aspects of the game and control data.
 */
public class AdminActivity extends AppCompatActivity {

    /**
     * Holds the value of the JSON user object and their info
     */
    private JSONObject playerObject;

    /**
     * Holds true if the user has admin priviledges
     */
    private boolean isAdmin;
    /**
     * Holds true if the user has question creator privledges
     */
    private boolean isQuestionCreator;

    /**
     * The text entry box for a user's username when admin is inspecting users
     */
    private EditText usernameEntry;
    /**
     * The text entry box for a user's password when admin is inspecting users
     */
    private EditText passwordEntry;
    /**
     * The text entry box for a user's clan code when admin is inspecting users
     */
    private EditText orgCodeEntry;

    /**
     * The text entry box for a clan's name when admin is inspecting clans
     */
    private EditText orgNameEntry;
    /**
     * The text entry box for a new clan's name when admin is inspecting clans
     */
    private EditText neworgNameEntry;

    /**
     * Checkbox to select whether a new user will or will not be an admin
     */
    private CheckBox newUserAdmin;
    /**
     * Checkbox to select whether a new user will or will not be a question creator
     */

    private CheckBox newUserQuestionCreator;

    /**
     * Checkbox to select whether a user is or is not an admin
     */
    private CheckBox isAdminCheck;
    /**
     * Checkbox to select whether a user is or is not a question creator
     */
    private CheckBox isQuestionCreatorCheck;


    /**
     * loads the activity and view from the xml file and manifest.
     *
     * @param savedInstanceState If the activity is being re-initialized after
     *     previously being shut down then this Bundle contains the data it most
     *     recently supplied in {@link #onSaveInstanceState}.  <b><i>Note: Otherwise it is null.</i></b>
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {



        super.onCreate(savedInstanceState);
        // Retrieve the JSONObject from the Intent
        Intent intent = getIntent();
        if (intent.hasExtra("playerObject")) {
            String jsonString = intent.getStringExtra("playerObject");

            // Convert the String back to JSONObject
            try {
                assert jsonString != null;
                playerObject = new JSONObject(jsonString);
                isAdmin = playerObject.getBoolean("admin");
                isQuestionCreator = playerObject.getBoolean("questionMaster");


            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (intent.getBooleanExtra("loadUsers", true)){
            setContentView(R.layout.activity_admin_users);
            Button clansOptionButton = (Button)findViewById(R.id.orgsButton);
            Button newUserButton = (Button)findViewById(R.id.newUserButton);
            Button changeUsernameButton = (Button)findViewById(R.id.usernameChangeButton);
            Button changePasswordButton = (Button)findViewById(R.id.passwordChangeButton);
            Button changePriviledgesButton = (Button)findViewById(R.id.updatePriviledgesButton);
            Button changeOrgButton = (Button)findViewById(R.id.orgChangeButton);
            Button leaveOrgButton = (Button)findViewById(R.id.orgLeaveButton);
            Button deleteUserButton = (Button)findViewById(R.id.deleteUserButton);
            usernameEntry = (EditText)findViewById(R.id.usernameTextEntry);
            passwordEntry = (EditText)findViewById(R.id.passwordChangeTextEntry);
            orgCodeEntry = (EditText)findViewById(R.id.orgChangeTextEntry);
            newUserAdmin = (CheckBox)findViewById(R.id.isAdminCheckbox);
            newUserQuestionCreator = (CheckBox)findViewById(R.id.isQuestionMasterCheckbox);
            isAdminCheck =(CheckBox)findViewById(R.id.changeIsAdminCheckbox);
            isQuestionCreatorCheck = (CheckBox)findViewById(R.id.changeIsQuestionMasterCheckbox);
            clansOptionButton.setOnClickListener(new View.OnClickListener() {
                /**
                 * Refreshed the admin page to view clans
                 * @param v The view that was clicked.
                 */
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AdminActivity.this, AdminActivity.class);
                    intent.putExtra("playerObject", playerObject.toString());
                    intent.putExtra("loadUsers", false);
                    startActivity(intent);
                }
            });
        }
        else{
            setContentView(R.layout.activity_admin_clans);
            Button usersOptionButton = (Button)findViewById(R.id.usersButton);
            neworgNameEntry = (EditText)findViewById(R.id.clanTextEntry);
            orgNameEntry = (EditText)findViewById(R.id.clanChangeTextEntry);
            Button newOrgButton = (Button)findViewById(R.id.newClanButton);
            Button changeOrgButton = (Button)findViewById(R.id.clanChangeButton);
            Button deleteOrgButton = (Button)findViewById(R.id.clanDeleteButton);

            usersOptionButton.setOnClickListener(new View.OnClickListener() {
                /**
                 * Refreshed the admin page to view users
                 * @param v The view that was clicked.
                 */
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(AdminActivity.this, AdminActivity.class);
                    intent.putExtra("playerObject", playerObject.toString());
                    intent.putExtra("loadUsers", true);
                    startActivity(intent);
                }
            });
        }
        Button backButton = (Button)findViewById(R.id.backButton);
        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * Sends the user back to the Game Menu with its information
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AdminActivity.this, GameMenuActivity.class);
                intent.putExtra("jsonObject", playerObject.toString());
                startActivity(intent);
            }
        });
    }
}
