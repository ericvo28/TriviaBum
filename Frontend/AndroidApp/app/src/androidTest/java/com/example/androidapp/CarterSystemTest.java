package com.example.androidapp;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import androidx.test.filters.LargeTest;

@RunWith(Suite.class)

@Suite.SuiteClasses({
        TestMain.class,
        TestGlobalChat.class,
        TestCredits.class,
        TestGameMenu.class,
        TestPlay.class
})

@LargeTest
public class CarterSystemTest {
   //This is my 4 cases for the system test in Demo 4.
    // Main, Credits and Global Chat are trivial and not for the mini assignment.
    // I added them mainly for coverage and overall flow, all 4 of my test cases are
    // either in GameMenu or Play Activity Tests as they handled the most logic.
}


