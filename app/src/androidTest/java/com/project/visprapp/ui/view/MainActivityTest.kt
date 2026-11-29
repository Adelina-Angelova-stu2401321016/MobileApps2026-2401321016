package com.project.visprapp.ui.view

import androidx.test.core.app.ActivityScenario
import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.isDisplayed
import androidx.test.espresso.matcher.ViewMatchers.withId
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.project.visprapp.R
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @Test
    fun mainActivity_uiAndNavigationDrawer_displayed() {
        ActivityScenario.launch(MainActivity::class.java).use {
            onView(withId(R.id.emfIndicator)).check(matches(isDisplayed()))
            onView(withId(R.id.btnStart)).check(matches(isDisplayed()))

            onView(withId(R.id.btnMenuToggle)).perform(click())

            onView(withId(R.id.navigationView)).check(matches(isDisplayed()))
        }
    }
}
