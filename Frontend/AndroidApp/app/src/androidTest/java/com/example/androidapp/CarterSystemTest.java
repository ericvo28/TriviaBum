package com.example.androidapp;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import androidx.test.filters.LargeTest;

@RunWith(Suite.class)
@LargeTest
@Suite.SuiteClasses({
        TestMain.class,
        TestGlobalChat.class,
        TestCredits.class,
        TestGameMenu.class,
        TestQuestionCreator.class,
        TestPlay.class
})

public class CarterSystemTest {

}



