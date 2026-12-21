package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.MainTab
import com.example.data.SpeechHelper
import com.example.data.StudyLanguage
import com.example.ui.components.AppBottomNavigationBar
import com.example.ui.components.AppNavigationRail
import com.example.ui.components.AppTopHeader
import com.example.ui.components.SettingsDialog
import com.example.ui.components.VoiceSettingsDialog
import com.example.ui.screens.AiTutorScreen
import com.example.ui.screens.ReadingScreen
import com.example.ui.screens.SpeakingScreen
import com.example.ui.screens.VocabularyScreen
import com.example.ui.theme.BhashaShikkhaTheme
import com.example.viewmodel.AiTutorViewModel
import com.example.viewmodel.LearningViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Configure Firebase App Check with launch intent before any UI or ViewModel creation.
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        setContent {
            val learningViewModel: LearningViewModel = viewModel()
            val progress by learningViewModel.userProgress.collectAsStateWithLifecycle()
            val isDarkTheme = progress.darkModeEnabled ?: isSystemInDarkTheme()
            BhashaShikkhaTheme(darkTheme = isDarkTheme) {
                BhashaShikkhaApp(
                    learningViewModel = learningViewModel,
                    isDarkTheme = isDarkTheme,
                    onToggleDarkTheme = learningViewModel::setDarkModeEnabled
                )
            }
        }
    }
}

