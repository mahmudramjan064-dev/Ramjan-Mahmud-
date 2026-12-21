package com.example.ui.screens

import android.graphics.BitmapFactory
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.CallEnd
import androidx.compose.material.icons.rounded.Chair
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Face3
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material.icons.rounded.MicOff
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AiPartnerGender
import com.example.data.ChatMessage
import com.example.data.ChatRole
import com.example.data.EnglishFemaleAttireStyle
import com.example.data.FemaleAttireStyle
import com.example.data.MaleAttireStyle
import com.example.data.PartnerActivity
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.sin

internal fun formatCallDuration(seconds: Int): String {
    val safe = seconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return String.format(Locale.US, "%02d:%02d", mins, secs)
}

@Composable
private fun rememberCustomAvatarBitmap(customAvatarPath: String?): ImageBitmap? {
    val bitmap by produceState<ImageBitmap?>(initialValue = null, key1 = customAvatarPath) {
        value = if (customAvatarPath.isNullOrBlank()) {
            null
        } else {
            withContext(Dispatchers.IO) {
                try {
                    val file = File(customAvatarPath)
                    if (file.exists() && file.canRead()) {
                        BitmapFactory.decodeFile(file.absolutePath)?.asImageBitmap()
                    } else null
                } catch (_: Exception) {
                    null
                }
            }
        }
    }
    return bitmap
}

/**
 * Realistic Phone Audio Call Screen with circular avatar, live timer,
 * animated voice-wave ring, live bilingual subtitles, Mute, Switch to Video,
 * Voice Settings, and End Call controls.
 */
