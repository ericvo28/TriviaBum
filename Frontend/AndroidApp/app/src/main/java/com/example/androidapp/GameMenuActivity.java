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
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

//dropdown imports
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

/**
 * loads the trivia games main menu, allowing the user to edit settings use chats edit questions and play the game.
 */
public class GameMenuActivity extends AppCompatActivity{
    /**
     * button starts previous activity.
     */
    private Button backButton;

    /**
     * button that begins the play activity.
     */
    private Button startButton;

    /**
     * loads the activity to the users account settings
     */
    private Button accountButton;

    /**
     * loads the users stats activity.
     */
    private Button statsButton;

    /**
     * loads the question creator activity.
     */
    private Button creatorButton;

    /**
     * loads the leaderboard activity.
     */
    private Button leaderboardButton;

    /**
     * loads the global chat activity.
     */
    private Button globalchatButton;

    /**
     * loads the help chat activity.
     */
    private Button helpButton;

    /**
     * loads the admin activity.
     */
    private Button adminButton;



    /**
     * object that stores player data.
     */
    private JSONObject playerObject;

    /**
     * displays the games title
     */
    private TextView title;

    /**
     * bool to check is the user is an admin, player, or question creator.
     */
    private Boolean isAdmin, isQuestionCreator;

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
        setContentView(R.layout.activity_gamemenu);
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

                // Now you can use the receivedJsonObject as needed

            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        backButton = (Button)findViewById(R.id.backButton);
        startButton = (Button)findViewById(R.id.startButton);
        accountButton = (Button)findViewById(R.id.accountButton);
        statsButton = (Button)findViewById(R.id.statsButton);
        creatorButton = (Button)findViewById(R.id.creatorButton);
        leaderboardButton = (Button)findViewById(R.id.leaderboardButton);
        globalchatButton = (Button)findViewById(R.id.chatButton);
        helpButton = (Button)findViewById(R.id.helpButton);
        adminButton = (Button)findViewById(R.id.adminButton);


        if(isAdmin){
            startButton.setVisibility(View.INVISIBLE);
            startButton.setClickable(false);

            statsButton.setVisibility(View.INVISIBLE);
            statsButton.setClickable(false);

        }
        else if(isQuestionCreator){
            startButton.setVisibility(View.INVISIBLE);
            startButton.setClickable(false);

            statsButton.setVisibility(View.INVISIBLE);
            statsButton.setClickable(false);

            adminButton.setVisibility(View.INVISIBLE);
            adminButton.setClickable(false);
        }
        else{
            creatorButton.setVisibility(View.INVISIBLE);
            creatorButton.setClickable(false);

            adminButton.setVisibility(View.INVISIBLE);
            adminButton.setClickable(false);
        }


        backButton.setOnClickListener(new View.OnClickListener() {
            /**
             * when clicked loads the previous activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, LoginSignupActivity.class);
                startActivity(intent);
            }
        });
        startButton.setOnClickListener(new View.OnClickListener() {
            /**
             * starts the play activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, PlayActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        accountButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the user's account settings activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v){
                Intent intent = new Intent(GameMenuActivity.this, AccountSettingsActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        statsButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the user's stats activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v){
                Intent intent = new Intent(GameMenuActivity.this, StatsActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        creatorButton.setOnClickListener(new View.OnClickListener() {
            /**
             * loads the question creator activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, QuestionCreatorActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        leaderboardButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the leaderboard activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, LeaderboardActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });

        globalchatButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the global chat activity page.
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, GlobalChatActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });

        helpButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the help chat activity page
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, HelpChatActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                startActivity(intent);
            }
        });
        adminButton.setOnClickListener(new View.OnClickListener(){
            /**
             * loads the admin activity page to edit Users
             * @param v The view that was clicked.
             */
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(GameMenuActivity.this, AdminActivity.class);
                intent.putExtra("playerObject", playerObject.toString());
                intent.putExtra("loadUsers", true);
                startActivity(intent);
            }
        });

//        Spinner difficultySpinner = findViewById(R.id.difficultySpinner);
//        ArrayAdapter<CharSequence> difficultyAdapter = ArrayAdapter.createFromResource(
//                this, R.array.difficulty_array, android.R.layout.simple_spinner_item
//        );
//        difficultyAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
//        difficultySpinner.setAdapter(difficultyAdapter);
//
//        // Set up a listener for difficulty Spinner
//        difficultySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            /**
//             * dropdown for question difficulty selection
//             *
//             * @param parentView The AdapterView where the selection happened
//             * @param selectedItemView The view within the AdapterView that was clicked
//             * @param position The position of the view in the adapter
//             * @param id The row id of the item that is selected
//             */
//            @Override
//            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
//                // Handle the selected difficulty
//                String selectedDifficulty = parentView.getItemAtPosition(position).toString();
//                // You can use selectedDifficulty as needed
//            }
//
//            /**
//             * does nothing if there is no selection.
//             * @param parentView The AdapterView that now contains no selected item.
//             */
//            @Override
//            public void onNothingSelected(AdapterView<?> parentView) {
//                // Do nothing here if nothing is selected
//            }
//        });

        // Initialize genre Spinner
        Spinner genreSpinner = findViewById(R.id.genreSpinner);
        ArrayAdapter<CharSequence> genreAdapter = ArrayAdapter.createFromResource(
                this, R.array.genre_array, android.R.layout.simple_spinner_item
        );
        genreAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        genreSpinner.setAdapter(genreAdapter);

        genreSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            /**
             * dropdown for selecting question type.
             *
             * @param parentView The AdapterView where the selection happened
             * @param selectedItemView The view within the AdapterView that was clicked
             * @param position The position of the view in the adapter
             * @param id The row id of the item that is selected
             */
            @Override
            public void onItemSelected(AdapterView<?> parentView, View selectedItemView, int position, long id) {
                // Handle the selected genre
                String selectedGenre = parentView.getItemAtPosition(position).toString();
                // You can use selectedGenre as needed
            }

            /**
             * does nothing when nothing is selected from the dropdown.
             * @param parentView The AdapterView that now contains no selected item.
             */
            @Override
            public void onNothingSelected(AdapterView<?> parentView) {
                // Do nothing here if nothing is selected
            }
        });

    };
}
