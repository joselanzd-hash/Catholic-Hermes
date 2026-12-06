package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.performScrollToNode
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.data.models.AppLanguage
import com.example.ui.screens.MoreSection
import com.example.ui.moreSections
import com.example.ui.screens.MoreScreen
import com.example.ui.theme.SanctaFidesTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.annotation.Config

/** Landscape Explore uses the section grid and must not duplicate or drop an entry. */
@RunWith(AndroidJUnit4::class)
@Config(sdk = [34], qualifiers = "w891dp-h411dp-land-xhdpi")
class MoreScreenLandscapeCompletenessTest {
    @get:Rule val compose = createComposeRule()

    private fun assertAll(sections: List<MoreSection>) {
        sections.flatMap { it.entries }.map { it.tag }.distinct().forEach { tag ->
            if (tag == "nav_search") {
                // The search field lives in the supporting row above the grid, always visible.
                compose.onNodeWithTag(tag).assertIsDisplayed()
            } else {
                compose.onNodeWithTag("more_sections_grid").performScrollToNode(hasTestTag(tag)).assertExists()
                compose.waitForIdle()
                compose.onNodeWithTag(tag).assertIsDisplayed()
            }
        }
    }

    @Test fun everyEntryIsVisibleInLandscape() {
        val sections = MoreScreenTestData.sections()
        compose.setContent {
            SanctaFidesTheme(designLanguage = "LUMEN", darkModeSetting = "LIGHT", reduceMotion = true) {
                MoreScreen(AppLanguage.ES, sections)
            }
        }
        compose.waitForIdle()
        assertAll(sections)
    }

    @Test fun everyRealSectionEntryIsVisibleInLandscape() {
        val sections = moreSections(AppLanguage.ES) { }
        compose.setContent {
            SanctaFidesTheme(designLanguage = "LUMEN", darkModeSetting = "LIGHT", reduceMotion = true) {
                MoreScreen(AppLanguage.ES, sections)
            }
        }
        compose.waitForIdle()
        assertAll(sections)
    }
}