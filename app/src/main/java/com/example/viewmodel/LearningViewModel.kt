package com.example.viewmodel

import android.app.Application
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.media.ExifInterface
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AiPartnerGender
import com.example.data.ArabicCurriculum
import com.example.data.DEFAULT_STUDENT_NAME
import com.example.data.Difficulty
import com.example.data.EnglishCurriculum
import com.example.data.EnglishFemaleAttireStyle
import com.example.data.FemaleAttireStyle
import com.example.data.MainTab
import com.example.data.MaleAttireStyle
import com.example.data.PartnerActivity
import com.example.data.PendingAiTopic
import com.example.data.PreferencesRepository
import com.example.data.QuizQuestion
import com.example.data.QuizQuestionType
import com.example.data.ReadingLesson
import com.example.data.SavedVocabItem
import com.example.data.SpeakingScenario
import com.example.data.StudyLanguage
import com.example.data.UserProgress
import com.example.data.VocabMode
import com.example.data.VocabWord
import com.example.data.VoiceProfile
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

data class QuizState(
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val score: Int = 0,
    val isFinished: Boolean = false
)

class LearningViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PreferencesRepository(application.applicationContext)

    val userProgress: StateFlow<UserProgress> = repository.userProgress.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = UserProgress()
    )

    private val _currentTab = MutableStateFlow(MainTab.SPEAKING)
    val currentTab: StateFlow<MainTab> = _currentTab.asStateFlow()

    private val _readingDifficultyFilter = MutableStateFlow<Difficulty?>(null)
    val readingDifficultyFilter: StateFlow<Difficulty?> = _readingDifficultyFilter.asStateFlow()

    private val _selectedReadingId = MutableStateFlow<String?>(null)
    val selectedReadingId: StateFlow<String?> = _selectedReadingId.asStateFlow()

    private val _showPronunciation = MutableStateFlow(true)
    val showPronunciation: StateFlow<Boolean> = _showPronunciation.asStateFlow()

    private val _showBengaliMeaning = MutableStateFlow(true)
    val showBengaliMeaning: StateFlow<Boolean> = _showBengaliMeaning.asStateFlow()

    private val _hiddenMeaningLessonIds = MutableStateFlow<Set<String>>(emptySet())
    val hiddenMeaningLessonIds: StateFlow<Set<String>> = _hiddenMeaningLessonIds.asStateFlow()

    // Range -2..+4 steps (default 0 => Arabic 26.sp, English 19.sp)
    private val _readingFontScaleStep = MutableStateFlow(0)
    val readingFontScaleStep: StateFlow<Int> = _readingFontScaleStep.asStateFlow()

    private val _selectedScenarioIndex = MutableStateFlow(0)
    val selectedScenarioIndex: StateFlow<Int> = _selectedScenarioIndex.asStateFlow()

    private val _openedScenarioId = MutableStateFlow<String?>(null)
    val openedScenarioId: StateFlow<String?> = _openedScenarioId.asStateFlow()

    private val _conversationCategory = MutableStateFlow("সব বিভাগ")
    val conversationCategory: StateFlow<String> = _conversationCategory.asStateFlow()

    private val _conversationMode = MutableStateFlow(com.example.data.ConversationMode.LISTEN_AND_READ)
    val conversationMode: StateFlow<com.example.data.ConversationMode> = _conversationMode.asStateFlow()

    private val _vocabMode = MutableStateFlow(VocabMode.FLASHCARDS)
    val vocabMode: StateFlow<VocabMode> = _vocabMode.asStateFlow()

    private val _vocabCategory = MutableStateFlow("সব")
    val vocabCategory: StateFlow<String> = _vocabCategory.asStateFlow()

    private val _quizState = MutableStateFlow(QuizState())
    val quizState: StateFlow<QuizState> = _quizState.asStateFlow()

    private val _xpToastMessage = MutableStateFlow<String?>(null)
    val xpToastMessage: StateFlow<String?> = _xpToastMessage.asStateFlow()

    private val _pendingAiTopic = MutableStateFlow<PendingAiTopic?>(null)
    val pendingAiTopic: StateFlow<PendingAiTopic?> = _pendingAiTopic.asStateFlow()

    fun selectTab(tab: MainTab) {
        _currentTab.value = tab
    }

    fun requestAiTopicDiscussion(
        topicTitleBn: String,
        openingPrompt: String,
        autoStartLiveCall: Boolean = true
    ) {
        _pendingAiTopic.value = PendingAiTopic(
            topicTitleBn = topicTitleBn,
            openingPrompt = openingPrompt,
            autoStartLiveCall = autoStartLiveCall
        )
        _currentTab.value = MainTab.AI_CHAT
    }

    fun clearPendingAiTopic() {
        _pendingAiTopic.value = null
    }

    fun selectLanguage(language: StudyLanguage) {
        viewModelScope.launch {
            repository.updateSelectedLanguage(language)
        }
        _selectedReadingId.value = null
        _selectedScenarioIndex.value = 0
        _openedScenarioId.value = null
        _conversationCategory.value = "সব বিভাগ"
        _vocabCategory.value = "সব"
        startNewQuiz(language)
    }

    fun updateStudentName(name: String) {
        viewModelScope.launch {
            repository.updateStudentName(name.ifBlank { DEFAULT_STUDENT_NAME })
        }
    }

    fun setDarkModeEnabled(enabled: Boolean) {
        viewModelScope.launch {
            repository.setDarkModeEnabled(enabled)
        }
    }

    fun setAiPartnerGender(gender: AiPartnerGender) {
        viewModelScope.launch {
            repository.setAiPartnerGender(gender)
        }
    }

    fun setMaleAttireStyle(style: MaleAttireStyle) {
        viewModelScope.launch {
            repository.setMaleAttireStyle(style)
        }
    }

    fun setFemaleAttireStyle(style: FemaleAttireStyle) {
        viewModelScope.launch {
            repository.setFemaleAttireStyle(style)
        }
    }

    fun setEnglishFemaleAttireStyle(style: EnglishFemaleAttireStyle) {
        viewModelScope.launch {
            repository.setEnglishFemaleAttireStyle(style)
        }
    }

    fun setPartnerActivity(activity: PartnerActivity) {
        viewModelScope.launch {
            repository.setPartnerActivity(activity)
        }
    }

    fun updateVoiceProfile(isFemale: Boolean, profile: VoiceProfile) {
        viewModelScope.launch {
            repository.updateVoiceProfile(isFemale, profile)
            _xpToastMessage.value = if (isFemale) {
                "নারী কণ্ঠের সেটিংস সংরক্ষিত হয়েছে!"
            } else {
                "পুরুষ কণ্ঠের সেটিংস সংরক্ষিত হয়েছে!"
            }
        }
    }

    fun resetVoiceSettings() {
        viewModelScope.launch {
            repository.resetVoiceSettings()
            _xpToastMessage.value = "পুরুষ (0.9) ও নারী (1.25) কণ্ঠ ডিফল্টে ফিরিয়ে আনা হয়েছে।"
        }
    }

    fun saveCustomAvatar(gender: AiPartnerGender, uri: Uri) {
        viewModelScope.launch {
            val appContext = getApplication<Application>().applicationContext
            val oldPath = if (gender == AiPartnerGender.MALE) {
                userProgress.value.maleAvatarPath
            } else {
                userProgress.value.femaleAvatarPath
            }
            val savedPath = withContext(Dispatchers.IO) {
                try {
                    val resolver = appContext.contentResolver
                    val boundsOpts = BitmapFactory.Options().apply { inJustDecodeBounds = true }
                    resolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream, null, boundsOpts)
                    }
                    if (boundsOpts.outWidth <= 0 || boundsOpts.outHeight <= 0) {
                        return@withContext null
                    }
                    val targetMax = 640
                    var sampleSize = 1
                    val longest = maxOf(boundsOpts.outWidth, boundsOpts.outHeight)
                    while (longest / (sampleSize * 2) >= targetMax) {
                        sampleSize *= 2
                    }

                    val decodeOpts = BitmapFactory.Options().apply { inSampleSize = sampleSize }
                    val decoded = resolver.openInputStream(uri)?.use { stream ->
                        BitmapFactory.decodeStream(stream, null, decodeOpts)
                    } ?: return@withContext null

                    val rotationDegrees = try {
                        resolver.openInputStream(uri)?.use { stream ->
                            val exif = ExifInterface(stream)
                            when (
                                exif.getAttributeInt(
                                    ExifInterface.TAG_ORIENTATION,
                                    ExifInterface.ORIENTATION_NORMAL
                                )
                            ) {
                                ExifInterface.ORIENTATION_ROTATE_90 -> 90f
                                ExifInterface.ORIENTATION_ROTATE_180 -> 180f
                                ExifInterface.ORIENTATION_ROTATE_270 -> 270f
                                else -> 0f
                            }
                        } ?: 0f
                    } catch (_: Exception) {
                        0f
                    }

                    val oriented = if (rotationDegrees != 0f) {
                        val matrix = Matrix().apply { postRotate(rotationDegrees) }
                        Bitmap.createBitmap(decoded, 0, 0, decoded.width, decoded.height, matrix, true).also {
                            if (it !== decoded) decoded.recycle()
                        }
                    } else {
                        decoded
                    }

                    val maxSide = maxOf(oriented.width, oriented.height)
                    val finalBitmap = if (maxSide > targetMax) {
                        val ratio = targetMax.toFloat() / maxSide.toFloat()
                        val w = (oriented.width * ratio).toInt().coerceAtLeast(1)
                        val h = (oriented.height * ratio).toInt().coerceAtLeast(1)
                        Bitmap.createScaledBitmap(oriented, w, h, true).also {
                            if (it !== oriented) oriented.recycle()
                        }
                    } else {
                        oriented
                    }

                    val avatarsDir = File(appContext.filesDir, "avatars").apply { mkdirs() }
                    val outFile = File(avatarsDir, "${gender.code}_${System.currentTimeMillis()}.jpg")
                    FileOutputStream(outFile).use { out ->
                        finalBitmap.compress(Bitmap.CompressFormat.JPEG, 88, out)
                    }
                    finalBitmap.recycle()

                    if (!oldPath.isNullOrBlank()) {
                        try {
                            val oldFile = File(oldPath)
                            if (oldFile.exists() && oldFile.canonicalPath.startsWith(avatarsDir.canonicalPath)) {
                                oldFile.delete()
                            }
                        } catch (_: Exception) {
                        }
                    }
                    outFile.absolutePath
                } catch (_: Exception) {
                    null
                }
            }

            if (savedPath != null) {
                repository.setCustomAvatarPath(gender, savedPath)
                _xpToastMessage.value = "পার্টনারের নতুন ছবি সংরক্ষিত হয়েছে!"
            } else {
                _xpToastMessage.value = "ছবিটি লোড করা যায়নি। অন্য একটি ছবি নির্বাচন করুন।"
            }
        }
    }

    fun clearCustomAvatar(gender: AiPartnerGender) {
        viewModelScope.launch {
            val appContext = getApplication<Application>().applicationContext
            val oldPath = if (gender == AiPartnerGender.MALE) {
                userProgress.value.maleAvatarPath
            } else {
                userProgress.value.femaleAvatarPath
            }
            withContext(Dispatchers.IO) {
                if (!oldPath.isNullOrBlank()) {
                    try {
                        val avatarsDir = File(appContext.filesDir, "avatars")
                        val oldFile = File(oldPath)
                        if (oldFile.exists() && oldFile.canonicalPath.startsWith(avatarsDir.canonicalPath)) {
                            oldFile.delete()
                        }
                    } catch (_: Exception) {
                    }
                }
            }
            repository.setCustomAvatarPath(gender, null)
            _xpToastMessage.value = "ডিফল্ট ছবি ফিরিয়ে আনা হয়েছে।"
        }
    }

    fun setReadingDifficulty(difficulty: Difficulty?) {
        _readingDifficultyFilter.value = difficulty
    }

    fun openReadingLesson(lessonId: String?) {
        _selectedReadingId.value = lessonId
    }

    fun togglePronunciation() {
        _showPronunciation.value = !_showPronunciation.value
    }

    fun toggleBengaliMeaning() {
        _showBengaliMeaning.value = !_showBengaliMeaning.value
    }

    fun toggleLessonMeaningVisibility(lessonId: String) {
        val current = _hiddenMeaningLessonIds.value
        _hiddenMeaningLessonIds.value = if (lessonId in current) {
            current - lessonId
        } else {
            current + lessonId
        }
    }

    fun increaseReadingFontSize() {
        _readingFontScaleStep.value = (_readingFontScaleStep.value + 1).coerceAtMost(4)
    }

    fun decreaseReadingFontSize() {
        _readingFontScaleStep.value = (_readingFontScaleStep.value - 1).coerceAtLeast(-2)
    }

    fun selectScenario(index: Int) {
        _selectedScenarioIndex.value = index
    }

    fun openConversation(scenarioId: String?) {
        _openedScenarioId.value = scenarioId
    }

    fun setConversationCategory(category: String) {
        _conversationCategory.value = category
    }

    fun setConversationMode(mode: com.example.data.ConversationMode) {
        _conversationMode.value = mode
    }

    fun setVocabMode(mode: VocabMode) {
        _vocabMode.value = mode
        if (mode == VocabMode.QUIZ && _quizState.value.questions.isEmpty()) {
            startNewQuiz(userProgress.value.selectedLanguage)
        }
    }

    fun setVocabCategory(category: String) {
        _vocabCategory.value = category
    }

    fun completeReadingLesson(lesson: ReadingLesson) {
        viewModelScope.launch {
            val added = repository.markReadingCompleted(lesson.id, lesson.xpReward)
            if (added) {
                _xpToastMessage.value = "চমৎকার! পড়া সম্পন্ন করে +${lesson.xpReward} XP অর্জন করেছেন।"
            }
        }
    }

    fun markSpeakingLinePracticed(lineId: String, accuracyPercent: Int?) {
        viewModelScope.launch {
            val xp = 10
            val added = repository.markLinePracticed(lineId, xp)
            if (added) {
                _xpToastMessage.value = if (accuracyPercent != null) {
                    "দারুণ উচ্চারণ ($accuracyPercent%)! +$xp XP যোগ হয়েছে।"
                } else {
                    "অনুশীলন সম্পন্ন! +$xp XP যোগ হয়েছে।"
                }
            }
        }
    }

    fun markDialogueCompleted(scenarioId: String, titleBn: String) {
        viewModelScope.launch {
            val added = repository.markDialogueCompleted(scenarioId, 20)
            if (added) {
                _xpToastMessage.value = "মাশাআল্লাহ! \"$titleBn\" সংলাপ সম্পন্ন করে +20 XP অর্জন করেছেন।"
            }
        }
    }

    fun markVocabMastered(word: VocabWord) {
        viewModelScope.launch {
            val added = repository.markVocabMastered(word.id, 5)
            if (added) {
                _xpToastMessage.value = "শব্দটি আয়ত্ত করেছেন! +5 XP যোগ হয়েছে।"
            }
        }
    }

    fun toggleSaveVocabItem(
        language: StudyLanguage,
        targetText: String,
        pronunciationBn: String = "",
        meaningBn: String = "",
        sourceBn: String = "পড়া",
        isSentence: Boolean = false
    ) {
        val clean = targetText.trim()
        if (clean.isEmpty()) return
        val item = SavedVocabItem(
            id = "saved_${language.code}_${System.currentTimeMillis()}_${clean.hashCode()}",
            language = language,
            targetText = clean,
            pronunciationBn = pronunciationBn.trim(),
            meaningBn = meaningBn.trim(),
            sourceBn = sourceBn,
            isSentence = isSentence
        )
        viewModelScope.launch {
            val savedNow = repository.toggleSavedVocabItem(item)
            _xpToastMessage.value = if (savedNow) {
                "শব্দভাণ্ডারে সংরক্ষণ করা হয়েছে!"
            } else {
                "সংরক্ষিত তালিকা থেকে সরানো হয়েছে।"
            }
        }
    }

    fun removeSavedVocabItem(itemId: String) {
        viewModelScope.launch {
            repository.removeSavedVocabItem(itemId)
            _xpToastMessage.value = "সংরক্ষিত তালিকা থেকে সরানো হয়েছে।"
        }
    }

    fun awardTutorChatXp() {
        viewModelScope.launch {
            repository.addDailyXp(5)
        }
    }

    fun clearXpToast() {
        _xpToastMessage.value = null
    }

    fun readingLessonsFor(language: StudyLanguage): List<ReadingLesson> =
        when (language) {
            StudyLanguage.ARABIC -> ArabicCurriculum.readingLessons
            StudyLanguage.ENGLISH -> EnglishCurriculum.readingLessons
        }

    fun speakingScenariosFor(language: StudyLanguage): List<SpeakingScenario> =
        when (language) {
            StudyLanguage.ARABIC -> ArabicCurriculum.speakingScenarios
            StudyLanguage.ENGLISH -> EnglishCurriculum.speakingScenarios
        }

    fun vocabularyFor(language: StudyLanguage): List<VocabWord> =
        when (language) {
            StudyLanguage.ARABIC -> ArabicCurriculum.vocabulary
            StudyLanguage.ENGLISH -> EnglishCurriculum.vocabulary
        }

    fun startNewQuiz(language: StudyLanguage) {
        data class QuizSourceEntry(
            val id: String,
            val targetText: String,
            val pronunciationBn: String,
            val meaningBn: String
        )

        val vocabEntries = vocabularyFor(language).map {
            QuizSourceEntry(it.id, it.targetWord, it.pronunciationBn, it.meaningBn)
        }
        val sentenceEntries = readingLessonsFor(language).flatMapIndexed { lessonIdx, lesson ->
            lesson.sentences.mapIndexed { sIdx, s ->
                QuizSourceEntry("${lesson.id}_s_${lessonIdx}_$sIdx", s.targetText, s.pronunciationBn, s.meaningBn)
            }
        }
        val allWordsPool = vocabEntries
        val combinedPool = (vocabEntries + sentenceEntries.shuffled().take(4)).distinctBy { it.meaningBn }
        val picked = combinedPool.shuffled().take(5)

        val questions = picked.mapIndexed { idx, entry ->
            val distractorSource = if (entry.targetText.contains(" ") && sentenceEntries.size >= 4) {
                sentenceEntries
            } else {
                allWordsPool
            }
            val distractors = distractorSource
                .filter { it.id != entry.id && it.meaningBn != entry.meaningBn }
                .distinctBy { it.meaningBn }
                .shuffled()
                .take(3)
                .map { it.meaningBn }
                .ifEmpty { listOf("ধন্যবাদ", "স্বাগতম", "বিদায়") }

            val allOptions = (distractors + entry.meaningBn).shuffled()
            // Make 2 out of 5 questions dedicated Listening questions (indices 1 & 3)
            val questionType = if (idx == 1 || idx == 3) {
                QuizQuestionType.LISTENING
            } else {
                QuizQuestionType.MULTIPLE_CHOICE
            }
            QuizQuestion(
                id = "q_${entry.id}_$idx",
                type = questionType,
                targetWord = entry.targetText,
                pronunciationBn = entry.pronunciationBn,
                optionsBn = allOptions,
                correctOptionIndex = allOptions.indexOf(entry.meaningBn),
                explanationBn = "\"${entry.targetText}\" (${entry.pronunciationBn}) এর সঠিক বাংলা অর্থ হলো \"${entry.meaningBn}\"।"
            )
        }
        _quizState.value = QuizState(questions = questions)
    }

    fun selectQuizOption(optionIndex: Int) {
        val state = _quizState.value
        if (state.isFinished || state.selectedOptionIndex != null) return
        val currentQ = state.questions.getOrNull(state.currentIndex) ?: return
        val isCorrect = optionIndex == currentQ.correctOptionIndex
        _quizState.value = state.copy(
            selectedOptionIndex = optionIndex,
            score = if (isCorrect) state.score + 1 else state.score
        )
    }

    fun nextQuizQuestion() {
        val state = _quizState.value
        val nextIndex = state.currentIndex + 1
        if (nextIndex >= state.questions.size) {
            _quizState.value = state.copy(isFinished = true)
            viewModelScope.launch {
                repository.recordQuizCompletion(score = state.score, xpReward = 20)
                _xpToastMessage.value = "কুইজ সম্পন্ন! +20 XP অর্জন করেছেন এবং অগ্রগতি সংরক্ষিত হয়েছে।"
            }
        } else {
            _quizState.value = state.copy(
                currentIndex = nextIndex,
                selectedOptionIndex = null
            )
        }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            val lang = userProgress.value.selectedLanguage
            repository.resetAllProgress()
            _hiddenMeaningLessonIds.value = emptySet()
            _readingFontScaleStep.value = 0
            _selectedReadingId.value = null
            _openedScenarioId.value = null
            _conversationCategory.value = "সব বিভাগ"
            _vocabCategory.value = "সব"
            startNewQuiz(lang)
            _xpToastMessage.value = "সব অগ্রগতি, XP এবং সংরক্ষিত ফ্ল্যাশকার্ড রিসেট করা হয়েছে।"
        }
    }
}
