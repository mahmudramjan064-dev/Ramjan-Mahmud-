package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.Headphones
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.RecordVoiceOver
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ConversationMode
import com.example.data.SpeechEvaluation
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@Composable
internal fun ConversationModeTabs(
    activeMode: ConversationMode,
    onModeSelected: (ConversationMode) -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ConversationMode.entries.forEach { mode ->
                val selected = mode == activeMode
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 50.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(
                            if (selected) MaterialTheme.colorScheme.primary
                            else Color.Transparent
                        )
                        .clickable { onModeSelected(mode) }
                        .padding(horizontal = 4.dp, vertical = 6.dp)
                        .testTag("conv_mode_${mode.name.lowercase()}"),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Icon(
                            imageVector = when (mode) {
                                ConversationMode.LISTEN_AND_READ -> Icons.Rounded.Headphones
                                ConversationMode.ROLE_PLAY -> Icons.Rounded.Mic
                                ConversationMode.SHADOWING -> Icons.Rounded.RecordVoiceOver
                            },
                            contentDescription = null,
                            tint = if (selected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(16.dp)
                        )
                        BengaliText(
                            text = when (mode) {
                                ConversationMode.LISTEN_AND_READ -> "শুনুন ও পড়ুন"
                                ConversationMode.ROLE_PLAY -> "রোল-প্লে"
                                ConversationMode.SHADOWING -> "শ্যাডোয়িং"
                            },
                            fontSize = 11.sp,
                            lineHeight = 14.sp,
                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            color = if (selected) MaterialTheme.colorScheme.onPrimary
                            else MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }
    }
}

@Composable
internal fun ModeActionBanner(
    activeMode: ConversationMode,
    isSessionActive: Boolean,
    slowSpeed: Boolean,
    statusLabel: String,
    shadowCountdownProgress: Float?,
    shadowSecondsLeft: Int?,
    onStartOrStop: () -> Unit,
    onToggleSpeed: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = if (isSessionActive) MaterialTheme.colorScheme.secondaryContainer
        else MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
        border = BorderStroke(
            1.dp,
            if (isSessionActive) MaterialTheme.colorScheme.secondary.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    imageVector = if (isSessionActive) Icons.Rounded.GraphicEq else Icons.Rounded.PlayArrow,
                    contentDescription = null,
                    tint = if (isSessionActive) MaterialTheme.colorScheme.secondary
                    else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
                BengaliText(
                    text = statusLabel,
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.weight(1f)
                )
                if (shadowSecondsLeft != null && shadowSecondsLeft > 0) {
                    StatusBadge(
                        text = "${shadowSecondsLeft} সে.",
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary
                    )
                }
            }

            if (shadowCountdownProgress != null) {
                LinearProgressIndicator(
                    progress = { shadowCountdownProgress.coerceIn(0f, 1f) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(7.dp)
                        .clip(RoundedCornerShape(50.dp)),
                    color = MaterialTheme.colorScheme.secondary,
                    trackColor = MaterialTheme.colorScheme.surfaceContainerLowest
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = onStartOrStop,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (isSessionActive) MaterialTheme.colorScheme.tertiary
                        else MaterialTheme.colorScheme.primary
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("conversation_primary_play_button")
                ) {
                    Icon(
                        imageVector = if (isSessionActive) Icons.Rounded.Stop else Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(5.dp))
                    BengaliText(
                        text = if (isSessionActive) "থামান" else when (activeMode) {
                            ConversationMode.LISTEN_AND_READ -> "সবগুলো একসাথে শুনুন (Play All)"
                            ConversationMode.ROLE_PLAY -> "রোল-প্লে শুরু করুন"
                            ConversationMode.SHADOWING -> "শ্যাডোয়িং শুরু করুন (৪ সে.)"
                        },
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }

                OutlinedButton(
                    onClick = onToggleSpeed,
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .testTag("conversation_speed_toggle")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.SlowMotionVideo,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    BengaliText(
                        text = if (slowSpeed) "ধীর" else "স্বাভাবিক",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun WordMatchFeedbackCard(
    evaluation: SpeechEvaluation,
    language: StudyLanguage,
    modifier: Modifier = Modifier
) {
    val goodMatch = evaluation.matchPercent >= 60
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (goodMatch) SuccessContainer.copy(alpha = 0.65f)
        else MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
        border = BorderStroke(
            1.dp,
            if (goodMatch) SuccessGreen.copy(alpha = 0.45f)
            else MaterialTheme.colorScheme.secondary.copy(alpha = 0.45f)
        ),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BengaliText(
                    text = "মিল: ${evaluation.matchPercent}% • সঠিক শব্দ: ${evaluation.matchedCount}/${evaluation.totalCount}",
                    fontSize = 12.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (goodMatch) SuccessGreen else MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.weight(1f)
                )
                StatusBadge(
                    text = if (goodMatch) "দারুণ!" else "আবার চেষ্টা",
                    containerColor = if (goodMatch) SuccessGreen else MaterialTheme.colorScheme.tertiary,
                    contentColor = Color.White
                )
            }

            // Word-by-word highlight chips: green = matched, red/tertiary = missed
            if (evaluation.tokens.isNotEmpty()) {
                CompositionLocalProvider(
                    LocalLayoutDirection provides if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
                ) {
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalArrangement = Arrangement.spacedBy(if (language.isRtl) 8.dp else 6.dp)
                    ) {
                        evaluation.tokens.forEach { token ->
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = if (token.matched) SuccessContainer
                                else MaterialTheme.colorScheme.tertiaryContainer,
                                border = BorderStroke(
                                    1.dp,
                                    if (token.matched) SuccessGreen else MaterialTheme.colorScheme.tertiary
                                )
                            ) {
                                TargetLanguageText(
                                    text = token.displayText,
                                    language = language,
                                    arabicFontSize = 22.sp,
                                    arabicLineHeight = 42.sp,
                                    englishFontSize = 13.5.sp,
                                    englishLineHeight = 19.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = if (token.matched) SuccessGreen
                                    else MaterialTheme.colorScheme.onTertiaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }
            }

            BengaliText(
                text = "সবুজ = সঠিক উচ্চারণ • লাল = বাদ পড়া শব্দ",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            BengaliText(
                text = "শনাক্তকৃত: ${evaluation.recognizedText}",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
