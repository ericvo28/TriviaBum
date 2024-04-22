package com.example.androidapp;

import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.Espresso;
import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class TestMain {

    @Rule
    public IntentsTestRule<MainActivity> intentsTestRule = new IntentsTestRule<>(MainActivity.class);

    /**
     * Test that clicking the 'playButton' launches the LoginSignupActivity.
     */
    @Test
    public void testPlayButtonLaunchesLoginSignupActivity() {
        Espresso.onView(withId(R.id.play_Button)).perform(click());
        intended(hasComponent(LoginSignupActivity.class.getName()));
    }

    /**
     * Test that clicking the 'creditsButton' launches the CreditsActivity.
     */
    @Test
    public void testCreditsButtonLaunchesCreditsActivity() {
        Espresso.onView(withId(R.id.credits_Button)).perform(click());
        intended(hasComponent(CreditsActivity.class.getName()));
    }
}
