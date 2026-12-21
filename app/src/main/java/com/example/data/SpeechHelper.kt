package com.example.data

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.speech.tts.Voice
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Locale
import java.util.UUID
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.resume

data class VoiceOption(
    val name: String,
    val labelBn: String,
    val localeTag: String,
    val isNetwork: Boolean,
    val isLikelyFemale: Boolean,
    val qualityScore: Int
)

/**
 * Clean wrapper around Android TextToSpeech for user-initiated spoken pronunciation only.
 * Uses ar-SA for Arabic and en-US for English, honoring saved separate Male & Female VoiceProfiles.
 * Default pitches: 0.9 for Male / teacher, 1.25 for Female partner.
 */
class SpeechHelper(context: Context) {

    private var tts: TextToSpeech? = null
    @Volatile
    private var isReady = false
    @Volatile
    private var voiceSettings: VoiceSettings = VoiceSettings()
    private val preferredMaleVoices = mutableMapOf<String, Voice?>()
    private val preferredFemaleVoices = mutableMapOf<String, Voice?>()
    private val pendingCallbacks = ConcurrentHashMap<String, (Boolean) -> Unit>()
    private val utteranceItemIds = ConcurrentHashMap<String, String>()

    private val _speakingId = MutableStateFlow<String?>(null)
    val speakingId: StateFlow<String?> = _speakingId.asStateFlow()

    private val _ttsNotice = MutableStateFlow<String?>(null)
    val ttsNotice: StateFlow<String?> = _ttsNotice.asStateFlow()

    private val _voicesVersion = MutableStateFlow(0)
    val voicesVersion: StateFlow<Int> = _voicesVersion.asStateFlow()

    fun updateVoiceSettings(settings: VoiceSettings) {
        voiceSettings = settings
    }

