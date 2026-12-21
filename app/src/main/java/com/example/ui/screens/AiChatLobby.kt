package com.example.ui.screens

import android.net.Uri
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.Forum
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AiPartnerGender
import com.example.data.EnglishFemaleAttireStyle
import com.example.data.FemaleAttireStyle
import com.example.data.LiveChatScenario
import com.example.data.LiveChatScenarios
import com.example.data.MaleAttireStyle
import com.example.data.PartnerActivity
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.theme.NotoSansBengaliFamily

@Composable
internal fun AiChatLobby(
    studentName: String,
    language: StudyLanguage,
    partnerGender: AiPartnerGender,
    maleAttireStyle: MaleAttireStyle,
    femaleAttireStyle: FemaleAttireStyle,
    englishFemaleAttireStyle: EnglishFemaleAttireStyle,
    partnerActivity: PartnerActivity,
    customAvatarPath: String?,
    isSpeaking: Boolean,
    micNotice: String? = null,
    onDismissMicNotice: () -> Unit = {},
    onSelectPartner: (AiPartnerGender) -> Unit,
    onSelectMaleAttire: (MaleAttireStyle) -> Unit,
    onSelectFemaleAttire: (FemaleAttireStyle) -> Unit,
    onSelectEnglishFemaleAttire: (EnglishFemaleAttireStyle) -> Unit,
    onSelectActivity: (PartnerActivity) -> Unit,
    onUploadPhoto: (Uri) -> Unit,
    onResetPhoto: () -> Unit,
    onStartActivityStarter: (PartnerActivity) -> Unit,
    onStartFreeVoiceCall: () -> Unit,
    onStartCustomTopic: (String) -> Unit,
    onSelectScenario: (LiveChatScenario) -> Unit,
    modifier: Modifier = Modifier
) {
    var customTopic by remember { mutableStateOf("") }
    val rows = remember { LiveChatScenarios.all.chunked(2) }

    fun submitCustomTopic() {
        val topic = customTopic.trim()
        if (topic.isNotEmpty()) {
            customTopic = ""
            onStartCustomTopic(topic)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Mic Permission / Unsupported Browser Error Banner
        if (micNotice != null) {
            item {
                AnimatedVisibility(visible = true) {
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.4f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("lobby_mic_error_banner")
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(start = 12.dp, top = 8.dp, bottom = 8.dp, end = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.ErrorOutline,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.size(20.dp)
                            )
                            BengaliText(
                                text = micNotice,
                                fontSize = 12.5.sp,
                                lineHeight = 18.sp,
                                color = MaterialTheme.colorScheme.onTertiaryContainer,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(onClick = onDismissMicNotice) {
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
        }

        // Interactive AI Video Call / Animated Partner View
        item {
            AiPartnerVideoCard(
                language = language,
                partnerGender = partnerGender,
                maleAttireStyle = maleAttireStyle,
                femaleAttireStyle = femaleAttireStyle,
                englishFemaleAttireStyle = englishFemaleAttireStyle,
                partnerActivity = partnerActivity,
                customAvatarPath = customAvatarPath,
                isSpeaking = isSpeaking,
                isListening = false,
                isLiveCall = false,
                compactMode = false,
                onSelectPartner = onSelectPartner,
                onSelectMaleAttire = onSelectMaleAttire,
                onSelectFemaleAttire = onSelectFemaleAttire,
                onSelectEnglishFemaleAttire = onSelectEnglishFemaleAttire,
                onSelectActivity = onSelectActivity,
                onUploadPhoto = onUploadPhoto,
                onResetPhoto = onResetPhoto,
                onStartActivityStarter = { onStartActivityStarter(partnerActivity) }
            )
        }

        // Live Voice Call Primary CTA
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BengaliText(
                        text = "$studentName, সরাসরি ফোনের মতো ${partnerGender.partnerDisplayNameBn(language)}-এর সাথে ${language.bengaliLabel} ভাষায় কথা বলুন (${if (partnerGender.isFemaleVoice) "নারী কণ্ঠে" else "পুরুষ কণ্ঠে"})।",
                        fontSize = 12.sp,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                    )
                    Button(
                        onClick = onStartFreeVoiceCall,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 50.dp)
                            .testTag("start_live_voice_call_button")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Call,
                            contentDescription = null,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        BengaliText(
                            text = "মুক্ত লাইভ ভয়েস কল শুরু করুন",
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimary
                        )
                    }
                }
            }
        }

        // Custom Topic Input
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BengaliText(
                        text = "নিজের পছন্দমতো বিষয় দিন",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedTextField(
                            value = customTopic,
                            onValueChange = { customTopic = it },
                            placeholder = {
                                BengaliText(
                                    text = "যেমন: প্রিয় বই নিয়ে কথা বলা...",
                                    fontSize = 13.sp,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                )
                            },
                            singleLine = true,
                            textStyle = TextStyle(
                                fontFamily = NotoSansBengaliFamily,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            ),
                            shape = RoundedCornerShape(14.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                unfocusedBorderColor = MaterialTheme.colorScheme.outlineVariant
                            ),
                            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Go),
                            keyboardActions = KeyboardActions(onGo = { submitCustomTopic() }),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("custom_topic_input")
                        )
                        Button(
                            onClick = { submitCustomTopic() },
                            enabled = customTopic.isNotBlank(),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 12.dp),
                            modifier = Modifier
                                .heightIn(min = 52.dp)
                                .testTag("custom_topic_start_button")
                        ) {
                            Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            BengaliText(
                                text = "শুরু",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (customTopic.isNotBlank()) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
        }

        // 16 Quick Scenario Cards heading
        item {
            BengaliText(
                text = "দ্রুত কথোপকথনের বিষয় (${LiveChatScenarios.all.size}টি)",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        }

        items(rows, key = { pair -> pair.first().id }) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { scenario ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surfaceContainerLowest,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        shadowElevation = 1.dp,
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 96.dp)
                            .clickable { onSelectScenario(scenario) }
                            .testTag("ai_scenario_${scenario.id}")
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Forum,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(20.dp)
                            )
                            BengaliText(
                                text = scenario.titleBn,
                                fontSize = 13.5.sp,
                                lineHeight = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            BengaliText(
                                text = scenario.subtitleBn,
                                fontSize = 11.sp,
                                lineHeight = 15.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                if (pair.size == 1) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        item { Spacer(modifier = Modifier.height(14.dp)) }
    }
}
