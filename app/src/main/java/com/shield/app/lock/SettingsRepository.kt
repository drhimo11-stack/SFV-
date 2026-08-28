package com.shield.app.lock

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.runBlocking

private val Context.settingsDataStore by preferencesDataStore(name = "shield_settings")

data class SettingsState(
    val yt: Boolean = true,
    val igReels: Boolean = true,
    val igSearch: Boolean = true,
    val telegram: Boolean = true,
    val snapchat: Boolean = true,
    val whatsapp: Boolean = true,
    val image: Boolean = true,
    val unsupported: Boolean = false,
    val autoApps: Boolean = false,
    val notifications: Boolean = true,
    val quotes: Boolean = true,
    val fingerprint: Boolean = false,
    val customMessage: String = "You are protected",
    val countdown: Int = 3,
    val redirect: String = "",
    val focusEnabled: Boolean = false,
    val focusStart: Int = 22,
    val focusEnd: Int = 6,
    val allowedPackages: Set<String> = setOf(
        "com.android.dialer",
        "com.google.android.dialer",
        "com.android.mms",
        "com.google.android.apps.messaging"
    )
)

class SettingsRepository(private val context: Context) {
    private object Keys {
        val yt = booleanPreferencesKey("yt")
        val reels = booleanPreferencesKey("reels")
        val ig = booleanPreferencesKey("ig")
        val tg = booleanPreferencesKey("tg")
        val sc = booleanPreferencesKey("sc")
        val wa = booleanPreferencesKey("wa")
        val img = booleanPreferencesKey("img")
        val unsupported = booleanPreferencesKey("unsupported")
        val auto = booleanPreferencesKey("auto")
        val notif = booleanPreferencesKey("notif")
        val quotes = booleanPreferencesKey("quotes")
        val finger = booleanPreferencesKey("finger")
        val msg = stringPreferencesKey("msg")
        val countdown = intPreferencesKey("countdown")
        val redirect = stringPreferencesKey("redirect")
        val focus = booleanPreferencesKey("focus")
        val focusStart = intPreferencesKey("fs")
        val focusEnd = intPreferencesKey("fe")
        val allowed = stringSetPreferencesKey("allowed")
    }

    val state: Flow<SettingsState> = context.settingsDataStore.data.map { preferences ->
        SettingsState(
            yt = preferences[Keys.yt] ?: true,
            igReels = preferences[Keys.reels] ?: true,
            igSearch = preferences[Keys.ig] ?: true,
            telegram = preferences[Keys.tg] ?: true,
            snapchat = preferences[Keys.sc] ?: true,
            whatsapp = preferences[Keys.wa] ?: true,
            image = preferences[Keys.img] ?: true,
            unsupported = preferences[Keys.unsupported] ?: false,
            autoApps = preferences[Keys.auto] ?: false,
            notifications = preferences[Keys.notif] ?: true,
            quotes = preferences[Keys.quotes] ?: true,
            fingerprint = preferences[Keys.finger] ?: false,
            customMessage = preferences[Keys.msg] ?: "You are protected",
            countdown = (preferences[Keys.countdown] ?: 3).coerceIn(0, 30),
            redirect = preferences[Keys.redirect] ?: "",
            focusEnabled = preferences[Keys.focus] ?: false,
            focusStart = (preferences[Keys.focusStart] ?: 22).coerceIn(0, 23),
            focusEnd = (preferences[Keys.focusEnd] ?: 6).coerceIn(0, 23),
            allowedPackages = preferences[Keys.allowed] ?: setOf(
                "com.android.dialer",
                "com.google.android.dialer",
                "com.android.mms",
                "com.google.android.apps.messaging"
            )
        )
    }

    fun get(): SettingsState = runBlocking { state.first() }

    suspend fun update(block: suspend (androidx.datastore.preferences.core.MutablePreferences) -> Unit) {
        context.settingsDataStore.edit(block)
    }

    companion object {
        @Volatile
        private var instance: SettingsRepository? = null

        fun initialize(context: Context) {
            if (instance == null) {
                synchronized(this) {
                    if (instance == null) {
                        instance = SettingsRepository(context.applicationContext)
                    }
                }
            }
        }

        fun get(context: Context): SettingsRepository =
            instance ?: synchronized(this) {
                instance ?: SettingsRepository(context.applicationContext).also {
                    instance = it
                }
            }
    }
}
