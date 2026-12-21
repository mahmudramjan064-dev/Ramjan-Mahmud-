package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.BookmarkBorder
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.GraphicEq
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.DAILY_XP_GOAL
import com.example.data.Difficulty
import com.example.data.ReadingLesson
import com.example.data.ReadingSentence
import com.example.data.StudyLanguage
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.NotoNaskhArabicFamily
import com.example.ui.theme.PlusJakartaSansFamily
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen

@Composable
fun ReadingScreen(
    studentName: String,
    dailyXp: Int,
    language: StudyLanguage,
    lessons: List<ReadingLesson>,
    completedIds: Set<String>,
    savedTexts: Set<String>,
    difficultyFilter: Difficulty?,
    fontScaleStep: Int,
    hiddenMeaningLessonIds: Set<String>,
    speakingId: String?,
    onSelectDifficulty: (Difficulty?) -> Unit,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onToggleLessonMeaning: (lessonId: String) -> Unit,
    onToggleSaveItem: (targetText: String, pronunciationBn: String, meaningBn: String, isSentence: Boolean) -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    onCompleteLesson: (ReadingLesson) -> Unit,
    modifier: Modifier = Modifier
) {
    val filteredLessons = if (difficultyFilter == null) lessons
    else lessons.filter { it.difficulty == difficultyFilter }

    val arabicFontSize = (26 + fontScaleStep * 3).coerceIn(20, 38).sp
    val arabicLineHeight = ((26 + fontScaleStep * 3).coerceIn(20, 38) * 1.85f).sp
    val englishFontSize = (19 + fontScaleStep * 2).coerceIn(15, 27).sp
    val englishLineHeight = ((19 + fontScaleStep * 2).coerceIn(15, 27) * 1.55f).sp

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Editorial Hero Card
        item {
            HeroStudyCard(
                studentName = studentName,
                dailyXp = dailyXp,
                language = language,
                completedCount = lessons.count { it.id in completedIds },
                totalCount = lessons.size
            )
        }

        // Section heading + Beginner/Intermediate Filter Chips
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                BengaliText(
                    text = "${language.bengaliLabel} পড়ার পাঠ (সহজ → মধ্যম)",
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                BengaliText(
                    text = "যেকোনো শব্দে ট্যাপ করে একক উচ্চারণ শুনুন, অথবা প্রতিটি বাক্যে স্বাভাবিক/ধীর গতি বাছুন।",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    FilterChip(
                        selected = difficultyFilter == null,
                        onClick = { onSelectDifficulty(null) },
                        label = {
                            BengaliText(
                                text = "সব পাঠ (${lessons.size})",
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
                            .testTag("filter_all")
                    )
                    listOf(Difficulty.BEGINNER, Difficulty.INTERMEDIATE).forEach { diff ->
                        FilterChip(
                            selected = difficultyFilter == diff,
                            onClick = { onSelectDifficulty(diff) },
                            label = {
                                BengaliText(
                                    text = diff.labelBn,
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
                                .testTag("filter_${diff.name.lowercase()}")
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                }
            }
        }

        // Complete inline lesson cards with A+/A-, Meaning toggle, clickable words & Normal/Slow playback
        items(filteredLessons, key = { it.id }) { lesson ->
            StructuredReadingLessonCard(
                lesson = lesson,
                isCompleted = lesson.id in completedIds,
                savedTexts = savedTexts,
                hideMeaning = lesson.id in hiddenMeaningLessonIds,
                fontScaleStep = fontScaleStep,
                arabicFontSize = arabicFontSize,
                arabicLineHeight = arabicLineHeight,
                englishFontSize = englishFontSize,
                englishLineHeight = englishLineHeight,
                speakingId = speakingId,
                onIncreaseFontSize = onIncreaseFontSize,
                onDecreaseFontSize = onDecreaseFontSize,
                onToggleMeaning = { onToggleLessonMeaning(lesson.id) },
                onToggleSaveItem = onToggleSaveItem,
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking,
                onCompleteLesson = { onCompleteLesson(lesson) }
            )
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun HeroStudyCard(
    studentName: String,
    dailyXp: Int,
    language: StudyLanguage,
    completedCount: Int,
    totalCount: Int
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
                .heightIn(min = 142.dp)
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
                                MaterialTheme.colorScheme.primary.copy(alpha = 0.28f)
                            )
                        )
                    )
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                StatusBadge(
                    text = "${language.bengaliLabel} • ${language.ttsLocaleTag} ভয়েস",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.95f),
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                )
                BengaliText(
                    text = "স্বাগতম, $studentName!",
                    fontSize = 19.sp,
                    lineHeight = 26.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary
                )
                BengaliText(
                    text = "দৈনিক অগ্রগতি: $dailyXp / $DAILY_XP_GOAL XP • সম্পন্ন পাঠ: $completedCount/$totalCount",
                    fontSize = 12.sp,
                    lineHeight = 18.sp,
                    color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.92f)
                )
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

@Composable
private fun StructuredReadingLessonCard(
    lesson: ReadingLesson,
    isCompleted: Boolean,
    savedTexts: Set<String>,
    hideMeaning: Boolean,
    fontScaleStep: Int,
    arabicFontSize: TextUnit,
    arabicLineHeight: TextUnit,
    englishFontSize: TextUnit,
    englishLineHeight: TextUnit,
    speakingId: String?,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onToggleMeaning: () -> Unit,
    onToggleSaveItem: (targetText: String, pronunciationBn: String, meaningBn: String, isSentence: Boolean) -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    onCompleteLesson: () -> Unit
) {
    // Track individual sentence meaning peek state when lesson-level meaning is hidden
    val revealedSentenceIndices = remember(lesson.id, hideMeaning) { mutableStateMapOf<Int, Boolean>() }

    Surface(
        shape = RoundedCornerShape(22.dp),
        color = MaterialTheme.colorScheme.surfaceContainerLowest,
        border = BorderStroke(
            width = 1.2.dp,
            color = if (isCompleted) SuccessGreen.copy(alpha = 0.5f)
            else MaterialTheme.colorScheme.outlineVariant
        ),
        shadowElevation = 2.dp,
        modifier = Modifier
            .fillMaxWidth()
            .testTag("reading_card_${lesson.id}")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 1. Lesson Header (Badges + Title)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    StatusBadge(
                        text = lesson.difficulty.labelBn,
                        containerColor = if (lesson.difficulty == Difficulty.BEGINNER)
                            MaterialTheme.colorScheme.primaryContainer
                        else MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = if (lesson.difficulty == Difficulty.BEGINNER)
                            MaterialTheme.colorScheme.onPrimaryContainer
                        else MaterialTheme.colorScheme.onSecondaryContainer
                    )
                    StatusBadge(
                        text = "+${lesson.xpReward} XP",
                        containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                        contentColor = MaterialTheme.colorScheme.onSurface
                    )
                }
                if (isCompleted) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = "সম্পন্ন",
                        tint = SuccessGreen,
                        modifier = Modifier.size(22.dp)
                    )
                }
            }

            TargetLanguageText(
                text = lesson.titleTarget,
                language = lesson.language,
                arabicFontSize = (arabicFontSize.value + 3).sp,
                arabicLineHeight = (arabicLineHeight.value + 4).sp,
                englishFontSize = (englishFontSize.value + 2).sp,
                englishLineHeight = (englishLineHeight.value + 2).sp,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            BengaliText(
                text = lesson.titleBn,
                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            // 2. Lesson Card Controls: A- / A+ font size adjusters + Hide/Show Bengali Meaning toggle
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 6.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    // Font size adjusters (A- / A+)
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (fontScaleStep > -2) MaterialTheme.colorScheme.surfaceContainerLowest
                            else MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.5f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .widthIn(min = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable(enabled = fontScaleStep > -2) { onDecreaseFontSize() }
                                .testTag("font_decrease_${lesson.id}")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "A-",
                                    style = TextStyle(
                                        fontFamily = PlusJakartaSansFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 14.sp,
                                        color = if (fontScaleStep > -2) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                                    )
                                )
                            }
                        }

                        Text(
                            text = if (lesson.language.isRtl) "${arabicFontSize.value.toInt()}" else "${englishFontSize.value.toInt()}",
                            modifier = Modifier.padding(horizontal = 4.dp),
                            style = TextStyle(
                                fontFamily = PlusJakartaSansFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (fontScaleStep < 4) MaterialTheme.colorScheme.surfaceContainerLowest
                            else MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.5f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .widthIn(min = 48.dp)
                                .clip(RoundedCornerShape(10.dp))
                                .clickable(enabled = fontScaleStep < 4) { onIncreaseFontSize() }
                                .testTag("font_increase_${lesson.id}")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Text(
                                    text = "A+",
                                    style = TextStyle(
                                        fontFamily = PlusJakartaSansFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = if (fontScaleStep < 4) MaterialTheme.colorScheme.primary
                                        else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.45f)
                                    )
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.weight(1f))

                    // Self-test Hide/Show Bengali Meaning toggle
                    FilterChip(
                        selected = !hideMeaning,
                        onClick = onToggleMeaning,
                        leadingIcon = {
                            Icon(
                                imageVector = if (hideMeaning) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        },
                        label = {
                            BengaliText(
                                text = if (hideMeaning) "অর্থ দেখুন" else "অর্থ লুকান",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimaryContainer
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .testTag("toggle_meaning_${lesson.id}")
                    )
                }
            }

            // 3. Sentence blocks with clickable individual words + Normal & Slow playback
            lesson.sentences.forEachIndexed { idx, sentence ->
                if (idx > 0) {
                    HorizontalDivider(
                        color = MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.8f),
                        modifier = Modifier.padding(vertical = 2.dp)
                    )
                }
                val isMeaningVisible = !hideMeaning || (revealedSentenceIndices[idx] == true)
                SentencePracticeBlock(
                    lessonId = lesson.id,
                    sentenceIndex = idx,
                    sentence = sentence,
                    language = lesson.language,
                    savedTexts = savedTexts,
                    arabicFontSize = arabicFontSize,
                    arabicLineHeight = arabicLineHeight,
                    englishFontSize = englishFontSize,
                    englishLineHeight = englishLineHeight,
                    isMeaningVisible = isMeaningVisible,
                    speakingId = speakingId,
                    onRevealSingleMeaning = { revealedSentenceIndices[idx] = true },
                    onToggleSaveItem = onToggleSaveItem,
                    onSpeak = onSpeak,
                    onStopSpeaking = onStopSpeaking
                )
            }

            // 4. Complete Lesson XP Button
            Button(
                onClick = onCompleteLesson,
                enabled = !isCompleted,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    disabledContainerColor = SuccessContainer,
                    disabledContentColor = SuccessGreen
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 50.dp)
                    .testTag("complete_reading_${lesson.id}")
            ) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                BengaliText(
                    text = if (isCompleted) "এই পাঠ সম্পন্ন হয়েছে"
                    else "পড়া সম্পন্ন (+${lesson.xpReward} XP)",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = if (isCompleted) SuccessGreen else MaterialTheme.colorScheme.onPrimary
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SentencePracticeBlock(
    lessonId: String,
    sentenceIndex: Int,
    sentence: ReadingSentence,
    language: StudyLanguage,
    savedTexts: Set<String>,
    arabicFontSize: TextUnit,
    arabicLineHeight: TextUnit,
    englishFontSize: TextUnit,
    englishLineHeight: TextUnit,
    isMeaningVisible: Boolean,
    speakingId: String?,
    onRevealSingleMeaning: () -> Unit,
    onToggleSaveItem: (targetText: String, pronunciationBn: String, meaningBn: String, isSentence: Boolean) -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val words = remember(sentence.targetText) {
        sentence.targetText.trim().split(Regex("\\s+")).filter { it.isNotBlank() }
    }
    var selectedWordIndex by remember(lessonId, sentenceIndex) { mutableStateOf<Int?>(null) }

    val normalSentenceId = "${lessonId}_s_${sentenceIndex}_normal"
    val slowSentenceId = "${lessonId}_s_${sentenceIndex}_slow"
    val isNormalPlaying = speakingId == normalSentenceId
    val isSlowPlaying = speakingId == slowSentenceId

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        val isSentenceSaved = sentence.targetText.trim().lowercase() in savedTexts
        // Sentence number, tap-word hint & Bookmark button
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.primaryContainer),
                contentAlignment = Alignment.Center
            ) {
                BengaliText(
                    text = "${sentenceIndex + 1}",
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
            BengaliText(
                text = "শব্দে ট্যাপ করে আলাদাভাবে শুনুন বা সেভ করুন",
                fontSize = 11.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.weight(1f)
            )
            IconButton(
                onClick = {
                    onToggleSaveItem(
                        sentence.targetText,
                        sentence.pronunciationBn,
                        sentence.meaningBn,
                        true
                    )
                },
                modifier = Modifier.testTag("bookmark_sentence_${lessonId}_$sentenceIndex")
            ) {
                Icon(
                    imageVector = if (isSentenceSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                    contentDescription = if (isSentenceSaved) "সংরক্ষিত থেকে সরান" else "বাক্যটি সংরক্ষণ করুন",
                    tint = if (isSentenceSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(22.dp)
                )
            }
        }

        // Clickable individual words in strict RTL (Arabic) or LTR (English) order
        CompositionLocalProvider(
            LocalLayoutDirection provides if (language.isRtl) LayoutDirection.Rtl else LayoutDirection.Ltr
        ) {
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(if (language.isRtl) 7.dp else 5.dp),
                verticalArrangement = Arrangement.spacedBy(if (language.isRtl) 10.dp else 6.dp)
            ) {
                words.forEachIndexed { wIdx, word ->
                    val wordNormalId = "${lessonId}_s_${sentenceIndex}_w_${wIdx}_normal"
                    val wordSlowId = "${lessonId}_s_${sentenceIndex}_w_${wIdx}_slow"
                    val isThisWordPlaying = speakingId == wordNormalId || speakingId == wordSlowId
                    val isSelected = selectedWordIndex == wIdx

                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = when {
                            isThisWordPlaying -> MaterialTheme.colorScheme.primary
                            isSelected -> MaterialTheme.colorScheme.secondaryContainer
                            else -> MaterialTheme.colorScheme.surfaceContainerLow
                        },
                        border = BorderStroke(
                            width = 1.dp,
                            color = when {
                                isThisWordPlaying -> MaterialTheme.colorScheme.primary
                                isSelected -> MaterialTheme.colorScheme.secondary
                                else -> MaterialTheme.colorScheme.outlineVariant.copy(alpha = 0.7f)
                            }
                        ),
                        modifier = Modifier
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable {
                                selectedWordIndex = wIdx
                                if (isThisWordPlaying) {
                                    onStopSpeaking()
                                } else {
                                    onSpeak(word, wordNormalId, false)
                                }
                            }
                            .testTag("word_${lessonId}_${sentenceIndex}_$wIdx")
                    ) {
                        Box(
                            modifier = Modifier.padding(
                                horizontal = if (language.isRtl) 10.dp else 9.dp,
                                vertical = if (language.isRtl) 4.dp else 8.dp
                            ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = word,
                                color = when {
                                    isThisWordPlaying -> MaterialTheme.colorScheme.onPrimary
                                    isSelected -> MaterialTheme.colorScheme.onSecondaryContainer
                                    else -> MaterialTheme.colorScheme.onSurface
                                },
                                style = if (language.isRtl) {
                                    TextStyle(
                                        fontFamily = NotoNaskhArabicFamily,
                                        fontSize = arabicFontSize,
                                        lineHeight = arabicLineHeight,
                                        textDirection = TextDirection.Rtl
                                    )
                                } else {
                                    TextStyle(
                                        fontFamily = PlusJakartaSansFamily,
                                        fontSize = englishFontSize,
                                        lineHeight = englishLineHeight,
                                        fontWeight = FontWeight.Medium,
                                        textDirection = TextDirection.Ltr
                                    )
                                }
                            )
                        }
                    }
                }
            }
        }

        // Inline word replay controls when a specific word is tapped
        AnimatedVisibility(
            visible = selectedWordIndex != null,
            enter = expandVertically() + fadeIn(),
            exit = shrinkVertically() + fadeOut()
        ) {
            val wIdx = selectedWordIndex ?: return@AnimatedVisibility
            val word = words.getOrNull(wIdx) ?: return@AnimatedVisibility
            val wordNormalId = "${lessonId}_s_${sentenceIndex}_w_${wIdx}_normal"
            val wordSlowId = "${lessonId}_s_${sentenceIndex}_w_${wIdx}_slow"

            val isWordSaved = word.trim().lowercase() in savedTexts
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.45f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.3f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp, vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.GraphicEq,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.secondary,
                            modifier = Modifier.size(18.dp)
                        )
                        Box(modifier = Modifier.weight(1f)) {
                            TargetLanguageText(
                                text = word,
                                language = language,
                                arabicFontSize = 24.sp,
                                arabicLineHeight = 42.sp,
                                englishFontSize = 17.sp,
                                englishLineHeight = 24.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }
                        IconButton(
                            onClick = {
                                onToggleSaveItem(
                                    word,
                                    sentence.pronunciationBn,
                                    sentence.meaningBn,
                                    false
                                )
                            },
                            modifier = Modifier.testTag("bookmark_word_${lessonId}_${sentenceIndex}_$wIdx")
                        ) {
                            Icon(
                                imageVector = if (isWordSaved) Icons.Rounded.Bookmark else Icons.Rounded.BookmarkBorder,
                                contentDescription = if (isWordSaved) "শব্দটি সংরক্ষিত আছে" else "শব্দটি সংরক্ষণ করুন",
                                tint = if (isWordSaved) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { onSpeak(word, wordNormalId, false) },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                        ) {
                            BengaliText(
                                text = "স্বাভাবিক গতি",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.SemiBold,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        OutlinedButton(
                            onClick = { onSpeak(word, wordSlowId, true) },
                            contentPadding = PaddingValues(horizontal = 10.dp, vertical = 6.dp),
                            modifier = Modifier
                                .weight(1f)
                                .heightIn(min = 48.dp)
                        ) {
                            BengaliText(
                                text = "ধীর গতি",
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

        // Bengali pronunciation (উচ্চারণ)
        Surface(
            shape = RoundedCornerShape(10.dp),
            color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
            modifier = Modifier.fillMaxWidth()
        ) {
            BengaliText(
                text = "উচ্চারণ: ${sentence.pronunciationBn}",
                fontSize = 13.sp,
                lineHeight = 20.sp,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
            )
        }

        // Bengali meaning (অর্থ) with self-test hide/reveal
        if (isMeaningVisible) {
            BengaliText(
                text = "অর্থ: ${sentence.meaningBn}",
                fontSize = 14.sp,
                lineHeight = 21.sp,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(horizontal = 2.dp)
            )
        } else {
            Surface(
                shape = RoundedCornerShape(10.dp),
                color = MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.7f),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 48.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onRevealSingleMeaning)
                    .testTag("reveal_meaning_${lessonId}_$sentenceIndex")
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Visibility,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(16.dp)
                    )
                    BengaliText(
                        text = "অর্থ লুকানো আছে — নিজে যাচাই করে দেখতে ট্যাপ করুন",
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Medium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Two Audio Playback Buttons on every sentence: স্বাভাবিক গতি (Normal) & ধীর গতি (Slow)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Button(
                onClick = {
                    if (isNormalPlaying) onStopSpeaking()
                    else onSpeak(sentence.targetText, normalSentenceId, false)
                },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("play_normal_${lessonId}_$sentenceIndex")
            ) {
                Icon(
                    imageVector = if (isNormalPlaying) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                    contentDescription = null,
                    modifier = Modifier.size(17.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                BengaliText(
                    text = if (isNormalPlaying) "থামান" else "স্বাভাবিক গতি (Normal)",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            OutlinedButton(
                onClick = {
                    if (isSlowPlaying) onStopSpeaking()
                    else onSpeak(sentence.targetText, slowSentenceId, true)
                },
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 8.dp),
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(
                    1.dp,
                    if (isSlowPlaying) MaterialTheme.colorScheme.secondary
                    else MaterialTheme.colorScheme.primary.copy(alpha = 0.55f)
                ),
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("play_slow_${lessonId}_$sentenceIndex")
            ) {
                Icon(
                    imageVector = if (isSlowPlaying) Icons.Rounded.Stop else Icons.Rounded.SlowMotionVideo,
                    contentDescription = null,
                    tint = if (isSlowPlaying) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(17.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                BengaliText(
                    text = if (isSlowPlaying) "থামান" else "ধীর গতি (Slow)",
                    fontSize = 11.5.sp,
                    fontWeight = FontWeight.SemiBold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    color = if (isSlowPlaying) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}
