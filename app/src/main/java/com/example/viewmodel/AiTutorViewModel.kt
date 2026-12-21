package com.example.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ChatMessage
import com.example.data.ChatRole
import com.example.data.StudyLanguage
import com.example.data.SuggestedReply
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import org.json.JSONObject
import java.util.UUID

private const val TAG = "AiTutorViewModel"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

sealed interface AiTutorUiState {
    data object Idle : AiTutorUiState
    data object Loading : AiTutorUiState
    data class Error(val message: String) : AiTutorUiState
}

data class TutorStreamCallbacks(
    val onSentenceReady: (itemId: String, sentence: String, isFirstSentence: Boolean) -> Unit,
    val onReplyComplete: (itemId: String, spokenAnySentence: Boolean, finalMessage: ChatMessage) -> Unit
)

private data class PartialJsonString(
    val text: String,
    val isClosed: Boolean
)

class AiTutorViewModel : ViewModel() {

    private val tutorReplySchema = Schema.obj(
        properties = mapOf(
            "replyTarget" to Schema.string(
                description = "Natural conversational reply in the target language. For Arabic, include full Harakat/diacritics. Keep it 1-3 short natural sentences like a real phone call."
            ),
            "replyPronunciationBn" to Schema.string(
                description = "Simple Bengali phonetic pronunciation guide (উচ্চারণ) of replyTarget."
            ),
            "replyTranslationBn" to Schema.string(
                description = "Clear, natural Bengali translation (অর্থ) of replyTarget."
            ),
            "userTranslationBn" to Schema.string(
                description = "Short natural Bengali translation of the student's latest message. Empty string if starting a scenario."
            ),
            "grammarFixBn" to Schema.string(
                description = "Gentle, encouraging grammar or phrasing tip in Bengali if the student made a mistake. Empty string if their message was natural/correct or if starting a scenario."
            )
        )
    )

    private val suggestionSchema = Schema.obj(
        properties = mapOf(
            "suggestions" to Schema.array(
                items = Schema.obj(
                    properties = mapOf(
                        "targetText" to Schema.string(
                            description = "A natural short reply the student can say next. For Arabic, include full Harakat/diacritics."
                        ),
                        "pronunciationBn" to Schema.string(
                            description = "Simple Bengali pronunciation guide of targetText."
                        ),
                        "meaningBn" to Schema.string(
                            description = "Short Bengali meaning of targetText."
                        )
                    )
                ),
                description = "Exactly 3 natural reply options for the student."
            )
        )
    )

    private fun buildSystemInstruction(language: StudyLanguage): Content {
        val rules = when (language) {
            StudyLanguage.ARABIC -> """
                You are a fast, warm Arabic speaking partner and Nahw/Sarf coach for Intermediate-Foundation Bengali-speaking learners.
                The learner already reads vowelled Arabic and basic words, but wants to master unvowelled reading (হরকত ছাড়া এবারত) and fluent speaking without hesitation.
                Speak like a natural friendly conversation in clear Modern Standard Arabic with FULL Harakat (Tashkeel/diacritics) on every word of replyTarget.
                Keep replies concise: strictly 2–3 short spoken sentences unless the user asks for detailed explanation.
                Encourage connecting ideas with connectors like لِأَنَّ, لٰكِنْ, عِنْدَمَا, أُرِيدُ أَنْ.
                In grammarFixBn, give a crisp, encouraging Bengali tip explaining any I'rab (ফায়েল=পেশ/Rafa, মাফউল=যবর/Nasb, হরফে জার/মুদাফ ইলাইহি=যের/Jarr) or better phrasing when helpful.
                Always return valid JSON matching the schema with "replyTarget" as the FIRST key, followed by Bengali pronunciation, Bengali translation of your reply, Bengali translation of the user's message, and grammarFixBn.
            """.trimIndent()
            StudyLanguage.ENGLISH -> """
                You are a fast, warm English fluency partner and speaking coach for Intermediate-Foundation Bengali-speaking learners.
                The learner can already read basic English silently, but freezes or hesitates when trying to speak aloud.
                Speak naturally like a real friendly phone call in clear everyday English, modeling connectors like "Actually", "In my opinion", "Could you please...", "I'm trying to...", "Even though", and "What I mean is".
                Keep replies concise: strictly 2–3 short spoken sentences unless the user asks for detailed explanation.
                In grammarFixBn, gently upgrade stiff/literal phrasing to natural spoken English and explain the structure or tense briefly in Bengali (empty string if natural).
                Always return valid JSON matching the schema with "replyTarget" as the FIRST key, followed by Bengali pronunciation, Bengali translation of your reply, Bengali translation of the user's message, and grammarFixBn.
            """.trimIndent()
        }
        return content { text(rules) }
    }

