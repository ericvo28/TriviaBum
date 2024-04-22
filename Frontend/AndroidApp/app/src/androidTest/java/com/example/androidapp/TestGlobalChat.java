package com.example.androidapp;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;

import static java.util.regex.Pattern.matches;

import android.content.Intent;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;

import java.security.Signature;

public class TestGlobalChat {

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
                    "    \"playerUsername\": \"testCase\",\n" +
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
        Intent intent = new Intent(ApplicationProvider.getApplicationContext(), GlobalChatActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        return intent;
    }

    @Rule
    public ActivityScenarioRule<GlobalChatActivity> ruleMenu = new ActivityScenarioRule<>(intentStart());

    /**
     * Tests that the back button in GlobalChatActivity sends the user back to the GameMenuActivity.
     */
    @Test
    public void testBackButtonToGameMenu() {
        Intents.init();
        Espresso.onView(withId(R.id.bt3)).perform(click());
        intended(hasComponent(GameMenuActivity.class.getName()));
        Intents.release();
    }

    @Test
    public void testWebSocketConnection() {
        String expectedUsername = "testUser";
        String expectedUri = "ws://coms-309-041.class.las.iastate.edu:8080/chat/" + expectedUsername;

        Espresso.onView(withId(R.id.bt1)).perform(click());
        Espresso.onView(withId(R.id.scrollView));
    }

    @Test
    public void testWebSocketDisconnect() {
        String expectedUsername = "testUser";
        String expectedUri = "ws://coms-309-041.class.las.iastate.edu:8080/chat/" + expectedUsername;

        Espresso.onView(withId(R.id.bt3)).perform(click());
        Espresso.onView(withId(R.id.scrollView));
    }
}
