package com.example

import com.example.ui.design.AppIconSlot
import com.example.ui.screens.MoreEntry
import com.example.ui.screens.MoreSection

/** Shared fixture: every entry the real More tab receives, plus one deliberately unknown entry. */
object MoreScreenTestData {
    val tags = listOf(
        "nav_search",
        "nav_scripture_study", "nav_plans", "nav_catechism", "nav_study_doctrine",
        "nav_study_mary_jesus", "nav_study_history", "nav_questions", "nav_study_orders",
        "nav_saints", "nav_churches_news",
        "nav_confession",
        "nav_parishes", "nav_pilgrimage",
        "app_bar_theme_button", "font_settings_button", "settings_welcome_profile",
        "backup_entry", "app_update_entry", "error_report_entry", "calendar_rules_settings",
        "app_bar_lang_button", "preferences_recovery_settings",
        "nav_unknown_fallback"
    )

    fun entry(tag: String): MoreEntry {
        val title = tag.split('_').joinToString(" ") { it.replaceFirstChar(Char::uppercase) }
        return MoreEntry(title, AppIconSlot.MORE, tag) { }
    }

    fun sections(): List<MoreSection> =
        listOf(MoreSection("Todas las entradas", tags.map { entry(it) }))
}