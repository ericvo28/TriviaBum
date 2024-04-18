package com.example.androidapp;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;


import androidx.test.filters.LargeTest;
import androidx.test.internal.runner.junit4.AndroidJUnit4ClassRunner;
import androidx.test.espresso.Espresso;
import androidx.test.espresso.action.ViewActions;
import androidx.test.espresso.assertion.ViewAssertions;
import androidx.test.espresso.matcher.ViewMatchers;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

import androidx.test.espresso.intent.Intents;
import androidx.test.espresso.intent.matcher.IntentMatchers;
import static androidx.test.espresso.intent.Intents.intended;

/**
 * Tests cases for the LoginSignupActivity
 * Tests that the test user with correct credentials can be logged in and transfered to the game menu
 * Tests that the test user with incorrect credentials recieved an Incorrect Password prompt
 * Tests that signing up as a new user will put you through to the game menu
 * Tests that the back button will bring you back to the main activity.
 */
@RunWith(AndroidJUnit4ClassRunner.class)
@LargeTest
public class TestLoginSignupActivity {

        @Rule
        public ActivityScenarioRule<LoginSignupActivity> activityScenarioRule
                = new ActivityScenarioRule<>(LoginSignupActivity.class);
        @Test
        public void testSuccessfulLogin() {
            Intents.init();
            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Username_Entry)).perform(ViewActions.typeText("testCase"));

            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Password_Entry)).perform(ViewActions.typeText("testCase"));

            // Click on the login button
            Espresso.onView(withId(R.id.Login_Button)).perform(ViewActions.click());

            // Check if its taking you to the game menu
            // Use Espresso Intents to verify that the correct intent has been sent
            intended(hasComponent(GameMenuActivity.class.getName()));
            Intents.release();
        }

        @Test
        public void testUnsuccessfulLogin() {
            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Username_Entry)).perform(ViewActions.typeText("testCase"));

            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Password_Entry)).perform(ViewActions.typeText("WrongPassword"));

            // Click on the login button
            Espresso.onView(withId(R.id.Login_Button)).perform(ViewActions.click());

            // Check if the TextView displays the correct text after button click
            Espresso.onView(withId(R.id.Error_Text))
                    .check(ViewAssertions.matches(ViewMatchers.withText("Incorrect Password")));
        }

        @Test
        public void testSuccessSignup(){
            Intents.init();
            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Username_Entry)).perform(ViewActions.typeText("testCaseSignup"));

            // Find the EditText and perform type text action
            Espresso.onView(withId(R.id.Password_Entry)).perform(ViewActions.typeText("testCaseSignup"));

            // Click on the signup button
            Espresso.onView(withId(R.id.Signup_Button)).perform(ViewActions.click());

            // Check if its taking you to the game menu
            // Use Espresso Intents to verify that the correct intent has been sent
            intended(hasComponent(GameMenuActivity.class.getName()));
            Intents.release();

        }

        @Test
        public void testBackButton(){
            Intents.init();
            //Find the back button and click it
            Espresso.onView(withId(R.id.Back_Button1)).perform(ViewActions.click());

            // Check if its taking you back to the game menu
            // Use Espresso Intents to verify that the correct intent has been sent
            intended(hasComponent(MainActivity.class.getName()));
            Intents.release();

        }


    }
