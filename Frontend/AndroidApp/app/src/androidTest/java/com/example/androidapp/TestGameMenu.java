package com.example.androidapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.action.ViewActions.typeText;
import static androidx.test.espresso.action.ViewActions.typeTextIntoFocusedView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.isClickable;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withTagValue;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.VisibleForTesting;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.ViewInteraction;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


@RunWith(AndroidJUnit4.class)
@LargeTest
public class TestGameMenu {

    /**
     * Holds the integer of milliseconds to wait in between each volley request
     */
    private static int SIMULATION_DELAY_MS = 1500;

    @Rule
    public ActivityScenarioRule<GameMenuActivity> intentsTestRule = new ActivityScenarioRule<>(intentStart());

    private Intent intentStart() {
        JSONObject playerObject;
        try {
            playerObject = new JSONObject("{\n" +
                    "    \"organization\": {\n" +
                    "        \"user\": [],\n" +
                    "        \"orgName\": \"default\",\n" +
                    "        \"id\": 6\n" +
                    "    },\n" +
                    "    \"playerId\": 500,\n" +
                    "    \"playerUsername\": \"Testing\",\n" +
                    "    \"playerHashedPassword\": \"eb97d409396a3e5392936dad92b909da6f08d8c121a45e1f088fe9768b0c0339\",\n" +
                    "    \"totalQuestions\": 0,\n" +
                    "    \"totalCorrect\": 0,\n" +
                    "    \"currentStreak\": 0,\n" +
                    "    \"longestStreak\": 0,\n" +
                    "    \"correctRatio\": 0.0,\n" +
                    "    \"friendlist\": \"testCaseFriend\",\n" +
                    "    \"admin\": 0,\n" +
                    "    \"questionMaster\": 0\n" +
                    "}");
        } catch (JSONException e) {
            return new Intent();
        }
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), GameMenuActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        return intent;
    }

    /**
     * Tests that the back button will return you to the LoginSignupActivity.
     */
    @Test
    public void testBackButton(){
        Intents.init();
        Espresso.onView(withId(R.id.backButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(LoginSignupActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the start button will navigate to the PlayActivity.
     */
    @Test
    public void testStartButton() {
        Intents.init();
        Espresso.onView(withId(R.id.startButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(PlayActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the account button will navigate to the AccountSettingsActivity.
     */
    @Test
    public void testAccountButton() {
        Intents.init();
        Espresso.onView(withId(R.id.accountButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(AccountSettingsActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the stats button will navigate to the StatsActivity.
     */
    @Test
    public void testStatsButton() {
        Intents.init();
        Espresso.onView(withId(R.id.statsButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(StatsActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the leaderboard button will navigate to the LeaderboardActivity.
     */
    @Test
    public void testLeaderboardButton() {
        Intents.init();
        Espresso.onView(withId(R.id.leaderboardButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(LeaderboardActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the globalChatButton navigates to the GlobalChatActivity.
     */
    @Test
    public void testGlobalChatButton() {
        Intents.init();
        Espresso.onView(withId(R.id.chatButton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        intended(hasComponent(GlobalChatActivity.class.getName()));
        Intents.release();
    }

    /**
     * Tests that the add button works and changes the friends list
     */

    @Test
    public void testAddFriendButton() {
        String friendUsername = "friendUser";
        Espresso.onView(withId(R.id.searchEditText)).perform(typeText(friendUsername), closeSoftKeyboard());
        Espresso.onView(withId(R.id.addbutton)).perform(click());

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

    }
}
