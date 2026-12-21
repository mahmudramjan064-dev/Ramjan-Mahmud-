package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.automirrored.rounded.VolumeOff
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.Chat
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.data.AiChatMode
import com.example.data.AiPartnerGender
import com.example.data.ChatMessage
import com.example.data.ChatRole
import com.example.data.EnglishFemaleAttireStyle
import com.example.data.FemaleAttireStyle
import com.example.data.LiveChatScenario
import com.example.data.MIC_PERMISSION_DENIED_BN
import com.example.data.MaleAttireStyle
import com.example.data.PartnerActivity
import com.example.data.PendingAiTopic
import com.example.data.SPEECH_UNSUPPORTED_BN
import com.example.data.SpeechHelper
import com.example.data.StudyLanguage
import com.example.data.SuggestedReply
import com.example.data.VoiceProfile
import com.example.data.VoiceSettings
import com.example.data.speechRecognitionErrorMessageBn
import com.example.ui.components.BengaliText
import com.example.ui.components.TargetLanguageText
import com.example.ui.components.VoiceSettingsDialog
import com.example.ui.theme.NotoSansBengaliFamily
import com.example.viewmodel.AiTutorUiState
import com.example.viewmodel.TutorStreamCallbacks
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun AiTutorScreen(
    studentName: String,
    language: StudyLanguage,
    partnerGender: AiPartnerGender,
    maleAttireStyle: MaleAttireStyle,
    femaleAttireStyle: FemaleAttireStyle,
    englishFemaleAttireStyle: EnglishFemaleAttireStyle,
    partnerActivity: PartnerActivity,
    customAvatarPath: String?,
    activeTopic: String?,
    messages: List<ChatMessage>,
    savedTexts: Set<String>,
    uiState: AiTutorUiState,
    suggestedReplies: List<SuggestedReply>,
    isLoadingSuggestions: Boolean,
    speakingId: String?,
    speechHelper: SpeechHelper,
    voiceSettings: VoiceSettings,
    onSaveVoiceProfile: (isFemale: Boolean, profile: VoiceProfile) -> Unit,
    onResetVoiceSettings: () -> Unit,
    onSelectPartner: (AiPartnerGender) -> Unit,
    onSelectMaleAttire: (MaleAttireStyle) -> Unit,
    onSelectFemaleAttire: (FemaleAttireStyle) -> Unit,
    onSelectEnglishFemaleAttire: (EnglishFemaleAttireStyle) -> Unit,
    onSelectActivity: (PartnerActivity) -> Unit,
    onUploadPhoto: (Uri) -> Unit,
    onResetPhoto: () -> Unit,
    onStartActivityStarter: (PartnerActivity, callbacks: TutorStreamCallbacks) -> Unit,
    onStartScenario: (LiveChatScenario, callbacks: TutorStreamCallbacks) -> Unit,
    onStartCustomTopic: (String, callbacks: TutorStreamCallbacks) -> Unit,
    onStartTopicDiscussion: (topicTitleBn: String, openingPrompt: String, callbacks: TutorStreamCallbacks) -> Unit = { title, _, cb -> onStartCustomTopic(title, cb) },
    pendingAiTopic: PendingAiTopic? = null,
    onConsumePendingAiTopic: () -> Unit = {},
    onSendMessage: (String, callbacks: TutorStreamCallbacks) -> Unit,
    onToggleSaveItem: (targetText: String, pronunciationBn: String, meaningBn: String, isSentence: Boolean) -> Unit,
    onRequestSuggestions: () -> Unit,
    onDismissSuggestions: () -> Unit,
    onClearChat: () -> Unit,
    onDismissError: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var inputText by remember { mutableStateOf("") }
    var chatMode by remember { mutableStateOf(AiChatMode.TEXT_CHAT) }
    var isVoiceCallActive by remember { mutableStateOf(false) }
    var isMuted by remember { mutableStateOf(false) }
    var callDurationSeconds by remember { mutableStateOf(0) }
    var showVoiceSettingsDialog by remember { mutableStateOf(false) }
    var autoSpeakEnabled by remember { mutableStateOf(true) }
    var isListeningMic by remember { mutableStateOf(false) }
    var micNotice by remember { mutableStateOf<String?>(null) }
    var pendingMicAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    var autoSpeakJob by remember { mutableStateOf<Job?>(null) }
    var consecutiveNoMatch by remember { mutableStateOf(0) }

    val speechRecognizer = remember(context) {
        if (SpeechRecognizer.isRecognitionAvailable(context)) {
            try {
                SpeechRecognizer.createSpeechRecognizer(context)
            } catch (_: Exception) {
                null
            }
        } else {
            null
        }
    }

    fun stopMicOnly() {
        try {
            speechRecognizer?.cancel()
        } catch (_: Exception) {
        }
        isListeningMic = false
    }

    fun endVoiceCall() {
        isVoiceCallActive = false
        chatMode = AiChatMode.TEXT_CHAT
        isMuted = false
        callDurationSeconds = 0
        consecutiveNoMatch = 0
        autoSpeakJob?.cancel()
        autoSpeakJob = null
        stopMicOnly()
        speechHelper.stop()
    }

    val isInCallOverlay = chatMode != AiChatMode.TEXT_CHAT

    LaunchedEffect(isInCallOverlay) {
        if (isInCallOverlay) {
            while (true) {
                delay(1_000L)
                callDurationSeconds += 1
            }
        } else {
            callDurationSeconds = 0
        }
    }

    DisposableEffect(speechRecognizer) {
        onDispose {
            endVoiceCall()
            try {
                speechRecognizer?.destroy()
            } catch (_: Exception) {
            }
        }
    }

    DisposableEffect(language) {
        onDispose {
            endVoiceCall()
        }
    }

    LaunchedEffect(messages.size, messages.lastOrNull()?.text?.length) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    lateinit var startMicListening: () -> Unit

    val latestAutoSpeak by rememberUpdatedState(autoSpeakEnabled)
    val latestVoiceCall by rememberUpdatedState(isVoiceCallActive || isInCallOverlay)
    val latestIsMuted by rememberUpdatedState(isMuted)
    val latestIsFemaleVoice by rememberUpdatedState(partnerGender.isFemaleVoice)

    val streamCallbacks = TutorStreamCallbacks(
        onSentenceReady = { itemId, sentence, isFirstSentence ->
            if (latestAutoSpeak || latestVoiceCall) {
                speechHelper.speakQueued(
                    text = sentence,
                    language = language,
                    itemId = itemId,
                    isFirstChunk = isFirstSentence,
                    slow = false,
                    isTeacherVoice = true,
                    isFemaleVoice = latestIsFemaleVoice
                )
            }
        },
        onReplyComplete = { itemId, spokenAnySentence, finalMessage ->
            if (latestAutoSpeak || latestVoiceCall) {
                autoSpeakJob?.cancel()
                autoSpeakJob = scope.launch {
                    if (!spokenAnySentence) {
                        speechHelper.speakAndAwait(
                            text = finalMessage.text,
                            language = language,
                            itemId = itemId,
                            slow = false,
                            isTeacherVoice = true,
                            isFemaleVoice = latestIsFemaleVoice
                        )
                    } else if (latestVoiceCall) {
                        speechHelper.awaitSpeakingFinished(itemId)
                    }
                    if (latestVoiceCall && !latestIsMuted) {
                        delay(420L)
                        val hasMicPermission = ContextCompat.checkSelfPermission(
                            context,
                            Manifest.permission.RECORD_AUDIO
                        ) == PackageManager.PERMISSION_GRANTED
                        if (latestVoiceCall && !latestIsMuted && hasMicPermission) {
                            startMicListening()
                        }
                    }
                }
            }
        }
    )

    startMicListening = {
        if (speechRecognizer == null) {
            micNotice = SPEECH_UNSUPPORTED_BN
            isVoiceCallActive = false
        } else {
            speechHelper.stop()
            micNotice = null
            isListeningMic = true
            speechRecognizer.setRecognitionListener(object : RecognitionListener {
                override fun onReadyForSpeech(params: Bundle?) = Unit
                override fun onBeginningOfSpeech() = Unit
                override fun onRmsChanged(rmsdB: Float) = Unit
                override fun onBufferReceived(buffer: ByteArray?) = Unit
                override fun onEndOfSpeech() {
                    isListeningMic = false
                }

                override fun onError(error: Int) {
                    isListeningMic = false
                    val isSilentPause = error == SpeechRecognizer.ERROR_NO_MATCH ||
                        error == SpeechRecognizer.ERROR_SPEECH_TIMEOUT
                    val handsFreeActive = (isVoiceCallActive || chatMode != AiChatMode.TEXT_CHAT) && !isMuted
                    if (handsFreeActive && isSilentPause) {
                        if (consecutiveNoMatch < 2) {
                            consecutiveNoMatch += 1
                            micNotice = null
                            scope.launch {
                                delay(650L)
                                if ((isVoiceCallActive || chatMode != AiChatMode.TEXT_CHAT) && !isMuted) {
                                    startMicListening()
                                }
                            }
                        } else {
                            consecutiveNoMatch = 0
                            if (chatMode == AiChatMode.TEXT_CHAT) {
                                isVoiceCallActive = false
                            }
                            micNotice = "কোনো কথা শোনা যায়নি। আবার কথা বলতে 'বলুন' বা মাইকে ট্যাপ করুন।"
                        }
                    } else {
                        consecutiveNoMatch = 0
                        if (chatMode == AiChatMode.TEXT_CHAT) {
                            isVoiceCallActive = false
                        }
                        micNotice = speechRecognitionErrorMessageBn(error)
                    }
                }

                override fun onResults(results: Bundle?) {
                    isListeningMic = false
                    val spoken = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                        ?.firstOrNull().orEmpty().trim()
                    val handsFreeActive = (isVoiceCallActive || chatMode != AiChatMode.TEXT_CHAT) && !isMuted
                    if (spoken.isNotBlank()) {
                        consecutiveNoMatch = 0
                        onSendMessage(spoken, streamCallbacks)
                    } else if (handsFreeActive && consecutiveNoMatch < 2) {
                        consecutiveNoMatch += 1
                        scope.launch {
                            delay(550L)
                            if ((isVoiceCallActive || chatMode != AiChatMode.TEXT_CHAT) && !isMuted) {
                                startMicListening()
                            }
                        }
                    } else if (handsFreeActive) {
                        consecutiveNoMatch = 0
                        if (chatMode == AiChatMode.TEXT_CHAT) {
                            isVoiceCallActive = false
                        }
                        micNotice = "কোনো কথা শনাক্ত হয়নি। আবার কথা বলতে 'বলুন' বা মাইকে ট্যাপ করুন।"
                    }
                }

                override fun onPartialResults(partialResults: Bundle?) = Unit
                override fun onEvent(eventType: Int, params: Bundle?) = Unit
            })

            val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE, language.ttsLocaleTag)
                putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, language.ttsLocaleTag)
                putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
            }
            try {
                speechRecognizer.startListening(intent)
            } catch (_: Exception) {
                isListeningMic = false
                isVoiceCallActive = false
                micNotice = "মাইক্রোফোন চালু করা যায়নি।"
            }
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val action = pendingMicAction
        pendingMicAction = null
        if (granted) {
            action?.invoke()
        } else {
            isVoiceCallActive = false
            micNotice = MIC_PERMISSION_DENIED_BN
        }
    }

    fun ensureMicPermission(action: () -> Unit) {
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) action()
        else {
            pendingMicAction = action
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    fun startHandsFreeCall(targetMode: AiChatMode = chatMode) {
        ensureMicPermission {
            isVoiceCallActive = true
            isMuted = false
            chatMode = targetMode
            if (messages.isEmpty()) {
                onStartActivityStarter(partnerActivity, streamCallbacks)
            } else {
                startMicListening()
            }
        }
    }

    fun switchCallMode(newMode: AiChatMode) {
        when (newMode) {
            AiChatMode.TEXT_CHAT -> {
                chatMode = AiChatMode.TEXT_CHAT
                isVoiceCallActive = false
                isMuted = false
                stopMicOnly()
                speechHelper.stop()
            }
            AiChatMode.AUDIO_CALL, AiChatMode.VIDEO_CALL -> {
                if (chatMode == AiChatMode.TEXT_CHAT) {
                    callDurationSeconds = 0
                    startHandsFreeCall(newMode)
                } else {
                    // Seamless switch Audio <-> Video keeping active call timer & session!
                    chatMode = newMode
                }
            }
        }
    }

    fun toggleMute() {
        val nextMuted = !isMuted
        isMuted = nextMuted
        if (nextMuted) {
            stopMicOnly()
        } else if (chatMode != AiChatMode.TEXT_CHAT && speakingId == null && uiState != AiTutorUiState.Loading) {
            startMicListening()
        }
    }

    val isBusy = uiState == AiTutorUiState.Loading
    val bannerError = (uiState as? AiTutorUiState.Error)?.message ?: micNotice

    LaunchedEffect(pendingAiTopic) {
        val topic = pendingAiTopic ?: return@LaunchedEffect
        onConsumePendingAiTopic()
        if (topic.autoStartLiveCall) {
            callDurationSeconds = 0
            isVoiceCallActive = true
            isMuted = false
            chatMode = AiChatMode.VIDEO_CALL
        }
        onStartTopicDiscussion(topic.topicTitleBn, topic.openingPrompt, streamCallbacks)
    }

    // Voice Settings Dialog (accessible from Audio/Video Call screens)
    if (showVoiceSettingsDialog) {
        VoiceSettingsDialog(
            language = language,
            voiceSettings = voiceSettings,
            initialFemaleTab = partnerGender.isFemaleVoice,
            speechHelper = speechHelper,
            onSaveProfile = onSaveVoiceProfile,
            onResetAllVoices = onResetVoiceSettings,
            onDismiss = { showVoiceSettingsDialog = false }
        )
    }

    // Audio Call Overlay Mode
    if (chatMode == AiChatMode.AUDIO_CALL) {
        BackHandler {
            endVoiceCall()
        }
        AiAudioCallView(
            language = language,
            partnerGender = partnerGender,
            maleAttireStyle = maleAttireStyle,
            femaleAttireStyle = femaleAttireStyle,
            englishFemaleAttireStyle = englishFemaleAttireStyle,
            customAvatarPath = customAvatarPath,
            callDurationSeconds = callDurationSeconds,
            isSpeaking = speakingId != null,
            isListening = isListeningMic,
            isBusy = isBusy,
            isMuted = isMuted,
            latestSubtitleMessage = messages.lastOrNull(),
            errorNotice = bannerError,
            onToggleMute = ::toggleMute,
            onSwitchToVideo = { switchCallMode(AiChatMode.VIDEO_CALL) },
            onOpenVoiceSettings = { showVoiceSettingsDialog = true },
            onManualListen = { ensureMicPermission { isMuted = false; startMicListening() } },
            onEndCall = ::endVoiceCall,
            modifier = modifier
        )
        return
    }

    // Video Call Overlay Mode
    if (chatMode == AiChatMode.VIDEO_CALL) {
        BackHandler {
            endVoiceCall()
        }
        AiVideoCallView(
            language = language,
            partnerGender = partnerGender,
            maleAttireStyle = maleAttireStyle,
            femaleAttireStyle = femaleAttireStyle,
            englishFemaleAttireStyle = englishFemaleAttireStyle,
            partnerActivity = partnerActivity,
            customAvatarPath = customAvatarPath,
            callDurationSeconds = callDurationSeconds,
            isSpeaking = speakingId != null,
            isListening = isListeningMic,
            isBusy = isBusy,
            isMuted = isMuted,
            latestSubtitleMessage = messages.lastOrNull(),
            errorNotice = bannerError,
            onSelectPartner = onSelectPartner,
            onSelectMaleAttire = onSelectMaleAttire,
            onSelectFemaleAttire = onSelectFemaleAttire,
            onSelectEnglishFemaleAttire = onSelectEnglishFemaleAttire,
            onSelectActivity = onSelectActivity,
            onUploadPhoto = onUploadPhoto,
            onResetPhoto = onResetPhoto,
            onToggleMute = ::toggleMute,
            onSwitchToAudio = { switchCallMode(AiChatMode.AUDIO_CALL) },
            onOpenVoiceSettings = { showVoiceSettingsDialog = true },
            onManualListen = { ensureMicPermission { isMuted = false; startMicListening() } },
            onEndCall = ::endVoiceCall,
            modifier = modifier
        )
        return
    }

    val showLobby = messages.isEmpty() && activeTopic == null && !isBusy && !isVoiceCallActive

    if (showLobby) {
        Column(modifier = modifier.fillMaxSize()) {
            DualCallModeBar(
                activeMode = chatMode,
                onSelectMode = ::switchCallMode,
                onOpenVoiceSettings = { showVoiceSettingsDialog = true }
            )
            AiChatLobby(
                studentName = studentName,
                language = language,
                partnerGender = partnerGender,
                maleAttireStyle = maleAttireStyle,
                femaleAttireStyle = femaleAttireStyle,
                englishFemaleAttireStyle = englishFemaleAttireStyle,
                partnerActivity = partnerActivity,
                customAvatarPath = customAvatarPath,
                isSpeaking = speakingId != null,
                micNotice = micNotice,
                onDismissMicNotice = { micNotice = null },
                onSelectPartner = onSelectPartner,
                onSelectMaleAttire = onSelectMaleAttire,
                onSelectFemaleAttire = onSelectFemaleAttire,
                onSelectEnglishFemaleAttire = onSelectEnglishFemaleAttire,
                onSelectActivity = onSelectActivity,
                onUploadPhoto = onUploadPhoto,
                onResetPhoto = onResetPhoto,
                onStartActivityStarter = { activity ->
                    onStartActivityStarter(activity, streamCallbacks)
                },
                onStartFreeVoiceCall = { switchCallMode(AiChatMode.AUDIO_CALL) },
                onStartCustomTopic = { topic ->
                    onStartCustomTopic(topic, streamCallbacks)
                },
                onSelectScenario = { scenario ->
                    onStartScenario(scenario, streamCallbacks)
                },
                modifier = Modifier.weight(1f)
            )
        }
        return
    }

    BackHandler {
        endVoiceCall()
        onClearChat()
    }

    fun submitTypedText() {
        val text = inputText.trim()
        if (text.isNotEmpty() && !isBusy) {
            inputText = ""
            onSendMessage(text, streamCallbacks)
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
    ) {
        // Dual Call Mode Bar (Text Chat / Audio Call / Video Call)
        DualCallModeBar(
            activeMode = chatMode,
            onSelectMode = ::switchCallMode,
            onOpenVoiceSettings = { showVoiceSettingsDialog = true }
        )
        // Active Live Call / Topic Header Bar
        Surface(
            color = if (isVoiceCallActive) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.surfaceContainerLow,
            tonalElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                IconButton(
                    onClick = {
                        endVoiceCall()
                        onClearChat()
                    },
                    modifier = Modifier.testTag("ai_back_to_lobby")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "বিষয় তালিকায় ফিরুন",
                        tint = if (isVoiceCallActive) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.primary
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    BengaliText(
                        text = activeTopic ?: "মুক্ত কথোপকথন",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isVoiceCallActive) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val livePhase = when {
                        isListeningMic -> "আপনার কথা শুনছি..."
                        isBusy -> "${partnerGender.partnerDisplayNameBn(language)} উত্তর তৈরি করছেন..."
                        speakingId != null -> "${partnerGender.partnerDisplayNameBn(language)} কথা বলছেন..."
                        isVoiceCallActive -> "লাইভ ভয়েস কল চালু"
                        else -> "${language.bengaliLabel} চ্যাট চালু"
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (isVoiceCallActive || isListeningMic || speakingId != null) {
                            Icon(
                                imageVector = Icons.Rounded.GraphicEq,
                                contentDescription = null,
                                tint = if (isVoiceCallActive) MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        BengaliText(
                            text = livePhase,
                            fontSize = 11.5.sp,
                            color = if (isVoiceCallActive) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.9f)
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                // Auto-speak toggle button (default ON so every reply is read aloud automatically)
                IconButton(
                    onClick = {
                        autoSpeakEnabled = !autoSpeakEnabled
                        if (!autoSpeakEnabled && !isVoiceCallActive) {
                            autoSpeakJob?.cancel()
                            speechHelper.stop()
                        }
                    },
                    modifier = Modifier.testTag("ai_autospeak_toggle")
                ) {
                    Icon(
                        imageVector = if (autoSpeakEnabled || isVoiceCallActive) Icons.AutoMirrored.Rounded.VolumeUp
                        else Icons.AutoMirrored.Rounded.VolumeOff,
                        contentDescription = if (autoSpeakEnabled) "অটো-স্পিক বন্ধ করুন" else "অটো-স্পিক চালু করুন",
                        tint = if (isVoiceCallActive) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(20.dp)
                    )
                }

                // Hands-Free Voice Call toggle button
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = if (isVoiceCallActive) MaterialTheme.colorScheme.tertiary
                    else MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .clickable {
                            if (isVoiceCallActive) endVoiceCall()
                            else startHandsFreeCall()
                        }
                        .testTag("toggle_voice_call_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = if (isVoiceCallActive) Icons.Rounded.CallEnd else Icons.Rounded.Call,
                            contentDescription = null,
                            tint = if (isVoiceCallActive) MaterialTheme.colorScheme.onTertiary
                            else MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(18.dp)
                        )
                        BengaliText(
                            text = if (isVoiceCallActive) "কল শেষ" else "লাইভ কল",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (isVoiceCallActive) MaterialTheme.colorScheme.onTertiary
                            else MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }

        // Error or Mic Notice Banner
        AnimatedVisibility(visible = bannerError != null) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.tertiaryContainer,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 6.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.ErrorOutline,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.size(18.dp)
                    )
                    BengaliText(
                        text = bannerError.orEmpty(),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onTertiaryContainer,
                        modifier = Modifier.weight(1f)
                    )
                    IconButton(onClick = {
                        micNotice = null
                        onDismissError()
                    }) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = "বন্ধ করুন",
                            tint = MaterialTheme.colorScheme.onTertiaryContainer,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        // Compact Interactive AI Video Call Partner Frame in Active Chat
        AiPartnerVideoCard(
            language = language,
            partnerGender = partnerGender,
            maleAttireStyle = maleAttireStyle,
            femaleAttireStyle = femaleAttireStyle,
            englishFemaleAttireStyle = englishFemaleAttireStyle,
            partnerActivity = partnerActivity,
            customAvatarPath = customAvatarPath,
            isSpeaking = speakingId != null,
            isListening = isListeningMic,
            isLiveCall = isVoiceCallActive,
            compactMode = true,
            onSelectPartner = onSelectPartner,
            onSelectMaleAttire = onSelectMaleAttire,
            onSelectFemaleAttire = onSelectFemaleAttire,
            onSelectEnglishFemaleAttire = onSelectEnglishFemaleAttire,
            onSelectActivity = onSelectActivity,
            onUploadPhoto = onUploadPhoto,
            onResetPhoto = onResetPhoto,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
        )

        // Messages transcript
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                val isSaved = msg.text.trim().lowercase() in savedTexts
                LiveChatBubble(
                    message = msg,
                    language = language,
                    isSaved = isSaved,
                    isSpeaking = speakingId == msg.id,
                    onToggleSave = {
                        onToggleSaveItem(
                            msg.text,
                            msg.pronunciationBn,
                            msg.translationBn,
                            msg.text.trim().contains(" ")
                        )
                    },
                    onListen = {
                        if (speakingId == msg.id) speechHelper.stop()
                        else speechHelper.speak(
                            text = msg.text,
                            language = language,
                            itemId = msg.id,
                            slow = false,
                            isTeacherVoice = true,
                            isFemaleVoice = partnerGender.isFemaleVoice
                        )
                    }
                )
            }
            if (isBusy && messages.lastOrNull()?.role != ChatRole.ASSISTANT) {
                item {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.padding(vertical = 6.dp)
                    ) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.primary
                        )
                        BengaliText(
                            text = "AI পার্টনার উত্তর তৈরি করছে...",
                            fontSize = 12.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Smart Helper: 3 Suggested Reply Cards
        AnimatedVisibility(visible = suggestedReplies.isNotEmpty()) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(16.dp)
                            )
                            BengaliText(
                                text = "প্রস্তাবিত উত্তর (যেকোনোটি ট্যাপ করে পাঠান)",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                        }
                        IconButton(onClick = onDismissSuggestions) {
                            Icon(
                                imageVector = Icons.Rounded.Close,
                                contentDescription = "বন্ধ করুন",
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }

                    suggestedReplies.forEachIndexed { idx, suggestion ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surfaceContainerLowest,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    onSendMessage(suggestion.targetText, streamCallbacks)
                                }
                                .testTag("suggested_reply_$idx")
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalArrangement = Arrangement.spacedBy(2.dp)
                            ) {
                                TargetLanguageText(
                                    text = suggestion.targetText,
                                    language = language,
                                    arabicFontSize = 20.sp,
                                    arabicLineHeight = 38.sp,
                                    englishFontSize = 14.sp,
                                    englishLineHeight = 20.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                if (suggestion.pronunciationBn.isNotBlank()) {
                                    BengaliText(
                                        text = suggestion.pronunciationBn,
                                        fontSize = 11.5.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                BengaliText(
                                    text = "অর্থ: ${suggestion.meaningBn}",
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }
            }
        }

        // Bottom Helper + Input Composer
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            shadowElevation = 3.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                OutlinedButton(
                    onClick = onRequestSuggestions,
                    enabled = !isLoadingSuggestions && !isBusy,
                    shape = RoundedCornerShape(50.dp),
                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("suggest_reply_button")
                ) {
                    if (isLoadingSuggestions) {
                        CircularProgressIndicator(modifier = Modifier.size(15.dp), strokeWidth = 2.dp)
                    } else {
                        Icon(
                            imageVector = Icons.Rounded.Lightbulb,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(17.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    BengaliText(
                        text = if (isLoadingSuggestions) "পরামর্শ তৈরি হচ্ছে..."
                        else "কী বলব বুঝতে পারছি না (Suggest Reply)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Quick Mic Button
                    Surface(
                        shape = CircleShape,
                        color = if (isListeningMic) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.secondaryContainer,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable(enabled = !isBusy) {
                                if (isListeningMic) stopMicOnly()
                                else ensureMicPermission { startMicListening() }
                            }
                            .testTag("ai_mic_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isListeningMic) Icons.Rounded.Stop else Icons.Rounded.Mic,
                                contentDescription = "কথা বলুন",
                                tint = if (isListeningMic) MaterialTheme.colorScheme.onTertiary
                                else MaterialTheme.colorScheme.onSecondaryContainer,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = {
                            BengaliText(
                                text = "${language.bengaliLabel} উত্তর লিখুন বা মাইকে বলুন...",
                                fontSize = 13.5.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                        },
                        textStyle = TextStyle(
                            fontFamily = NotoSansBengaliFamily,
                            fontSize = 14.5.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        ),
                        maxLines = 3,
                        shape = RoundedCornerShape(22.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant,
                            focusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                            unfocusedContainerColor = MaterialTheme.colorScheme.surfaceContainerLow
                        ),
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { submitTypedText() }),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("ai_chat_input")
                    )

                    Surface(
                        shape = CircleShape,
                        color = if (inputText.isNotBlank() && !isBusy) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable(enabled = inputText.isNotBlank() && !isBusy) { submitTypedText() }
                            .testTag("ai_send_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.Send,
                                contentDescription = "পাঠান",
                                tint = if (inputText.isNotBlank() && !isBusy) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LiveChatBubble(
    message: ChatMessage,
    language: StudyLanguage,
    isSaved: Boolean,
    isSpeaking: Boolean,
    onToggleSave: () -> Unit,
    onListen: () -> Unit
) {
    val isUser = message.role == ChatRole.USER
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = if (isUser) Alignment.End else Alignment.Start,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp
            ),
            color = if (isUser) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.surfaceContainerLowest,
            border = if (isUser) null else BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            shadowElevation = if (isUser) 0.dp else 1.dp,
            modifier = Modifier.widthIn(max = 330.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                TargetLanguageText(
                    text = message.text,
                    language = language,
                    arabicFontSize = 24.sp,
                    arabicLineHeight = 46.sp,
                    englishFontSize = 16.sp,
                    englishLineHeight = 24.sp,
                    color = if (isUser) MaterialTheme.colorScheme.onPrimary
                    else MaterialTheme.colorScheme.onSurface
                )

                if (!isUser && message.pronunciationBn.isNotBlank()) {
                    BengaliText(
                        text = "উচ্চারণ: ${message.pronunciationBn}",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                if (message.translationBn.isNotBlank()) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = if (isUser) MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.14f)
                        else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        BengaliText(
                            text = "বাংলা অর্থ: ${message.translationBn}",
                            fontSize = 12.5.sp,
                            lineHeight = 18.sp,
                            color = if (isUser) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onPrimaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onToggleSave,
                        modifier = Modifier.testTag("ai_bookmark_${message.id}")
                    ) {
                        Icon(
                            imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                            contentDescription = if (isSaved) "সংরক্ষিত থেকে সরান" else "শব্দভাণ্ডারে সংরক্ষণ করুন",
                            tint = when {
                                isUser && isSaved -> MaterialTheme.colorScheme.secondaryContainer
                                isUser -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.85f)
                                isSaved -> MaterialTheme.colorScheme.secondary
                                else -> MaterialTheme.colorScheme.onSurfaceVariant
                            },
                            modifier = Modifier.size(20.dp)
                        )
                    }

                    if (!isUser) {
                        Row(
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .clip(RoundedCornerShape(50.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f))
                                .heightIn(min = 36.dp)
                                .clickable(onClick = onListen)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                                .testTag("ai_listen_${message.id}"),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = if (isSpeaking) "থামান" else "শুনুন",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(16.dp)
                            )
                            BengaliText(
                                text = if (isSpeaking) "থামান" else "শুনুন",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }

        // Gentle Grammar Fix pill in Bengali
        if (!isUser && message.grammarFixBn.isNotBlank()) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                modifier = Modifier.widthIn(max = 310.dp)
            ) {
                BengaliText(
                    text = "ব্যাকরণ পরামর্শ: ${message.grammarFixBn}",
                    fontSize = 11.5.sp,
                    lineHeight = 17.sp,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                )
            }
        }
    }
}

@Composable
private fun DualCallModeBar(
    activeMode: AiChatMode,
    onSelectMode: (AiChatMode) -> Unit,
    onOpenVoiceSettings: () -> Unit
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        tonalElevation = 1.dp,
        border = BorderStroke(0.5.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            AiChatMode.entries.forEach { mode ->
                val selected = mode == activeMode
                val icon = when (mode) {
                    AiChatMode.TEXT_CHAT -> Icons.Rounded.Chat
                    AiChatMode.AUDIO_CALL -> Icons.Rounded.Call
                    AiChatMode.VIDEO_CALL -> Icons.Rounded.Videocam
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = when {
                        selected && mode == AiChatMode.TEXT_CHAT -> MaterialTheme.colorScheme.primary
                        selected -> MaterialTheme.colorScheme.primary
                        mode == AiChatMode.VIDEO_CALL -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                        mode == AiChatMode.AUDIO_CALL -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
                        else -> MaterialTheme.colorScheme.surfaceContainerLowest
                    },
                    border = BorderStroke(
                        1.dp,
                        if (selected) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.outlineVariant
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { onSelectMode(mode) }
                        .testTag("mode_button_${mode.name.lowercase()}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 6.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = null,
                            tint = when {
                                selected -> MaterialTheme.colorScheme.onPrimary
                                mode == AiChatMode.VIDEO_CALL -> MaterialTheme.colorScheme.onSecondaryContainer
                                else -> MaterialTheme.colorScheme.primary
                            },
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        BengaliText(
                            text = mode.labelBn,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = when {
                                selected -> MaterialTheme.colorScheme.onPrimary
                                mode == AiChatMode.VIDEO_CALL -> MaterialTheme.colorScheme.onSecondaryContainer
                                else -> MaterialTheme.colorScheme.onSurface
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }

            IconButton(
                onClick = onOpenVoiceSettings,
                modifier = Modifier.testTag("mode_bar_voice_settings_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Tune,
                    contentDescription = "ভয়েস সেটিংস",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
        }
    }
}
