package com.example.androidapp;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import static androidx.test.espresso.intent.Intents.intended;

import static org.junit.Assert.fail;

import android.content.Intent;



/**
 * Test file containing test cases for the AdminActivity, which include
 * Tests the user creation functionality
 * Tests the user deletion functionality
 * Tests the user update to update its username, password, admin, and question creator privileges
 * Tests the back button returns to the game menu

 */
@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class TestAdminActivityUsers {

    /**
     * Holds the integer of milliseconds to wait in between each volley request
     */
    private static int SIMULATION_DELAY_MS = 2000;

    /**
     * Sets up scenario for testing
     */
    @Rule
    public ActivityScenarioRule<AdminActivity> activityScenarioRule
            = new ActivityScenarioRule<>(intentStarter());

    /**
     * Sets up the intent with the player object inputted as an extra
     *
     * @return the intent for the AccountSettingsActivity
     */
    private Intent intentStarter() {

        JSONObject playerObject;
        try {
            playerObject = new JSONObject("{\n" +
                    "    \"organization\": {\n" +
                    "        \"user\": [],\n" +
                    "        \"orgName\": \"default\",\n" +
                    "        \"id\": 6\n" +
                    "    },\n" +
                    "    \"playerId\": 1255,\n" +
                    "    \"playerUsername\": \"testCase\",\n" +
                    "    \"playerHashedPassword\": \"testCase\",\n" +
                    "    \"totalQuestions\": 0,\n" +
                    "    \"totalCorrect\": 0,\n" +
                    "    \"currentStreak\": 0,\n" +
                    "    \"longestStreak\": 0,\n" +
                    "    \"correctRatio\": 0.0,\n" +
                    "    \"friendlist\": null,\n" +
                    "    \"admin\": true,\n" +
                    "    \"questionMaster\": false\n" +
                    "}");
        } catch (JSONException e) {
            return new Intent();
        }
        // Create an intent with the extra "playerObject"
        Intent intent = null;
        intent = new Intent(ApplicationProvider.getApplicationContext(), AdminActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        intent.putExtra("loadUsers", true);
        return intent;
    }

    @Test
    public void testUserCreation(){


    }
    @Test
    public void testUserDeletion(){

    }
    @Test
    public void testUserUpdate(){

    }
    @Test
    public void testUserClanChange(){

    }
    @Test
    public void testUserClanLeave(){

    }
    @Test
    public void testUserClanNavigation(){
        Intents.init();
        //Find the clans button and click it
        Espresso.onView(withId(R.id.orgsButton)).perform(click());

        // Check if its refreshing the admin activity
        // Use Espresso Intents to verify that the correct intent has been sent
        intended(hasComponent(AdminActivity.class.getName()));
        Intents.release();

        //Check if a clan specific element is shown
        Espresso.onView(ViewMatchers.withId(R.id.clanTextEntry)).check(ViewAssertions.matches(ViewMatchers.isDisplayed()));

    }
    @Test
    public void testBackButton(){
        Intents.init();
        //Find the back button and click it
        Espresso.onView(withId(R.id.backButton)).perform(click());

        // Check if its taking you back to the game menu
        // Use Espresso Intents to verify that the correct intent has been sent
        intended(hasComponent(GameMenuActivity.class.getName()));
        Intents.release();
    }



}