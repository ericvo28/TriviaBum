package com.example.androidapp;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withClassName;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import android.content.Intent;
import android.os.Bundle;

import androidx.test.core.app.ApplicationProvider;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.rules.ActivityScenarioRule;

import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Rule;
import org.junit.Test;

public class TestCredits {

    @Rule
    public ActivityScenarioRule<CreditsActivity> ruleMenu = new ActivityScenarioRule<>(CreditsActivity.class);

    /**
     * Tests that the credits back button returns the user to the Main Activity
     */
    @Test
    public void testCreditsButton(){
        Intents.init();
      Espresso.onView(withId(R.id.credits_back_button)).perform(click());
      intended(hasComponent(MainActivity.class.getName()));
      Intents.release();
    }
}
