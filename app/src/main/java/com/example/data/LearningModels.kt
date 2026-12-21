package com.example.data

enum class StudyLanguage(
    val code: String,
    val bengaliLabel: String,
    val nativeLabel: String,
    val ttsLocaleTag: String,
    val isRtl: Boolean
) {
    ARABIC(
        code = "ar",
        bengaliLabel = "আরবি",
        nativeLabel = "العربية",
        ttsLocaleTag = "ar-SA",
        isRtl = true
    ),
    ENGLISH(
        code = "en",
        bengaliLabel = "ইংরেজি",
        nativeLabel = "English",
        ttsLocaleTag = "en-US",
        isRtl = false
    )
}

enum class MainTab(val route: String, val labelBn: String) {
    SPEAKING("speaking", "কথোপকথন"),
    READING("reading", "পড়া"),
    AI_CHAT("ai_chat", "AI চ্যাট"),
    VOCABULARY("vocabulary", "শব্দভাণ্ডার")
}

const val TEACHER_NAME_BN = "মুফতী রমজান মাহমুদ নোমানী"

enum class Difficulty(val labelBn: String) {
    BEGINNER("সহজ"),
    INTERMEDIATE("মধ্যম"),
    ADVANCED("উন্নত")
}

enum class ConversationMode(val labelBn: String) {
    LISTEN_AND_READ("শুনুন ও পড়ুন"),
    ROLE_PLAY("রোল-প্লে"),
    SHADOWING("শ্যাডোয়িং মোড")
}

data class ReadingSentence(
    val targetText: String,
    val pronunciationBn: String,
    val meaningBn: String
)

data class ReadingLesson(
    val id: String,
    val language: StudyLanguage,
    val titleBn: String,
    val titleTarget: String,
    val difficulty: Difficulty,
    val xpReward: Int = 15,
    val sentences: List<ReadingSentence>
)

data class DialogueLine(
    val id: String,
    val speakerBn: String,
    val isStudentTurn: Boolean,
    val targetText: String,
    val pronunciationBn: String,
    val meaningBn: String
)

data class SpeakingScenario(
    val id: String,
    val language: StudyLanguage,
    val categoryBn: String,
    val titleBn: String,
    val subtitleBn: String,
    val difficulty: Difficulty = Difficulty.BEGINNER,
    val lines: List<DialogueLine>
)

data class VocabWord(
    val id: String,
    val language: StudyLanguage,
    val categoryBn: String,
    val targetWord: String,
    val pronunciationBn: String,
    val meaningBn: String,
    val exampleTarget: String,
    val exampleBn: String
)

enum class QuizQuestionType {
    MULTIPLE_CHOICE,
    LISTENING
}

data class QuizQuestion(
    val id: String,
    val type: QuizQuestionType = QuizQuestionType.MULTIPLE_CHOICE,
    val targetWord: String,
    val pronunciationBn: String,
    val optionsBn: List<String>,
    val correctOptionIndex: Int,
    val explanationBn: String
)

data class SavedVocabItem(
    val id: String,
    val language: StudyLanguage,
    val targetText: String,
    val pronunciationBn: String = "",
    val meaningBn: String = "",
    val sourceBn: String = "পড়া",
    val isSentence: Boolean = false,
    val savedAtMillis: Long = System.currentTimeMillis()
)

data class QuizProgressStats(
    val totalCompleted: Int = 0,
    val bestScore: Int = 0,
    val lastScore: Int = 0,
    val totalQuizXp: Int = 0,
    val lastCompletedDate: String = ""
)

enum class ChatRole {
    USER,
    ASSISTANT
}

data class ChatMessage(
    val id: String,
    val role: ChatRole,
    val text: String,
    val pronunciationBn: String = "",
    val translationBn: String = "",
    val grammarFixBn: String = "",
    val isStreaming: Boolean = false
)

data class SuggestedReply(
    val targetText: String,
    val pronunciationBn: String,
    val meaningBn: String
)

data class LiveChatScenario(
    val id: String,
    val titleBn: String,
    val subtitleBn: String,
    val emojiIcon: String = "",
    val openingPromptAr: String,
    val openingPromptEn: String
)

enum class VocabMode(val labelBn: String) {
    FLASHCARDS("ফ্ল্যাশকার্ড"),
    SAVED("সংরক্ষিত"),
    QUIZ("কুইজ")
}

