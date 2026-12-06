package com.example.ui.screens

import com.example.data.diagnostics.CatechismStyleFailure
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

internal data class CatechismStyleResult(val ok: Boolean, val reason: String? = null)

private val styleResultAdapter = Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
    .adapter(CatechismStyleResult::class.java)

/** The page is untrusted: only the four fixed reason codes leave the callback. */
internal fun applyCatechismStyleResult(
    raw: String?,
    night: Boolean,
    setBaseDarkening: (Boolean) -> Unit,
    logFailure: (CatechismStyleFailure) -> Unit
): Boolean {
    val result = runCatching { raw?.let(styleResultAdapter::fromJson) }.getOrNull()
    if (result?.ok == true && result.reason == null) {
        setBaseDarkening(false)
        return true
    }
    setBaseDarkening(night)
    val reason = CatechismStyleFailure.entries.firstOrNull { it.name == result?.reason }
        ?: CatechismStyleFailure.SCRIPT_ERROR
    logFailure(reason)
    return false
}