    init {
        try {
            tts = TextToSpeech(context.applicationContext) { status ->
                if (status == TextToSpeech.SUCCESS) {
                    isReady = true
                    try {
                        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                            override fun onStart(utteranceId: String?) = Unit

                            override fun onDone(utteranceId: String?) {
                                val finishedItemId = utteranceId?.let { utteranceItemIds.remove(it) }
                                if (finishedItemId == null) {
                                    if (utteranceItemIds.isEmpty()) _speakingId.value = null
                                } else if (!utteranceItemIds.containsValue(finishedItemId) && _speakingId.value == finishedItemId) {
                                    _speakingId.value = null
                                }
                                utteranceId?.let { id -> pendingCallbacks.remove(id)?.invoke(true) }
                            }

                            @Deprecated("Deprecated in Java")
                            override fun onError(utteranceId: String?) {
                                handleUtteranceError(utteranceId)
                            }

                            override fun onError(utteranceId: String?, errorCode: Int) {
                                handleUtteranceError(utteranceId)
                            }

                            override fun onStop(utteranceId: String?, interrupted: Boolean) {
                                val stoppedItemId = utteranceId?.let { utteranceItemIds.remove(it) }
                                if (!interrupted) {
                                    if (stoppedItemId == null) {
                                        if (utteranceItemIds.isEmpty()) _speakingId.value = null
                                    } else if (!utteranceItemIds.containsValue(stoppedItemId) && _speakingId.value == stoppedItemId) {
                                        _speakingId.value = null
                                    }
                                }
                                utteranceId?.let { id -> pendingCallbacks.remove(id)?.invoke(false) }
                            }
                        })
                    } catch (_: Exception) {
                    }
                    cachePreferredVoices()
                } else {
                    isReady = false
                    _ttsNotice.value = "এই ডিভাইসে উচ্চারণ ইঞ্জিন (TTS) চালু করা যায়নি।"
                }
            }
        } catch (_: Exception) {
            isReady = false
            _ttsNotice.value = "এই ডিভাইসে উচ্চারণ ইঞ্জিন (TTS) পাওয়া যায়নি।"
        }
    }

    private fun handleUtteranceError(utteranceId: String?) {
        val failedItemId = utteranceId?.let { utteranceItemIds.remove(it) }
        if (failedItemId == null) {
            if (utteranceItemIds.isEmpty()) _speakingId.value = null
        } else if (!utteranceItemIds.containsValue(failedItemId) && _speakingId.value == failedItemId) {
            _speakingId.value = null
        }
        _ttsNotice.value = "অডিও উচ্চারণ চালাতে সমস্যা হয়েছে। ডিভাইসের ভয়েস ডেটা পরীক্ষা করে আবার চেষ্টা করুন।"
        utteranceId?.let { id -> pendingCallbacks.remove(id)?.invoke(false) }
    }

    private fun cachePreferredVoices() {
        val engine = tts ?: return
        val voices = try {
            engine.voices.orEmpty()
        } catch (_: Exception) {
            emptySet()
        }
        StudyLanguage.entries.forEach { lang ->
            preferredMaleVoices[lang.ttsLocaleTag] = selectClearVoice(voices, lang, preferFemale = false)
            preferredFemaleVoices[lang.ttsLocaleTag] = selectClearVoice(voices, lang, preferFemale = true)
        }
        _voicesVersion.value += 1
    }

    fun availableVoicesFor(language: StudyLanguage): List<VoiceOption> {
        val engine = tts ?: return emptyList()
        val voices = try {
            engine.voices.orEmpty()
        } catch (_: Exception) {
            emptySet()
        }
        val targetLocale = Locale.forLanguageTag(language.ttsLocaleTag)
        val langPrefix = targetLocale.language.lowercase(Locale.ROOT)
        val femaleHints = listOf(
            "female", "-f-", "_f_", "samantha", "victoria", "karen",
            "zoe", "tessa", "hoda", "laila", "sara", "amina", "maryam", "ara", "arb"
        )
        return voices
            .filter { it.locale.language.lowercase(Locale.ROOT) == langPrefix }
            .sortedWith(
                compareByDescending<Voice> { it.locale.country.equals(targetLocale.country, ignoreCase = true) }
                    .thenBy { it.isNetworkConnectionRequired }
                    .thenByDescending { it.quality }
                    .thenBy { it.name }
            )
            .mapIndexed { idx, voice ->
                val nameLower = voice.name.lowercase(Locale.ROOT)
                val shortTag = voice.name
                    .substringAfterLast('-')
                    .substringAfterLast('_')
                    .uppercase(Locale.ROOT)
                    .take(10)
                val country = voice.locale.country.ifBlank { language.code.uppercase(Locale.ROOT) }
                val networkLabel = if (voice.isNetworkConnectionRequired) "অনলাইন" else "অফলাইন"
                val isFemaleHint = femaleHints.any { it in nameLower }
                VoiceOption(
                    name = voice.name,
                    labelBn = "${language.bengaliLabel} ভয়েস ${idx + 1} ($country • $shortTag • $networkLabel)",
                    localeTag = voice.locale.toLanguageTag(),
                    isNetwork = voice.isNetworkConnectionRequired,
                    isLikelyFemale = isFemaleHint,
                    qualityScore = voice.quality
                )
            }
    }

    private fun selectClearVoice(voices: Set<Voice>, language: StudyLanguage, preferFemale: Boolean): Voice? {
        val targetLocale = Locale.forLanguageTag(language.ttsLocaleTag)
        val langPrefix = targetLocale.language.lowercase(Locale.ROOT)
        val matching = voices.filter { voice ->
            voice.locale.language.lowercase(Locale.ROOT) == langPrefix
        }
        if (matching.isEmpty()) return null

        val maleHints = listOf(
            "male", "-m-", "_m_", "ard", "arc", "iom", "tpd", "sfg",
            "david", "daniel", "tariq", "maged", "hamza", "omar"
        )
        val femaleHints = listOf(
            "female", "-f-", "_f_", "samantha", "victoria", "karen",
            "zoe", "tessa", "hoda", "laila", "sara", "amina", "maryam"
        )

        return matching.maxByOrNull { voice ->
            val nameLower = voice.name.lowercase(Locale.ROOT)
            var score = 0
            if (voice.locale.country.equals(targetLocale.country, ignoreCase = true)) score += 40
            if (!voice.isNetworkConnectionRequired) score += 15
            score += when (voice.quality) {
                Voice.QUALITY_VERY_HIGH -> 25
                Voice.QUALITY_HIGH -> 18
                Voice.QUALITY_NORMAL -> 10
                else -> 0
            }
            if (preferFemale) {
                if (femaleHints.any { it in nameLower }) score += 35
                if (maleHints.any { it in nameLower }) score -= 35
            } else {
                if (maleHints.any { it in nameLower }) score += 30
                if (femaleHints.any { it in nameLower }) score -= 35
            }
            score
        }
    }

    private fun prepareEngine(
        language: StudyLanguage,
        slow: Boolean,
        isTeacherVoice: Boolean,
        isFemaleVoice: Boolean = false,
        overrideProfile: VoiceProfile? = null
    ): TextToSpeech? {
        val engine = tts
        if (!isReady || engine == null) {
            _ttsNotice.value = "উচ্চারণ ইঞ্জিন প্রস্তুত হচ্ছে, একটু পর আবার চেষ্টা করুন।"
            return null
        }
        _ttsNotice.value = null

        val locale = Locale.forLanguageTag(language.ttsLocaleTag)
        val fallbackLocale = Locale.forLanguageTag(language.code)
        val availability = try {
            engine.isLanguageAvailable(locale)
        } catch (_: Exception) {
            TextToSpeech.LANG_NOT_SUPPORTED
        }
        val fallbackAvailability = try {
            engine.isLanguageAvailable(fallbackLocale)
        } catch (_: Exception) {
            TextToSpeech.LANG_NOT_SUPPORTED
        }

        val chosenLocale = when {
            availability >= TextToSpeech.LANG_AVAILABLE -> locale
            fallbackAvailability >= TextToSpeech.LANG_AVAILABLE -> fallbackLocale
            else -> {
                _ttsNotice.value = "আপনার ডিভাইসে ${language.bengaliLabel} (${language.ttsLocaleTag}) ভয়েস ডেটা ইনস্টল করা নেই। সেটিংস → টেক্সট-টু-স্পিচ থেকে ডাউনলোড করুন।"
                return null
            }
        }

        val activeProfile = overrideProfile ?: voiceSettings.profileFor(isFemaleVoice)
        val customVoice = if (!activeProfile.voiceName.isNullOrBlank()) {
            try {
                engine.voices.orEmpty().firstOrNull { voice ->
                    voice.name == activeProfile.voiceName &&
                        voice.locale.language.equals(locale.language, ignoreCase = true)
                }
            } catch (_: Exception) {
                null
            }
        } else null

        val preferredVoice = customVoice ?: if (isFemaleVoice) {
            preferredFemaleVoices[language.ttsLocaleTag]
        } else {
            preferredMaleVoices[language.ttsLocaleTag]
        }
        try {
            if (preferredVoice != null) {
                engine.voice = preferredVoice
            } else {
                engine.language = chosenLocale
            }
        } catch (_: Exception) {
            try {
                engine.language = chosenLocale
            } catch (_: Exception) {
                _ttsNotice.value = "${language.bengaliLabel} ভয়েস সেট করা যায়নি। ডিভাইসের ভয়েস সেটিংস পরীক্ষা করুন।"
                return null
            }
        }

        val baseRate = if (slow) {
            if (language == StudyLanguage.ARABIC) 0.58f else 0.62f
        } else {
            if (language == StudyLanguage.ARABIC) 0.89f else 0.96f
        }
        val speechRate = (baseRate * activeProfile.speed.coerceIn(0.6f, 1.4f)).coerceIn(0.45f, 1.75f)
        try {
            engine.setSpeechRate(speechRate)
            // Respect saved gender-matched pitch (default: 0.9 Male/Teacher, 1.25 Female)
            val pitch = when {
                isFemaleVoice -> activeProfile.pitch.coerceIn(0.7f, 1.4f)
                isTeacherVoice -> activeProfile.pitch.coerceIn(0.7f, 1.4f)
                else -> (activeProfile.pitch + 0.08f).coerceIn(0.7f, 1.4f)
            }
            engine.setPitch(pitch)
        } catch (_: Exception) {
        }
        return engine
    }

    fun testVoice(language: StudyLanguage, isFemale: Boolean, profile: VoiceProfile) {
        val sampleText = when (language) {
            StudyLanguage.ARABIC -> if (isFemale) {
                "أَهْلًا وَسَهْلًا، السَّلَامُ عَلَيْكُمْ."
            } else {
                "السَّلَامُ عَلَيْكُمْ، أَنَا أَحْمَدُ، سَعِيدٌ بِالتَّحَدُّثِ مَعَكَ."
            }
            StudyLanguage.ENGLISH -> if (isFemale) {
                "Hi there! Ready to practice English together?"
            } else {
                "Assalamu Alaikum! I am Ahmad, ready to practice English with you."
            }
        }
        val engine = prepareEngine(
            language = language,
            slow = false,
            isTeacherVoice = true,
            isFemaleVoice = isFemale,
            overrideProfile = profile
        ) ?: return
        val itemId = "voice_test_${if (isFemale) "f" else "m"}"
        val utteranceId = "${itemId}_${UUID.randomUUID()}"
        utteranceItemIds.clear()
        utteranceItemIds[utteranceId] = itemId
        _speakingId.value = itemId
        val result = try {
            engine.speak(cleanTextForTts(sampleText), TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } catch (_: Exception) {
            TextToSpeech.ERROR
        }
        if (result != TextToSpeech.SUCCESS) {
            utteranceItemIds.remove(utteranceId)
            if (_speakingId.value == itemId) _speakingId.value = null
            _ttsNotice.value = "ভয়েস পরীক্ষা চালু করা যায়নি। আবার চেষ্টা করুন।"
        }
    }

    fun speak(
        text: String,
        language: StudyLanguage,
        itemId: String,
        slow: Boolean = false,
        isTeacherVoice: Boolean = true,
        isFemaleVoice: Boolean = false
    ) {
        val cleanText = cleanTextForTts(text)
        if (cleanText.isBlank()) return
        val engine = prepareEngine(language, slow, isTeacherVoice, isFemaleVoice) ?: return
        val utteranceId = "${itemId}_${UUID.randomUUID()}"
        utteranceItemIds.clear()
        utteranceItemIds[utteranceId] = itemId
        _speakingId.value = itemId
        val result = try {
            engine.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
        } catch (_: Exception) {
            TextToSpeech.ERROR
        }
        if (result != TextToSpeech.SUCCESS) {
            utteranceItemIds.remove(utteranceId)
            if (_speakingId.value == itemId) _speakingId.value = null
            _ttsNotice.value = "উচ্চারণ চালু করা যায়নি। একটু পর আবার চেষ্টা করুন।"
        }
    }

    /**
     * Immediately plays the first completed sentence (QUEUE_FLUSH) or seamlessly appends
     * subsequent streamed sentences (QUEUE_ADD) so TTS starts with zero wait time.
     */
    fun speakQueued(
        text: String,
        language: StudyLanguage,
        itemId: String,
        isFirstChunk: Boolean,
        slow: Boolean = false,
        isTeacherVoice: Boolean = true,
        isFemaleVoice: Boolean = false
    ): Boolean {
        val cleanText = cleanTextForTts(text)
        if (cleanText.isBlank()) return false
        val engine = prepareEngine(language, slow, isTeacherVoice, isFemaleVoice) ?: return false
        val utteranceId = "${itemId}_${UUID.randomUUID()}"
        if (isFirstChunk) {
            utteranceItemIds.clear()
        }
        utteranceItemIds[utteranceId] = itemId
        _speakingId.value = itemId
        val queueMode = if (isFirstChunk) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
        val result = try {
            engine.speak(cleanText, queueMode, null, utteranceId)
        } catch (_: Exception) {
            TextToSpeech.ERROR
        }
        if (result != TextToSpeech.SUCCESS) {
            utteranceItemIds.remove(utteranceId)
            if (!utteranceItemIds.containsValue(itemId) && _speakingId.value == itemId) {
                _speakingId.value = null
            }
            _ttsNotice.value = "উচ্চারণ চালু করা যায়নি। একটু পর আবার চেষ্টা করুন।"
            return false
        }
        return true
    }

    suspend fun awaitSpeakingFinished(itemId: String, timeoutMs: Long = 60_000L) {
        if (_speakingId.value != itemId && !utteranceItemIds.containsValue(itemId)) return
        withTimeoutOrNull(timeoutMs) {
            speakingId.first { current -> current != itemId }
        }
    }

    suspend fun speakAndAwait(
        text: String,
        language: StudyLanguage,
        itemId: String,
        slow: Boolean = false,
        isTeacherVoice: Boolean = true,
        isFemaleVoice: Boolean = false
    ): Boolean {
        val cleanText = cleanTextForTts(text)
        if (cleanText.isBlank()) return false
        val engine = prepareEngine(language, slow, isTeacherVoice, isFemaleVoice) ?: return false
        val utteranceId = "${itemId}_${UUID.randomUUID()}"

        return suspendCancellableCoroutine { cont ->
            utteranceItemIds[utteranceId] = itemId
            pendingCallbacks[utteranceId] = { ok ->
                if (cont.isActive) cont.resume(ok)
            }
            cont.invokeOnCancellation {
                pendingCallbacks.remove(utteranceId)
                utteranceItemIds.remove(utteranceId)
                try {
                    engine.stop()
                } catch (_: Exception) {
                }
                if (_speakingId.value == itemId) _speakingId.value = null
            }
            _speakingId.value = itemId
            val result = try {
                engine.speak(cleanText, TextToSpeech.QUEUE_FLUSH, null, utteranceId)
            } catch (_: Exception) {
                TextToSpeech.ERROR
            }
            if (result != TextToSpeech.SUCCESS) {
                pendingCallbacks.remove(utteranceId)
                utteranceItemIds.remove(utteranceId)
                if (_speakingId.value == itemId) _speakingId.value = null
                _ttsNotice.value = "উচ্চারণ চালু করা যায়নি। একটু পর আবার চেষ্টা করুন।"
                if (cont.isActive) cont.resume(false)
            }
        }
    }

    private fun cleanTextForTts(input: String): String {
        return input
            .replace(Regex("[*_#`~]"), "")
            .replace(Regex("[.,!?;:'\"()\\[\\]{}،؟؛۔।—–]"), " ")
            .replace(Regex("\\s+"), " ")
            .trim()
    }

    fun stop() {
        try {
            tts?.stop()
        } catch (_: Exception) {
        }
        utteranceItemIds.clear()
        pendingCallbacks.values.forEach { it.invoke(false) }
        pendingCallbacks.clear()
        _speakingId.value = null
    }

    fun clearNotice() {
        _ttsNotice.value = null
    }

    fun shutdown() {
        stop()
        try {
            tts?.shutdown()
        } catch (_: Exception) {
        }
        tts = null
        isReady = false
    }
}