@Composable
fun BhashaShikkhaApp(
    learningViewModel: LearningViewModel = viewModel(),
    aiTutorViewModel: AiTutorViewModel = viewModel(),
    isDarkTheme: Boolean = isSystemInDarkTheme(),
    onToggleDarkTheme: (Boolean) -> Unit = learningViewModel::setDarkModeEnabled
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val speechHelper = remember(context) { SpeechHelper(context) }

    DisposableEffect(speechHelper) {
        onDispose { speechHelper.shutdown() }
    }

    val progress by learningViewModel.userProgress.collectAsStateWithLifecycle()
    val currentTab by learningViewModel.currentTab.collectAsStateWithLifecycle()
    val difficultyFilter by learningViewModel.readingDifficultyFilter.collectAsStateWithLifecycle()
    val readingFontScaleStep by learningViewModel.readingFontScaleStep.collectAsStateWithLifecycle()
    val hiddenMeaningLessonIds by learningViewModel.hiddenMeaningLessonIds.collectAsStateWithLifecycle()
    val conversationCategory by learningViewModel.conversationCategory.collectAsStateWithLifecycle()
    val openedScenarioId by learningViewModel.openedScenarioId.collectAsStateWithLifecycle()
    val conversationMode by learningViewModel.conversationMode.collectAsStateWithLifecycle()
    val vocabMode by learningViewModel.vocabMode.collectAsStateWithLifecycle()
    val vocabCategory by learningViewModel.vocabCategory.collectAsStateWithLifecycle()
    val quizState by learningViewModel.quizState.collectAsStateWithLifecycle()
    val xpToast by learningViewModel.xpToastMessage.collectAsStateWithLifecycle()

    val speakingId by speechHelper.speakingId.collectAsStateWithLifecycle()
    val ttsNotice by speechHelper.ttsNotice.collectAsStateWithLifecycle()

    val aiUiState by aiTutorViewModel.uiState.collectAsStateWithLifecycle()
    val arabicMessages by aiTutorViewModel.arabicMessages.collectAsStateWithLifecycle()
    val englishMessages by aiTutorViewModel.englishMessages.collectAsStateWithLifecycle()
    val activeArabicTopic by aiTutorViewModel.activeArabicTopic.collectAsStateWithLifecycle()
    val activeEnglishTopic by aiTutorViewModel.activeEnglishTopic.collectAsStateWithLifecycle()
    val suggestedReplies by aiTutorViewModel.suggestedReplies.collectAsStateWithLifecycle()
    val isLoadingSuggestions by aiTutorViewModel.isLoadingSuggestions.collectAsStateWithLifecycle()
    val pendingAiTopic by learningViewModel.pendingAiTopic.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    var showSettingsDialog by remember { mutableStateOf(false) }
    var showVoiceSettingsDialog by remember { mutableStateOf(false) }

    LaunchedEffect(progress.voiceSettings) {
        speechHelper.updateVoiceSettings(progress.voiceSettings)
    }

    LaunchedEffect(xpToast) {
        xpToast?.let { msg ->
            snackbarHostState.showSnackbar(message = msg, duration = SnackbarDuration.Short)
            learningViewModel.clearXpToast()
        }
    }

    LaunchedEffect(ttsNotice) {
        ttsNotice?.let { msg ->
            snackbarHostState.showSnackbar(message = msg, duration = SnackbarDuration.Long)
            speechHelper.clearNotice()
        }
    }

    val language = progress.selectedLanguage
    val readingLessons = remember(language) { learningViewModel.readingLessonsFor(language) }
    val speakingScenarios = remember(language) { learningViewModel.speakingScenariosFor(language) }
    val vocabWords = remember(language) { learningViewModel.vocabularyFor(language) }
    val savedItemsForLang = remember(progress.savedVocabItems, language) {
        progress.savedVocabItems.filter { it.language == language }
    }
    val savedTextsForLang = remember(savedItemsForLang) {
        savedItemsForLang.map { it.targetText.trim().lowercase() }.toSet()
    }
    val activeMessages = if (language == StudyLanguage.ARABIC) arabicMessages else englishMessages
    val activeTopic = if (language == StudyLanguage.ARABIC) activeArabicTopic else activeEnglishTopic

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            if (useNavRail) {
                Row(modifier = Modifier.fillMaxSize()) {
                    AppNavigationRail(
                        currentTab = currentTab,
                        onTabSelected = {
                            speechHelper.stop()
                            learningViewModel.selectTab(it)
                        }
                    )
                    Scaffold(
                        snackbarHost = { SnackbarHost(snackbarHostState) },
                        containerColor = MaterialTheme.colorScheme.background,
                        modifier = Modifier.weight(1f)
                    ) { innerPadding ->
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(bottom = innerPadding.calculateBottomPadding()),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            AppTopHeader(
                                studentName = progress.studentName,
                                dailyXp = progress.dailyXp,
                                selectedLanguage = language,
                                onStudentNameChange = learningViewModel::updateStudentName,
                                onLanguageSelected = {
                                    speechHelper.stop()
                                    learningViewModel.selectLanguage(it)
                                },
                                onOpenSettings = { showSettingsDialog = true }
                            )
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .widthIn(max = 640.dp)
                                    .fillMaxWidth()
                            ) {
                                ActiveTabContent(
                                    currentTab = currentTab,
                                    language = language,
                                    studentName = progress.studentName,
                                    dailyXp = progress.dailyXp,
                                    readingLessons = readingLessons,
                                    completedReadingIds = progress.completedReadingIds,
                                    difficultyFilter = difficultyFilter,
                                    readingFontScaleStep = readingFontScaleStep,
                                    hiddenMeaningLessonIds = hiddenMeaningLessonIds,
                                    speakingScenarios = speakingScenarios,
                                    conversationCategory = conversationCategory,
                                    openedScenarioId = openedScenarioId,
                                    conversationMode = conversationMode,
                                    practicedLineIds = progress.practicedLineIds,
                                    completedDialogueIds = progress.completedDialogueIds,
                                    activeMessages = activeMessages,
                                    activeTopic = activeTopic,
                                    suggestedReplies = suggestedReplies,
                                    isLoadingSuggestions = isLoadingSuggestions,
                                    aiUiState = aiUiState,
                                    partnerGender = progress.aiPartnerGender,
                                    maleAttireStyle = progress.maleAttireStyle,
                                    femaleAttireStyle = progress.femaleAttireStyle,
                                    englishFemaleAttireStyle = progress.englishFemaleAttireStyle,
                                    partnerActivity = progress.partnerActivity,
                                    customAvatarPath = if (progress.aiPartnerGender == com.example.data.AiPartnerGender.MALE) {
                                        progress.maleAvatarPath
                                    } else {
                                        progress.femaleAvatarPath
                                    },
                                    voiceSettings = progress.voiceSettings,
                                    vocabMode = vocabMode,
                                    vocabWords = vocabWords,
                                    savedItems = savedItemsForLang,
                                    savedTexts = savedTextsForLang,
                                    vocabCategory = vocabCategory,
                                    masteredVocabIds = progress.masteredVocabIds,
                                    quizState = quizState,
                                    quizStats = progress.quizStats,
                                    speakingId = speakingId,
                                    pendingAiTopic = pendingAiTopic,
                                    learningViewModel = learningViewModel,
                                    aiTutorViewModel = aiTutorViewModel,
                                    speechHelper = speechHelper
                                )
                            }
                        }
                    }
                }
            } else {
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbarHostState) },
                    containerColor = MaterialTheme.colorScheme.background,
                    bottomBar = {
                        AppBottomNavigationBar(
                            currentTab = currentTab,
                            onTabSelected = {
                                speechHelper.stop()
                                learningViewModel.selectTab(it)
                            }
                        )
                    }
                ) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(bottom = innerPadding.calculateBottomPadding())
                    ) {
                        AppTopHeader(
                            studentName = progress.studentName,
                            dailyXp = progress.dailyXp,
                            selectedLanguage = language,
                            onStudentNameChange = learningViewModel::updateStudentName,
                            onLanguageSelected = {
                                speechHelper.stop()
                                learningViewModel.selectLanguage(it)
                            },
                            onOpenSettings = { showSettingsDialog = true }
                        )
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxWidth()
                        ) {
                            ActiveTabContent(
                                currentTab = currentTab,
                                language = language,
                                studentName = progress.studentName,
                                dailyXp = progress.dailyXp,
                                readingLessons = readingLessons,
                                completedReadingIds = progress.completedReadingIds,
                                difficultyFilter = difficultyFilter,
                                readingFontScaleStep = readingFontScaleStep,
                                hiddenMeaningLessonIds = hiddenMeaningLessonIds,
                                speakingScenarios = speakingScenarios,
                                conversationCategory = conversationCategory,
                                openedScenarioId = openedScenarioId,
                                conversationMode = conversationMode,
                                practicedLineIds = progress.practicedLineIds,
                                completedDialogueIds = progress.completedDialogueIds,
                                activeMessages = activeMessages,
                                activeTopic = activeTopic,
                                suggestedReplies = suggestedReplies,
                                isLoadingSuggestions = isLoadingSuggestions,
                                aiUiState = aiUiState,
                                partnerGender = progress.aiPartnerGender,
                                maleAttireStyle = progress.maleAttireStyle,
                                femaleAttireStyle = progress.femaleAttireStyle,
                                englishFemaleAttireStyle = progress.englishFemaleAttireStyle,
                                partnerActivity = progress.partnerActivity,
                                customAvatarPath = if (progress.aiPartnerGender == com.example.data.AiPartnerGender.MALE) {
                                    progress.maleAvatarPath
                                } else {
                                    progress.femaleAvatarPath
                                },
                                voiceSettings = progress.voiceSettings,
                                vocabMode = vocabMode,
                                vocabWords = vocabWords,
                                savedItems = savedItemsForLang,
                                savedTexts = savedTextsForLang,
                                vocabCategory = vocabCategory,
                                masteredVocabIds = progress.masteredVocabIds,
                                quizState = quizState,
                                quizStats = progress.quizStats,
                                speakingId = speakingId,
                                pendingAiTopic = pendingAiTopic,
                                learningViewModel = learningViewModel,
                                aiTutorViewModel = aiTutorViewModel,
                                speechHelper = speechHelper
                            )
                        }
                    }
                }
            }
        }
    }

    if (showSettingsDialog) {
        SettingsDialog(
            progress = progress,
            isDarkTheme = isDarkTheme,
            onToggleDarkTheme = onToggleDarkTheme,
            onUpdateStudentName = learningViewModel::updateStudentName,
            onOpenVoiceSettings = {
                showSettingsDialog = false
                showVoiceSettingsDialog = true
            },
            onResetProgress = {
                speechHelper.stop()
                aiTutorViewModel.clearChat(StudyLanguage.ARABIC)
                aiTutorViewModel.clearChat(StudyLanguage.ENGLISH)
                learningViewModel.resetAllProgress()
            },
            onDismiss = { showSettingsDialog = false }
        )
    }

    if (showVoiceSettingsDialog) {
        VoiceSettingsDialog(
            language = language,
            voiceSettings = progress.voiceSettings,
            initialFemaleTab = progress.aiPartnerGender.isFemaleVoice,
            speechHelper = speechHelper,
            onSaveProfile = learningViewModel::updateVoiceProfile,
            onResetAllVoices = learningViewModel::resetVoiceSettings,
            onDismiss = { showVoiceSettingsDialog = false }
        )
    }
}

