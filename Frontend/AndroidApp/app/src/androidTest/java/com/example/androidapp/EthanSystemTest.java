package com.example.androidapp;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        TestAccountSettingsActivity.class,
        TestAdminActivityClans.class,
        TestAdminActivityUsers.class,
        TestLeaderboardActivity.class,
        TestLoginSignupActivity.class,
        TestStatsActivity.class
})
public class EthanSystemTest {
    //Runs the individual page test files
}
