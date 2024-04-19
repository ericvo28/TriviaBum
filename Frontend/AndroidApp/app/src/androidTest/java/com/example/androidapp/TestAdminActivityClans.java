package com.example.androidapp;
import static android.app.PendingIntent.getActivity;

import org.hamcrest.Matchers;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.instanceOf;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.Matchers.not;
import static androidx.test.espresso.Espresso.onData;
import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.scrollTo;
import static androidx.test.espresso.matcher.RootMatchers.isPlatformPopup;
import static androidx.test.espresso.matcher.RootMatchers.isSystemAlertWindow;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;


import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.matcher.RootMatchers;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.matcher.RootMatchers.withDecorView;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static org.junit.Assert.fail;

import static org.hamcrest.Matchers.allOf;

import android.content.Intent;
import android.view.View;
import android.widget.Spinner;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom;
import static androidx.test.espresso.matcher.ViewMatchers.withId;



/**
 * Test file containing test cases for the AdminActivity, which include
 * Tests changing the clan of the user
 * Tests a user leaving it's clan
 * Tests navigation between the users and clans pages
 * Tests creating a new clan
 * Tests editing a clan's name
 * Tests deleting a clan
 */
@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class TestAdminActivityClans {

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

    private View decorView;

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
                    "    \"playerId\": 500,\n" +
                    "    \"playerUsername\": \"testCase\",\n" +
                    "    \"playerHashedPassword\": \"testCase\",\n" +
                    "    \"totalQuestions\": 0,\n" +
                    "    \"totalCorrect\": 0,\n" +
                    "    \"currentStreak\": 0,\n" +
                    "    \"longestStreak\": 0,\n" +
                    "    \"correctRatio\": 0.0,\n" +
                    "    \"friendlist\": null,\n" +
                    "    \"admin\": true,\n" +
                    "    \"questionMaster\": true\n" +
                    "}");
        } catch (JSONException e) {
            return new Intent();
        }
        // Create an intent with the extra "playerObject"
        Intent intent = null;
        intent = new Intent(ApplicationProvider.getApplicationContext(), AdminActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        intent.putExtra("loadUsers", false);
        return intent;
    }

    @Test
    public void testUserClanNavigation(){
        Intents.init();
        //Find the clans button and click it
        onView(withId(R.id.usersButton)).perform(click());

        // Check if its refreshing the admin activity
        // Use Espresso Intents to verify that the correct intent has been sent
        intended(hasComponent(AdminActivity.class.getName()));
        Intents.release();

        //Check if a clan specific element is shown
        onView(ViewMatchers.withId(R.id.usernameTextEntry)).check(matches(isDisplayed()));

    }
    @Test
    public void testClanCreation(){

        // Perform actions to trigger the post method
        onView(withId(R.id.clanTextEntry)).perform(typeText("TestClan"));
        Espresso.closeSoftKeyboard();
        onView(withId(R.id.newClanButton)).perform(click());

        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }

        //test response
        // Check if the TextView displays the correct clan name set by default
        Espresso.onView(withId(R.id.responseText))
                .check(ViewAssertions.matches(ViewMatchers.withText("Success: Clan added")));
    }

    @Test
    public void testClanUpdate(){
        onView(withId(R.id.configurations)).perform(click());
        onData(allOf(is(instanceOf(String.class)))).atPosition(0).perform(click());
        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }
        // Perform actions to trigger the change
        Espresso.onView(withId(R.id.clanChangeTextEntry)).perform(ViewActions.clearText());
        onView(withId(R.id.clanChangeTextEntry)).perform(typeText("TestClanUpdate2"));
        Espresso.closeSoftKeyboard();
        onView(withId(R.id.clanChangeButton)).perform(click());

        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }

        //test response
        // Check if the TextView displays the correct clan name set by default
        Espresso.onView(withId(R.id.responseText))
                .check(ViewAssertions.matches(ViewMatchers.withText("Success: Clan name changed")));

        // Perform actions to trigger the change
        Espresso.onView(withId(R.id.clanChangeTextEntry)).perform(ViewActions.clearText());
        onView(withId(R.id.clanChangeTextEntry)).perform(typeText("TestClanUpdate"));
        Espresso.closeSoftKeyboard();
        onView(withId(R.id.clanChangeButton)).perform(click());

        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }

        //test response
        // Check if the TextView displays the correct clan name set by default
        Espresso.onView(withId(R.id.responseText))
                .check(ViewAssertions.matches(ViewMatchers.withText("Success: Clan name changed")));
    }

    /**
     * Deletes the clan with the lowest ID, disabled by defualt to avoid deleting a wanted clan
     */
    //@Test
    public void testClanDeletion(){
        onView(withId(R.id.configurations)).perform(click());
        onData(allOf(is(instanceOf(String.class)))).atPosition(0).perform(click());


        onView(withId(R.id.clanDeleteButton)).perform(click());

        // Put thread to sleep to allow volley to handle the request
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }

        //test response
        // Check if the TextView displays the correct clan name set by default
        Espresso.onView(withId(R.id.responseText))
                .check(ViewAssertions.matches(ViewMatchers.withText("Success: Clan deleted")));
    }

    @Test
    public void testBackButton(){
        Intents.init();
        //Find the back button and click it
        onView(withId(R.id.backButton)).perform(click());

        // Check if its taking you back to the game menu
        // Use Espresso Intents to verify that the correct intent has been sent
        intended(hasComponent(GameMenuActivity.class.getName()));
        Intents.release();
    }

}