    private fun createStructuredModel(
        modelName: String,
        level: ThinkingLevel,
        language: StudyLanguage,
        schema: Schema
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        systemInstruction = buildSystemInstruction(language),
        generationConfig = generationConfig {
            responseMimeType = "application/json"
            responseSchema = schema
            maxOutputTokens = 4096
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        }
    )

    // Ultra-fast Flash-Lite primary model with MINIMAL thinking for lowest Time-To-First-Token,
    // paired with gemini-4-hydrogen (LOW) automatic failover.
    private val primaryArabicReplyModel by lazy {
        createStructuredModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, StudyLanguage.ARABIC, tutorReplySchema)
    }
    private val fallbackArabicReplyModel by lazy {
        createStructuredModel("gemini-4-hydrogen", ThinkingLevel.LOW, StudyLanguage.ARABIC, tutorReplySchema)
    }
    private val primaryEnglishReplyModel by lazy {
        createStructuredModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, StudyLanguage.ENGLISH, tutorReplySchema)
    }
    private val fallbackEnglishReplyModel by lazy {
        createStructuredModel("gemini-4-hydrogen", ThinkingLevel.LOW, StudyLanguage.ENGLISH, tutorReplySchema)
    }

    private val primaryArabicSuggestModel by lazy {
        createStructuredModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, StudyLanguage.ARABIC, suggestionSchema)
    }
    private val fallbackArabicSuggestModel by lazy {
        createStructuredModel("gemini-4-hydrogen", ThinkingLevel.LOW, StudyLanguage.ARABIC, suggestionSchema)
    }
    private val primaryEnglishSuggestModel by lazy {
        createStructuredModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, StudyLanguage.ENGLISH, suggestionSchema)
    }
    private val fallbackEnglishSuggestModel by lazy {
        createStructuredModel("gemini-4-hydrogen", ThinkingLevel.LOW, StudyLanguage.ENGLISH, suggestionSchema)
    }

    private val _uiState = MutableStateFlow<AiTutorUiState>(AiTutorUiState.Idle)
    val uiState: StateFlow<AiTutorUiState> = _uiState.asStateFlow()

    private val _arabicMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    private val _englishMessages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val arabicMessages: StateFlow<List<ChatMessage>> = _arabicMessages.asStateFlow()
    val englishMessages: StateFlow<List<ChatMessage>> = _englishMessages.asStateFlow()

    private val _activeArabicTopic = MutableStateFlow<String?>(null)
    private val _activeEnglishTopic = MutableStateFlow<String?>(null)
    val activeArabicTopic: StateFlow<String?> = _activeArabicTopic.asStateFlow()
    val activeEnglishTopic: StateFlow<String?> = _activeEnglishTopic.asStateFlow()

    private val _suggestedReplies = MutableStateFlow<List<SuggestedReply>>(emptyList())
    val suggestedReplies: StateFlow<List<SuggestedReply>> = _suggestedReplies.asStateFlow()

    private val _isLoadingSuggestions = MutableStateFlow(false)
    val isLoadingSuggestions: StateFlow<Boolean> = _isLoadingSuggestions.asStateFlow()

    private val arabicHistory = mutableListOf<Content>()
    private val englishHistory = mutableListOf<Content>()
    private var activeChatJob: kotlinx.coroutines.Job? = null

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) return true
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) throw e
            Log.w(TAG, "Primary model hit transient error; falling back", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    private fun extractJsonObject(raw: String): JSONObject {
        val cleaned = raw.trim()
            .removePrefix("```json")
            .removePrefix("```JSON")
            .removePrefix("```")
            .removeSuffix("```")
            .trim()
        val start = cleaned.indexOf('{')
        val end = cleaned.lastIndexOf('}')
        val slice = if (start >= 0 && end > start) cleaned.substring(start, end + 1) else cleaned
        return JSONObject(slice)
    }

    private fun friendlyAiErrorBn(e: Exception, defaultMsg: String): String {
        val msg = e.message.orEmpty().lowercase()
        return when {
            e is QuotaExceededException || "429" in msg || "quota" in msg || "rate limit" in msg ->
                "এই মুহূর্তে AI সেবাটি ব্যস্ত আছে। কিছুক্ষণ পর আবার চেষ্টা করুন।"
            e is RequestTimeoutException || "timeout" in msg || "deadline" in msg ->
                "উত্তর আসতে সময় বেশি লেগেছে। ইন্টারনেট সংযোগ দেখে আবার চেষ্টা করুন।"
            "unable to resolve host" in msg || "network" in msg || "connect" in msg || "offline" in msg ->
                "ইন্টারনেট সংযোগ পাওয়া যায়নি। সংযোগ চালু করে আবার চেষ্টা করুন।"
            e is org.json.JSONException ->
                "AI উত্তরটি সঠিকভাবে পড়া যায়নি। আবার চেষ্টা করুন।"
            "app check" in msg || "401" in msg || "403" in msg ->
                "AI সেবার অনুমোদনে সমস্যা হয়েছে। একটু পর আবার চেষ্টা করুন।"
            else -> defaultMsg
        }
    }

    private fun extractPartialJsonStringField(raw: String, fieldName: String): PartialJsonString? {
        val keyToken = "\"$fieldName\""
        val keyIdx = raw.indexOf(keyToken)
        if (keyIdx < 0) return null
        var i = keyIdx + keyToken.length
        while (i < raw.length && raw[i].isWhitespace()) i++
        if (i >= raw.length || raw[i] != ':') return null
        i++
        while (i < raw.length && raw[i].isWhitespace()) i++
        if (i >= raw.length || raw[i] != '"') return null
        i++

        val sb = StringBuilder()
        var isClosed = false
        while (i < raw.length) {
            val ch = raw[i]
            if (ch == '\\') {
                if (i + 1 >= raw.length) break
                when (val next = raw[i + 1]) {
                    '"' -> { sb.append('"'); i += 2 }
                    '\\' -> { sb.append('\\'); i += 2 }
                    '/' -> { sb.append('/'); i += 2 }
                    'n' -> { sb.append('\n'); i += 2 }
                    'r' -> { sb.append('\r'); i += 2 }
                    't' -> { sb.append('\t'); i += 2 }
                    'u' -> {
                        if (i + 5 >= raw.length) break
                        val hex = raw.substring(i + 2, i + 6)
                        val code = hex.toIntOrNull(16)
                        if (code != null) {
                            sb.append(code.toChar())
                        }
                        i += 6
                    }
                    else -> { sb.append(next); i += 2 }
                }
            } else if (ch == '"') {
                isClosed = true
                break
            } else {
                sb.append(ch)
                i++
            }
        }
        return PartialJsonString(text = sb.toString(), isClosed = isClosed)
    }

    private fun extractCompletedSentences(
        text: String,
        startOffset: Int,
        flushRemaining: Boolean
    ): Pair<List<String>, Int> {
        val result = mutableListOf<String>()
        var cursor = startOffset
        var i = startOffset
        while (i < text.length) {
            val ch = text[i]
            val isHardTerminator = ch == '!' || ch == '?' || ch == '؟' || ch == '।' || ch == '۔' || ch == '\n'
            val isPeriodEnd = ch == '.' && (
                (i + 1 < text.length && text[i + 1].isWhitespace()) ||
                    (flushRemaining && i + 1 == text.length)
                )
            if (isHardTerminator || isPeriodEnd) {
                val sentence = text.substring(cursor, i + 1).trim()
                if (sentence.any { it.isLetterOrDigit() }) {
                    result.add(sentence)
                    cursor = i + 1
                }
            }
            i++
        }
        if (flushRemaining && cursor < text.length) {
            val tail = text.substring(cursor).trim()
            if (tail.any { it.isLetterOrDigit() }) {
                result.add(tail)
                cursor = text.length
            }
        }
        return result to cursor
    }

    fun startScenario(
        topicTitleBn: String,
        openingPrompt: String,
        language: StudyLanguage,
        studentName: String,
        callbacks: TutorStreamCallbacks
    ) {
        clearChat(language)
        if (language == StudyLanguage.ARABIC) _activeArabicTopic.value = topicTitleBn
        else _activeEnglishTopic.value = topicTitleBn

        sendInternal(
            displayUserMessage = null,
            promptToSend = "শিক্ষার্থীর নাম: $studentName।\nবিষয়: $topicTitleBn।\nনির্দেশনা: $openingPrompt",
            language = language,
            onSuccessXp = {},
            callbacks = callbacks
        )
    }

    fun sendMessage(
        rawMessage: String,
        language: StudyLanguage,
        studentName: String,
        onSuccessXp: () -> Unit,
        callbacks: TutorStreamCallbacks
    ) {
        val message = rawMessage.trim()
        if (message.isEmpty()) return
        if (_uiState.value == AiTutorUiState.Loading) return

        val topicFlow = if (language == StudyLanguage.ARABIC) _activeArabicTopic else _activeEnglishTopic
        if (topicFlow.value == null) topicFlow.value = "মুক্ত কথোপকথন"

        val historyEmpty = (if (language == StudyLanguage.ARABIC) arabicHistory else englishHistory).isEmpty()
        val prompt = if (historyEmpty) {
            "শিক্ষার্থীর নাম: $studentName।\nশিক্ষার্থী বলেছে: $message"
        } else {
            message
        }
        sendInternal(
            displayUserMessage = message,
            promptToSend = prompt,
            language = language,
            onSuccessXp = onSuccessXp,
            callbacks = callbacks
        )
    }

    private fun sendInternal(
        displayUserMessage: String?,
        promptToSend: String,
        language: StudyLanguage,
        onSuccessXp: () -> Unit,
        callbacks: TutorStreamCallbacks
    ) {
        val targetFlow = if (language == StudyLanguage.ARABIC) _arabicMessages else _englishMessages
        val targetHistory = if (language == StudyLanguage.ARABIC) arabicHistory else englishHistory
        val primary = if (language == StudyLanguage.ARABIC) primaryArabicReplyModel else primaryEnglishReplyModel
        val fallback = if (language == StudyLanguage.ARABIC) fallbackArabicReplyModel else fallbackEnglishReplyModel

        _suggestedReplies.value = emptyList()
        val userMsgId = UUID.randomUUID().toString()
        val assistantMsgId = UUID.randomUUID().toString()
        if (displayUserMessage != null) {
            targetFlow.value = targetFlow.value + ChatMessage(
                id = userMsgId,
                role = ChatRole.USER,
                text = displayUserMessage
            )
        }

        activeChatJob?.cancel()
        activeChatJob = viewModelScope.launch {
            _uiState.value = AiTutorUiState.Loading
            var assistantInserted = false
            var spokenCharOffset = 0
            var emittedAnySentence = false

            fun upsertStreamingAssistantText(liveText: String) {
                if (liveText.isEmpty()) return
                if (!assistantInserted) {
                    assistantInserted = true
                    targetFlow.value = targetFlow.value + ChatMessage(
                        id = assistantMsgId,
                        role = ChatRole.ASSISTANT,
                        text = liveText
                    )
                } else {
                    targetFlow.value = targetFlow.value.map { msg ->
                        if (msg.id == assistantMsgId) msg.copy(text = liveText) else msg
                    }
                }
            }

            try {
                val historySnapshot = targetHistory.toList()
                val jsonString = runWithFallback(primary, fallback) { model ->
                    // Reset streaming state cleanly if falling back to secondary model
                    spokenCharOffset = 0
                    emittedAnySentence = false
                    val chat = model.startChat(history = historySnapshot)
                    val buffer = StringBuilder()
                    var lastShownText = ""
                    chat.sendMessageStream(promptToSend).collect { chunk ->
                        val delta = chunk.text
                        if (!delta.isNullOrEmpty()) {
                            buffer.append(delta)
                            val partial = extractPartialJsonStringField(buffer.toString(), "replyTarget")
                            if (partial != null && partial.text.isNotEmpty()) {
                                if (partial.text != lastShownText) {
                                    lastShownText = partial.text
                                    upsertStreamingAssistantText(partial.text)
                                }
                                val (sentences, nextOffset) = extractCompletedSentences(
                                    text = partial.text,
                                    startOffset = spokenCharOffset,
                                    flushRemaining = partial.isClosed
                                )
                                if (sentences.isNotEmpty()) {
                                    spokenCharOffset = nextOffset
                                    sentences.forEach { sentence ->
                                        val isFirst = !emittedAnySentence
                                        emittedAnySentence = true
                                        callbacks.onSentenceReady(assistantMsgId, sentence, isFirst)
                                    }
                                }
                            }
                        }
                    }
                    buffer.toString()
                }

                if (jsonString.isBlank()) {
                    if (assistantInserted) {
                        targetFlow.value = targetFlow.value.filterNot { it.id == assistantMsgId }
                    }
                    _uiState.value = AiTutorUiState.Error("AI পার্টনার খালি উত্তর দিয়েছে। আবার চেষ্টা করুন।")
                    return@launch
                }

                val json = extractJsonObject(jsonString)
                val replyTarget = json.optString("replyTarget").trim()
                val replyPron = json.optString("replyPronunciationBn").trim()
                val replyTrans = json.optString("replyTranslationBn").trim()
                val userTrans = json.optString("userTranslationBn").trim()
                val grammarFix = json.optString("grammarFixBn").trim()

                if (replyTarget.isBlank()) {
                    if (assistantInserted) {
                        targetFlow.value = targetFlow.value.filterNot { it.id == assistantMsgId }
                    }
                    _uiState.value = AiTutorUiState.Error("AI উত্তর বিশ্লেষণ করা যায়নি। আবার চেষ্টা করুন।")
                    return@launch
                }

                if (displayUserMessage != null && userTrans.isNotBlank()) {
                    targetFlow.value = targetFlow.value.map { msg ->
                        if (msg.id == userMsgId) msg.copy(translationBn = userTrans) else msg
                    }
                }

                // Flush any remaining unspoken tail sentence immediately
                val (remainingSentences, _) = extractCompletedSentences(
                    text = replyTarget,
                    startOffset = spokenCharOffset.coerceAtMost(replyTarget.length),
                    flushRemaining = true
                )
                remainingSentences.forEach { sentence ->
                    val isFirst = !emittedAnySentence
                    emittedAnySentence = true
                    callbacks.onSentenceReady(assistantMsgId, sentence, isFirst)
                }

                val assistantMsg = ChatMessage(
                    id = assistantMsgId,
                    role = ChatRole.ASSISTANT,
                    text = replyTarget,
                    pronunciationBn = replyPron,
                    translationBn = replyTrans,
                    grammarFixBn = grammarFix
                )
                if (assistantInserted) {
                    targetFlow.value = targetFlow.value.map { msg ->
                        if (msg.id == assistantMsgId) assistantMsg else msg
                    }
                } else {
                    targetFlow.value = targetFlow.value + assistantMsg
                }
                targetHistory.add(content("user") { text(promptToSend) })
                targetHistory.add(content("model") { text(replyTarget) })
                _uiState.value = AiTutorUiState.Idle
                if (displayUserMessage != null) onSuccessXp()
                callbacks.onReplyComplete(assistantMsgId, emittedAnySentence, assistantMsg)
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI Tutor timed out", e)
                if (assistantInserted) {
                    targetFlow.value = targetFlow.value.filterNot { it.id == assistantMsgId }
                }
                _uiState.value = AiTutorUiState.Error("উত্তর আসতে সময় বেশি লেগেছে। ইন্টারনেট দেখে আবার চেষ্টা করুন।")
            } catch (e: CancellationException) {
                if (assistantInserted) {
                    targetFlow.value = targetFlow.value.filterNot { it.id == assistantMsgId }
                }
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI Tutor structured generation failed", e)
                if (assistantInserted) {
                    targetFlow.value = targetFlow.value.filterNot { it.id == assistantMsgId }
                }
                _uiState.value = AiTutorUiState.Error(
                    friendlyAiErrorBn(e, "AI পার্টনারের সাথে সংযোগ স্থাপন করা যায়নি। আবার চেষ্টা করুন।")
                )
            }
        }
    }

    fun requestSuggestedReplies(language: StudyLanguage) {
        if (_isLoadingSuggestions.value) return
        val messages = if (language == StudyLanguage.ARABIC) _arabicMessages.value else _englishMessages.value
        val lastAssistant = messages.lastOrNull { it.role == ChatRole.ASSISTANT }?.text
        val primary = if (language == StudyLanguage.ARABIC) primaryArabicSuggestModel else primaryEnglishSuggestModel
        val fallback = if (language == StudyLanguage.ARABIC) fallbackArabicSuggestModel else fallbackEnglishSuggestModel

        val contextPrompt = if (!lastAssistant.isNullOrBlank()) {
            "সংলাপে শিক্ষক/পার্টনার এইমাত্র বলেছেন: \"$lastAssistant\"।\nশিক্ষার্থী এখন উত্তর হিসেবে বলতে পারে এমন ৩টি সহজ, স্বাভাবিক ও ভিন্ন ধরনের উত্তর দাও।"
        } else {
            "শিক্ষার্থী কথোপকথন শুরু করতে চায়। ৩টি সহজ, ভদ্র ও স্বাভাবিক শুরুর বাক্য দাও।"
        }

        viewModelScope.launch {
            _isLoadingSuggestions.value = true
            try {
                val jsonString = runWithFallback(primary, fallback) { model ->
                    val buffer = StringBuilder()
                    model.generateContentStream(contextPrompt).collect { chunk ->
                        buffer.append(chunk.text.orEmpty())
                    }
                    buffer.toString()
                }
                if (jsonString.isNotBlank()) {
                    val json = extractJsonObject(jsonString)
                    val arr = json.optJSONArray("suggestions")
                    val list = mutableListOf<SuggestedReply>()
                    if (arr != null) {
                        for (i in 0 until arr.length()) {
                            val obj = arr.optJSONObject(i) ?: continue
                            val target = obj.optString("targetText").trim()
                            if (target.isNotBlank()) {
                                list.add(
                                    SuggestedReply(
                                        targetText = target,
                                        pronunciationBn = obj.optString("pronunciationBn").trim(),
                                        meaningBn = obj.optString("meaningBn").trim()
                                    )
                                )
                            }
                        }
                    }
                    if (list.isEmpty()) {
                        _uiState.value = AiTutorUiState.Error("এই মুহূর্তে কোনো পরামর্শ তৈরি করা যায়নি। আবার চেষ্টা করুন।")
                    } else {
                        _suggestedReplies.value = list
                    }
                } else {
                    _uiState.value = AiTutorUiState.Error("এই মুহূর্তে কোনো পরামর্শ তৈরি করা যায়নি। আবার চেষ্টা করুন।")
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Suggest replies timed out", e)
                _uiState.value = AiTutorUiState.Error("উত্তর পরামর্শ আনতে সময় বেশি লেগেছে। আবার চেষ্টা করুন।")
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Suggest replies failed", e)
                _uiState.value = AiTutorUiState.Error(
                    friendlyAiErrorBn(e, "পরামর্শ আনা যায়নি। একটু পর আবার চেষ্টা করুন।")
                )
            } finally {
                _isLoadingSuggestions.value = false
            }
        }
    }

    fun dismissSuggestions() {
        _suggestedReplies.value = emptyList()
    }

    fun clearChat(language: StudyLanguage) {
        activeChatJob?.cancel()
        activeChatJob = null
        if (language == StudyLanguage.ARABIC) {
            _arabicMessages.value = emptyList()
            _activeArabicTopic.value = null
            arabicHistory.clear()
        } else {
            _englishMessages.value = emptyList()
            _activeEnglishTopic.value = null
            englishHistory.clear()
        }
        _suggestedReplies.value = emptyList()
        _uiState.value = AiTutorUiState.Idle
    }

    fun dismissError() {
        if (_uiState.value is AiTutorUiState.Error) {
            _uiState.value = AiTutorUiState.Idle
        }
    }
}
