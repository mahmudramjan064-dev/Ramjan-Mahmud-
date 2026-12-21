package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.data.EnglishSpeakingDrill
import com.example.data.MIC_PERMISSION_DENIED_BN
import com.example.data.SPEECH_UNSUPPORTED_BN
import com.example.data.SpeechEvaluation
import com.example.data.StudyLanguage
import com.example.data.evaluateSpeechWords
import com.example.data.speechRecognitionErrorMessageBn
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun EnglishSpeakingDrillCard(
    drill: EnglishSpeakingDrill,
    savedTexts: Set<String>,
    speakingId: String?,
    onToggleSaveItem: (targetText: String, pronunciationBn: String, meaningBn: String, isSentence: Boolean) -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    var showAnswer by remember(drill.id) { mutableStateOf(false) }
    var isListening by remember(drill.id) { mutableStateOf(false) }
    var evaluation by remember(drill.id) { mutableStateOf<SpeechEvaluation?>(null) }
    var micNotice by remember(drill.id) { mutableStateOf<String?>(null) }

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

    DisposableEffect(speechRecognizer) {
        onDispose {
            try {
                speechRecognizer?.cancel()
                speechRecognizer?.destroy()
            } catch (_: Exception) {
            }
        }
    }

    fun startSpeakingCheck() {
        if (speechRecognizer == null) {
            micNotice = SPEECH_UNSUPPORTED_BN
            return
        }
        onStopSpeaking()
        micNotice = null
        isListening = true
        speechRecognizer.setRecognitionListener(object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) = Unit
            override fun onBeginningOfSpeech() = Unit
            override fun onRmsChanged(rmsdB: Float) = Unit
            override fun onBufferReceived(buffer: ByteArray?) = Unit
            override fun onEndOfSpeech() {
                isListening = false
            }

            override fun onError(error: Int) {
                isListening = false
                micNotice = speechRecognitionErrorMessageBn(error)
            }

            override fun onResults(results: Bundle?) {
                isListening = false
                val spoken = results?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                    ?.firstOrNull().orEmpty().trim()
                if (spoken.isNotBlank()) {
                    evaluation = evaluateSpeechWords(drill.nativeTargetEn, spoken)
                    showAnswer = true
                } else {
                    micNotice = "কোনো কথা শনাক্ত হয়নি। আবার চেষ্টা করুন।"
                }
            }

            override fun onPartialResults(partialResults: Bundle?) = Unit
            override fun onEvent(eventType: Int, params: Bundle?) = Unit
        })

        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, StudyLanguage.ENGLISH.ttsLocaleTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, StudyLanguage.ENGLISH.ttsLocaleTag)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
        }
        try {
            speechRecognizer.startListening(intent)
        } catch (_: Exception) {
            isListening = false
            micNotice = "মাইক্রোফোন চালু করা যায়নি।"
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) startSpeakingCheck()
        else micNotice = MIC_PERMISSION_DENIED_BN
    }

    fun triggerMicWithPermission() {
        if (isListening) {
            try {
                speechRecognizer?.stopListening()
            } catch (_: Exception) {
            }
            isListening = false
            return
        }
        val granted = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.RECORD_AUDIO
        ) == PackageManager.PERMISSION_GRANTED
        if (granted) startSpeakingCheck()
        else permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
    }

    val normalId = "${drill.id}_normal"
    val slowId = "${drill.id}_slow"
    val isNormalPlaying = speakingId == normalId
    val isSlowPlaying = speakingId == slowId
    val isSaved = drill.nativeTargetEn.trim().lowercase() in savedTexts

    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            1.2.dp,
            when {
                isListening -> MaterialTheme.colorScheme.tertiary
                evaluation != null && (evaluation?.matchPercent ?: 0) >= 70 -> SuccessGreen.copy(alpha = 0.55f)
                else -> MaterialTheme.colorScheme.outlineVariant
            }
        ),
        shadowElevation = 2.dp,
        modifier = modifier
            .fillMaxWidth()
            .testTag("en_drill_card_${drill.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                StatusBadge(
                    text = drill.connectorTag,
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
                IconButton(
                    onClick = {
                        onToggleSaveItem(
                            drill.nativeTargetEn,
                            drill.pronunciationBn,
                            drill.situationBn,
                            true
                        )
                    }
                ) {
                    Icon(
                        imageVector = if (isSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                        contentDescription = if (isSaved) "সংরক্ষিত থেকে সরান" else "ফ্রেজটি সংরক্ষণ করুন",
                        tint = if (isSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            // Bengali Thought / Situation prompt
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.4f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    BengaliText(
                        text = "বাংলা ভাবনা / পরিস্থিতি:",
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    BengaliText(
                        text = drill.situationBn,
                        fontSize = 14.5.sp,
                        lineHeight = 22.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }

            // Action Buttons: Speak into Microphone + Reveal/Hide Native Phrasing
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = ::triggerMicWithPermission,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isListening) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1.2f)
                        .heightIn(min = 48.dp)
                        .testTag("drill_mic_${drill.id}")
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Stop else Icons.Rounded.Mic,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    BengaliText(
                        text = if (isListening) "শুনছি... (থামান)" else "ইংরেজিতে বলুন",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                OutlinedButton(
                    onClick = { showAnswer = !showAnswer },
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 10.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("drill_reveal_${drill.id}")
                ) {
                    Icon(
                        imageVector = if (showAnswer) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                        contentDescription = null,
                        modifier = Modifier.size(17.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    BengaliText(
                        text = if (showAnswer) "লুকান" else "উত্তর দেখুন",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary,
                        maxLines = 1
                    )
                }
            }

            if (micNotice != null) {
                BengaliText(
                    text = micNotice.orEmpty(),
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.error
                )
            }

            // Live Speech Feedback Card
            evaluation?.let { eval ->
                val feedbackBn = when {
                    eval.matchPercent >= 80 -> "দারুণ সাবলীল! আপনি ${eval.matchPercent}% প্রাকৃতিক ফ্রেজের সাথে মিলিয়ে বলেছেন।"
                    eval.matchPercent >= 50 -> "ভালো চেষ্টা (${eval.matchPercent}%)! নিচের লালচে শব্দগুলো দেখে আবার বলুন।"
                    else -> "চমৎকার শুরু (${eval.matchPercent}%)! আগে নেটিভ উত্তরটি শুনে তারপর শ্যাডোয়িং করুন।"
                }
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = if (eval.matchPercent >= 70) SuccessContainer
                    else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.55f),
                    border = BorderStroke(
                        1.dp,
                        if (eval.matchPercent >= 70) SuccessGreen.copy(alpha = 0.5f)
                        else MaterialTheme.colorScheme.secondary.copy(alpha = 0.4f)
                    ),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.CheckCircle,
                                contentDescription = null,
                                tint = if (eval.matchPercent >= 70) SuccessGreen else MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.size(18.dp)
                            )
                            BengaliText(
                                text = feedbackBn,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        BengaliText(
                            text = "আপনি বলেছেন: \"${eval.recognizedText}\"",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(5.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            eval.tokens.forEach { tok ->
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (tok.matched) SuccessGreen.copy(alpha = 0.18f)
                                    else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.7f)
                                ) {
                                    TargetLanguageText(
                                        text = tok.displayText,
                                        language = StudyLanguage.ENGLISH,
                                        arabicFontSize = 14.sp,
                                        arabicLineHeight = 20.sp,
                                        englishFontSize = 12.5.sp,
                                        englishLineHeight = 18.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        color = if (tok.matched) SuccessGreen else MaterialTheme.colorScheme.error,
                                        modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Native Phrasing, Trap Warning & Coaching Tip
            AnimatedVisibility(
                visible = showAnswer,
                enter = expandVertically() + fadeIn(),
                exit = shrinkVertically() + fadeOut()
            ) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BengaliText(
                            text = "স্বাভাবিক নেটিভ ইংরেজি:",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        TargetLanguageText(
                            text = drill.nativeTargetEn,
                            language = StudyLanguage.ENGLISH,
                            arabicFontSize = 20.sp,
                            arabicLineHeight = 36.sp,
                            englishFontSize = 16.sp,
                            englishLineHeight = 23.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        BengaliText(
                            text = "উচ্চারণ: ${drill.pronunciationBn}",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.AutoAwesome,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.secondary,
                                        modifier = Modifier.size(15.dp)
                                    )
                                    BengaliText(
                                        text = "বিকল্প স্বাভাবিক বাক্য ও ফ্লুয়েন্সি টিপ",
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                                TargetLanguageText(
                                    text = "“${drill.altPhraseEn}”",
                                    language = StudyLanguage.ENGLISH,
                                    arabicFontSize = 16.sp,
                                    arabicLineHeight = 24.sp,
                                    englishFontSize = 13.5.sp,
                                    englishLineHeight = 20.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                BengaliText(
                                    text = "⚠️ সাধারণ ভুল: ${drill.literalTrapBn}",
                                    fontSize = 11.5.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                BengaliText(
                                    text = "💡 ${drill.feedbackTipBn}",
                                    fontSize = 12.5.sp,
                                    lineHeight = 19.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = {
                                    if (isNormalPlaying) onStopSpeaking()
                                    else onSpeak(drill.nativeTargetEn, normalId, false)
                                },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            ) {
                                Icon(
                                    imageVector = if (isNormalPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                BengaliText(
                                    text = if (isNormalPlaying) "থামান" else "শুনুন (স্বাভাবিক)",
                                    fontSize = 11.5.sp,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    maxLines = 1
                                )
                            }
                            OutlinedButton(
                                onClick = {
                                    if (isSlowPlaying) onStopSpeaking()
                                    else onSpeak(drill.nativeTargetEn, slowId, true)
                                },
                                shape = RoundedCornerShape(10.dp),
                                contentPadding = PaddingValues(horizontal = 8.dp, vertical = 6.dp),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                            ) {
                                Icon(
                                    imageVector = if (isSlowPlaying) Icons.Rounded.Stop else Icons.Rounded.SlowMotionVideo,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(5.dp))
                                BengaliText(
                                    text = if (isSlowPlaying) "থামান" else "ধীরে শুনুন",
                                    fontSize = 11.5.sp,
                                    color = MaterialTheme.colorScheme.primary,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
