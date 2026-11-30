package com.rolang.app.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.core.app.ApplicationProvider
import com.rolang.app.MainActivity
import com.rolang.app.TestCorpus
import com.rolang.app.network.AppServices
import java.io.File
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.Rule
import org.junit.Test
import org.junit.rules.ExternalResource
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

/** Verifies navigation, filter restoration, and the persisted display preference together. */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [35], qualifiers = "w360dp-h800dp-mdpi")
class AppNavigationTest {
    @get:Rule(order = 0)
    val fixture =
        object : ExternalResource() {
            override fun before() {
                val context = ApplicationProvider.getApplicationContext<Context>()
                runBlocking {
                    TestCorpus.seed(AppServices.get(context).database.dao(), context)
                    AppServices.get(context).preferences.dark(false)
                }
            }
        }
    @get:Rule(order = 1) val compose = createAndroidComposeRule<MainActivity>()

    @Test
    fun profileThemeAndStorySearchSurviveNavigationAndRecreation() {
        waitForHome()
        screenshot("home-tea")
        compose.onNodeWithTag("nav-stories").performClick()
        compose.onNodeWithText("Cari cerita").performTextInput("Pasar pagi")
        compose.onNodeWithText("1 bacaan").assertIsDisplayed()
        screenshot("stories-tea")
        compose.onNodeWithTag("nav-profile").performClick()
        compose.onNodeWithTag("profile-content").performScrollToNode(isToggleable())
        compose.onNode(isToggleable()).performClick()
        compose.waitUntil(10_000) { compose.onAllNodes(isOn()).fetchSemanticsNodes().isNotEmpty() }
        runBlocking {
            val context = ApplicationProvider.getApplicationContext<Context>()
            org.junit.Assert.assertTrue(
                AppServices.get(context).preferences.preferences.first().dark
            )
        }
        compose.onNode(isToggleable()).assertIsOn()
        screenshot("profile-blue")
        compose.onNodeWithContentDescription("Kembali").performClick()
        compose.onNode(hasText("Pasar pagi") and hasSetTextAction()).assertIsDisplayed()
        compose.onNodeWithText("1 bacaan").assertIsDisplayed()
        screenshot("stories-blue")
        compose.onNodeWithTag("nav-home").performClick()
        screenshot("home-blue")
        compose.onNodeWithTag("nav-lessons").performClick()
        screenshot("lessons-blue")
        compose.activityRule.scenario.recreate()
        compose.waitUntil(10_000) {
            compose.onAllNodesWithTag("lessons-list").fetchSemanticsNodes().isNotEmpty()
        }
        compose.onNodeWithTag("nav-profile").performClick()
        compose.onNodeWithTag("profile-content").performScrollToNode(isToggleable())
        compose.onNode(isToggleable()).assertIsOn()
    }

    @Test
    @Config(qualifiers = "w320dp-h640dp-mdpi")
    fun compactPhoneCanNavigateWithoutLosingTheHeader() {
        waitForHome()
        compose.onNodeWithTag("nav-profile").assertIsDisplayed()
        screenshot("compact-home-tea")
        compose.onNodeWithTag("nav-stories").performClick()
        compose.onNodeWithText("Cari cerita").assertIsDisplayed()
        screenshot("compact-stories-tea")
        compose.onNodeWithTag("nav-home").performClick()
        compose.onNodeWithTag("home-content").assertIsDisplayed()
    }

    private fun waitForHome() {
        compose.waitUntil(30_000) {
            compose.onAllNodesWithTag("home-content").fetchSemanticsNodes().isNotEmpty()
        }
    }

    private fun screenshot(name: String) {
        compose.waitForIdle()
        val file = File("build/reports/ui/$name.png")
        file.parentFile!!.mkdirs()
        compose.runOnIdle {
            val view = compose.activity.window.decorView
            val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
            view.draw(Canvas(bitmap))
            file.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
            bitmap.recycle()
        }
    }
}
