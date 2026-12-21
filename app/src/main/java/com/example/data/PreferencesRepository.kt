package com.example.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private val Context.learningDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "bhasha_shikkha_prefs"
)

data class UserProgress(
    val studentName: String = DEFAULT_STUDENT_NAME,
    val dailyXp: Int = 0,
    val selectedLanguage: StudyLanguage = StudyLanguage.ARABIC,
    val completedReadingIds: Set<String> = emptySet(),
    val practicedLineIds: Set<String> = emptySet(),
    val completedDialogueIds: Set<String> = emptySet(),
    val masteredVocabIds: Set<String> = emptySet(),
    val savedVocabItems: List<SavedVocabItem> = emptyList(),
    val quizStats: QuizProgressStats = QuizProgressStats(),
    val darkModeEnabled: Boolean? = null,
    val aiPartnerGender: AiPartnerGender = AiPartnerGender.MALE,
    val maleAttireStyle: MaleAttireStyle = MaleAttireStyle.SMART_CASUAL,
    val femaleAttireStyle: FemaleAttireStyle = FemaleAttireStyle.ISLAMIC,
    val englishFemaleAttireStyle: EnglishFemaleAttireStyle = EnglishFemaleAttireStyle.MAXI_DRESS,
    val partnerActivity: PartnerActivity = PartnerActivity.STUDYING,
    val maleAvatarPath: String? = null,
    val femaleAvatarPath: String? = null,
    val voiceSettings: VoiceSettings = VoiceSettings()
)

const val DEFAULT_STUDENT_NAME = "শিক্ষার্থী"
const val DAILY_XP_GOAL = 100

class PreferencesRepository(private val context: Context) {

    private object Keys {
        val STUDENT_NAME = stringPreferencesKey("student_name")
        val DAILY_XP = intPreferencesKey("daily_xp")
        val LAST_XP_DATE = stringPreferencesKey("last_xp_date")
        val SELECTED_LANG = stringPreferencesKey("selected_language")
        val COMPLETED_READINGS = stringSetPreferencesKey("completed_readings")
        val PRACTICED_LINES = stringSetPreferencesKey("practiced_lines")
        val COMPLETED_DIALOGUES = stringSetPreferencesKey("completed_dialogues")
        val MASTERED_VOCAB = stringSetPreferencesKey("mastered_vocab")
        val SAVED_VOCAB_JSON = stringPreferencesKey("saved_vocab_items_json")
        val QUIZ_TOTAL_COMPLETED = intPreferencesKey("quiz_total_completed")
        val QUIZ_BEST_SCORE = intPreferencesKey("quiz_best_score")
        val QUIZ_LAST_SCORE = intPreferencesKey("quiz_last_score")
        val QUIZ_TOTAL_XP = intPreferencesKey("quiz_total_xp")
        val QUIZ_LAST_DATE = stringPreferencesKey("quiz_last_date")
        val DARK_MODE_ENABLED = booleanPreferencesKey("dark_mode_enabled")
        val AI_PARTNER_GENDER = stringPreferencesKey("ai_partner_gender")
        val MALE_ATTIRE_STYLE = stringPreferencesKey("male_attire_style")
        val FEMALE_ATTIRE_STYLE = stringPreferencesKey("female_attire_style")
        val ENGLISH_FEMALE_ATTIRE_STYLE = stringPreferencesKey("english_female_attire_style")
        val PARTNER_ACTIVITY = stringPreferencesKey("partner_activity")
        val MALE_AVATAR_PATH = stringPreferencesKey("male_avatar_path")
        val FEMALE_AVATAR_PATH = stringPreferencesKey("female_avatar_path")
        val MALE_VOICE_NAME = stringPreferencesKey("male_voice_name")
        val MALE_VOICE_SPEED = floatPreferencesKey("male_voice_speed")
        val MALE_VOICE_PITCH = floatPreferencesKey("male_voice_pitch")
        val FEMALE_VOICE_NAME = stringPreferencesKey("female_voice_name")
        val FEMALE_VOICE_SPEED = floatPreferencesKey("female_voice_speed")
        val FEMALE_VOICE_PITCH = floatPreferencesKey("female_voice_pitch")
    }

