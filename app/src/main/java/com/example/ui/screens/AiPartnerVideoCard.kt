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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Chair
import androidx.compose.material.icons.rounded.Checkroom
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Face
import androidx.compose.material.icons.rounded.Face3
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PhotoCamera
import androidx.compose.material.icons.rounded.RestartAlt
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AiPartnerGender
import com.example.data.EnglishFemaleAttireStyle
import com.example.data.FemaleAttireStyle
import com.example.data.MaleAttireStyle
import com.example.data.PartnerActivity
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.theme.SuccessGreen
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import kotlin.math.PI
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
internal fun AiPartnerVideoCard(
    language: StudyLanguage,
    partnerGender: AiPartnerGender,
    maleAttireStyle: MaleAttireStyle,
    femaleAttireStyle: FemaleAttireStyle,
    englishFemaleAttireStyle: EnglishFemaleAttireStyle,
    partnerActivity: PartnerActivity,
    customAvatarPath: String?,
    isSpeaking: Boolean,
    isListening: Boolean,
    isLiveCall: Boolean,
    compactMode: Boolean,
    onSelectPartner: (AiPartnerGender) -> Unit,
    onSelectMaleAttire: (MaleAttireStyle) -> Unit,
    onSelectFemaleAttire: (FemaleAttireStyle) -> Unit,
    onSelectEnglishFemaleAttire: (EnglishFemaleAttireStyle) -> Unit,
    onSelectActivity: (PartnerActivity) -> Unit,
    onUploadPhoto: (Uri) -> Unit,
    onResetPhoto: () -> Unit,
    onStartActivityStarter: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    var controlsExpanded by remember(compactMode) { mutableStateOf(!compactMode) }

    val photoPickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri ->
        if (uri != null) {
            onUploadPhoto(uri)
        }
    }

    val customBitmap by produceState<ImageBitmap?>(initialValue = null, key1 = customAvatarPath) {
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

    val sceneBackdropRes = when (partnerActivity) {
        PartnerActivity.STUDYING -> R.drawable.img_scene_studying_1797816687129
        PartnerActivity.DINING -> R.drawable.img_scene_dining_1797816687903
        PartnerActivity.RELAXING -> R.drawable.img_scene_relaxing_1797816709834
    }

    val activityIcon = when (partnerActivity) {
        PartnerActivity.STUDYING -> Icons.Rounded.MenuBook
        PartnerActivity.DINING -> Icons.Rounded.LocalCafe
        PartnerActivity.RELAXING -> Icons.Rounded.Chair
    }

    val infiniteTransition = rememberInfiniteTransition(label = "partner_video_motion")

    // Ambient Ken Burns pan & zoom for the scene backdrop so nothing feels frozen
    val sceneScale by infiniteTransition.animateFloat(
        initialValue = 1.03f,
        targetValue = 1.11f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 12_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scene_scale"
    )
    val scenePanX by infiniteTransition.animateFloat(
        initialValue = -14f,
        targetValue = 14f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 14_000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scene_pan_x"
    )

    // Activity-dependent natural posture motion (no stiff static pose)
    val motionDuration = when (partnerActivity) {
        PartnerActivity.STUDYING -> 3_400
        PartnerActivity.DINING -> 2_900
        PartnerActivity.RELAXING -> 4_400
    }
    val swayPhase by infiniteTransition.animateFloat(
        initialValue = -1f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = motionDuration, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "partner_sway"
    )

    // Fast smooth phase for speaking glow & lip-sync waves
    val speakWavePhase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 900, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "speak_wave"
    )
    val speakAuraPulse by infiniteTransition.animateFloat(
        initialValue = 0.94f,
        targetValue = 1.09f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 720, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "speak_aura_pulse"
    )
    val steamRise by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2_800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "steam_rise"
    )

    val portraitRotation = when (partnerActivity) {
        PartnerActivity.STUDYING -> swayPhase * 1.1f
        PartnerActivity.DINING -> swayPhase * 1.9f
        PartnerActivity.RELAXING -> swayPhase * 0.8f
    }
    val portraitOffsetY = when (partnerActivity) {
        PartnerActivity.STUDYING -> swayPhase * 3.5f
        PartnerActivity.DINING -> swayPhase * 4.5f
        PartnerActivity.RELAXING -> swayPhase * 2.5f
    }
    val portraitScale = when {
        isSpeaking -> 1.02f + (sin(speakWavePhase * 2f) * 0.015f)
        partnerActivity == PartnerActivity.RELAXING -> 1f + ((swayPhase + 1f) * 0.014f)
        partnerActivity == PartnerActivity.STUDYING -> 1.01f + ((swayPhase + 1f) * 0.008f)
        else -> 1f
    }

    val auraColor by animateColorAsState(
        targetValue = when {
            isSpeaking -> MaterialTheme.colorScheme.secondary
            isListening -> MaterialTheme.colorScheme.tertiary
            isLiveCall -> SuccessGreen
            else -> MaterialTheme.colorScheme.primary
        },
        label = "aura_color"
    )

    val frameHeight = if (compactMode) 168.dp else 232.dp
    val avatarSize = if (compactMode) 94.dp else 124.dp

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            width = 1.dp,
            color = if (isSpeaking) auraColor.copy(alpha = 0.6f)
            else MaterialTheme.colorScheme.outlineVariant
        ),
        shadowElevation = if (isSpeaking) 4.dp else 2.dp,
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            // Animated Video Call Stage
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(frameHeight)
                    .clip(
                        if (controlsExpanded || onStartActivityStarter != null) {
                            RoundedCornerShape(topStart = 22.dp, topEnd = 22.dp)
                        } else {
                            RoundedCornerShape(22.dp)
                        }
                    )
                    .testTag("ai_partner_video_frame")
            ) {
                // 1) Crossfading + Ken Burns activity scene backdrop
                AnimatedContent(
                    targetState = sceneBackdropRes,
                    transitionSpec = { fadeIn(tween(450)) togetherWith fadeOut(tween(450)) },
                    label = "scene_backdrop"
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

                // 2) Atmospheric scrim for crisp contrast in light & dark mode
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    MaterialTheme.colorScheme.scrim.copy(alpha = 0.42f),
                                    MaterialTheme.colorScheme.scrim.copy(alpha = 0.22f),
                                    MaterialTheme.colorScheme.scrim.copy(alpha = 0.72f)
                                )
                            )
                        )
                )

                // 3) Subtle activity-specific animated ambient overlay (steam for dining, glow for relaxing)
                val ambientGold = MaterialTheme.colorScheme.secondaryContainer
                val ambientEmerald = MaterialTheme.colorScheme.primaryContainer
                Canvas(modifier = Modifier.fillMaxSize()) {
                    when (partnerActivity) {
                        PartnerActivity.DINING -> {
                            val baseX = size.width * 0.80f
                            val baseY = size.height * 0.62f
                            for (i in 0..2) {
                                val p = (steamRise + i * 0.33f) % 1f
                                val alpha = (1f - p) * 0.42f
                                val drift = sin((p * 2f * PI) + i).toFloat() * 10f
                                val path = Path().apply {
                                    moveTo(baseX + i * 14f, baseY - p * 18f)
                                    quadraticTo(
                                        baseX + i * 14f + drift,
                                        baseY - p * 52f - 16f,
                                        baseX + i * 14f - drift * 0.6f,
                                        baseY - p * 84f - 24f
                                    )
                                }
                                drawPath(
                                    path = path,
                                    color = Color.White.copy(alpha = alpha),
                                    style = Stroke(width = 3.5f, cap = StrokeCap.Round)
                                )
                            }
                        }

                        PartnerActivity.RELAXING -> {
                            val glowAlpha = 0.14f + ((swayPhase + 1f) * 0.05f)
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(ambientGold.copy(alpha = glowAlpha), Color.Transparent),
                                    center = Offset(size.width * 0.18f, size.height * 0.35f),
                                    radius = size.maxDimension * 0.45f
                                ),
                                center = Offset(size.width * 0.18f, size.height * 0.35f),
                                radius = size.maxDimension * 0.45f
                            )
                        }

                        PartnerActivity.STUDYING -> {
                            val glowAlpha = 0.12f + ((swayPhase + 1f) * 0.04f)
                            drawCircle(
                                brush = Brush.radialGradient(
                                    colors = listOf(ambientEmerald.copy(alpha = glowAlpha), Color.Transparent),
                                    center = Offset(size.width * 0.85f, size.height * 0.28f),
                                    radius = size.maxDimension * 0.42f
                                ),
                                center = Offset(size.width * 0.85f, size.height * 0.28f),
                                radius = size.maxDimension * 0.42f
                            )
                        }
                    }
                }

                // 4) Top HUD badges: LIVE/status pill & Activity chip
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.TopCenter)
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.56f),
                        border = BorderStroke(
                            1.dp,
                            if (isSpeaking || isListening || isLiveCall) auraColor.copy(alpha = 0.8f)
                            else Color.White.copy(alpha = 0.25f)
                        )
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .scale(if (isSpeaking || isListening || isLiveCall) speakAuraPulse else 1f)
                                    .clip(CircleShape)
                                    .background(
                                        when {
                                            isSpeaking -> MaterialTheme.colorScheme.secondary
                                            isListening -> MaterialTheme.colorScheme.tertiary
                                            isLiveCall -> SuccessGreen
                                            else -> SuccessGreen
                                        }
                                    )
                            )
                            BengaliText(
                                text = when {
                                    isSpeaking -> "কথা বলছেন..."
                                    isListening -> "শুনছেন..."
                                    isLiveCall -> "লাইভ কল"
                                    else -> "ভিডিও কল প্রস্তুত"
                                },
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = MaterialTheme.colorScheme.scrim.copy(alpha = 0.54f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.22f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = activityIcon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.size(14.dp)
                            )
                            BengaliText(
                                text = partnerActivity.labelBn,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color.White
                            )
                        }
                    }
                }

                // 5) Centered Animated Partner Portrait with speaking aura & lip-sync waves
                Box(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .offset { IntOffset(0, if (compactMode) -4 else -8) },
                    contentAlignment = Alignment.Center
                ) {
                    // Pulsing speaking/listening glow rings
                    if (isSpeaking || isListening) {
                        Canvas(modifier = Modifier.size(avatarSize + 36.dp)) {
                            val r = size.minDimension / 2f
                            drawCircle(
                                color = auraColor.copy(alpha = 0.22f),
                                radius = r * speakAuraPulse
                            )
                            drawCircle(
                                color = auraColor.copy(alpha = 0.55f),
                                radius = (avatarSize.toPx() / 2f) + 6f + (speakAuraPulse - 0.94f) * 40f,
                                style = Stroke(width = 3.5f)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(avatarSize)
                            .graphicsLayer {
                                rotationZ = portraitRotation
                                translationY = portraitOffsetY
                                scaleX = portraitScale
                                scaleY = portraitScale
                            }
                            .clip(CircleShape)
                            .border(
                                width = if (isSpeaking) 3.5.dp else 2.5.dp,
                                color = if (isSpeaking || isListening) auraColor
                                else Color.White.copy(alpha = 0.9f),
                                shape = CircleShape
                            )
                            .background(MaterialTheme.colorScheme.surfaceContainerHigh)
                    ) {
                        if (customBitmap != null) {
                            Image(
                                bitmap = customBitmap!!,
                                contentDescription = "${partnerGender.partnerDisplayNameBn(language)} কাস্টম ছবি",
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                        } else {
                            AnimatedContent(
                                targetState = defaultPortraitRes,
                                transitionSpec = { fadeIn(tween(320)) togetherWith fadeOut(tween(320)) },
                                label = "partner_portrait"
                            ) { resId ->
                                Image(
                                    painter = painterResource(id = resId),
                                    contentDescription = partnerGender.partnerDisplayNameBn(language),
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }
                        }

                        // Subtle speaking lip-sync overlay ripple near lower face/edge
                        if (isSpeaking) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(26.dp)
                                    .align(Alignment.BottomCenter)
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(Color.Transparent, auraColor.copy(alpha = 0.55f))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                LipSyncWaveBars(
                                    phase = speakWavePhase,
                                    barColor = Color.White,
                                    barCount = 7,
                                    maxHeightDp = 14f
                                )
                            }
                        }
                    }
                }

                // 6) Bottom HUD: Partner name, status, photo upload & optional controls toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .padding(start = 12.dp, end = 8.dp, bottom = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        BengaliText(
                            text = partnerGender.partnerDisplayNameBn(language),
                            fontSize = if (compactMode) 13.5.sp else 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        BengaliText(
                            text = partnerActivity.statusBn,
                            fontSize = 11.sp,
                            color = Color.White.copy(alpha = 0.88f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    // Upload Photo CTA button (zero-permission Android Photo Picker)
                    Surface(
                        shape = RoundedCornerShape(50.dp),
                        color = Color.White.copy(alpha = 0.22f),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.45f)),
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .heightIn(min = 38.dp)
                            .clip(RoundedCornerShape(50.dp))
                            .clickable {
                                photoPickerLauncher.launch(
                                    PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                )
                            }
                            .testTag("upload_partner_photo_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.PhotoCamera,
                                contentDescription = "ছবি পরিবর্তন করুন",
                                tint = Color.White,
                                modifier = Modifier.size(16.dp)
                            )
                            BengaliText(
                                text = if (compactMode) "ছবি" else "ছবি পরিবর্তন করুন",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                        }
                    }

                    if (!customAvatarPath.isNullOrBlank()) {
                        IconButton(
                            onClick = onResetPhoto,
                            modifier = Modifier.testTag("reset_partner_photo_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.RestartAlt,
                                contentDescription = "ডিফল্ট ছবি ফিরিয়ে আনুন",
                                tint = Color.White,
                                modifier = Modifier.size(20.dp)
                            )
                        }
                    }

                    if (compactMode) {
                        Surface(
                            shape = CircleShape,
                            color = Color.White.copy(alpha = 0.22f),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.4f)),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .size(38.dp)
                                .clip(CircleShape)
                                .clickable { controlsExpanded = !controlsExpanded }
                                .testTag("toggle_partner_controls_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (controlsExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.Tune,
                                    contentDescription = if (controlsExpanded) "নিয়ন্ত্রণ লুকান" else "পার্টনার ও দৃশ্য পরিবর্তন করুন",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Expandable Partner, Attire & Activity Controls
            AnimatedVisibility(visible = controlsExpanded) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Partner Selector Row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AiPartnerGender.entries.forEach { gender ->
                            val selected = gender == partnerGender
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
                                    .clickable { onSelectPartner(gender) }
                                    .testTag("select_partner_${gender.code}")
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.Center
                                ) {
                                    Icon(
                                        imageVector = if (gender == AiPartnerGender.MALE) Icons.Rounded.Face
                                        else Icons.Rounded.Face3,
                                        contentDescription = null,
                                        tint = if (selected) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    BengaliText(
                                        text = gender.partnerShortLabelBn(language),
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = if (selected) MaterialTheme.colorScheme.onPrimary
                                        else MaterialTheme.colorScheme.onSurface,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }

                    // Partner profile subtitle + voice hint
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Videocam,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        BengaliText(
                            text = "${partnerGender.partnerRoleLabelBn(language)} • ${if (partnerGender.isFemaleVoice) "নারী কণ্ঠ" else "পুরুষ কণ্ঠ"}",
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }

                    // Male Modern Outfit Switcher
                    AnimatedVisibility(visible = partnerGender == AiPartnerGender.MALE) {
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Checkroom,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                BengaliText(
                                    text = "আউটফিট স্টাইল:",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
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
                                        color = if (selected) MaterialTheme.colorScheme.secondaryContainer
                                        else MaterialTheme.colorScheme.surfaceContainerLow,
                                        border = BorderStroke(
                                            1.dp,
                                            if (selected) MaterialTheme.colorScheme.secondary
                                            else MaterialTheme.colorScheme.outlineVariant
                                        ),
                                        modifier = Modifier
                                            .minimumInteractiveComponentSize()
                                            .heightIn(min = 40.dp)
                                            .clip(RoundedCornerShape(50.dp))
                                            .clickable { onSelectMaleAttire(style) }
                                            .testTag("male_attire_style_${style.code}")
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                        ) {
                                            BengaliText(
                                                text = style.labelBn,
                                                fontSize = 11.5.sp,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                color = if (selected) MaterialTheme.colorScheme.onSecondaryContainer
                                                else MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Female Modest Attire Switcher (Arabic: Saudi/Gulf | English: American Modest)
                    AnimatedVisibility(visible = partnerGender == AiPartnerGender.FEMALE) {
                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Checkroom,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(16.dp)
                                )
                                BengaliText(
                                    text = if (language == StudyLanguage.ARABIC) "সৌদি / গালফ পোশাক:" else "আমেরিকান শালীন পোশাক:",
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            if (language == StudyLanguage.ARABIC) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    FemaleAttireStyle.entries.forEach { style ->
                                        val selected = style == femaleAttireStyle
                                        Surface(
                                            shape = RoundedCornerShape(50.dp),
                                            color = if (selected) MaterialTheme.colorScheme.secondaryContainer
                                            else MaterialTheme.colorScheme.surfaceContainerLow,
                                            border = BorderStroke(
                                                1.dp,
                                                if (selected) MaterialTheme.colorScheme.secondary
                                                else MaterialTheme.colorScheme.outlineVariant
                                            ),
                                            modifier = Modifier
                                                .weight(1f)
                                                .minimumInteractiveComponentSize()
                                                .heightIn(min = 40.dp)
                                                .clip(RoundedCornerShape(50.dp))
                                                .clickable { onSelectFemaleAttire(style) }
                                                .testTag("attire_style_${style.code}")
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 6.dp)
                                            ) {
                                                BengaliText(
                                                    text = style.labelBn,
                                                    fontSize = 11.5.sp,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                    color = if (selected) MaterialTheme.colorScheme.onSecondaryContainer
                                                    else MaterialTheme.colorScheme.onSurfaceVariant,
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
                                            color = if (selected) MaterialTheme.colorScheme.secondaryContainer
                                            else MaterialTheme.colorScheme.surfaceContainerLow,
                                            border = BorderStroke(
                                                1.dp,
                                                if (selected) MaterialTheme.colorScheme.secondary
                                                else MaterialTheme.colorScheme.outlineVariant
                                            ),
                                            modifier = Modifier
                                                .minimumInteractiveComponentSize()
                                                .heightIn(min = 40.dp)
                                                .clip(RoundedCornerShape(50.dp))
                                                .clickable { onSelectEnglishFemaleAttire(style) }
                                                .testTag("english_attire_style_${style.code}")
                                        ) {
                                            Box(
                                                contentAlignment = Alignment.Center,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp)
                                            ) {
                                                BengaliText(
                                                    text = style.labelBn,
                                                    fontSize = 11.5.sp,
                                                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                                    color = if (selected) MaterialTheme.colorScheme.onSecondaryContainer
                                                    else MaterialTheme.colorScheme.onSurfaceVariant,
                                                    maxLines = 1
                                                )
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Dynamic Activity Switcher (Studying / Dining / Relaxing)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        BengaliText(
                            text = "এখন কী করছেন (দৃশ্য পরিবর্তন করুন):",
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            PartnerActivity.entries.forEach { activity ->
                                val selected = activity == partnerActivity
                                val icon: ImageVector = when (activity) {
                                    PartnerActivity.STUDYING -> Icons.Rounded.MenuBook
                                    PartnerActivity.DINING -> Icons.Rounded.LocalCafe
                                    PartnerActivity.RELAXING -> Icons.Rounded.Chair
                                }
                                Surface(
                                    shape = RoundedCornerShape(14.dp),
                                    color = if (selected) MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surfaceContainerLow,
                                    border = BorderStroke(
                                        1.dp,
                                        if (selected) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.outlineVariant
                                    ),
                                    modifier = Modifier
                                        .heightIn(min = 48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable { onSelectActivity(activity) }
                                        .testTag("activity_chip_${activity.code}")
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        Icon(
                                            imageVector = icon,
                                            contentDescription = null,
                                            tint = if (selected) MaterialTheme.colorScheme.primary
                                            else MaterialTheme.colorScheme.onSurfaceVariant,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        BengaliText(
                                            text = activity.labelBn,
                                            fontSize = 12.sp,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            color = if (selected) MaterialTheme.colorScheme.onPrimaryContainer
                                            else MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            }
                        }
                    }

                    // Contextual Conversation Starter matching the selected activity
                    if (onStartActivityStarter != null) {
                        Button(
                            onClick = onStartActivityStarter,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            ),
                            shape = RoundedCornerShape(14.dp),
                            contentPadding = PaddingValues(horizontal = 14.dp, vertical = 10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(min = 48.dp)
                                .testTag("start_activity_starter_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            BengaliText(
                                text = "\"${partnerActivity.starterTopicBn}\" দিয়ে কথা শুরু করুন",
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSecondaryContainer,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            AnimatedVisibility(visible = !controlsExpanded && compactMode) {
                // Compact summary strip when controls are collapsed inside active chat
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { controlsExpanded = true }
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            imageVector = activityIcon,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(15.dp)
                        )
                        val activeAttireLabel = when {
                            partnerGender == AiPartnerGender.MALE -> maleAttireStyle.labelBn
                            language == StudyLanguage.ARABIC -> femaleAttireStyle.labelBn
                            else -> englishFemaleAttireStyle.labelBn
                        }
                        BengaliText(
                            text = "${partnerGender.partnerDisplayNameBn(language)} • ${partnerActivity.labelBn} • $activeAttireLabel",
                            fontSize = 11.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        BengaliText(
                            text = "পরিবর্তন",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Icon(
                            imageVector = Icons.Rounded.ExpandMore,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun LipSyncWaveBars(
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
            val centerWeight = 1f - (kotlin.math.abs(i - barCount / 2) / (barCount.toFloat()))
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