@Composable
private fun ActiveTabContent(
    currentTab: MainTab,
    language: StudyLanguage,
    studentName: String,
    dailyXp: Int,
    readingLessons: List<com.example.data.ReadingLesson>,
    completedReadingIds: Set<String>,
    difficultyFilter: com.example.data.Difficulty?,
    readingFontScaleStep: Int,
    hiddenMeaningLessonIds: Set<String>,
    speakingScenarios: List<com.example.data.SpeakingScenario>,
    conversationCategory: String,
    openedScenarioId: String?,
    conversationMode: com.example.data.ConversationMode,
    practicedLineIds: Set<String>,
    completedDialogueIds: Set<String>,
    activeMessages: List<com.example.data.ChatMessage>,
    activeTopic: String?,
    suggestedReplies: List<com.example.data.SuggestedReply>,
    isLoadingSuggestions: Boolean,
    aiUiState: com.example.viewmodel.AiTutorUiState,
    partnerGender: com.example.data.AiPartnerGender,
    maleAttireStyle: com.example.data.MaleAttireStyle,
    femaleAttireStyle: com.example.data.FemaleAttireStyle,
    englishFemaleAttireStyle: com.example.data.EnglishFemaleAttireStyle,
    partnerActivity: com.example.data.PartnerActivity,
    customAvatarPath: String?,
    voiceSettings: com.example.data.VoiceSettings,
    vocabMode: com.example.data.VocabMode,
    vocabWords: List<com.example.data.VocabWord>,
    savedItems: List<com.example.data.SavedVocabItem>,
    savedTexts: Set<String>,
    vocabCategory: String,
    masteredVocabIds: Set<String>,
    quizState: com.example.viewmodel.QuizState,
    quizStats: com.example.data.QuizProgressStats,
    speakingId: String?,
    pendingAiTopic: com.example.data.PendingAiTopic?,
    learningViewModel: LearningViewModel,
    aiTutorViewModel: AiTutorViewModel,
    speechHelper: SpeechHelper
) {
    Crossfade(targetState = currentTab, label = "tab_crossfade") { tab ->
        when (tab) {
            MainTab.READING -> ReadingScreen(
                studentName = studentName,
                dailyXp = dailyXp,
                language = language,
                lessons = readingLessons,
                completedIds = completedReadingIds,
                savedTexts = savedTexts,
                difficultyFilter = difficultyFilter,
                fontScaleStep = readingFontScaleStep,
                hiddenMeaningLessonIds = hiddenMeaningLessonIds,
                speakingId = speakingId,
                onSelectDifficulty = learningViewModel::setReadingDifficulty,
                onIncreaseFontSize = learningViewModel::increaseReadingFontSize,
                onDecreaseFontSize = learningViewModel::decreaseReadingFontSize,
                onToggleLessonMeaning = learningViewModel::toggleLessonMeaningVisibility,
                onToggleSaveItem = { text, pron, meaning, isSentence ->
                    learningViewModel.toggleSaveVocabItem(
                        language = language,
                        targetText = text,
                        pronunciationBn = pron,
                        meaningBn = meaning,
                        sourceBn = "পড়া",
                        isSentence = isSentence
                    )
                },
                onSpeak = { text, id, slow ->
                    speechHelper.speak(
                        text = text,
                        language = language,
                        itemId = id,
                        slow = slow,
                        isTeacherVoice = false,
                        isFemaleVoice = false
                    )
                },
                onStopSpeaking = speechHelper::stop,
                onCompleteLesson = learningViewModel::completeReadingLesson,
                onDiscussTopic = { topicTitleBn, openingPrompt ->
                    speechHelper.stop()
                    learningViewModel.requestAiTopicDiscussion(
                        topicTitleBn = topicTitleBn,
                        openingPrompt = openingPrompt,
                        autoStartLiveCall = true
                    )
                }
            )

            MainTab.SPEAKING -> SpeakingScreen(
                studentName = studentName,
                dailyXp = dailyXp,
                language = language,
                scenarios = speakingScenarios,
                selectedCategory = conversationCategory,
                openedScenarioId = openedScenarioId,
                activeMode = conversationMode,
                practicedLineIds = practicedLineIds,
                completedDialogueIds = completedDialogueIds,
                speakingId = speakingId,
                speechHelper = speechHelper,
                onSelectCategory = learningViewModel::setConversationCategory,
                onOpenScenario = learningViewModel::openConversation,
                onModeChange = learningViewModel::setConversationMode,
                onMarkPracticed = learningViewModel::markSpeakingLinePracticed,
                onCompleteDialogue = learningViewModel::markDialogueCompleted,
                onOpenAiChat = {
                    speechHelper.stop()
                    learningViewModel.selectTab(MainTab.AI_CHAT)
                }
            )

            MainTab.AI_CHAT -> AiTutorScreen(
                studentName = studentName,
                language = language,
                partnerGender = partnerGender,
                maleAttireStyle = maleAttireStyle,
                femaleAttireStyle = femaleAttireStyle,
                englishFemaleAttireStyle = englishFemaleAttireStyle,
                partnerActivity = partnerActivity,
                customAvatarPath = customAvatarPath,
                activeTopic = activeTopic,
                messages = activeMessages,
                savedTexts = savedTexts,
                uiState = aiUiState,
                suggestedReplies = suggestedReplies,
                isLoadingSuggestions = isLoadingSuggestions,
                speakingId = speakingId,
                speechHelper = speechHelper,
                voiceSettings = voiceSettings,
                onSaveVoiceProfile = learningViewModel::updateVoiceProfile,
                onResetVoiceSettings = learningViewModel::resetVoiceSettings,
                onSelectPartner = learningViewModel::setAiPartnerGender,
                onSelectMaleAttire = learningViewModel::setMaleAttireStyle,
                onSelectFemaleAttire = learningViewModel::setFemaleAttireStyle,
                onSelectEnglishFemaleAttire = learningViewModel::setEnglishFemaleAttireStyle,
                onSelectActivity = learningViewModel::setPartnerActivity,
                onUploadPhoto = { uri -> learningViewModel.saveCustomAvatar(partnerGender, uri) },
                onResetPhoto = { learningViewModel.clearCustomAvatar(partnerGender) },
                onStartActivityStarter = { activity, callbacks ->
                    val personaHint = buildPartnerPersonaHint(partnerGender, language)
                    val opening = personaHint + if (language == StudyLanguage.ARABIC) activity.starterPromptAr else activity.starterPromptEn
                    aiTutorViewModel.startScenario(
                        topicTitleBn = activity.starterTopicBn,
                        openingPrompt = opening,
                        language = language,
                        studentName = studentName,
                        callbacks = callbacks
                    )
                },
                onStartScenario = { scenario, callbacks ->
                    val personaHint = buildPartnerPersonaHint(partnerGender, language)
                    val opening = personaHint + if (language == StudyLanguage.ARABIC) scenario.openingPromptAr else scenario.openingPromptEn
                    aiTutorViewModel.startScenario(
                        topicTitleBn = scenario.titleBn,
                        openingPrompt = opening,
                        language = language,
                        studentName = studentName,
                        callbacks = callbacks
                    )
                },
                onStartCustomTopic = { topic, callbacks ->
                    val personaHint = buildPartnerPersonaHint(partnerGender, language)
                    aiTutorViewModel.startScenario(
                        topicTitleBn = topic,
                        openingPrompt = "${personaHint}এই বিষয়টি নিয়ে আমার সাথে ${language.bengaliLabel} ভাষায় সহজ ও প্রাণবন্ত কথোপকথন শুরু করো।",
                        language = language,
                        studentName = studentName,
                        callbacks = callbacks
                    )
                },
                onStartTopicDiscussion = { topicTitleBn, openingPrompt, callbacks ->
                    val personaHint = buildPartnerPersonaHint(partnerGender, language)
                    aiTutorViewModel.startScenario(
                        topicTitleBn = topicTitleBn,
                        openingPrompt = personaHint + openingPrompt,
                        language = language,
                        studentName = studentName,
                        callbacks = callbacks
                    )
                },
                pendingAiTopic = pendingAiTopic,
                onConsumePendingAiTopic = learningViewModel::clearPendingAiTopic,
                onSendMessage = { msg, callbacks ->
                    aiTutorViewModel.sendMessage(
                        rawMessage = msg,
                        language = language,
                        studentName = studentName,
                        onSuccessXp = learningViewModel::awardTutorChatXp,
                        callbacks = callbacks
                    )
                },
                onToggleSaveItem = { text, pron, meaning, isSentence ->
                    learningViewModel.toggleSaveVocabItem(
                        language = language,
                        targetText = text,
                        pronunciationBn = pron,
                        meaningBn = meaning,
                        sourceBn = "AI চ্যাট",
                        isSentence = isSentence
                    )
                },
                onRequestSuggestions = { aiTutorViewModel.requestSuggestedReplies(language) },
                onDismissSuggestions = aiTutorViewModel::dismissSuggestions,
                onClearChat = { aiTutorViewModel.clearChat(language) },
                onDismissError = aiTutorViewModel::dismissError
            )

            MainTab.VOCABULARY -> VocabularyScreen(
                language = language,
                mode = vocabMode,
                words = vocabWords,
                savedItems = savedItems,
                selectedCategory = vocabCategory,
                masteredIds = masteredVocabIds,
                quizState = quizState,
                quizStats = quizStats,
                speakingId = speakingId,
                onModeChange = learningViewModel::setVocabMode,
                onCategoryChange = learningViewModel::setVocabCategory,
                onMarkMastered = learningViewModel::markVocabMastered,
                onRemoveSavedItem = learningViewModel::removeSavedVocabItem,
                onStartNewQuiz = { learningViewModel.startNewQuiz(language) },
                onSelectQuizOption = learningViewModel::selectQuizOption,
                onNextQuizQuestion = learningViewModel::nextQuizQuestion,
                onSpeak = { text, id, slow -> speechHelper.speak(text, language, id, slow) },
                onStopSpeaking = speechHelper::stop
            )
        }
    }
}

