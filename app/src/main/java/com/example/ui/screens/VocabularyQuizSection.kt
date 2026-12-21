package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.QuizProgressStats
import com.example.data.QuizQuestionType
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.QuizState

@Composable
internal fun QuizSection(
    language: StudyLanguage,
    quizState: QuizState,
    quizStats: QuizProgressStats,
    speakingId: String?,
    onStartNewQuiz: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit
) {
    LaunchedEffect(quizState.questions.isEmpty()) {
        if (quizState.questions.isEmpty()) onStartNewQuiz()
    }

    if (quizState.questions.isEmpty()) return

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Saved Progress Summary Card (persisted locally via DataStore)
        QuizProgressSummaryCard(stats = quizStats)

        if (quizState.isFinished) {
            val total = quizState.questions.size
            val passed = quizState.score >= 3
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(
                    1.5.dp,
                    if (passed) SuccessGreen.copy(alpha = 0.55f)
                    else MaterialTheme.colorScheme.secondary.copy(alpha = 0.55f)
                ),
                shadowElevation = 2.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = if (passed) SuccessGreen else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(52.dp)
                    )
                    BengaliText(
                        text = if (passed) "অসাধারণ ফলাফল!" else "ভালো চেষ্টা করেছেন!",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    BengaliText(
                        text = "আপনার স্কোর: ${quizState.score} / $total",
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                    StatusBadge(
                        text = "+20 XP অর্জন ও অগ্রগতি সংরক্ষিত",
                        containerColor = SuccessContainer,
                        contentColor = SuccessGreen
                    )
                    BengaliText(
                        text = if (passed) "আপনি মাল্টিপল চয়েস ও লিসেনিং কুইজে দারুণ করেছেন! আরেকটি কুইজ দিয়ে অনুশীলন চালিয়ে যান।"
                        else "কুইজটি সম্পন্ন করার জন্য +20 XP পেয়েছেন। আবার চেষ্টা করলে স্কোর আরও ভালো হবে!",
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                    Button(
                        onClick = onStartNewQuiz,
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("quiz_restart_button")
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        BengaliText(
                            text = "নতুন কুইজ শুরু করুন (+20 XP)",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
            return@Column
        }

        val question = quizState.questions[quizState.currentIndex]
        val answered = quizState.selectedOptionIndex != null
        val isListening = question.type == QuizQuestionType.LISTENING
        val normalSpeakId = "${question.id}_normal"
        val slowSpeakId = "${question.id}_slow"
        val isNormalPlaying = speakingId == normalSpeakId
        val isSlowPlaying = speakingId == slowSpeakId

        // Auto-play audio on listening questions when entering the question
        LaunchedEffect(question.id) {
            if (isListening) {
                onSpeak(question.targetWord, normalSpeakId, false)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BengaliText(
                text = "প্রশ্ন ${quizState.currentIndex + 1} / ${quizState.questions.size}",
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            StatusBadge(
                text = "স্কোর: ${quizState.score} • সম্পন্ন +20 XP",
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
        }
        LinearProgressIndicator(
            progress = { (quizState.currentIndex + 1).toFloat() / quizState.questions.size },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(50.dp)),
            color = MaterialTheme.colorScheme.primary,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )

        Surface(
            shape = RoundedCornerShape(22.dp),
            color = if (isListening) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f)
            else MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(
                1.dp,
                if (isListening) MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)
                else MaterialTheme.colorScheme.outlineVariant
            ),
            shadowElevation = 2.dp,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = if (isListening) Icons.Rounded.Headphones else Icons.Rounded.Quiz,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                    StatusBadge(
                        text = if (isListening) "লিসেনিং প্রশ্ন (শুনে উত্তর দিন)" else "মাল্টিপল চয়েস প্রশ্ন",
                        containerColor = if (isListening) MaterialTheme.colorScheme.primary
                        else MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = if (isListening) MaterialTheme.colorScheme.onPrimary
                        else MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                BengaliText(
                    text = if (isListening) "অডিওটি মনোযোগ দিয়ে শুনুন এবং সঠিক বাংলা অর্থটি বাছাই করুন।"
                    else "নিচের শব্দ বা বাক্যটির সঠিক বাংলা অর্থ কোনটি?",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )

                // Hide target text on Listening questions until answered
                if (!isListening || answered) {
                    TargetLanguageText(
                        text = question.targetWord,
                        language = language,
                        arabicFontSize = if (question.targetWord.contains(" ")) 28.sp else 38.sp,
                        arabicLineHeight = if (question.targetWord.contains(" ")) 48.sp else 64.sp,
                        englishFontSize = if (question.targetWord.contains(" ")) 19.sp else 28.sp,
                        englishLineHeight = if (question.targetWord.contains(" ")) 28.sp else 38.sp,
                        color = MaterialTheme.colorScheme.primary,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    if (question.pronunciationBn.isNotBlank()) {
                        BengaliText(
                            text = "(${question.pronunciationBn})",
                            fontSize = 14.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                } else {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Headphones,
                                contentDescription = "লিসেনিং প্রশ্ন",
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(34.dp)
                            )
                            BengaliText(
                                text = "উত্তর দেওয়ার পর লেখাটি দেখা যাবে",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Normal / Slow Audio Playback Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            if (isNormalPlaying) onStopSpeaking()
                            else onSpeak(question.targetWord, normalSpeakId, false)
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("quiz_play_normal")
                    ) {
                        Icon(
                            imageVector = if (isNormalPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        BengaliText(
                            text = if (isNormalPlaying) "থামান" else "স্বাভাবিক গতি",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                    OutlinedButton(
                        onClick = {
                            if (isSlowPlaying) onStopSpeaking()
                            else onSpeak(question.targetWord, slowSpeakId, true)
                        },
                        contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .testTag("quiz_play_slow")
                    ) {
                        Icon(
                            imageVector = if (isSlowPlaying) Icons.Rounded.Stop else Icons.Rounded.SlowMotionVideo,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        BengaliText(
                            text = if (isSlowPlaying) "থামান" else "ধীর গতি",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // Options
        question.optionsBn.forEachIndexed { idx, option ->
            val isCorrect = idx == question.correctOptionIndex
            val isChosen = idx == quizState.selectedOptionIndex

            val bgColor = when {
                !answered -> MaterialTheme.colorScheme.surfaceContainerLowest
                isCorrect -> SuccessContainer
                isChosen && !isCorrect -> MaterialTheme.colorScheme.tertiaryContainer
                else -> MaterialTheme.colorScheme.surfaceContainerLow
            }
            val borderColor = when {
                !answered -> MaterialTheme.colorScheme.outlineVariant
                isCorrect -> SuccessGreen
                isChosen && !isCorrect -> MaterialTheme.colorScheme.tertiary
                else -> MaterialTheme.colorScheme.outlineVariant
            }

            Surface(
                shape = RoundedCornerShape(14.dp),
                color = bgColor,
                border = BorderStroke(if (answered && (isCorrect || isChosen)) 1.5.dp else 1.dp, borderColor),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 52.dp)
                    .clickable(enabled = !answered) { onSelectOption(idx) }
                    .testTag("quiz_option_$idx")
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    BengaliText(
                        text = option,
                        fontSize = 15.sp,
                        fontWeight = if (answered && (isCorrect || isChosen)) FontWeight.Bold else FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    if (answered && isCorrect) {
                        Icon(Icons.Rounded.CheckCircle, contentDescription = "সঠিক", tint = SuccessGreen, modifier = Modifier.size(20.dp))
                    } else if (answered && isChosen) {
                        Icon(Icons.Rounded.Cancel, contentDescription = "ভুল", tint = MaterialTheme.colorScheme.tertiary, modifier = Modifier.size(20.dp))
                    }
                }
            }
        }

        if (answered) {
            Surface(
                shape = RoundedCornerShape(12.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                modifier = Modifier.fillMaxWidth()
            ) {
                BengaliText(
                    text = question.explanationBn,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    modifier = Modifier.padding(12.dp)
                )
            }
            Button(
                onClick = onNextQuestion,
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("quiz_next_button")
            ) {
                BengaliText(
                    text = if (quizState.currentIndex == quizState.questions.lastIndex) "ফলাফল দেখুন ও +20 XP নিন"
                    else "পরবর্তী প্রশ্ন",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

@Composable
private fun QuizProgressSummaryCard(stats: QuizProgressStats) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            StatPill(label = "সম্পন্ন কুইজ", value = "${stats.totalCompleted}")
            StatPill(label = "সর্বোচ্চ স্কোর", value = "${stats.bestScore}/5")
            StatPill(label = "কুইজ XP", value = "+${stats.totalQuizXp}")
        }
    }
}

@Composable
private fun StatPill(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        BengaliText(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        BengaliText(
            text = label,
            fontSize = 11.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}