@Composable
internal fun AiAudioCallView(
    language: StudyLanguage,
    partnerGender: AiPartnerGender,
    maleAttireStyle: MaleAttireStyle,
    femaleAttireStyle: FemaleAttireStyle,
    englishFemaleAttireStyle: EnglishFemaleAttireStyle,
    customAvatarPath: String?,
    callDurationSeconds: Int,
    isSpeaking: Boolean,
    isListening: Boolean,
    isBusy: Boolean,
    isMuted: Boolean,
    latestSubtitleMessage: ChatMessage?,
    errorNotice: String?,
    onToggleMute: () -> Unit,
    onSwitchToVideo: () -> Unit,
    onOpenVoiceSettings: () -> Unit,
    onManualListen: () -> Unit,
    onEndCall: () -> Unit,
    modifier: Modifier = Modifier
) {
    val customBitmap = rememberCustomAvatarBitmap(customAvatarPath)
    val defaultPortraitRes = when (partnerGender) {
        AiPartnerGender.MALE -> when (maleAttireStyle) {
            MaleAttireStyle.SMART_CASUAL -> R.drawable.img_male_smart_casual_1797843682616
            MaleAttireStyle.MODERN_PANJABI -> R.drawable.img_male_modern_panjabi_1797843683498
            MaleAttireStyle.EXECUTIVE_FORMAL -> R.drawable.img_male_exec_formal_1797843685511
        }
        AiPartnerGender.FEMALE -> if (language == StudyLanguage.ARABIC) {
            when (femaleAttireStyle) {
                FemaleAttireStyle.ISLAMIC -> R.drawable.img_saudi_modern_abaya_1797843943516
                FemaleAttireStyle.TRADITIONAL -> R.drawable.img_saudi_gulf_jalabiya_1797843945273
            }
        } else {
            when (englishFemaleAttireStyle) {
                EnglishFemaleAttireStyle.MAXI_DRESS -> R.drawable.img_us_modest_maxi_1797843944664
                EnglishFemaleAttireStyle.BLAZER -> R.drawable.img_us_blazer_outfit_1797843945004
                EnglishFemaleAttireStyle.CARDIGAN_SKIRT -> R.drawable.img_us_cardigan_skirt_1797843944525
            }
        }
    }

    val infiniteTransition = rememberInfiniteTransition(label = "audio_call_rings")
    val ringPulse by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1_800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "ring_pulse"
    )
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "audio_wave_phase"
    )

    val ringColor by animateColorAsState(
        targetValue = when {
            isMuted -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.35f)
            isSpeaking -> MaterialTheme.colorScheme.secondary
            isListening -> SuccessGreen
            isBusy -> MaterialTheme.colorScheme.secondaryContainer
            else -> MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.6f)
        },
        label = "audio_ring_color"
    )

    val partnerDisplayName = partnerGender.partnerDisplayNameBn(language)
    val statusText = when {
        isMuted -> "মাইক্রোফোন মিউট করা আছে"
        isBusy -> "$partnerDisplayName উত্তর তৈরি করছেন..."
        isSpeaking -> "$partnerDisplayName কথা বলছেন..."
        isListening -> "আপনার কথা শুনছি..."
        else -> "কথা বলার জন্য প্রস্তুত"
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primary,
                        MaterialTheme.colorScheme.primary.copy(alpha = 0.90f),
                        MaterialTheme.colorScheme.scrim.copy(alpha = 0.92f)
                    )
                )
            )
            .testTag("audio_call_overlay")
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top bar: Call Badge, Timer & Voice Settings
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color.White.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(if (isMuted) MaterialTheme.colorScheme.tertiary else SuccessGreen)
                        )
                        BengaliText(
                            text = "অডিও কল • ${formatCallDuration(callDurationSeconds)}",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = Color.White.copy(alpha = 0.16f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .heightIn(min = 42.dp)
                        .clip(RoundedCornerShape(50.dp))
                        .clickable(onClick = onOpenVoiceSettings)
                        .testTag("audio_call_voice_settings_button")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Tune,
                            contentDescription = "ভয়েস সেটিংস",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                        BengaliText(
                            text = "ভয়েস",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            // Center: Partner Name, Status & Animated Voice-Wave Ring
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.size(210.dp)
                ) {
                    // Expanding pulsing voice-wave rings
                    Canvas(modifier = Modifier.fillMaxSize()) {
                        val center = Offset(size.width / 2f, size.height / 2f)
                        val baseRadius = size.minDimension * 0.34f
                        val maxRadius = size.minDimension * 0.49f
                        val activeMotion = isSpeaking || isListening || isBusy
                        if (activeMotion) {
                            for (i in 0..2) {
                                val p = (ringPulse + i * 0.33f) % 1f
                                val r = baseRadius + (maxRadius - baseRadius) * p
                                val alpha = (1f - p) * (if (isSpeaking) 0.55f else 0.38f)
                                drawCircle(
                                    color = ringColor.copy(alpha = alpha),
                                    radius = r,
                                    center = center,
                                    style = Stroke(width = if (isSpeaking) 5f else 3f)
                                )
                            }
                        } else {
                            drawCircle(
                                color = ringColor.copy(alpha = 0.3f),
                                radius = baseRadius + 14f,
                                center = center,
                                style = Stroke(width = 3f)
                            )
                        }
                    }

                    // Circular Partner Photo
                    Box(
                        modifier = Modifier
                            .size(142.dp)
                            .scale(if (isSpeaking) 1.03f + sin(wavePhase) * 0.015f else 1f)
                            .clip(CircleShape)
                            .border(3.5.dp, ringColor, CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        if (customBitmap != null) {
                            Image(
                                bitmap = customBitmap,
                                contentDescription = partnerDisplayName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            Image(
                                painter = painterResource(id = defaultPortraitRes),
                                contentDescription = partnerDisplayName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }

                BengaliText(
                    text = partnerDisplayName,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    if (isBusy) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 2.dp,
                            color = MaterialTheme.colorScheme.secondaryContainer
                        )
                    } else if (isSpeaking || isListening) {
                        CallWaveBars(
                            phase = wavePhase,
                            barColor = ringColor,
                            barCount = 7,
                            maxHeightDp = 16f
                        )
                    }
                    BengaliText(
                        text = statusText,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.White.copy(alpha = 0.9f)
                    )
                }

                BengaliText(
                    text = "${language.bengaliLabel} • ${if (partnerGender.isFemaleVoice) "নারী কণ্ঠ" else "পুরুষ কণ্ঠ"}",
                    fontSize = 11.5.sp,
                    color = Color.White.copy(alpha = 0.72f)
                )
            }

            // Bottom Section: Error notice, Live Subtitles & Call Control Bar
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!errorNotice.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.95f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        BengaliText(
                            text = errorNotice,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                        )
                    }
                }

                LiveSubtitlesCard(
                    message = latestSubtitleMessage,
                    language = language,
                    partnerNameBn = partnerDisplayName,
                    isListening = isListening,
                    isMuted = isMuted,
                    onManualListen = onManualListen
                )

                CallControlsRow(
                    isMuted = isMuted,
                    isVideoMode = false,
                    onToggleMute = onToggleMute,
                    onSwitchMode = onSwitchToVideo,
                    onEndCall = onEndCall
                )
            }
        }
    }
}