private val ARABIC_DIACRITICS_REGEX = Regex("[\\u0610-\\u061A\\u064B-\\u065F\\u0670\\u06D6-\\u06ED]")

fun stripArabicHarakat(input: String): String =
    input.replace(ARABIC_DIACRITICS_REGEX, "")

fun normalizeForSpeechComparison(input: String): String {
    val punctuation = Regex("[.,!?;:'\"()\\[\\]{}،؟؛۔।—–-]")
    return input
        .replace(ARABIC_DIACRITICS_REGEX, "")
        .replace(punctuation, " ")
        .lowercase(Locale.ROOT)
        .replace(Regex("\\s+"), " ")
        .trim()
}

fun calculateSpeechMatchPercent(expected: String, spoken: String): Int {
    val expectedWords = normalizeForSpeechComparison(expected).split(" ").filter { it.isNotBlank() }
    val spokenWords = normalizeForSpeechComparison(spoken).split(" ").filter { it.isNotBlank() }
    if (expectedWords.isEmpty() || spokenWords.isEmpty()) return 0

    val matched = expectedWords.count { targetWord ->
        spokenWords.any { spokenWord ->
            spokenWord == targetWord ||
                (targetWord.length > 2 && (spokenWord.contains(targetWord) || targetWord.contains(spokenWord)))
        }
    }
    return ((matched.toFloat() / expectedWords.size) * 100f).toInt().coerceIn(0, 100)
}

