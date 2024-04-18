package com.example.androidapp;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import androidx.test.core.app.ApplicationProvider;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.intent.matcher.IntentMatchers;
import static androidx.test.espresso.intent.Intents.intended;

import static org.junit.Assert.fail;

import android.accounts.Account;
import android.content.Intent;

/**
 * Tests cases for the AccountSettingsActivity
 * Tests that the username is visually updated when attempting to update the username
 * Tests that two identical password entries displays "Changed Password" after the volley attempt
 * Tests that two unidentical password entries displays an error message
 * Tests that the correct clan name is shown at the begining
 * Tests that the correct clan name is updated after changing it
 * Tests that the default clan name is shown after leaving a clan
 * Tests that the back button returns you to the game menu
 */
@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class TestAccountSettingsActivity {


    @Rule
    public ActivityScenarioRule<AccountSettingsActivity> activityScenarioRule
            = new ActivityScenarioRule<>(intentStarter());
    private Intent intentStarter(){

        JSONObject playerObject = new JSONObject();
        try {
            playerObject.put("playerUsername", "testCase");
            playerObject.put("playerHashedPassword", "testCase");
            playerObject.put("admin", true);
            playerObject.put("questionMaster", false);
        }
        catch(JSONException e){
            return new Intent();
        }
        // Create an intent with the extra "playerObject"
        Intent intent = null;
        intent = new Intent(ApplicationProvider.getApplicationContext(), AccountSettingsActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        return intent;
    }
    @Test
    public void testUpdateUsername() {

    }

    @Test
    public void testUnsuccessfulUpdatePassword() {

    }

    @Test
    public void testSuccessfulUpdatePassword(){
    }

    @Test
    public void testClanName(){
    }
    @Test
    public void testUpdateClan(){
    }
    @Test
    public void testLeaveClan(){
    }



    @Test
    public void testBackButton(){

        Intents.init();
        //Find the back button and click it
        Espresso.onView(withId(R.id.backButton)).perform(ViewActions.click());

        // Check if its taking you back to the game menu
        // Use Espresso Intents to verify that the correct intent has been sent
        intended(hasComponent(GameMenuActivity.class.getName()));
        Intents.release();

    }


}
