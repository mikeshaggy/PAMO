package com.mikeshaggy.task1;

import androidx.test.ext.junit.rules.ActivityScenarioRule;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
public class MainActivityEspressoTest {

    @Rule
    public ActivityScenarioRule<MainActivity> activityRule =
            new ActivityScenarioRule<>(MainActivity.class);

    @Test
    public void mainScreen_allNavigationButtonsDisplayed() {
        onView(withId(R.id.btnBmi)).check(matches(isDisplayed()));
        onView(withId(R.id.btnCalories)).check(matches(isDisplayed()));
        onView(withId(R.id.btnBmiHistory)).check(matches(isDisplayed()));
        onView(withId(R.id.btnShopping)).check(matches(isDisplayed()));
    }

    @Test
    public void clickBmiButton_opensBmiActivity() {
        onView(withId(R.id.btnBmi)).perform(click());
        // btnCalculateBmi is unique to BmiActivity's layout
        onView(withId(R.id.btnCalculateBmi)).check(matches(isDisplayed()));
    }
}
