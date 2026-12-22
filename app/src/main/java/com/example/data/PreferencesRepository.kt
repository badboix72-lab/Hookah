package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.IntlCurrency
import com.example.model.TrailStory
import com.example.model.UserRegion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject

private val Context.puffyPrefsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "puffy_smoke_trails_prefs"
)

data class PersistedPreferences(
    val ageVerified: Boolean,
    val region: UserRegion,
    val intlCurrency: IntlCurrency,
    val userStories: List<TrailStory>
)

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val AGE_VERIFIED = booleanPreferencesKey("age_verified")
        val USER_REGION = stringPreferencesKey("user_region")
        val INTL_CURRENCY = stringPreferencesKey("intl_currency")
        val USER_STORIES_JSON = stringPreferencesKey("user_stories_json")
    }

    val preferencesFlow: Flow<PersistedPreferences> = context.puffyPrefsDataStore.data.map { prefs ->
        val verified = prefs[Keys.AGE_VERIFIED] ?: false
        val regionName = prefs[Keys.USER_REGION] ?: UserRegion.INDIA.name
        val region = runCatching { UserRegion.valueOf(regionName) }.getOrDefault(UserRegion.INDIA)
        val currencyName = prefs[Keys.INTL_CURRENCY] ?: IntlCurrency.USD.name
        val currency = runCatching { IntlCurrency.valueOf(currencyName) }.getOrDefault(IntlCurrency.USD)
        val rawStories = prefs[Keys.USER_STORIES_JSON]
        val parsedStories = decodeStories(rawStories)
        PersistedPreferences(
            ageVerified = verified,
            region = region,
            intlCurrency = currency,
            userStories = parsedStories
        )
    }

    suspend fun saveAgeVerificationAndRegion(
        verified: Boolean,
        region: UserRegion,
        intlCurrency: IntlCurrency
    ) {
        context.puffyPrefsDataStore.edit { prefs ->
            prefs[Keys.AGE_VERIFIED] = verified
            prefs[Keys.USER_REGION] = region.name
            prefs[Keys.INTL_CURRENCY] = intlCurrency.name
        }
    }

    suspend fun saveRegion(region: UserRegion) {
        context.puffyPrefsDataStore.edit { prefs ->
            prefs[Keys.USER_REGION] = region.name
        }
    }

    suspend fun saveIntlCurrency(currency: IntlCurrency) {
        context.puffyPrefsDataStore.edit { prefs ->
            prefs[Keys.INTL_CURRENCY] = currency.name
        }
    }

    suspend fun appendUserStory(story: TrailStory, existingUserStories: List<TrailStory>) {
        val updated = listOf(story) + existingUserStories
        context.puffyPrefsDataStore.edit { prefs ->
            prefs[Keys.USER_STORIES_JSON] = encodeStories(updated)
        }
    }

    private fun encodeStories(stories: List<TrailStory>): String {
        val array = JSONArray()
        stories.forEach { s ->
            val obj = JSONObject().apply {
                put("id", s.id)
                put("author", s.author)
                put("city", s.city)
                put("pairingTitle", s.pairingTitle)
                put("reviewText", s.reviewText)
                put("rating", s.rating)
                put("regionTag", s.regionTag)
            }
            array.put(obj)
        }
        return array.toString()
    }

    private fun decodeStories(raw: String?): List<TrailStory> {
        if (raw.isNullOrBlank()) return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val o = array.getJSONObject(i)
                    add(
                        TrailStory(
                            id = o.optString("id", "user-$i"),
                            author = o.optString("author", "Guest"),
                            city = o.optString("city", "Global"),
                            pairingTitle = o.optString("pairingTitle", "Custom Mix"),
                            reviewText = o.optString("reviewText", ""),
                            rating = o.optInt("rating", 5).coerceIn(1, 5),
                            regionTag = o.optString("regionTag", "IN"),
                            isUserCreated = true
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }
}
