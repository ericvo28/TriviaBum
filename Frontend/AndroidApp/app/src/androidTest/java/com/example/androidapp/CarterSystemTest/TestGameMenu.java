package com.example.androidapp.CarterSystemTest;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.filters.LargeTest;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasExtra;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.intent.Intents;

import static androidx.test.espresso.intent.Intents.intended;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import android.content.Intent;

import com.example.androidapp.GameMenuActivity;
import com.example.androidapp.GlobalChatActivity;
import com.example.androidapp.LoginSignupActivity;
import com.example.androidapp.R;


@RunWith(AndroidJUnit4.class)
@LargeTest
public class TestGameMenu {

    /**
     * set to delay requests
     */
    private static int SIMULATION_DELAY_MS = 2000;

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
        // Create an intent with the extra "playerObject"
        Intent intent = null;
        intent = new Intent(ApplicationProvider.getApplicationContext(), GameMenuActivity.class);
        intent.putExtra("playerObject", playerObject.toString());
        return intent;
    }

    @Rule
    public ActivityScenarioRule<GameMenuActivity> ruleMenu
            = new ActivityScenarioRule<>(intentStart());


    /**
     * tests the starting of the global chat activity
     */

//    @Test
//    public void testGlobalChatButtonClick() {
//        // Mock playerObject for the intent extra
//        JSONObject playerObject = new JSONObject();
//        try {
//            playerObject.put("playerId", 123);
//            playerObject.put("playerUsername", "testUser");
//            // Add other necessary fields if needed
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }
//
//        onView(ViewMatchers.withId(R.id.chatButton)).perform(click());
//
//        // Verify that the correct intent is created and started
//        Intent expectedIntent = new Intent(ApplicationProvider.getApplicationContext(), GlobalChatActivity.class);
//        expectedIntent.putExtra("playerObject", playerObject.toString());
//        intended(hasComponent(GlobalChatActivity.class.getName()));
//        intended(hasExtra("playerObject", playerObject.toString()));
//    }

    /**
     * Tests that the back button will return you to the login signup
     */
    @Test
    public void testBackButton(){
        Intents.init();
        Espresso.onView(withId(R.id.backButton)).perform(click());

        intended(hasComponent(LoginSignupActivity.class.getName()));
        Intents.release();
    }
}