    private fun todayStamp(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

    private fun decodeSavedItems(rawJson: String?): List<SavedVocabItem> {
        if (rawJson.isNullOrBlank()) return emptyList()
        return try {
            val array = JSONArray(rawJson)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.optJSONObject(i) ?: continue
                    val langCode = obj.optString("language", "ar")
                    val language = StudyLanguage.entries.firstOrNull { it.code == langCode }
                        ?: StudyLanguage.ARABIC
                    val targetText = obj.optString("targetText").trim()
                    if (targetText.isEmpty()) continue
                    add(
                        SavedVocabItem(
                            id = obj.optString("id").ifBlank { "${langCode}_${i}_${targetText.hashCode()}" },
                            language = language,
                            targetText = targetText,
                            pronunciationBn = obj.optString("pronunciationBn"),
                            meaningBn = obj.optString("meaningBn"),
                            sourceBn = obj.optString("sourceBn", "পড়া"),
                            isSentence = obj.optBoolean("isSentence", false),
                            savedAtMillis = obj.optLong("savedAtMillis", 0L)
                        )
                    )
                }
            }.sortedByDescending { it.savedAtMillis }
        } catch (_: Exception) {
            emptyList()
        }
    }

    private fun encodeSavedItems(items: List<SavedVocabItem>): String {
        val array = JSONArray()
        items.forEach { item ->
            array.put(
                JSONObject().apply {
                    put("id", item.id)
                    put("language", item.language.code)
                    put("targetText", item.targetText)
                    put("pronunciationBn", item.pronunciationBn)
                    put("meaningBn", item.meaningBn)
                    put("sourceBn", item.sourceBn)
                    put("isSentence", item.isSentence)
                    put("savedAtMillis", item.savedAtMillis)
                }
            )
        }
        return array.toString()
    }

    val userProgress: Flow<UserProgress> = context.learningDataStore.data.map { prefs ->
        val today = todayStamp()
        val storedDate = prefs[Keys.LAST_XP_DATE]
        val effectiveXp = if (storedDate == today) prefs[Keys.DAILY_XP] ?: 0 else 0
        val langCode = prefs[Keys.SELECTED_LANG]
        val language = StudyLanguage.entries.firstOrNull { it.code == langCode }
            ?: StudyLanguage.ARABIC
        val savedName = prefs[Keys.STUDENT_NAME]?.takeIf { it.isNotBlank() }
            ?: DEFAULT_STUDENT_NAME

        UserProgress(
            studentName = savedName,
            dailyXp = effectiveXp,
            selectedLanguage = language,
            completedReadingIds = prefs[Keys.COMPLETED_READINGS] ?: emptySet(),
            practicedLineIds = prefs[Keys.PRACTICED_LINES] ?: emptySet(),
            completedDialogueIds = prefs[Keys.COMPLETED_DIALOGUES] ?: emptySet(),
            masteredVocabIds = prefs[Keys.MASTERED_VOCAB] ?: emptySet(),
            savedVocabItems = decodeSavedItems(prefs[Keys.SAVED_VOCAB_JSON]),
            quizStats = QuizProgressStats(
                totalCompleted = prefs[Keys.QUIZ_TOTAL_COMPLETED] ?: 0,
                bestScore = prefs[Keys.QUIZ_BEST_SCORE] ?: 0,
                lastScore = prefs[Keys.QUIZ_LAST_SCORE] ?: 0,
                totalQuizXp = prefs[Keys.QUIZ_TOTAL_XP] ?: 0,
                lastCompletedDate = prefs[Keys.QUIZ_LAST_DATE].orEmpty()
            ),
            darkModeEnabled = prefs[Keys.DARK_MODE_ENABLED],
            aiPartnerGender = AiPartnerGender.entries.firstOrNull { it.code == prefs[Keys.AI_PARTNER_GENDER] }
                ?: AiPartnerGender.MALE,
            maleAttireStyle = MaleAttireStyle.entries.firstOrNull { it.code == prefs[Keys.MALE_ATTIRE_STYLE] }
                ?: MaleAttireStyle.SMART_CASUAL,
            femaleAttireStyle = FemaleAttireStyle.entries.firstOrNull { it.code == prefs[Keys.FEMALE_ATTIRE_STYLE] }
                ?: FemaleAttireStyle.ISLAMIC,
            englishFemaleAttireStyle = EnglishFemaleAttireStyle.entries.firstOrNull {
                it.code == prefs[Keys.ENGLISH_FEMALE_ATTIRE_STYLE]
            } ?: EnglishFemaleAttireStyle.MAXI_DRESS,
            partnerActivity = PartnerActivity.entries.firstOrNull { it.code == prefs[Keys.PARTNER_ACTIVITY] }
                ?: PartnerActivity.STUDYING,
            maleAvatarPath = prefs[Keys.MALE_AVATAR_PATH]?.takeIf { it.isNotBlank() },
            femaleAvatarPath = prefs[Keys.FEMALE_AVATAR_PATH]?.takeIf { it.isNotBlank() },
            voiceSettings = VoiceSettings(
                male = VoiceProfile(
                    voiceName = prefs[Keys.MALE_VOICE_NAME]?.takeIf { it.isNotBlank() },
                    speed = (prefs[Keys.MALE_VOICE_SPEED] ?: 1.0f).coerceIn(0.6f, 1.4f),
                    pitch = (prefs[Keys.MALE_VOICE_PITCH] ?: 0.9f).coerceIn(0.7f, 1.4f)
                ),
                female = VoiceProfile(
                    voiceName = prefs[Keys.FEMALE_VOICE_NAME]?.takeIf { it.isNotBlank() },
                    speed = (prefs[Keys.FEMALE_VOICE_SPEED] ?: 1.0f).coerceIn(0.6f, 1.4f),
                    pitch = (prefs[Keys.FEMALE_VOICE_PITCH] ?: 1.25f).coerceIn(0.7f, 1.4f)
                )
            )
        )
    }

    suspend fun updateStudentName(name: String) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.STUDENT_NAME] = name.trim().ifBlank { DEFAULT_STUDENT_NAME }
        }
    }

    suspend fun updateSelectedLanguage(language: StudyLanguage) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.SELECTED_LANG] = language.code
        }
    }

    suspend fun addDailyXp(points: Int) {
        if (points <= 0) return
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val currentXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
            prefs[Keys.DAILY_XP] = currentXp + points
            prefs[Keys.LAST_XP_DATE] = today
        }
    }

    suspend fun markReadingCompleted(lessonId: String, xpReward: Int): Boolean {
        var added = false
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val existing = prefs[Keys.COMPLETED_READINGS] ?: emptySet()
            if (lessonId !in existing) {
                prefs[Keys.COMPLETED_READINGS] = existing + lessonId
                val currentXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
                prefs[Keys.DAILY_XP] = currentXp + xpReward
                prefs[Keys.LAST_XP_DATE] = today
                added = true
            }
        }
        return added
    }

    suspend fun markLinePracticed(lineId: String, xpReward: Int): Boolean {
        var added = false
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val existing = prefs[Keys.PRACTICED_LINES] ?: emptySet()
            if (lineId !in existing) {
                prefs[Keys.PRACTICED_LINES] = existing + lineId
                val currentXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
                prefs[Keys.DAILY_XP] = currentXp + xpReward
                prefs[Keys.LAST_XP_DATE] = today
                added = true
            }
        }
        return added
    }

    suspend fun markVocabMastered(vocabId: String, xpReward: Int): Boolean {
        var added = false
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val existing = prefs[Keys.MASTERED_VOCAB] ?: emptySet()
            if (vocabId !in existing) {
                prefs[Keys.MASTERED_VOCAB] = existing + vocabId
                val currentXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
                prefs[Keys.DAILY_XP] = currentXp + xpReward
                prefs[Keys.LAST_XP_DATE] = today
                added = true
            }
        }
        return added
    }

    suspend fun toggleSavedVocabItem(item: SavedVocabItem): Boolean {
        val cleanText = item.targetText.trim()
        if (cleanText.isEmpty()) return false
        var isNowSaved = false
        context.learningDataStore.edit { prefs ->
            val current = decodeSavedItems(prefs[Keys.SAVED_VOCAB_JSON]).toMutableList()
            val matchIndex = current.indexOfFirst {
                it.language == item.language && it.targetText.trim().equals(cleanText, ignoreCase = true)
            }
            if (matchIndex >= 0) {
                current.removeAt(matchIndex)
                isNowSaved = false
            } else {
                current.add(0, item.copy(targetText = cleanText, savedAtMillis = System.currentTimeMillis()))
                isNowSaved = true
            }
            prefs[Keys.SAVED_VOCAB_JSON] = encodeSavedItems(current)
        }
        return isNowSaved
    }

    suspend fun removeSavedVocabItem(itemId: String) {
        context.learningDataStore.edit { prefs ->
            val updated = decodeSavedItems(prefs[Keys.SAVED_VOCAB_JSON]).filterNot { it.id == itemId }
            prefs[Keys.SAVED_VOCAB_JSON] = encodeSavedItems(updated)
        }
    }

    suspend fun recordQuizCompletion(score: Int, xpReward: Int = 20) {
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val total = (prefs[Keys.QUIZ_TOTAL_COMPLETED] ?: 0) + 1
            val prevBest = prefs[Keys.QUIZ_BEST_SCORE] ?: 0
            val prevQuizXp = prefs[Keys.QUIZ_TOTAL_XP] ?: 0
            prefs[Keys.QUIZ_TOTAL_COMPLETED] = total
            prefs[Keys.QUIZ_BEST_SCORE] = maxOf(prevBest, score)
            prefs[Keys.QUIZ_LAST_SCORE] = score
            prefs[Keys.QUIZ_TOTAL_XP] = prevQuizXp + xpReward
            prefs[Keys.QUIZ_LAST_DATE] = today

            val currentDailyXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
            prefs[Keys.DAILY_XP] = currentDailyXp + xpReward
            prefs[Keys.LAST_XP_DATE] = today
        }
    }

    suspend fun resetAllProgress() {
        context.learningDataStore.edit { prefs ->
            prefs.remove(Keys.STUDENT_NAME)
            prefs.remove(Keys.DAILY_XP)
            prefs.remove(Keys.LAST_XP_DATE)
            prefs.remove(Keys.COMPLETED_READINGS)
            prefs.remove(Keys.PRACTICED_LINES)
            prefs.remove(Keys.COMPLETED_DIALOGUES)
            prefs.remove(Keys.MASTERED_VOCAB)
            prefs.remove(Keys.SAVED_VOCAB_JSON)
            prefs.remove(Keys.QUIZ_TOTAL_COMPLETED)
            prefs.remove(Keys.QUIZ_BEST_SCORE)
            prefs.remove(Keys.QUIZ_LAST_SCORE)
            prefs.remove(Keys.QUIZ_TOTAL_XP)
            prefs.remove(Keys.QUIZ_LAST_DATE)
        }
    }

    suspend fun markDialogueCompleted(scenarioId: String, xpReward: Int = 20): Boolean {
        var newlyCompleted = false
        val today = todayStamp()
        context.learningDataStore.edit { prefs ->
            val existing = prefs[Keys.COMPLETED_DIALOGUES] ?: emptySet()
            if (scenarioId !in existing) {
                prefs[Keys.COMPLETED_DIALOGUES] = existing + scenarioId
                val currentXp = if (prefs[Keys.LAST_XP_DATE] == today) prefs[Keys.DAILY_XP] ?: 0 else 0
                prefs[Keys.DAILY_XP] = currentXp + xpReward
                prefs[Keys.LAST_XP_DATE] = today
                newlyCompleted = true
            }
        }
        return newlyCompleted
    }

    suspend fun setDarkModeEnabled(enabled: Boolean) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.DARK_MODE_ENABLED] = enabled
        }
    }

    suspend fun setAiPartnerGender(gender: AiPartnerGender) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.AI_PARTNER_GENDER] = gender.code
        }
    }

    suspend fun setMaleAttireStyle(style: MaleAttireStyle) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.MALE_ATTIRE_STYLE] = style.code
        }
    }

    suspend fun setFemaleAttireStyle(style: FemaleAttireStyle) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.FEMALE_ATTIRE_STYLE] = style.code
        }
    }

    suspend fun setEnglishFemaleAttireStyle(style: EnglishFemaleAttireStyle) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.ENGLISH_FEMALE_ATTIRE_STYLE] = style.code
        }
    }

    suspend fun setPartnerActivity(activity: PartnerActivity) {
        context.learningDataStore.edit { prefs ->
            prefs[Keys.PARTNER_ACTIVITY] = activity.code
        }
    }

    suspend fun setCustomAvatarPath(gender: AiPartnerGender, path: String?) {
        context.learningDataStore.edit { prefs ->
            val key = if (gender == AiPartnerGender.MALE) Keys.MALE_AVATAR_PATH else Keys.FEMALE_AVATAR_PATH
            if (path.isNullOrBlank()) prefs.remove(key)
            else prefs[key] = path
        }
    }

    suspend fun updateVoiceProfile(isFemale: Boolean, profile: VoiceProfile) {
        context.learningDataStore.edit { prefs ->
            val nameKey = if (isFemale) Keys.FEMALE_VOICE_NAME else Keys.MALE_VOICE_NAME
            val speedKey = if (isFemale) Keys.FEMALE_VOICE_SPEED else Keys.MALE_VOICE_SPEED
            val pitchKey = if (isFemale) Keys.FEMALE_VOICE_PITCH else Keys.MALE_VOICE_PITCH
            if (profile.voiceName.isNullOrBlank()) prefs.remove(nameKey)
            else prefs[nameKey] = profile.voiceName
            prefs[speedKey] = profile.speed.coerceIn(0.6f, 1.4f)
            prefs[pitchKey] = profile.pitch.coerceIn(0.7f, 1.4f)
        }
    }

    suspend fun resetVoiceSettings() {
        context.learningDataStore.edit { prefs ->
            prefs.remove(Keys.MALE_VOICE_NAME)
            prefs.remove(Keys.MALE_VOICE_SPEED)
            prefs.remove(Keys.MALE_VOICE_PITCH)
            prefs.remove(Keys.FEMALE_VOICE_NAME)
            prefs.remove(Keys.FEMALE_VOICE_SPEED)
            prefs.remove(Keys.FEMALE_VOICE_PITCH)
        }
    }
}
