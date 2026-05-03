package edu.rit.bm9955.typesprint

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import org.json.JSONObject

private val Context.dataStore by preferencesDataStore(name = "round_results_store")

data class RoundResult(
    val wpm: Int,
    val accuracy: Int,
    val difficulty: String
)

object RoundResultDataStore {
    private val ROUND_RESULTS_KEY = stringPreferencesKey("round_results")

    suspend fun saveRoundResult(context: Context, result: RoundResult) {
        context.dataStore.edit { preferences ->
            val currentJson = preferences[ROUND_RESULTS_KEY] ?: "[]"

            val jsonArray = try {
                JSONArray(currentJson)
            } catch (_: Exception) {
                JSONArray()
            }

            val resultObject = JSONObject().apply {
                put("wpm", result.wpm)
                put("accuracy", result.accuracy)
                put("difficulty", result.difficulty)
            }

            jsonArray.put(resultObject)
            preferences[ROUND_RESULTS_KEY] = jsonArray.toString()
        }
    }

    suspend fun getRoundResults(context: Context): List<RoundResult> {
        return try {
            val prefs = context.dataStore.data.first()
            val jsonString = prefs[ROUND_RESULTS_KEY] ?: "[]"
            val jsonArray = JSONArray(jsonString)

            val results = mutableListOf<RoundResult>()
            for (i in 0 until jsonArray.length()) {
                val obj = jsonArray.getJSONObject(i)
                results.add(
                    RoundResult(
                        wpm = obj.optInt("wpm", 0),
                        accuracy = obj.optInt("accuracy", 0),
                        difficulty = obj.optString("difficulty", "")
                    )
                )
            }
            results
        } catch (_: Exception) {
            emptyList()
        }
    }
}