/**
 * Full-Screen Interactive Animated Partner Video Call View with dynamic activity scenes,
 * speaking glow & lip-sync waves, photo upload, partner/attire/activity quick switcher,
 * live subtitles, Mute, Switch to Audio, Voice Settings, and End Call controls.
 */
@Composable
internal fun AiVideoCallView(
    language: StudyLanguage,
    partnerGender: AiPartnerGender,
    maleAttireStyle: MaleAttireStyle,
    femaleAttireStyle: FemaleAttireStyle,
    englishFemaleAttireStyle: EnglishFemaleAttireStyle,
    partnerActivity: PartnerActivity,
    customAvatarPath: String?,
    callDurationSeconds: Int,
    isSpeaking: Boolean,
    isListening: Boolean,
    isBusy: Boolean,
    isMuted: Boolean,
    latestSubtitleMessage: ChatMessage?,
    errorNotice: String?,
    onSelectPartner: (AiPartnerGender) -> Unit,
    onSelectMaleAttire: (MaleAttireStyle) -> Unit,
    onSelectFemaleAttire: (FemaleAttireStyle) -> Unit,
    onSelectEnglishFemaleAttire: (EnglishFemaleAttireStyle) -> Unit,
    onSelectActivity: (PartnerActivity) -> Unit,
    onUploadPhoto: (Uri) -> Unit,
    onResetPhoto: () -> Unit,
    onToggleMute: () -> Unit,
    onSwitchToAudio: () -> Unit,
    onOpenVoiceSettings: () -> Unit,
    onManualListen: () -> Unit,
    onEndCall: () -> Unit,
    modifier: Modifier = Modifier
) {
    var showSceneDrawer by remember { mutableStateOf(false) }
    val customBitmap = rememberCustomAvatarBitmap(customAvatarPath)

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) onUploadPhoto(uri)
    }

    val defaultPortraitRes = when (partnerGender) {
        AiPartnerGender.MALE -> when (maleAttireStyle) {
            MaleAttireStyle.SMART_CASUAL -> R.drawable.img_male_smart_casual_1797843682616
            MaleAttireStyle.MODERN_PANJABI -> R.drawable.img_male_modern_panjabi_1797843683498
            MaleAttireStyle.EXECUTIVE_FORMAL -> R.drawable.img_male_exec_formal_1797843685511
        }
        AiPartnerGender.FEMALE -> if (language == StudyLanguage.ARABIC) {
            when (femaleAttireStyle) {
                FemaleAttireStyle.ISLAMIC -> R.drawable.img_saudi_modern_abaya_1797843943516
                FemaleAttireStyle.TRADITIONAL -> R.drawable.img_saudi_gulf_jalabiya_1797843945273
            }
        } else {
            when (englishFemaleAttireStyle) {
                EnglishFemaleAttireStyle.MAXI_DRESS -> R.drawable.img_us_modest_maxi_1797843944664
                EnglishFemaleAttireStyle.BLAZER -> R.drawable.img_us_blazer_outfit_1797843945004
                EnglishFemaleAttireStyle.CARDIGAN_SKIRT -> R.drawable.img_us_cardigan_skirt_1797843944525
            }
        }
    }
    val partnerDisplayName = partnerGender.partnerDisplayNameBn(language)

    val sceneBackdropRes = when (partnerActivity) {
        PartnerActivity.STUDYING -> R.drawable.img_scene_studying_1797816687129
        PartnerActivity.DINING -> R.drawable.img_scene_dining_1797816687903
        PartnerActivity.RELAXING -> R.drawable.img_scene_relaxing_1797816709834
    }

    val infiniteTransition = rememberInfiniteTransition(label = "video_call_motion")
    val sceneScale by infiniteTransition.animateFloat(
        initialValue = 1.04f,
        targetValue = 1.13f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "video_scene_scale"
    )
    val scenePanX by infiniteTransition.animateFloat(
        initialValue = -16f,
        targetValue = 16f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "video_scene_pan"
    )
    val swayPhase by infiniteTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = when (partnerActivity) {
                    PartnerActivity.STUDYING -> 3_400
                    PartnerActivity.DINING -> 2_900
                    PartnerActivity.RELAXING -> 4_400
                },
                easing = FastOutSlowInEasing
            ),
            repeatMode = RepeatMode.Reverse
        ),
        label = "video_partner_sway"
    )
    val wavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 850, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "video_wave_phase"
    )
    val auraPulse by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.10f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 720, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "video_aura_pulse"
    )
    val steamRise by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2_800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "video_steam"
    )

    val auraColor by animateColorAsState(
        targetValue = when {
            isMuted -> Color.White.copy(alpha = 0.45f)
            isSpeaking -> MaterialTheme.colorScheme.secondary
            isListening -> SuccessGreen
            else -> MaterialTheme.colorScheme.primaryContainer
        },
        label = "video_aura_color"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .testTag("video_call_overlay")
    ) {
        // 1) Dynamic Activity Scene Backdrop
        AnimatedContent(
            targetState = sceneBackdropRes,
            transitionSpec = { fadeIn(tween(450)) togetherWith fadeOut(tween(450)) },
            label = "video_scene_crossfade"
        ) { resId ->
            Image(
                painter = painterResource(id = resId),
                contentDescription = partnerActivity.sceneHintBn,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        scaleX = sceneScale
                        scaleY = sceneScale
                        translationX = scenePanX
                    }
            )
        }

        // 2) Scrim for crisp contrast
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.scrim.copy(alpha = 0.56f),
                            MaterialTheme.colorScheme.scrim.copy(alpha = 0.24f),
                            MaterialTheme.colorScheme.scrim.copy(alpha = 0.80f)
                        )
                    )
                )
        )

        // 3) Subtle animated steam wisps for dining scene
        if (partnerActivity == PartnerActivity.DINING) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                val baseX = size.width * 0.78f
                val baseY = size.height * 0.54f
                for (i in 0..2) {
                    val p = (steamRise + i * 0.33f) % 1f
                    val alpha = (1f - p) * 0.40f
                    val drift = sin((p * 2f * PI) + i).toFloat() * 12f
                    val path = Path().apply {
                        moveTo(baseX + i * 16f, baseY - p * 20f)
                        quadraticTo(
                            baseX + i * 16f + drift,
                            baseY - p * 60f - 18f,
                            baseX + i * 16f - drift * 0.6f,
                            baseY - p * 98f - 28f
                        )
                    }
                    drawPath(
                        path = path,
                        color = Color.White.copy(alpha = alpha),
                        style = Stroke(width = 3.5f, cap = StrokeCap.Round)
                    )
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Top HUD: Timer, Scene Settings, Voice Settings
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.58f),
                        border = BorderStroke(1.dp, auraColor.copy(alpha = 0.7f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .scale(if (isSpeaking || isListening) auraPulse else 1f)
                                    .clip(CircleShape)
                                    .background(if (isMuted) MaterialTheme.colorScheme.tertiary else SuccessGreen)
                            )
                            BengaliText(
                                text = "ভিডিও কল • ${formatCallDuration(callDurationSeconds)}",
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(40.dp)
                                .clip(CircleShape)
                                .clickable {
                                    photoPickerLauncher.launch(
                                        PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                    )
                                }
                                .testTag("video_call_upload_photo_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.PhotoCamera,
                                    contentDescription = "ছবি পরিবর্তন করুন",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = if (showSceneDrawer) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(40.dp)
                                .clip(CircleShape)
                                .clickable { showSceneDrawer = !showSceneDrawer }
                                .testTag("video_call_scene_drawer_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Checkroom,
                                    contentDescription = "পার্টনার, পোশাক ও দৃশ্য পরিবর্তন করুন",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }

                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.55f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.25f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(40.dp)
                                .clip(CircleShape)
                                .clickable(onClick = onOpenVoiceSettings)
                                .testTag("video_call_voice_settings_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Tune,
                                    contentDescription = "ভয়েস সেটিংস",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }

                // Inline Toggleable Partner / Attire / Activity Switcher inside Video Call
                AnimatedVisibility(visible = showSceneDrawer) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.78f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                AiPartnerGender.entries.forEach { gender ->
                                    val selected = gender == partnerGender
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (selected) MaterialTheme.colorScheme.primary
                                        else Color.White.copy(alpha = 0.14f),
                                        modifier = Modifier
                                            .weight(1f)
                                            .heightIn(min = 42.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { onSelectPartner(gender) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Icon(
                                                imageVector = if (gender == AiPartnerGender.MALE) Icons.Rounded.Face
                                                else Icons.Rounded.Face3,
                                                contentDescription = null,
                                                tint = Color.White,
                                                modifier = Modifier.size(16.dp)
                                            )
                                            Spacer(modifier = Modifier.width(5.dp))
                                            BengaliText(
                                                text = gender.partnerShortLabelBn(language),
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = Color.White,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                                if (!customAvatarPath.isNullOrBlank()) {
                                    IconButton(onClick = onResetPhoto) {
                                        Icon(
                                            imageVector = Icons.Rounded.RestartAlt,
                                            contentDescription = "ডিফল্ট ছবি",
                                            tint = Color.White
                                        )
                                    }
                                }
                            }

                            if (partnerGender == AiPartnerGender.MALE) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    MaleAttireStyle.entries.forEach { style ->
                                        val selected = style == maleAttireStyle
                                        Surface(
                                            shape = RoundedCornerShape(50.dp),
                                            color = if (selected) MaterialTheme.colorScheme.secondary
                                            else Color.White.copy(alpha = 0.14f),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(50.dp))
                                                .clickable { onSelectMaleAttire(style) }
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                            ) {
                                                BengaliText(
                                                    text = style.labelBn,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (selected) MaterialTheme.colorScheme.onSecondary else Color.White,
                                                    maxLines = 1
                                                )
                                            }
                                        }
                                    }
                                }
                            } else if (language == StudyLanguage.ARABIC) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    FemaleAttireStyle.entries.forEach { style ->
                                        val selected = style == femaleAttireStyle
                                        Surface(
                                            shape = RoundedCornerShape(50.dp),
                                            color = if (selected) MaterialTheme.colorScheme.secondary
                                            else Color.White.copy(alpha = 0.14f),
                                            modifier = Modifier
                                                .weight(1f)
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(50.dp))
                                                .clickable { onSelectFemaleAttire(style) }
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 7.dp)
                                            ) {
                                                BengaliText(
                                                    text = style.labelBn,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (selected) MaterialTheme.colorScheme.onSecondary else Color.White,
                                                    maxLines = 1,
                                                    overflow = TextOverflow.Ellipsis
                                                )
                                            }
                                        }
                                    }
                                }
                            } else {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    EnglishFemaleAttireStyle.entries.forEach { style ->
                                        val selected = style == englishFemaleAttireStyle
                                        Surface(
                                            shape = RoundedCornerShape(50.dp),
                                            color = if (selected) MaterialTheme.colorScheme.secondary
                                            else Color.White.copy(alpha = 0.14f),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .clip(RoundedCornerShape(50.dp))
                                                .clickable { onSelectEnglishFemaleAttire(style) }
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                                            ) {
                                                BengaliText(
                                                    text = style.labelBn,
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = if (selected) MaterialTheme.colorScheme.onSecondary else Color.White,
                                                    maxLines = 1
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                PartnerActivity.entries.forEach { activity ->
                                    val selected = activity == partnerActivity
                                    val icon: ImageVector = when (activity) {
                                        PartnerActivity.STUDYING -> Icons.Rounded.MenuBook
                                        PartnerActivity.DINING -> Icons.Rounded.LocalCafe
                                        PartnerActivity.RELAXING -> Icons.Rounded.Chair
                                    }
                                    Surface(
                                        shape = RoundedCornerShape(50.dp),
                                        color = if (selected) MaterialTheme.colorScheme.primaryContainer
                                        else Color.White.copy(alpha = 0.14f),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .clip(RoundedCornerShape(50.dp))
                                            .clickable { onSelectActivity(activity) }
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                                        ) {
                                            Icon(
                                                imageVector = icon,
                                                contentDescription = null,
                                                tint = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else Color.White,
                                                modifier = Modifier.size(14.dp)
                                            )
                                            BengaliText(
                                                text = activity.labelBn,
                                                fontSize = 11.sp,
                                                fontWeight = FontWeight.Bold,
                                                color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer else Color.White
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Center: Animated Partner Portrait with speaking glow & lip-sync waves
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    if (isSpeaking || isListening) {
                        Canvas(modifier = Modifier.size(214.dp)) {
                            val r = size.minDimension / 2f
                            drawCircle(
                                color = auraColor.copy(alpha = 0.24f),
                                radius = r * auraPulse
                            )
                            drawCircle(
                                color = auraColor.copy(alpha = 0.65f),
                                radius = 90.dp.toPx() + (auraPulse - 0.94f) * 44f,
                                style = Stroke(width = 4f)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(164.dp)
                            .graphicsLayer {
                                rotationZ = swayPhase * if (partnerActivity == PartnerActivity.DINING) 2f else 1.2f
                                translationY = swayPhase * 4.5f
                                val s = if (isSpeaking) 1.03f + sin(wavePhase * 2f) * 0.018f else 1f
                                scaleX = s
                                scaleY = s
                            }
                            .clip(CircleShape)
                            .border(3.5.dp, auraColor, CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        if (customBitmap != null) {
                            Image(
                                bitmap = customBitmap,
                                contentDescription = partnerDisplayName,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            AnimatedContent(
                                targetState = defaultPortraitRes,
                                transitionSpec = { fadeIn(tween(300)) togetherWith fadeOut(tween(300)) },
                                label = "video_portrait_crossfade"
                            ) { resId ->
                                Image(
                                    painter = painterResource(id = resId),
                                    contentDescription = partnerDisplayName,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        if (isSpeaking) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(34.dp)
                                    .align(Alignment.BottomCenter)
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, auraColor.copy(alpha = 0.65f))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                CallWaveBars(
                                    phase = wavePhase,
                                    barColor = Color.White,
                                    barCount = 9,
                                    maxHeightDp = 16f
                                )
                            }
                        }
                    }
                }

                Surface(
                    shape = RoundedCornerShape(50.dp),
                    color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.56f),
                    border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (isBusy) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(13.dp),
                                strokeWidth = 2.dp,
                                color = MaterialTheme.colorScheme.secondaryContainer
                            )
                        }
                        BengaliText(
                            text = when {
                                isMuted -> "$partnerDisplayName • মিউট করা আছে"
                                isBusy -> "$partnerDisplayName উত্তর তৈরি করছেন..."
                                isSpeaking -> "$partnerDisplayName কথা বলছেন..."
                                isListening -> "আপনার কথা শুনছি..."
                                else -> "$partnerDisplayName • ${partnerActivity.statusBn}"
                            },
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color.White
                        )
                    }
                }
            }

            // Bottom HUD: Error Notice, Live Subtitles & Call Control Bar
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(10.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (!errorNotice.isNullOrBlank()) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.95f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        BengaliText(
                            text = errorNotice,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp,
                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                        )
                    }
                }

                LiveSubtitlesCard(
                    message = latestSubtitleMessage,
                    language = language,
                    partnerNameBn = partnerDisplayName,
                    isListening = isListening,
                    isMuted = isMuted,
                    onManualListen = onManualListen
                )

                CallControlsRow(
                    isMuted = isMuted,
                    isVideoMode = true,
                    onToggleMute = onToggleMute,
                    onSwitchMode = onSwitchToAudio,
                    onEndCall = onEndCall
                )
            }
        }
    }
}

