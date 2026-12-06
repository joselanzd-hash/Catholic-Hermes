package com.example.screenshots

import android.app.Application
import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performScrollToIndex
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.data.models.AppLanguage
import com.example.ui.screens.BeginnerJourneyScreen
import com.example.ui.theme.SanctaFidesTheme
import java.io.File
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config
import org.robolectric.annotation.GraphicsMode

@RunWith(AndroidJUnit4::class)
@GraphicsMode(GraphicsMode.Mode.NATIVE)
@Config(sdk = [34], qualifiers = "w360dp-h780dp-xhdpi")
class BeginnerJourneyScreenshotTest {
    @get:Rule val compose = createAndroidComposeRule<ComponentActivity>()

    @Test fun esSources() = render(AppLanguage.ES, "es")
    @Test fun ptSources() = render(AppLanguage.PT, "pt")

    private fun render(language: AppLanguage, suffix: String) {
        val app = ApplicationProvider.getApplicationContext<Application>()
        app.getSharedPreferences("beginner_journey", 0).edit().clear().commit()
        compose.setContent {
            SanctaFidesTheme(designLanguage = "LUMEN", darkModeSetting = "LIGHT", fontScale = 1.3f, reduceMotion = true) {
                BeginnerJourneyScreen(language, onOpenBible = {}, onOpenPrayer = {}, onOpenParishes = {})
            }
        }
        // The source row is in the second LazyColumn item. Scroll to compose it before
        // asking for a scroll-to-node; otherwise the node is not in the tree yet.
        compose.onNodeWithTag("beginner_journey_screen").performScrollToIndex(1)
        compose.waitForIdle()
        compose.onNodeWithTag("journey_source").performScrollTo()
        compose.waitForIdle()
        val view = compose.activity.window.decorView
        val bitmap = Bitmap.createBitmap(view.width, view.height, Bitmap.Config.ARGB_8888)
        view.draw(Canvas(bitmap))
        val file = File("build/screenshots/beginner/${suffix}_sources.png")
        file.parentFile!!.mkdirs()
        file.outputStream().use { bitmap.compress(Bitmap.CompressFormat.PNG, 100, it) }
    }
}
