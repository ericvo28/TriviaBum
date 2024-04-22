package com.example.androidapp;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.matcher.ViewMatchers.withText;
import static org.hamcrest.CoreMatchers.not;

import android.content.Intent;

import androidx.test.espresso.intent.rule.IntentsTestRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class TestPlay {

    /**
     * Holds the integer of milliseconds to wait in between each volley request
     */
    private static int SIMULATION_DELAY_MS = 2000;

    @Rule
    public IntentsTestRule<PlayActivity> intentsTestRule = new IntentsTestRule<>(PlayActivity.class, true, false);

    private void launchWithFakePlayer() throws Exception {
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

    @Test
    public void testSelectingCorrectAnswer() throws Exception {
        launchWithFakePlayer();

        intentsTestRule.getActivity().runOnUiThread(() -> {
            intentsTestRule.getActivity().correctAnswer = "Correct";
        });

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.choice1Button)).perform(click());
    }

    @Test
    public void testHandleQuestionsResponse() throws Exception {
        launchWithFakePlayer();

        JSONArray fakeQuestions = new JSONArray();
        JSONObject question = new JSONObject();
        question.put("question", "What is the capital of France?");
        question.put("answer1", "Paris");
        question.put("answer2", "London");
        question.put("answer3", "Berlin");
        question.put("answer4", "Madrid");

        fakeQuestions.put(question);

        intentsTestRule.getActivity().runOnUiThread(() -> {
            intentsTestRule.getActivity().handleQuestionsResponse(fakeQuestions, true, false, false, false, false);
        });

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.questionTextbox)).check(matches(isDisplayed()));
        onView(withId(R.id.choice1Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice2Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice3Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice4Button)).check(matches(isDisplayed()));
    }

    @Test
    public void testLoadingFillInTheBlankQuestion() throws Exception {
        launchWithFakePlayer();

        intentsTestRule.getActivity().runOnUiThread(() -> intentsTestRule.getActivity().updateUIWithfillBlankQuestion(createFakeFillInBlankQuestion()));

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.questionTextbox)).check(matches(isDisplayed()));
        onView(withId(R.id.editTextFillBlank)).check(matches(isDisplayed()));
        onView(withId(R.id.enterButton)).check(matches(isDisplayed()));
        onView(withId(R.id.choice1Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice2Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice3Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice4Button)).check(matches(not(isDisplayed())));
    }

    private JSONObject createFakeFillInBlankQuestion() {
        try {
            JSONObject question = new JSONObject();
            question.put("question", "What is the capital of France?");
            question.put("correctAnswer", "Paris");
            return question;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testLoadingTrueFalseQuestion() throws Exception {
        launchWithFakePlayer();

        intentsTestRule.getActivity().runOnUiThread(() -> intentsTestRule.getActivity().updateUIWithTrueFalseQuestion(createFakeTrueFalseQuestion()));

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.questionTextbox)).check(matches(isDisplayed()));
        onView(withId(R.id.choice1Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice2Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice3Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice4Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.editTextFillBlank)).check(matches(not(isDisplayed())));
        onView(withId(R.id.enterButton)).check(matches(not(isDisplayed())));
    }

    private JSONObject createFakeTrueFalseQuestion() {
        try {
            JSONObject question = new JSONObject();
            question.put("question", "The sky is blue.");
            question.put("correctAnswer", true);
            return question;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testLoadingMultipleChoiceQuestion() throws Exception {
        launchWithFakePlayer();

        intentsTestRule.getActivity().runOnUiThread(() -> intentsTestRule.getActivity().updateUIWithMultipleChoiceQuestion(createFakeMultipleChoiceQuestion()));

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.questionTextbox)).check(matches(isDisplayed()));
        onView(withId(R.id.choice1Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice2Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice3Button)).check(matches(isDisplayed()));
        onView(withId(R.id.choice4Button)).check(matches(isDisplayed()));
        onView(withId(R.id.editTextFillBlank)).check(matches(not(isDisplayed())));
        onView(withId(R.id.enterButton)).check(matches(not(isDisplayed())));
    }

    private JSONObject createFakeMultipleChoiceQuestion() {
        try {
            JSONObject question = new JSONObject();
            question.put("question", "What is 2 + 2?");
            question.put("answer1", "4");
            question.put("answer2", "3");
            question.put("answer3", "2");
            question.put("answer4", "5");
            return question;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void testLoadingSelectQuestion() throws Exception {
        launchWithFakePlayer();

        intentsTestRule.getActivity().runOnUiThread(() -> intentsTestRule.getActivity().updateUIWithSelectQuestion(createFakeSelectQuestion()));

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.questionTextbox)).check(matches(isDisplayed()));
        onView(withId(R.id.checkboxOption1)).check(matches(isDisplayed()));
        onView(withId(R.id.checkboxOption2)).check(matches(isDisplayed()));
        onView(withId(R.id.checkboxOption3)).check(matches(isDisplayed()));
        onView(withId(R.id.checkboxOption4)).check(matches(isDisplayed()));
        onView(withId(R.id.submitBtn)).check(matches(isDisplayed()));
        onView(withId(R.id.choice1Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice2Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice3Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.choice4Button)).check(matches(not(isDisplayed())));
        onView(withId(R.id.editTextFillBlank)).check(matches(not(isDisplayed())));
        onView(withId(R.id.enterButton)).check(matches(not(isDisplayed())));
    }

    private JSONObject createFakeSelectQuestion() {
        try {
            JSONObject question = new JSONObject();
            question.put("question", "Select all prime numbers:");
            question.put("answer1", "2");
            question.put("answer1correct", true);
            question.put("answer2", "3");
            question.put("answer2correct", true);
            question.put("answer3", "4");
            question.put("answer3correct", false);
            question.put("answer4", "5");
            question.put("answer4correct", true);
            return question;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    public void TestWebsockets() throws Exception{
        launchWithFakePlayer();

        int fakescore = 1000;

        onView(withId(R.id.ScoreBox));

        intentsTestRule.getActivity().runOnUiThread(() -> intentsTestRule.getActivity().onWebSocketScore(fakescore));

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}

        onView(withId(R.id.ScoreBox)).check(matches(withText("Score:"+fakescore)));
    }

    @Test
    public void TestEndActivity() throws Exception{
        launchWithFakePlayer();

        intentsTestRule.getActivity().endActivity();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }
    
    @Test
    public void Testfetchselectquestion() throws Exception{
        launchWithFakePlayer();
        
        intentsTestRule.getActivity().fetchSelectQuestion();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }

    @Test
    public void Testfetchquestion() throws Exception{
        launchWithFakePlayer();

        intentsTestRule.getActivity().fetchQuestion();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }

    @Test
    public void TestfetchTrueFalsequestion() throws Exception{
        launchWithFakePlayer();

        intentsTestRule.getActivity().fetchTrueFalseQuestion();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }

    @Test
    public void TestfetchMultiplequestion() throws Exception{
        launchWithFakePlayer();

        intentsTestRule.getActivity().fetchMultipleChoiceQuestion();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }

    @Test
    public void TestfetchFillBlankquestion() throws Exception{
        launchWithFakePlayer();

        intentsTestRule.getActivity().fetchfillBlankQuestion();

        try {
            Thread.sleep(SIMULATION_DELAY_MS);
        } catch (InterruptedException ignored) {}
    }

}