enum class AiPartnerGender(
    val code: String,
    val labelBn: String,
    val partnerNameBn: String,
    val roleLabelBn: String,
    val isFemaleVoice: Boolean
) {
    MALE(
        code = "male",
        labelBn = "পুরুষ (আহমাদ)",
        partnerNameBn = "আহমাদ হাসান",
        roleLabelBn = "২২ বছর • মার্জিত ও জ্ঞানান্বেষী",
        isFemaleVoice = false
    ),
    FEMALE(
        code = "female",
        labelBn = "নারী (মারিয়াম)",
        partnerNameBn = "মারিয়াম রহমান",
        roleLabelBn = "২০ বছর • বিনয়ী ও আন্তরিক",
        isFemaleVoice = true
    )
}

enum class FemaleAttireStyle(
    val code: String,
    val labelBn: String
) {
    ISLAMIC(
        code = "islamic",
        labelBn = "আবায়া ও হিজাব"
    ),
    TRADITIONAL(
        code = "traditional",
        labelBn = "সালোয়ার/শাড়ি"
    )
}

enum class PartnerActivity(
    val code: String,
    val labelBn: String,
    val statusBn: String,
    val sceneHintBn: String,
    val starterTopicBn: String,
    val starterPromptAr: String,
    val starterPromptEn: String
) {
    STUDYING(
        code = "studying",
        labelBn = "পড়াশোনা",
        statusBn = "পড়ার টেবিলে পড়াশোনা করছেন",
        sceneHintBn = "বই ও নোটবুকসহ শান্ত পড়ার পরিবেশ",
        starterTopicBn = "পড়াশোনার আড্ডা",
        starterPromptAr = "আমি এখন পড়ার টেবিলে বসে আরবি ও ইংরেজি বই পড়ছি। আমার সাথে পড়াশোনা, পছন্দের বই বা নতুন শব্দ শেখা নিয়ে আন্তরিকভাবে আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "I am sitting at my study desk with books open. Start a warm, natural conversation in English about studying, favorite books, or learning tips."
    ),
    DINING(
        code = "dining",
        labelBn = "খাবার খাওয়া",
        statusBn = "খাবার টেবিলে চা ও নাস্তা করছেন",
        sceneHintBn = "গরম চা, খেজুর ও নাস্তার আন্তরিক পরিবেশ",
        starterTopicBn = "চা ও খাবারের গল্প",
        starterPromptAr = "আমি এখন খাবার টেবিলে গরম চা ও খেজুর-নাস্তা করছি। আমার সাথে পছন্দের খাবার, চা বা দৈনন্দিন খাবারের অভ্যাস নিয়ে আন্তরিকভাবে আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "I am enjoying warm tea and snacks at the dining table. Start a friendly, natural conversation in English about favorite foods, tea, or daily meals."
    ),
    RELAXING(
        code = "relaxing",
        labelBn = "বিশ্রাম নেওয়া",
        statusBn = "সোফায় আরামে বিশ্রাম নিচ্ছেন",
        sceneHintBn = "শান্ত ও স্নিগ্ধ বসার ঘরের পরিবেশ",
        starterTopicBn = "বিশ্রামের মুহূর্তে আড্ডা",
        starterPromptAr = "আমি এখন বসার ঘরের সোফায় আরামে বসে বিশ্রাম নিচ্ছি। সারাদিনের কাজ, শখ বা শান্ত সন্ধ্যা কাটানো নিয়ে আন্তরিকভাবে আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "I am relaxing comfortably on the sofa in the lounge. Start a calm, friendly conversation in English about unwinding after the day, hobbies, or evening plans."
    )
}

enum class AiChatMode(val labelBn: String) {
    TEXT_CHAT("টেক্সট চ্যাট"),
    AUDIO_CALL("অডিও কল"),
    VIDEO_CALL("ভিডিও কল")
}

data class VoiceProfile(
    val voiceName: String? = null,
    val speed: Float = 1.0f,
    val pitch: Float = 1.0f
)

data class VoiceSettings(
    val male: VoiceProfile = VoiceProfile(voiceName = null, speed = 1.0f, pitch = 0.9f),
    val female: VoiceProfile = VoiceProfile(voiceName = null, speed = 1.0f, pitch = 1.25f)
) {
    fun profileFor(isFemale: Boolean): VoiceProfile = if (isFemale) female else male
}