data class WordMatchToken(
    val displayText: String,
    val matched: Boolean
)

data class SpeechEvaluation(
    val recognizedText: String,
    val tokens: List<WordMatchToken>,
    val matchedCount: Int,
    val totalCount: Int,
    val matchPercent: Int
)

fun evaluateSpeechWords(expected: String, spoken: String): SpeechEvaluation {
    val expectedDisplayWords = expected.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    val spokenNormalized = normalizeForSpeechComparison(spoken).split(" ").filter { it.isNotBlank() }
    if (expectedDisplayWords.isEmpty()) {
        return SpeechEvaluation(spoken, emptyList(), 0, 0, 0)
    }

    val tokens = expectedDisplayWords.map { rawWord ->
        val normalizedTarget = normalizeForSpeechComparison(rawWord)
        val isMatch = normalizedTarget.isNotEmpty() && spokenNormalized.any { spokenWord ->
            spokenWord == normalizedTarget ||
                (normalizedTarget.length > 2 && (spokenWord.contains(normalizedTarget) || normalizedTarget.contains(spokenWord)))
        }
        WordMatchToken(displayText = rawWord, matched = isMatch)
    }
    val matchedCount = tokens.count { it.matched }
    val totalCount = tokens.size
    val percent = ((matchedCount.toFloat() / totalCount.toFloat()) * 100f).toInt().coerceIn(0, 100)
    return SpeechEvaluation(
        recognizedText = spoken,
        tokens = tokens,
        matchedCount = matchedCount,
        totalCount = totalCount,
        matchPercent = percent
    )
}