private fun buildPartnerPersonaHint(
    partnerGender: com.example.data.AiPartnerGender,
    language: StudyLanguage
): String {
    val name = partnerGender.partnerDisplayNameBn(language)
    return when {
        partnerGender.isFemaleVoice && language == StudyLanguage.ARABIC ->
            "তুমি আমার AI পার্টনার $name (১৯ বছরের ভদ্র, মার্জিত ও আন্তরিক সৌদি তরুণী / سعودية)। আরবিতে সবসময় স্ত্রীবাচক ক্রিয়া ও বিশেষণ ব্যবহার করো এবং শুরুতে আন্তরিকভাবে 'أهلاً وسهلاً، السلام عليكم' বলো। "
        partnerGender.isFemaleVoice && language == StudyLanguage.ENGLISH ->
            "You are my AI conversation partner $name (a polite, warm, friendly 19-year-old American young woman). Speak natural everyday American English and MUST begin warmly with: \"Hi there! Ready to practice English together?\" "
        else ->
            "তুমি আমার AI পার্টনার $name (২২ বছরের স্মার্ট, ভদ্র, উৎসাহদায়ক ও বন্ধুভাবাপন্ন আধুনিক তরুণ, প্রথাগত আলেম নও; আরবিতে পুংবাচক ও আধুনিক কথ্যভাষা ব্যবহার করো)। শুরুতে আন্তরিকভাবে 'আসসালামু আলাইকুম' (السَّلَامُ عَلَيْكُمْ / Assalamu Alaikum) বলো। "
    }
}