@Composable
private fun LiveSubtitlesCard(
    message: ChatMessage?,
    language: StudyLanguage,
    partnerNameBn: String,
    isListening: Boolean,
    isMuted: Boolean,
    onManualListen: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.72f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("live_subtitles_card")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                BengaliText(
                    text = when {
                        message == null -> "লাইভ সাবটাইটেল"
                        message.role == ChatRole.USER -> "আপনি বলেছেন"
                        else -> partnerNameBn
                    },
                    fontSize = 10.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.secondaryContainer
                )
                if (!isListening && !isMuted) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = Color.White.copy(alpha = 0.16f),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .clip(RoundedCornerShape(50.dp))
                            .clickable(onClick = onManualListen)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Mic,
                                contentDescription = "আবার বলুন",
                                tint = Color.White,
                                modifier = Modifier.size(13.dp)
                            )
                            BengaliText(
                                text = "বলুন",
                                fontSize = 10.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            if (message == null) {
                BengaliText(
                    text = if (isMuted) "মাইক্রোফোন মিউট করা আছে। কথা বলতে 'মিউট' বন্ধ করুন।"
                    else "যেকোনো কিছু বলুন—${language.bengaliLabel} ও বাংলা সাবটাইটেল এখানে সাথে সাথে দেখা যাবে।",
                    fontSize = 12.5.sp,
                    lineHeight = 18.sp,
                    color = Color.White.copy(alpha = 0.85f)
                )
            } else {
                TargetLanguageText(
                    text = message.text,
                    language = language,
                    arabicFontSize = 20.sp,
                    arabicLineHeight = 36.sp,
                    englishFontSize = 14.5.sp,
                    englishLineHeight = 20.sp,
                    color = Color.White,
                    modifier = Modifier.fillMaxWidth()
                )
                if (message.translationBn.isNotBlank()) {
                    BengaliText(
                        text = message.translationBn,
                        fontSize = 12.sp,
                        lineHeight = 17.sp,
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.95f)
                    )
                }
            }
        }
    }
}

