package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.data.models.AppLanguage
import com.example.ui.moreSections
import com.example.ui.screens.MoreScreen
import com.example.ui.theme.SanctaFidesTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Portrait Explore must render every entry it receives, including Santos and Confession. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w360dp-h780dp-xhdpi")
class MoreScreenPortraitCompletenessTest {
    @get:Rule val compose = createComposeRule()

    @Test fun everyEntryIsVisibleInPortrait() {
        val sections = MoreScreenTestData.sections()
        compose.setContent {
            SanctaFidesTheme(designLanguage = "LUMEN", darkModeSetting = "LIGHT", reduceMotion = true) {
                MoreScreen(AppLanguage.ES, sections)
            }
        }
        compose.waitForIdle()
        assertEveryEntryVisible(sections)
    }

    @Test fun everyRealSectionEntryIsVisibleInPortrait() {
        val sections = moreSections(AppLanguage.ES) { }
        compose.setContent {
            SanctaFidesTheme(designLanguage = "LUMEN", darkModeSetting = "LIGHT", reduceMotion = true) {
                MoreScreen(AppLanguage.ES, sections)
            }
        }
        compose.waitForIdle()
        assertEveryEntryVisible(sections)
    }

    private fun assertEveryEntryVisible(sections: List<com.example.ui.screens.MoreSection>) {
        sections.flatMap { it.entries }.map { it.tag }.distinct().forEach { tag ->
            compose.onNodeWithTag("more_screen").performScrollToNode(hasTestTag(tag)).assertExists()
            compose.waitForIdle()
            compose.onNodeWithTag(tag).assertIsDisplayed()
        }
    }
}
