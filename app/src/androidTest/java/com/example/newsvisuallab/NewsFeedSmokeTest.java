package com.example.newsvisuallab;

import static org.junit.Assert.assertTrue;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.platform.app.InstrumentationRegistry;
import androidx.test.uiautomator.By;
import androidx.test.uiautomator.UiDevice;
import androidx.test.uiautomator.Until;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public final class NewsFeedSmokeTest {
    private static final long UI_TIMEOUT_MS = 10_000;

    @Rule
    public final ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    private UiDevice device;

    @Before
    public void connectToDevice() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation());
    }

    @Test
    public void displaysFixtureBackedBreakingNewsFeed() {
        assertTrue(
                "Masthead did not appear",
                device.wait(Until.hasObject(By.text("MORGEN")), UI_TIMEOUT_MS));
        assertTrue(
                "Breaking-news label did not appear",
                device.wait(Until.hasObject(By.text("EILMELDUNG")), UI_TIMEOUT_MS));
        assertTrue(
                "Fixture headline did not appear",
                device.wait(
                        Until.hasObject(By.text("Bundestag beschließt neues Klimaschutzpaket")),
                        UI_TIMEOUT_MS));
    }
}
