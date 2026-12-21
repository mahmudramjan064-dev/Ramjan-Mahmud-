package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Check
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Face3
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Speed
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.SpeechHelper
import com.example.data.StudyLanguage
import com.example.data.VoiceProfile
import com.example.data.VoiceSettings
import java.util.Locale

@Composable
fun VoiceSettingsDialog(
    language: StudyLanguage,
    voiceSettings: VoiceSettings,
    initialFemaleTab: Boolean,
    speechHelper: SpeechHelper,
    onSaveProfile: (isFemale: Boolean, profile: VoiceProfile) -> Unit,
    onResetAllVoices: () -> Unit,
    onDismiss: () -> Unit
) {
    var editingFemale by remember(initialFemaleTab) { mutableStateOf(initialFemaleTab) }
    val voicesVersion by speechHelper.voicesVersion.collectAsStateWithLifecycle()
    val voiceOptions = remember(language, voicesVersion) {
        speechHelper.availableVoicesFor(language)
    }

    val savedProfile = if (editingFemale) voiceSettings.female else voiceSettings.male
    var selectedVoiceName by remember(editingFemale, savedProfile.voiceName) {
        mutableStateOf(savedProfile.voiceName)
    }
    var speed by remember(editingFemale, savedProfile.speed) {
        mutableFloatStateOf(savedProfile.speed.coerceIn(0.6f, 1.4f))
    }
    var pitch by remember(editingFemale, savedProfile.pitch) {
        mutableFloatStateOf(savedProfile.pitch.coerceIn(0.7f, 1.4f))
    }

    val currentPreviewProfile = VoiceProfile(
        voiceName = selectedVoiceName,
        speed = speed,
        pitch = pitch
    )

    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Rounded.Tune,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(26.dp)
            )
        },
        title = {
            BengaliText(
                text = "ভয়েস সেটিংস",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
        },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BengaliText(
                    text = "পুরুষ (শিক্ষক ও আহমাদ) এবং নারী (মারিয়াম) কণ্ঠের জন্য আলাদা গতি, পিচ ও ভয়েস নির্ধারণ করুন (${language.bengaliLabel} • ${language.ttsLocaleTag})।",
                    fontSize = 12.sp,
                    lineHeight = 17.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                // Separate Male / Female voice tabs
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(false to "পুরুষ কণ্ঠ", true to "নারী কণ্ঠ").forEach { (isFem, label) ->
                        val selected = editingFemale == isFem
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = if (selected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.surfaceContainerLow,
                            border = BorderStroke(
                                1.dp,
                                if (selected) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.outlineVariant
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { editingFemale = isFem }
                                .testTag("voice_tab_${if (isFem) "female" else "male"}")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = if (isFem) Icons.Rounded.Face3 else Icons.Rounded.Face,
                                    contentDescription = null,
                                    tint = if (selected) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                BengaliText(
                                    text = label,
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (selected) MaterialTheme.colorScheme.onPrimary
                                    else MaterialTheme.colorScheme.onSurface
                                )
                            }
                        }
                    }
                }

                // Speed Slider (0.6x - 1.4x)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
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
                                    imageVector = Icons.Rounded.Speed,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(17.dp)
                                )
                                BengaliText(
                                    text = "কথার গতি (Speed)",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            BengaliText(
                                text = String.format(Locale.US, "%.2fx", speed),
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                        Slider(
                            value = speed,
                            onValueChange = { speed = (Math.round(it * 20f) / 20f).coerceIn(0.6f, 1.4f) },
                            valueRange = 0.6f..1.4f,
                            modifier = Modifier.testTag("voice_speed_slider")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            BengaliText("০.৬x (ধীরে)", fontSize = 10.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            BengaliText("১.৪x (দ্রুত)", fontSize = 10.5.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }

                // Pitch Slider (0.7 - 1.4)
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(2.dp)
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
                                    imageVector = Icons.Rounded.GraphicEq,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(17.dp)
                                )
                                BengaliText(
                                    text = "স্বরের তীক্ষ্ণতা (Pitch)",
                                    fontSize = 12.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                            }
                            BengaliText(
                                text = String.format(Locale.US, "%.2f", pitch),
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                        Slider(
                            value = pitch,
                            onValueChange = { pitch = (Math.round(it * 20f) / 20f).coerceIn(0.7f, 1.4f) },
                            valueRange = 0.7f..1.4f,
                            modifier = Modifier.testTag("voice_pitch_slider")
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            BengaliText(
                                if (editingFemale) "০.৭ (গম্ভীর)" else "০.৭ (ডিফল্ট ০.৯)",
                                fontSize = 10.5.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            BengaliText(
                                if (editingFemale) "১.৪ (ডিফল্ট ১.২৫)" else "১.৪ (উচ্চ স্বর)",
                                fontSize = 10.5.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Voice Picker
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    BengaliText(
                        text = "ভয়েস নির্বাচন (${language.bengaliLabel})",
                        fontSize = 12.5.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    VoiceSelectRow(
                        label = if (editingFemale) "স্বয়ংক্রিয় নারী কণ্ঠ (Auto)" else "স্বয়ংক্রিয় পুরুষ কণ্ঠ (Auto)",
                        selected = selectedVoiceName.isNullOrBlank(),
                        onClick = { selectedVoiceName = null },
                        testTag = "voice_option_auto"
                    )

                    if (voiceOptions.isEmpty()) {
                        BengaliText(
                            text = "ডিভাইসে অতিরিক্ত ${language.bengaliLabel} ভয়েস তালিকা পাওয়া যায়নি। স্বয়ংক্রিয় কণ্ঠ ও পিচ ব্যবহৃত হবে।",
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        voiceOptions.take(6).forEachIndexed { idx, option ->
                            VoiceSelectRow(
                                label = option.labelBn,
                                selected = selectedVoiceName == option.name,
                                onClick = { selectedVoiceName = option.name },
                                testTag = "voice_option_$idx"
                            )
                        }
                    }
                }

                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                // Test Voice Button
                Button(
                    onClick = {
                        speechHelper.testVoice(
                            language = language,
                            isFemale = editingFemale,
                            profile = currentPreviewProfile
                        )
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("test_voice_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(19.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    BengaliText(
                        text = "ভয়েস পরীক্ষা করুন (Test Voice)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }

                // Reset Voices to Default
                OutlinedButton(
                    onClick = {
                        speechHelper.stop()
                        selectedVoiceName = null
                        speed = 1.0f
                        pitch = if (editingFemale) 1.25f else 0.9f
                        onResetAllVoices()
                    },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 48.dp)
                        .testTag("reset_voice_settings_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.RestartAlt,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    BengaliText(
                        text = "ডিফল্ট ভয়েসে ফিরুন (পুরুষ ০.৯ • নারী ১.২৫)",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    speechHelper.stop()
                    onSaveProfile(editingFemale, currentPreviewProfile)
                    onDismiss()
                },
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("save_voice_settings_button")
            ) {
                BengaliText(
                    text = "সংরক্ষণ",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }
        },
        dismissButton = {
            TextButton(
                onClick = {
                    speechHelper.stop()
                    onDismiss()
                },
                modifier = Modifier.heightIn(min = 48.dp)
            ) {
                BengaliText(
                    text = "বন্ধ করুন",
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    )
}

@Composable
private fun VoiceSelectRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = if (selected) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f)
        else MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(
            1.dp,
            if (selected) MaterialTheme.colorScheme.primary
            else MaterialTheme.colorScheme.outlineVariant
        ),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            BengaliText(
                text = label,
                fontSize = 12.sp,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
                else MaterialTheme.colorScheme.onSurface,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
            if (selected) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Check,
                        contentDescription = "নির্বাচিত",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }
    }
}
