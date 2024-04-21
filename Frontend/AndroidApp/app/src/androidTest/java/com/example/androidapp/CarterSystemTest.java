package com.example.androidapp;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import androidx.test.filters.LargeTest;
import androidx.test.ext.junit.runners.AndroidJUnit4;


@RunWith(AndroidJUnit4.class)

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
}


