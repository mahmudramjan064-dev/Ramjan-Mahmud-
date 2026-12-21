package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.data.ConversationMode
import com.example.data.DAILY_XP_GOAL
import com.example.data.DialogueLine
import com.example.data.MIC_PERMISSION_DENIED_BN
import com.example.data.SPEECH_UNSUPPORTED_BN
import com.example.data.SpeakingScenario
import com.example.data.SpeechEvaluation
import com.example.data.SpeechHelper
import com.example.data.StudyLanguage
import com.example.data.TEACHER_NAME_BN
import com.example.data.evaluateSpeechWords
import com.example.data.speechRecognitionErrorMessageBn
import com.example.data.stripArabicHarakat
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.InkOnSurface
import com.example.ui.theme.ParchmentBackground
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun SpeakingScreen(
    studentName: String,
    dailyXp: Int,
    language: StudyLanguage,
    scenarios: List<SpeakingScenario>,
    selectedCategory: String,
    openedScenarioId: String?,
    activeMode: ConversationMode,
    practicedLineIds: Set<String>,
    completedDialogueIds: Set<String>,
    speakingId: String?,
    speechHelper: SpeechHelper,
    onSelectCategory: (String) -> Unit,
    onOpenScenario: (String?) -> Unit,
    onModeChange: (ConversationMode) -> Unit,
    onMarkPracticed: (lineId: String, accuracyPercent: Int?) -> Unit,
    onCompleteDialogue: (scenarioId: String, titleBn: String) -> Unit,
    onOpenAiChat: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val activeScenario = scenarios.firstOrNull { it.id == openedScenarioId }

    if (activeScenario != null) {
        InteractiveConversationPlayer(
            studentName = studentName,
            language = language,
            scenario = activeScenario,
            activeMode = activeMode,
            practicedLineIds = practicedLineIds,
            isDialogueCompleted = activeScenario.id in completedDialogueIds,
            speakingId = speakingId,
            speechHelper = speechHelper,
            onBack = { onOpenScenario(null) },
            onModeChange = onModeChange,
            onMarkPracticed = onMarkPracticed,
            onCompleteDialogue = { onCompleteDialogue(activeScenario.id, activeScenario.titleBn) },
            modifier = modifier
        )
        return
    }

    // Home Conversation Directory across all 8 categories & 10 dialogues
    val categories = remember(scenarios) {
        listOf("সব বিভাগ") + scenarios.map { it.categoryBn }.distinct()
    }
    val filteredScenarios = remember(scenarios, selectedCategory) {
        if (selectedCategory == "সব বিভাগ") scenarios
        else scenarios.filter { it.categoryBn == selectedCategory }
    }
    val completedDialoguesCount = scenarios.count { it.id in completedDialogueIds }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Primary Home Hero Banner
        item {
            ConversationsHeroBanner(
                studentName = studentName,
                dailyXp = dailyXp,
                language = language,
                completedDialogues = completedDialoguesCount,
                totalDialogues = scenarios.size
            )
        }

        // Seamless bridge to unscripted AI Video/Audio Partner Fluency Practice
        if (onOpenAiChat != null) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable(onClick = onOpenAiChat)
                        .testTag("jump_to_ai_fluency_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(CircleShape)
                                .background(MaterialTheme.colorScheme.secondary),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Videocam,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            BengaliText(
                                text = "জড়তা কাটাতে AI পার্টনারের সাথে কথা বলুন",
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            BengaliText(
                                text = if (language == StudyLanguage.ARABIC) {
                                    "আহমাদ / নূরার সাথে পূর্ণ আরবি বাক্যে ভিডিও ও অডিও কল চর্চা"
                                } else {
                                    "আহমাদ / ক্লোইয়ের সাথে বাস্তব ইংরেজিতে লাইভ ভয়েস ও ভিডিও কল"
                                },
                                fontSize = 11.5.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "AI চ্যাটে যান",
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }

        // 8 Category Filter Chips
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                BengaliText(
                    text = "বাস্তব জীবনের কথোপকথন (${filteredScenarios.size}টি সংলাপ)",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                BengaliText(
                    text = "শিক্ষক: $TEACHER_NAME_BN ↔ শিক্ষার্থী: $studentName",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.primary
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.forEachIndexed { idx, cat ->
                        FilterChip(
                            selected = cat == selectedCategory,
                            onClick = { onSelectCategory(cat) },
                            label = {
                                BengaliText(
                                    text = cat,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp,
                                    maxLines = 1,
                                    softWrap = false,
                                    fontWeight = FontWeight.SemiBold
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                            ),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("conv_category_$idx")
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        }

        // Dialogue cards
        items(filteredScenarios, key = { it.id }) { scenario ->
            val practicedCount = scenario.lines.count { it.id in practicedLineIds }
            ConversationDirectoryCard(
                scenario = scenario,
                practicedCount = practicedCount,
                isCompleted = scenario.id in completedDialogueIds,
                onClick = { onOpenScenario(scenario.id) }
            )
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}

private fun toBengaliDigits(value: Int): String {
    val bnDigits = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    return value.toString().map { ch ->
        if (ch in '0'..'9') bnDigits[ch - '0'] else ch
    }.joinToString("")
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConversationsHeroBanner(
    studentName: String,
    dailyXp: Int,
    language: StudyLanguage,
    completedDialogues: Int,
    totalDialogues: Int
) {
    val progress = (dailyXp.toFloat() / DAILY_XP_GOAL.toFloat()).coerceIn(0f, 1f)
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.primary,
        shadowElevation = 3.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 158.dp)
        ) {
            Image(
                painter = painterResource(id = R.drawable.img_hero_study_1797780617771),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.94f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.78f),
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(7.dp)
            ) {
                StatusBadge(
                    text = "${language.bengaliLabel} কথোপকথন • ${toBengaliDigits(totalDialogues)}টি সংলাপ",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.95f),
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
                BengaliText(
                    text = "আসসালামু আলাইকুম, $studentName!",
                    fontSize = 19.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                BengaliText(
                    text = "শুনুন ও পড়ুন, রোল-প্লে এবং শ্যাডোয়িং মোডে সরাসরি $TEACHER_NAME_BN-এর সাথে চর্চা করুন।",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.94f)
                )
                FlowRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    BengaliText(
                        text = "দৈনিক লক্ষ্য: $dailyXp / $DAILY_XP_GOAL XP",
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                    // High-contrast dark & bold badge so it stays crisp over the mosque arch illustration
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = ParchmentBackground.copy(alpha = 0.94f),
                        border = BorderStroke(1.dp, InkOnSurface.copy(alpha = 0.22f)),
                        modifier = Modifier.testTag("hero_completed_badge")
                    ) {
                        BengaliText(
                            text = "${toBengaliDigits(completedDialogues)}/${toBengaliDigits(totalDialogues)} সম্পন্ন",
                            fontSize = 12.sp,
                            lineHeight = 17.sp,
                            fontWeight = FontWeight.ExtraBold,
                            maxLines = 1,
                            softWrap = false,
                            color = InkOnSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                        )
                    }
                }
                LinearProgressIndicator(
                    progress = { progress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(50.dp)),
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    trackColor = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.28f)
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConversationDirectoryCard(
    scenario: SpeakingScenario,
    practicedCount: Int,
    isCompleted: Boolean,
    onClick: () -> Unit
) {
    val totalCount = scenario.lines.size
    val allDone = isCompleted || (practicedCount >= totalCount && totalCount > 0)
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            width = 1.dp,
            color = if (allDone) SuccessGreen.copy(alpha = 0.55f)
            else MaterialTheme.colorScheme.outlineVariant
        ),
        shadowElevation = 1.dp,
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .testTag("conv_card_${scenario.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                StatusBadge(
                    text = scenario.categoryBn,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
                StatusBadge(
                    text = scenario.difficulty.labelBn,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
                StatusBadge(
                    text = if (isCompleted) "সম্পন্ন (+20 XP)" else "${totalCount}টি সংলাপ",
                    containerColor = if (isCompleted) SuccessContainer else MaterialTheme.colorScheme.surfaceContainerHigh,
                    contentColor = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            BengaliText(
                text = scenario.titleBn,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            val preview = scenario.lines.firstOrNull()?.targetText.orEmpty()
            TargetLanguageText(
                text = preview,
                language = scenario.language,
                arabicFontSize = 25.sp,
                arabicLineHeight = 48.sp,
                englishFontSize = 14.5.sp,
                englishLineHeight = 21.sp,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BengaliText(
                    text = scenario.subtitleBn,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.weight(1f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = MaterialTheme.colorScheme.primary,
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .clickable(onClick = onClick)
                        .testTag("start_conv_${scenario.id}")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        BengaliText(
                            text = "শুরু করুন",
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                            contentDescription = "সংলাপ শুরু করুন",
                            tint = MaterialTheme.colorScheme.onPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            if (practicedCount > 0) {
                LinearProgressIndicator(
                    progress = { practicedCount.toFloat() / totalCount.coerceAtLeast(1) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .clip(RoundedCornerShape(50.dp)),
                    color = SuccessGreen,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            }
        }
    }
}

@Composable
private fun InteractiveConversationPlayer(
    studentName: String,
    language: StudyLanguage,
    scenario: SpeakingScenario,
    activeMode: ConversationMode,
    practicedLineIds: Set<String>,
    isDialogueCompleted: Boolean,
    speakingId: String?,
    speechHelper: SpeechHelper,
    onBack: () -> Unit,
    onModeChange: (ConversationMode) -> Unit,
    onMarkPracticed: (lineId: String, accuracyPercent: Int?) -> Unit,
    onCompleteDialogue: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val listState = rememberLazyListState()

    var slowSpeed by remember { mutableStateOf(false) }
    var hideArabicHarakat by remember(scenario.id) { mutableStateOf(false) }
    var isSessionActive by remember { mutableStateOf(false) }
    var activeLineIndex by remember { mutableIntStateOf(-1) }
    var listeningLineId by remember { mutableStateOf<String?>(null) }
    var statusNotice by remember { mutableStateOf<String?>(null) }
    var sessionStatusText by remember { mutableStateOf("শুরু করতে নিচের বাটনে ট্যাপ করুন।") }
    var shadowProgress by remember { mutableStateOf<Float?>(null) }
    var shadowSecondsLeft by remember { mutableStateOf<Int?>(null) }
    var pendingRolePlayStart by remember { mutableStateOf(false) }
    var pendingSingleMicLine by remember { mutableStateOf<DialogueLine?>(null) }
    var sessionJob by remember { mutableStateOf<Job?>(null) }
    val practiceResults = remember(scenario.id) { mutableStateMapOf<String, SpeechEvaluation>() }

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

    fun stopAllPlayback() {
        sessionJob?.cancel()
        sessionJob = null
        speechHelper.stop()
        try {
            speechRecognizer?.cancel()
        } catch (_: Exception) {
        }
        listeningLineId = null
        isSessionActive = false
        shadowProgress = null
        shadowSecondsLeft = null
    }

    BackHandler {
        stopAllPlayback()
        onBack()
    }

    DisposableEffect(speechRecognizer) {
        onDispose {
            stopAllPlayback()
            try {
                speechRecognizer?.destroy()
            } catch (_: Exception) {
            }
        }
    }

    DisposableEffect(scenario.id) {
        onDispose {
            stopAllPlayback()
        }
    }

    LaunchedEffect(activeLineIndex) {
        if (activeLineIndex >= 0 && activeLineIndex < scenario.lines.size) {
            listState.animateScrollToItem(activeLineIndex + 1)
        }
    }

    fun recognizeSingleLine(
        line: DialogueLine,
        onFinished: (SpeechEvaluation?) -> Unit
    ) {
        if (speechRecognizer == null) {
            statusNotice = SPEECH_UNSUPPORTED_BN
            onFinished(null)
            return
        }
        statusNotice = null
        listeningLineId = line.id
        speechRecognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) = Unit
            override fun onBeginningOfSpeech() = Unit
            override fun onRmsChanged(rmsdB: Float) = Unit
            override fun onBufferReceived(buffer: ByteArray?) = Unit
            override fun onEndOfSpeech() {
                listeningLineId = null
            }

            override fun onError(error: Int) {
                listeningLineId = null
                statusNotice = speechRecognitionErrorMessageBn(error)
                onFinished(null)
            }

            override fun onResults(results: Bundle?) {
                listeningLineId = null
                val matches = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                val spoken = matches?.firstOrNull().orEmpty()
                if (spoken.isNotBlank()) {
                    val eval = evaluateSpeechWords(line.targetText, spoken)
                    practiceResults[line.id] = eval
                    onMarkPracticed(line.id, eval.matchPercent)
                    if (scenario.lines.indexOfFirst { it.id == line.id } == scenario.lines.lastIndex) {
                        onCompleteDialogue()
                    }
                    onFinished(eval)
                } else {
                    statusNotice = "কোনো কথা শনাক্ত হয়নি। আবার চেষ্টা করুন।"
                    onFinished(null)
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
            listeningLineId = null
            statusNotice = "মাইক্রোফোন চালু করা যায়নি।"
            onFinished(null)
        }
    }

    fun startListenAndReadSession() {
        stopAllPlayback()
        isSessionActive = true
        statusNotice = null
        sessionJob = scope.launch {
            for (idx in scenario.lines.indices) {
                val line = scenario.lines[idx]
                activeLineIndex = idx
                val speakerDisplay = if (line.isStudentTurn) studentName else TEACHER_NAME_BN
                sessionStatusText = "চলছে (${idx + 1}/${scenario.lines.size}): $speakerDisplay বলছেন..."
                speechHelper.speakAndAwait(
                    text = line.targetText,
                    language = language,
                    itemId = line.id,
                    slow = slowSpeed,
                    isTeacherVoice = !line.isStudentTurn
                )
                delay(450L)
            }
            sessionStatusText = "সম্পূর্ণ সংলাপ শোনা সম্পন্ন হয়েছে! (+20 XP)"
            onCompleteDialogue()
            isSessionActive = false
            activeLineIndex = -1
        }
    }

    fun runRolePlayFrom(startIndex: Int) {
        stopAllPlayback()
        isSessionActive = true
        statusNotice = null
        sessionJob = scope.launch {
            var idx = startIndex
            while (idx < scenario.lines.size) {
                val line = scenario.lines[idx]
                activeLineIndex = idx
                if (!line.isStudentTurn) {
                    sessionStatusText = "$TEACHER_NAME_BN বলছেন (${idx + 1}/${scenario.lines.size})..."
                    speechHelper.speakAndAwait(
                        text = line.targetText,
                        language = language,
                        itemId = line.id,
                        slow = slowSpeed,
                        isTeacherVoice = true
                    )
                    delay(450L)
                    idx++
                } else {
                    sessionStatusText = "এখন আপনার পালা, $studentName! মাইকে বলুন..."
                    recognizeSingleLine(line) { res ->
                        if (res != null) {
                            sessionStatusText = "মিল: ${res.matchPercent}% (${res.matchedCount}/${res.totalCount} শব্দ সঠিক) — চালিয়ে যান।"
                        } else {
                            sessionStatusText = "আবার 'বলুন ও যাচাই' চাপুন অথবা পরের লাইনে যান।"
                        }
                    }
                    isSessionActive = false
                    return@launch
                }
            }
            sessionStatusText = "দারুণ! সম্পূর্ণ রোল-প্লে সম্পন্ন হয়েছে। (+20 XP)"
            onCompleteDialogue()
            isSessionActive = false
        }
    }

    fun startShadowingSession() {
        stopAllPlayback()
        isSessionActive = true
        statusNotice = null
        sessionJob = scope.launch {
            for (idx in scenario.lines.indices) {
                val line = scenario.lines[idx]
                activeLineIndex = idx
                sessionStatusText = "শুনুন (${idx + 1}/${scenario.lines.size}) — এরপর ৪ সেকেন্ড বিরতি থাকবে"
                shadowProgress = null
                shadowSecondsLeft = null
                speechHelper.speakAndAwait(
                    text = line.targetText,
                    language = language,
                    itemId = line.id,
                    slow = slowSpeed,
                    isTeacherVoice = !line.isStudentTurn
                )
                // Exact 4-second pause for the learner to repeat aloud
                val totalPauseMs = 4000L
                val steps = 40
                for (step in 1..steps) {
                    val remainingMs = totalPauseMs - (step * (totalPauseMs / steps))
                    val secLeft = ((remainingMs + 999L) / 1000L).toInt().coerceIn(0, 4)
                    shadowSecondsLeft = secLeft
                    shadowProgress = step.toFloat() / steps.toFloat()
                    sessionStatusText = "এখন জোরে পুনরাবৃত্তি করুন ($studentName) — ${secLeft} সেকেন্ড"
                    delay(totalPauseMs / steps)
                }
                shadowProgress = null
                shadowSecondsLeft = null
            }
            sessionStatusText = "শ্যাডোয়িং অনুশীলন সম্পন্ন হয়েছে! (+20 XP)"
            onCompleteDialogue()
            isSessionActive = false
            activeLineIndex = -1
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        val startRp = pendingRolePlayStart
        val singleLine = pendingSingleMicLine
        pendingRolePlayStart = false
        pendingSingleMicLine = null

        if (granted) {
            if (startRp) runRolePlayFrom(if (activeLineIndex in scenario.lines.indices) activeLineIndex else 0)
            else if (singleLine != null) {
                recognizeSingleLine(singleLine) { res ->
                    if (res != null) sessionStatusText = "মিল: ${res.matchPercent}% — দারুণ চেষ্টা!"
                }
            }
        } else {
            statusNotice = MIC_PERMISSION_DENIED_BN
        }
    }

    fun ensureMicThen(forRolePlay: Boolean, singleLine: DialogueLine?) {
        val ok = ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) ==
            PackageManager.PERMISSION_GRANTED
        if (ok) {
            if (forRolePlay) {
                val startIdx = if (activeLineIndex in scenario.lines.indices) activeLineIndex else 0
                runRolePlayFrom(startIdx)
            } else if (singleLine != null) {
                recognizeSingleLine(singleLine) { res ->
                    if (res != null) sessionStatusText = "মিল: ${res.matchPercent}% — দারুণ চেষ্টা!"
                }
            }
        } else {
            pendingRolePlayStart = forRolePlay
            pendingSingleMicLine = singleLine
            permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
        }
    }

    Column(modifier = modifier.fillMaxSize()) {
        // Player Header
        Surface(
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            tonalElevation = 1.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    IconButton(
                        onClick = {
                            stopAllPlayback()
                            onBack()
                        },
                        modifier = Modifier.testTag("conv_back_button")
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "সংলাপ তালিকায় ফিরুন",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        BengaliText(
                            text = scenario.titleBn,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        BengaliText(
                            text = "$TEACHER_NAME_BN ↔ $studentName",
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    if (language == StudyLanguage.ARABIC) {
                        FilterChip(
                            selected = hideArabicHarakat,
                            onClick = { hideArabicHarakat = !hideArabicHarakat },
                            leadingIcon = {
                                Icon(
                                    imageVector = if (hideArabicHarakat) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                            },
                            label = {
                                BengaliText(
                                    text = if (hideArabicHarakat) "হরকত দিন" else "হরকত ছাড়া",
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    maxLines = 1
                                )
                            },
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("conv_toggle_harakat")
                        )
                    }
                }

                ConversationModeTabs(
                    activeMode = activeMode,
                    onModeSelected = { newMode ->
                        stopAllPlayback()
                        activeLineIndex = -1
                        onModeChange(newMode)
                        sessionStatusText = when (newMode) {
                            ConversationMode.LISTEN_AND_READ -> "একটানা সব সংলাপ শুনতে ও পড়তে প্লে বাটনে ট্যাপ করুন।"
                            ConversationMode.ROLE_PLAY -> "শিক্ষক নিজে বলবেন, আপনার পালায় মাইক্রোফোন চালু হবে।"
                            ConversationMode.SHADOWING -> "প্রতিটি লাইনের পরপর সাথে সাথে বলে উচ্চারণ উন্নত করুন।"
                        }
                    }
                )

                ModeActionBanner(
                    activeMode = activeMode,
                    isSessionActive = isSessionActive,
                    slowSpeed = slowSpeed,
                    statusLabel = sessionStatusText,
                    shadowCountdownProgress = shadowProgress,
                    shadowSecondsLeft = shadowSecondsLeft,
                    onStartOrStop = {
                        if (isSessionActive) {
                            stopAllPlayback()
                            sessionStatusText = "থামানো হয়েছে।"
                        } else {
                            when (activeMode) {
                                ConversationMode.LISTEN_AND_READ -> startListenAndReadSession()
                                ConversationMode.ROLE_PLAY -> ensureMicThen(forRolePlay = true, singleLine = null)
                                ConversationMode.SHADOWING -> startShadowingSession()
                            }
                        }
                    },
                    onToggleSpeed = { slowSpeed = !slowSpeed }
                )
            }
        }

        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (statusNotice != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 12.dp, top = 6.dp, bottom = 6.dp, end = 4.dp),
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
                                text = statusNotice.orEmpty(),
                                fontSize = 12.5.sp,
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = { statusNotice = null }) {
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
            }

            itemsIndexed(scenario.lines, key = { _, line -> line.id }) { idx, line ->
                val displaySpeaker = if (line.isStudentTurn) studentName else TEACHER_NAME_BN
                val isActiveLine = idx == activeLineIndex || speakingId == line.id
                DialogueLineCard(
                    index = idx,
                    line = line,
                    displaySpeakerName = displaySpeaker,
                    language = language,
                    hideArabicHarakat = hideArabicHarakat && language == StudyLanguage.ARABIC,
                    isActive = isActiveLine,
                    isSpeakingTts = speakingId == line.id,
                    isListeningMic = listeningLineId == line.id,
                    isPracticed = line.id in practicedLineIds,
                    practiceResult = practiceResults[line.id],
                    onListenClick = {
                        stopAllPlayback()
                        activeLineIndex = idx
                        if (speakingId == line.id) speechHelper.stop()
                        else speechHelper.speak(
                            text = line.targetText,
                            language = language,
                            itemId = line.id,
                            slow = slowSpeed,
                            isTeacherVoice = !line.isStudentTurn
                        )
                    },
                    onMicClick = {
                        if (listeningLineId == line.id) {
                            try {
                                speechRecognizer?.stopListening()
                            } catch (_: Exception) {
                            }
                            listeningLineId = null
                        } else {
                            stopAllPlayback()
                            activeLineIndex = idx
                            ensureMicThen(forRolePlay = false, singleLine = line)
                        }
                    },
                    onContinueRolePlay = {
                        if (idx + 1 < scenario.lines.size) {
                            runRolePlayFrom(idx + 1)
                        }
                    },
                    showContinueButton = activeMode == ConversationMode.ROLE_PLAY &&
                        line.isStudentTurn && idx == activeLineIndex &&
                        idx + 1 < scenario.lines.size && listeningLineId == null,
                    onMarkDone = { onMarkPracticed(line.id, null) }
                )
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                Button(
                    onClick = onCompleteDialogue,
                    enabled = !isDialogueCompleted,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = SuccessContainer,
                        disabledContentColor = SuccessGreen
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 50.dp)
                        .testTag("complete_dialogue_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    BengaliText(
                        text = if (isDialogueCompleted) "সংলাপ সম্পন্ন হয়েছে (+20 XP অর্জিত)"
                        else "সংলাপ সম্পন্ন করুন (+20 XP)",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (isDialogueCompleted) SuccessGreen else MaterialTheme.colorScheme.onPrimary
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun DialogueLineCard(
    index: Int,
    line: DialogueLine,
    displaySpeakerName: String,
    language: StudyLanguage,
    hideArabicHarakat: Boolean = false,
    isActive: Boolean,
    isSpeakingTts: Boolean,
    isListeningMic: Boolean,
    isPracticed: Boolean,
    practiceResult: SpeechEvaluation?,
    onListenClick: () -> Unit,
    onMicClick: () -> Unit,
    onContinueRolePlay: () -> Unit,
    showContinueButton: Boolean,
    onMarkDone: () -> Unit
) {
    val bgColor = when {
        isActive -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f)
        line.isStudentTurn -> MaterialTheme.colorScheme.surfaceContainerLowest
        else -> MaterialTheme.colorScheme.surfaceContainerLow
    }
    val borderColor = when {
        isListeningMic -> MaterialTheme.colorScheme.tertiary
        isActive -> MaterialTheme.colorScheme.primary
        isPracticed -> SuccessGreen.copy(alpha = 0.45f)
        else -> MaterialTheme.colorScheme.outlineVariant
    }

    Surface(
        shape = RoundedCornerShape(18.dp),
        color = bgColor,
        border = BorderStroke(if (isActive || isListeningMic) 2.dp else 1.dp, borderColor),
        shadowElevation = if (isActive) 3.dp else 0.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.weight(1f)
                ) {
                    Box(
                        modifier = Modifier
                            .size(24.dp)
                            .clip(CircleShape)
                            .background(
                                if (line.isStudentTurn) MaterialTheme.colorScheme.secondaryContainer
                                else MaterialTheme.colorScheme.primaryContainer
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        BengaliText(
                            text = "${index + 1}",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (line.isStudentTurn) MaterialTheme.colorScheme.onSecondaryContainer
                            else MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                    StatusBadge(
                        text = displaySpeakerName,
                        containerColor = if (line.isStudentTurn) MaterialTheme.colorScheme.secondaryContainer
                        else MaterialTheme.colorScheme.primaryContainer,
                        contentColor = if (line.isStudentTurn) MaterialTheme.colorScheme.onSecondaryContainer
                        else MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
                if (isPracticed) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "অনুশীলন সম্পন্ন",
                        tint = SuccessGreen,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }

            TargetLanguageText(
                text = if (hideArabicHarakat) stripArabicHarakat(line.targetText) else line.targetText,
                language = language,
                arabicFontSize = 30.sp,
                arabicLineHeight = 58.sp,
                englishFontSize = 18.sp,
                englishLineHeight = 27.sp,
                modifier = Modifier.fillMaxWidth()
            )

            BengaliText(
                text = "উচ্চারণ: ${line.pronunciationBn}",
                fontSize = 12.5.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            BengaliText(
                text = "অর্থ: ${line.meaningBn}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onListenClick,
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("conv_listen_${line.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeakingTts) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    BengaliText(if (isSpeakingTts) "থামান" else "শুনুন", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }

                if (line.isStudentTurn) {
                    Button(
                        onClick = onMicClick,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isListeningMic) MaterialTheme.colorScheme.tertiary
                            else MaterialTheme.colorScheme.primary
                        ),
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("conv_mic_${line.id}")
                    ) {
                        Icon(
                            imageVector = if (isListeningMic) Icons.Rounded.Stop else Icons.Rounded.Mic,
                            contentDescription = null,
                            modifier = Modifier.size(17.dp)
                        )
                        Spacer(modifier = Modifier.width(5.dp))
                        BengaliText(
                            text = if (isListeningMic) "শুনছি..." else "বলুন ও যাচাই",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }

            if (showContinueButton) {
                Button(
                    onClick = onContinueRolePlay,
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("conv_roleplay_next_${line.id}")
                ) {
                    BengaliText("পরবর্তী সংলাপে যান", fontSize = 12.5.sp, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSecondary)
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(16.dp))
                }
            } else if (line.isStudentTurn && !isPracticed) {
                OutlinedButton(
                    onClick = onMarkDone,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                ) {
                    BengaliText("নিজে বলেছি • সম্পন্ন (+10 XP)", fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                }
            }

            AnimatedVisibility(visible = practiceResult != null) {
                practiceResult?.let { res ->
                    WordMatchFeedbackCard(
                        evaluation = res,
                        language = language
                    )
                }
            }
        }
    }
}
