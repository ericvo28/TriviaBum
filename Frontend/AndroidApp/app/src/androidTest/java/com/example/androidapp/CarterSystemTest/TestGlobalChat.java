package com.example.androidapp.CarterSystemTest;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.action.ViewActions.closeSoftKeyboard;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.content.Intent;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.espresso.matcher.ViewMatchers;

import com.example.androidapp.GlobalChatActivity;
import com.example.androidapp.R;

import org.java_websocket.handshake.ServerHandshake;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;

public class TestGlobalChat {
    /**
     * Holds the integer of milliseconds to wait in between each volley request
     */
    private static int SIMULATION_DELAY_MS = 2000;

    @Rule
    public IntentsTestRule<GlobalChatActivity> intentsTestRule = new IntentsTestRule<>(GlobalChatActivity.class, true, false);

    public void launchWithFakePlayer() throws Exception {
        JSONObject fakePlayer = new JSONObject();
        fakePlayer.put("playerUsername", "testUser");
        fakePlayer.put("totalQuestions", 0);
        fakePlayer.put("totalCorrect", 0);
        fakePlayer.put("currentStreak", 0);
        fakePlayer.put("longestStreak", 0);

        Intent intent = new Intent();
        intent.putExtra("isGuest", false);
        intent.putExtra("playerObject", fakePlayer.toString());

        intentsTestRule.launchActivity(intent);
    }

    public JSONObject useFakePlayer() throws JSONException {
        JSONObject fakePlayer = new JSONObject();
        fakePlayer.put("playerUsername", "testUser");

        return fakePlayer;
    }

    @Test
    public void testWebSocketConnection() throws Exception {
        launchWithFakePlayer();

        ServerHandshake handshake = null;

        Espresso.onView(ViewMatchers.withId(R.id.bt1)).perform(click());

        String serverUrl = "ws://coms-309-041.class.las.iastate.edu:8080/chat/" + useFakePlayer().toString();

        intentsTestRule.getActivity().webSocketManager.connectWebSocket(serverUrl);

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }

        intentsTestRule.getActivity().onWebSocketMessage("Connected");

    }

    @Test
    public void testWebSocketDisconnect() throws Exception {
        launchWithFakePlayer();

        Espresso.onView(withId(R.id.bt3)).perform(click());
        Espresso.onView(withId(R.id.scrollView));
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }
    }

    public String message = "Hello";

    @Test
    public void testMessageSend() throws Exception {
        launchWithFakePlayer();
        Espresso.onView(withId(R.id.et2)).perform(ViewActions.typeText(message), closeSoftKeyboard());
        Espresso.onView(withId(R.id.bt2)).perform(click());

        intentsTestRule.getActivity().onWebSocketMessage(message);
        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {
        }
    }
}