const val MIC_PERMISSION_DENIED_BN =
    "মাইক্রোফোনের অনুমতি দেওয়া হয়নি। ভয়েস চর্চার জন্য ফোনের সেটিংস → অ্যাপ → ভাষা শিক্ষা → অনুমতি থেকে মাইক্রোফোন চালু করুন।"

const val SPEECH_UNSUPPORTED_BN =
    "এই ডিভাইসে বা ব্রাউজারে স্পিচ রিকগনিশন সেবা সমর্থিত নয়। আপনি শুনে নিজে বলতে বা নিচে টাইপ করেও চর্চা চালিয়ে যেতে পারেন।"

fun speechRecognitionErrorMessageBn(errorCode: Int): String = when (errorCode) {
    android.speech.SpeechRecognizer.ERROR_AUDIO ->
        "মাইক্রোফোন অডিও রেকর্ডিংয়ে সমস্যা হয়েছে। আবার চেষ্টা করুন।"
    android.speech.SpeechRecognizer.ERROR_CLIENT ->
        "ভয়েস সেবা চালু হতে পারেনি। একটু পর আবার চেষ্টা করুন।"
    android.speech.SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS ->
        MIC_PERMISSION_DENIED_BN
    android.speech.SpeechRecognizer.ERROR_NETWORK,
    android.speech.SpeechRecognizer.ERROR_NETWORK_TIMEOUT ->
        "ইন্টারনেট সংযোগ দুর্বল বা বন্ধ আছে। সংযোগ পরীক্ষা করে আবার বলুন।"
    android.speech.SpeechRecognizer.ERROR_NO_MATCH ->
        "স্পষ্টভাবে কথা শোনা যায়নি। একটু পরিষ্কার করে আবার বলুন।"
    android.speech.SpeechRecognizer.ERROR_RECOGNIZER_BUSY ->
        "মাইক্রোফোন সেবাটি এখন ব্যস্ত আছে। কয়েক সেকেন্ড পর আবার চেষ্টা করুন।"
    android.speech.SpeechRecognizer.ERROR_SERVER ->
        "ভয়েস সার্ভারে সাময়িক সমস্যা হয়েছে। কিছুক্ষণ পর আবার চেষ্টা করুন।"
    android.speech.SpeechRecognizer.ERROR_SPEECH_TIMEOUT ->
        "কোনো কথা শোনা যায়নি। মাইকে ট্যাপ করে আবার বলুন।"
    else ->
        "ভয়েস ইনপুট চালু করা যায়নি। দয়া করে আবার চেষ্টা করুন।"
}
