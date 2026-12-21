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
    val meaningBn: String,
    val unvowelledText: String = "",
    val nahwExplanationBn: String = "",
    val sarfNoteBn: String = "",
    val structureTagBn: String = ""
)

data class ReadingLesson(
    val id: String,
    val language: StudyLanguage,
    val titleBn: String,
    val titleTarget: String,
    val difficulty: Difficulty,
    val xpReward: Int = 20,
    val sentences: List<ReadingSentence>,
    val focusSummaryBn: String = "",
    val tierCode: String = "",
    val tierTagBn: String = "",
    val discussPrompt: String = "",
    val lessonDrills: List<EnglishSpeakingDrill> = emptyList()
)

data class PendingAiTopic(
    val topicTitleBn: String,
    val openingPrompt: String,
    val autoStartLiveCall: Boolean = true
)

enum class ReadingSubTab {
    PASSAGES,
    BRIDGE_OR_DRILL
}

data class VocabBridgeItem(
    val id: String,
    val connectorTagBn: String,
    val connectorArabic: String,
    val wordPartsBn: String,
    val unvowelledSentence: String,
    val vowelledSentence: String,
    val pronunciationBn: String,
    val meaningBn: String,
    val ruleNoteBn: String
)

data class EnglishSpeakingDrill(
    val id: String,
    val situationBn: String,
    val connectorTag: String,
    val nativeTargetEn: String,
    val altPhraseEn: String,
    val pronunciationBn: String,
    val literalTrapBn: String,
    val feedbackTipBn: String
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
        roleLabelBn = "২২ বছর • মার্জিত ও বন্ধুভাবাপন্ন তরুণ",
        isFemaleVoice = false
    ),
    FEMALE(
        code = "female",
        labelBn = "নারী (নূরা / ক্লোই)",
        partnerNameBn = "নূরা",
        roleLabelBn = "১৯ বছর • বিনয়ী ও আন্তরিক তরুণী",
        isFemaleVoice = true
    );

    fun partnerDisplayNameBn(language: StudyLanguage): String = when (this) {
        MALE -> "আহমাদ হাসান"
        FEMALE -> if (language == StudyLanguage.ARABIC) "নূরা আল-ওতাইবি" else "ক্লোই কার্টার"
    }

    fun partnerShortLabelBn(language: StudyLanguage): String = when (this) {
        MALE -> "পুরুষ (আহমাদ)"
        FEMALE -> if (language == StudyLanguage.ARABIC) "নারী (নূরা)" else "নারী (ক্লোই)"
    }

    fun partnerRoleLabelBn(language: StudyLanguage): String = when (this) {
        MALE -> "২২ বছর • মার্জিত ও বন্ধুভাবাপন্ন তরুণ"
        FEMALE -> if (language == StudyLanguage.ARABIC) {
            "১৯ বছর • মার্জিত সৌদি তরুণী (سعودية)"
        } else {
            "১৯ বছর • আন্তরিক আমেরিকান তরুণী (US)"
        }
    }
}

enum class MaleAttireStyle(
    val code: String,
    val labelBn: String
) {
    SMART_CASUAL(
        code = "smart_casual",
        labelBn = "স্মার্ট ক্যাজুয়াল"
    ),
    MODERN_PANJABI(
        code = "modern_panjabi",
        labelBn = "মার্জিত পাঞ্জাবি"
    ),
    EXECUTIVE_FORMAL(
        code = "executive_formal",
        labelBn = "ফরমাল ও অফিসিয়াল"
    )
}

enum class FemaleAttireStyle(
    val code: String,
    val labelBn: String
) {
    ISLAMIC(
        code = "islamic",
        labelBn = "সৌদি আবায়া ও হিজাব"
    ),
    TRADITIONAL(
        code = "traditional",
        labelBn = "গালফ থোব ও জালাবিয়া"
    )
}

enum class EnglishFemaleAttireStyle(
    val code: String,
    val labelBn: String
) {
    MAXI_DRESS(
        code = "maxi_dress",
        labelBn = "লং-স্লিভ ম্যাক্সি ড্রেস"
    ),
    BLAZER(
        code = "blazer",
        labelBn = "ব্লেজার ও ট্রাউজার্স"
    ),
    CARDIGAN_SKIRT(
        code = "cardigan_skirt",
        labelBn = "কার্ডিগান ও স্কার্ট"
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
        starterPromptAr = "আন্তরিক 'السَّلَامُ عَلَيْكُمْ' (আসসালামু আলাইকুম) দিয়ে শুরু করো। আমি এখন পড়ার টেবিলে বসে আরবি ও ইংরেজি বই পড়ছি। আমার সাথে পড়াশোনা, পছন্দের বই বা নতুন শব্দ শেখা নিয়ে বন্ধুভাবাপন্ন ও আধুনিক আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "Start with a warm 'Assalamu Alaikum'. I am sitting at my study desk with books open. Start a friendly, encouraging, modern English conversation about studying, favorite books, or learning tips."
    ),
    DINING(
        code = "dining",
        labelBn = "খাবার খাওয়া",
        statusBn = "খাবার টেবিলে চা ও নাস্তা করছেন",
        sceneHintBn = "গরম চা, খেজুর ও নাস্তার আন্তরিক পরিবেশ",
        starterTopicBn = "চা ও খাবারের গল্প",
        starterPromptAr = "আন্তরিক 'السَّلَامُ عَلَيْكُمْ' (আসসালামু আলাইকুম) দিয়ে শুরু করো। আমি এখন খাবার টেবিলে গরম চা ও খেজুর-নাস্তা করছি। আমার সাথে পছন্দের খাবার, চা বা দৈনন্দিন খাবারের অভ্যাস নিয়ে বন্ধুভাবাপন্ন ও আধুনিক আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "Start with a warm 'Assalamu Alaikum'. I am enjoying warm tea and snacks at the dining table. Start a friendly, natural modern English conversation about favorite foods, tea, or daily meals."
    ),
    RELAXING(
        code = "relaxing",
        labelBn = "বিশ্রাম নেওয়া",
        statusBn = "সোফায় আরামে বিশ্রাম নিচ্ছেন",
        sceneHintBn = "শান্ত ও স্নিগ্ধ বসার ঘরের পরিবেশ",
        starterTopicBn = "বিশ্রামের মুহূর্তে আড্ডা",
        starterPromptAr = "আন্তরিক 'السَّلَامُ عَلَيْكُمْ' (আসসালামু আলাইকুম) দিয়ে শুরু করো। আমি এখন বসার ঘরের সোফায় আরামে বসে বিশ্রাম নিচ্ছি। সারাদিনের কাজ, শখ বা শান্ত সন্ধ্যা কাটানো নিয়ে বন্ধুভাবাপন্ন ও আধুনিক আরবিতে (পূর্ণ হরকতসহ) কথোপকথন শুরু করো।",
        starterPromptEn = "Start with a warm 'Assalamu Alaikum'. I am relaxing comfortably on the sofa in the lounge. Start a calm, friendly, modern English conversation about unwinding after the day, hobbies, or evening plans."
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