@Composable
private fun CallControlsRow(
    isMuted: Boolean,
    isVideoMode: Boolean,
    onToggleMute: () -> Unit,
    onSwitchMode: () -> Unit,
    onEndCall: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(28.dp),
        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.62f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.16f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CallRoundButton(
                icon = if (isMuted) Icons.Rounded.MicOff else Icons.Rounded.Mic,
                label = if (isMuted) "আনমিউট" else "মিউট",
                containerColor = if (isMuted) Color.White else Color.White.copy(alpha = 0.18f),
                contentColor = if (isMuted) Color.Black else Color.White,
                onClick = onToggleMute,
                testTag = "call_mute_button"
            )

            CallRoundButton(
                icon = if (isVideoMode) Icons.Rounded.Call else Icons.Rounded.Videocam,
                label = if (isVideoMode) "অডিও কলে যান" else "ভিডিওতে যান",
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary,
                onClick = onSwitchMode,
                testTag = if (isVideoMode) "switch_to_audio_button" else "switch_to_video_button"
            )

            CallRoundButton(
                icon = Icons.Rounded.CallEnd,
                label = "কল কাটুন",
                containerColor = MaterialTheme.colorScheme.error,
                contentColor = MaterialTheme.colorScheme.onError,
                onClick = onEndCall,
                testTag = "end_call_button"
            )
        }
    }
}

@Composable
private fun CallRoundButton(
    icon: ImageVector,
    label: String,
    containerColor: Color,
    contentColor: Color,
    onClick: () -> Unit,
    testTag: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Surface(
            shape = CircleShape,
            color = containerColor,
            modifier = Modifier
                .size(56.dp)
                .clip(CircleShape)
                .clickable(onClick = onClick)
                .testTag(testTag)
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = contentColor,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
        BengaliText(
            text = label,
            fontSize = 11.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
    }
}

@Composable
private fun CallWaveBars(
    phase: Float,
    barColor: Color,
    barCount: Int,
    maxHeightDp: Float
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(3.dp)
    ) {
        for (i in 0 until barCount) {
            val factor = ((sin(phase * 2.2f + i * 0.9f) + 1f) / 2f).coerceIn(0.2f, 1f)
            val centerWeight = 1f - (abs(i - barCount / 2) / barCount.toFloat())
            val h = (4f + (maxHeightDp - 4f) * factor * centerWeight).dp
            Box(
                modifier = Modifier
                    .width(3.dp)
                    .height(h)
                    .clip(RoundedCornerShape(50))
                    .background(barColor.copy(alpha = 0.92f))
            )
        }
    }
}
