package com.example.ui.screens

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.SlowMotionVideo
import androidx.compose.material.icons.rounded.Stop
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.QuizProgressStats
import com.example.data.SavedVocabItem
import com.example.data.StudyLanguage
import com.example.data.VocabMode
import com.example.data.VocabWord
import com.example.ui.components.BengaliText
import com.example.ui.components.StatusBadge
import com.example.ui.components.TargetLanguageText
import com.example.ui.theme.SuccessContainer
import com.example.ui.theme.SuccessGreen
import com.example.viewmodel.QuizState

@Composable
fun VocabularyScreen(
    language: StudyLanguage,
    mode: VocabMode,
    words: List<VocabWord>,
    savedItems: List<SavedVocabItem>,
    selectedCategory: String,
    masteredIds: Set<String>,
    quizState: QuizState,
    quizStats: QuizProgressStats,
    speakingId: String?,
    onModeChange: (VocabMode) -> Unit,
    onCategoryChange: (String) -> Unit,
    onMarkMastered: (VocabWord) -> Unit,
    onRemoveSavedItem: (String) -> Unit,
    onStartNewQuiz: () -> Unit,
    onSelectQuizOption: (Int) -> Unit,
    onNextQuizQuestion: () -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Sub-mode switcher: ফ্ল্যাশকার্ড vs সংরক্ষিত vs কুইজ
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                VocabMode.entries.forEach { tabMode ->
                    val selected = tabMode == mode
                    val label = if (tabMode == VocabMode.SAVED && savedItems.isNotEmpty()) {
                        "${tabMode.labelBn} (${savedItems.size})"
                    } else {
                        tabMode.labelBn
                    }
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 48.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(
                                if (selected) MaterialTheme.colorScheme.secondary
                                else Color.Transparent
                            )
                            .clickable { onModeChange(tabMode) }
                            .testTag("vocab_mode_${tabMode.name.lowercase()}"),
                        contentAlignment = Alignment.Center
                    ) {
                        BengaliText(
                            text = label,
                            fontSize = 12.5.sp,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            color = if (selected) MaterialTheme.colorScheme.onSecondary
                            else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        when (mode) {
            VocabMode.FLASHCARDS -> FlashcardsSection(
                language = language,
                words = words,
                savedItems = savedItems,
                selectedCategory = selectedCategory,
                masteredIds = masteredIds,
                speakingId = speakingId,
                onCategoryChange = onCategoryChange,
                onMarkMastered = onMarkMastered,
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking
            )

            VocabMode.SAVED -> SavedItemsSection(
                language = language,
                savedItems = savedItems,
                speakingId = speakingId,
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking,
                onRemove = onRemoveSavedItem,
                onPracticeAsFlashcards = {
                    onCategoryChange("সংরক্ষিত")
                    onModeChange(VocabMode.FLASHCARDS)
                }
            )

            VocabMode.QUIZ -> QuizSection(
                language = language,
                quizState = quizState,
                quizStats = quizStats,
                speakingId = speakingId,
                onStartNewQuiz = onStartNewQuiz,
                onSelectOption = onSelectQuizOption,
                onNextQuestion = onNextQuizQuestion,
                onSpeak = onSpeak,
                onStopSpeaking = onStopSpeaking
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun FlashcardsSection(
    language: StudyLanguage,
    words: List<VocabWord>,
    savedItems: List<SavedVocabItem>,
    selectedCategory: String,
    masteredIds: Set<String>,
    speakingId: String?,
    onCategoryChange: (String) -> Unit,
    onMarkMastered: (VocabWord) -> Unit,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit
) {
    val savedAsWords = remember(savedItems) {
        savedItems.map { item ->
            VocabWord(
                id = item.id,
                language = item.language,
                categoryBn = "সংরক্ষিত (${item.sourceBn})",
                targetWord = item.targetText,
                pronunciationBn = item.pronunciationBn.ifBlank { "উচ্চারণ শুনুন" },
                meaningBn = item.meaningBn.ifBlank { "সংরক্ষিত শব্দ/বাক্য" },
                exampleTarget = "",
                exampleBn = ""
            )
        }
    }

    val categories = remember(words, savedItems) {
        val base = listOf("সব")
        val savedTab = if (savedItems.isNotEmpty()) listOf("সংরক্ষিত") else emptyList()
        base + savedTab + words.map { it.categoryBn }.distinct()
    }

    val filteredWords = remember(words, savedAsWords, selectedCategory) {
        when (selectedCategory) {
            "সব" -> words + savedAsWords
            "সংরক্ষিত" -> savedAsWords
            else -> words.filter { it.categoryBn == selectedCategory }
        }
    }

    var cardIndex by remember(language, selectedCategory) { mutableIntStateOf(0) }
    var isFlipped by remember(language, selectedCategory, cardIndex) { mutableStateOf(false) }

    // Smooth 3D card flip rotation
    val rotationY by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "flashcard_rotation"
    )
    val showBackContent = rotationY > 90f

    val masteredCount = words.count { it.id in masteredIds }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        // Mastery summary
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            BengaliText(
                text = "আয়ত্তকৃত শব্দ: $masteredCount / ${words.size}",
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            BengaliText(
                text = if (filteredWords.isEmpty()) "0 / 0"
                else "কার্ড ${cardIndex.coerceIn(0, filteredWords.lastIndex) + 1} / ${filteredWords.size}",
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
        }
        LinearProgressIndicator(
            progress = { if (words.isNotEmpty()) masteredCount.toFloat() / words.size else 0f },
            modifier = Modifier
                .fillMaxWidth()
                .height(7.dp)
                .clip(RoundedCornerShape(50.dp)),
            color = SuccessGreen,
            trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
        )

        // Category filter chips
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            categories.forEach { cat ->
                val chipLabel = if (cat == "সংরক্ষিত") "সংরক্ষিত (${savedItems.size})" else cat
                FilterChip(
                    selected = cat == selectedCategory,
                    onClick = { onCategoryChange(cat) },
                    label = {
                        BengaliText(
                            text = chipLabel,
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
                    modifier = Modifier.heightIn(min = 48.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
        }

        val safeIndex = cardIndex.coerceIn(0, (filteredWords.size - 1).coerceAtLeast(0))
        val currentWord = filteredWords.getOrNull(safeIndex)
        if (currentWord == null) {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLow,
                modifier = Modifier.fillMaxWidth()
            ) {
                BengaliText(
                    text = "এই বিভাগে এখনো কোনো শব্দ নেই।",
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(24.dp)
                )
            }
            return@Column
        }

        val isBuiltInWord = words.any { it.id == currentWord.id }
        val isMastered = currentWord.id in masteredIds
        val isSpeaking = speakingId == currentWord.id

        // 3D Interactive Flip Flashcard
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = if (showBackContent) MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f)
            else MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(
                1.5.dp,
                if (isMastered) SuccessGreen.copy(alpha = 0.55f)
                else MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
            ),
            shadowElevation = 3.dp,
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 268.dp)
                .graphicsLayer {
                    this.rotationY = rotationY
                    cameraDistance = 12f * density
                }
                .clickable { isFlipped = !isFlipped }
                .testTag("vocab_flashcard")
        ) {
            // Un-mirror content when showing the back side
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .graphicsLayer {
                        if (showBackContent) this.rotationY = 180f
                    }
                    .padding(24.dp)
            ) {
                if (!showBackContent) {
                    // FRONT SIDE: Arabic (with Harakat) or English word
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            StatusBadge(
                                text = currentWord.categoryBn,
                                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            if (isMastered) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = "শেখা হয়েছে",
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        TargetLanguageText(
                            text = currentWord.targetWord,
                            language = language,
                            arabicFontSize = if (currentWord.targetWord.contains(" ")) 30.sp else 44.sp,
                            arabicLineHeight = if (currentWord.targetWord.contains(" ")) 52.sp else 70.sp,
                            englishFontSize = if (currentWord.targetWord.contains(" ")) 21.sp else 34.sp,
                            englishLineHeight = if (currentWord.targetWord.contains(" ")) 30.sp else 44.sp,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.fillMaxWidth()
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Flip,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(18.dp)
                            )
                            BengaliText(
                                text = "অর্থ ও উচ্চারণ দেখতে কার্ডে ট্যাপ করুন",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                } else {
                    // BACK SIDE: Bengali meaning, pronunciation, example, and audio button
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        StatusBadge(
                            text = "বাংলা অর্থ ও উচ্চারণ",
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        )

                        BengaliText(
                            text = currentWord.meaningBn,
                            fontSize = 24.sp,
                            lineHeight = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            textAlign = TextAlign.Center
                        )

                        BengaliText(
                            text = "উচ্চারণ: ${currentWord.pronunciationBn}",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center
                        )

                        if (currentWord.exampleTarget.isNotBlank()) {
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(12.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    TargetLanguageText(
                                        text = currentWord.exampleTarget,
                                        language = language,
                                        arabicFontSize = 22.sp,
                                        arabicLineHeight = 40.sp,
                                        englishFontSize = 15.sp,
                                        englishLineHeight = 22.sp,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    BengaliText(
                                        text = currentWord.exampleBn,
                                        fontSize = 13.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        // Audio button right on the back side of the flashcard
                        Button(
                            onClick = {
                                if (isSpeaking) onStopSpeaking()
                                else onSpeak(currentWord.targetWord, currentWord.id, false)
                            },
                            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                            shape = RoundedCornerShape(50.dp),
                            modifier = Modifier
                                .heightIn(min = 48.dp)
                                .testTag("flashcard_back_audio_button")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            BengaliText(
                                text = if (isSpeaking) "থামান" else "অডিও শুনুন",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        }
                    }
                }
            }
        }

        // Listen (Slow) + Mastered actions
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    if (isSpeaking) onStopSpeaking()
                    else onSpeak(currentWord.targetWord, currentWord.id, true)
                },
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("vocab_listen_slow_button")
            ) {
                Icon(
                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.Rounded.SlowMotionVideo,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                BengaliText(if (isSpeaking) "থামান" else "ধীর উচ্চারণ", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
            if (isBuiltInWord) {
                Button(
                    onClick = { onMarkMastered(currentWord) },
                    enabled = !isMastered,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        disabledContainerColor = SuccessContainer,
                        disabledContentColor = SuccessGreen
                    ),
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 48.dp)
                        .testTag("vocab_mastered_button")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    BengaliText(
                        text = if (isMastered) "আয়ত্তকৃত" else "শিখেছি (+5)",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isMastered) SuccessGreen else MaterialTheme.colorScheme.onPrimary
                    )
                }
            }
        }

        // Prev / Next card controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = { if (safeIndex > 0) cardIndex = safeIndex - 1 },
                enabled = safeIndex > 0,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("vocab_prev_button")
            ) {
                Icon(Icons.AutoMirrored.Rounded.ArrowBack, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                BengaliText("আগের শব্দ", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
            Button(
                onClick = { if (safeIndex < filteredWords.lastIndex) cardIndex = safeIndex + 1 },
                enabled = safeIndex < filteredWords.lastIndex,
                modifier = Modifier
                    .weight(1f)
                    .heightIn(min = 48.dp)
                    .testTag("vocab_next_button")
            ) {
                BengaliText("পরের শব্দ", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onPrimary)
                Spacer(modifier = Modifier.width(6.dp))
                Icon(Icons.AutoMirrored.Rounded.ArrowForward, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun SavedItemsSection(
    language: StudyLanguage,
    savedItems: List<SavedVocabItem>,
    speakingId: String?,
    onSpeak: (text: String, itemId: String, slow: Boolean) -> Unit,
    onStopSpeaking: () -> Unit,
    onRemove: (String) -> Unit,
    onPracticeAsFlashcards: () -> Unit
) {
    if (savedItems.isEmpty()) {
        Surface(
            shape = RoundedCornerShape(22.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLowest,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Icon(
                    imageVector = Icons.Rounded.Bookmark,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.secondary,
                    modifier = Modifier.size(44.dp)
                )
                BengaliText(
                    text = "এখনো কোনো শব্দ বা বাক্য সংরক্ষিত নেই",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                BengaliText(
                    text = "পড়া বা AI চ্যাট ট্যাবের যেকোনো শব্দ বা বাক্যের বুকমার্ক আইকনে ট্যাপ করলে সেটি এখানে সংরক্ষিত হবে এবং ফ্ল্যাশকার্ড হিসেবে অনুশীলন করতে পারবেন।",
                    fontSize = 13.sp,
                    lineHeight = 20.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center
                )
            }
        }
        return
    }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
            onClick = onPracticeAsFlashcards,
            shape = RoundedCornerShape(14.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 48.dp)
                .testTag("saved_practice_flashcards_button")
        ) {
            Icon(Icons.Rounded.Flip, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            BengaliText(
                text = "সংরক্ষিত ${savedItems.size}টি শব্দ ফ্ল্যাশকার্ডে পড়ুন",
                fontSize = 13.5.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }

        savedItems.forEach { item ->
            val isSpeaking = speakingId == item.id
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surfaceContainerLowest,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                shadowElevation = 1.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("saved_item_${item.id}")
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        StatusBadge(
                            text = "${item.sourceBn} • ${if (item.isSentence) "বাক্য" else "শব্দ"}",
                            containerColor = MaterialTheme.colorScheme.secondaryContainer,
                            contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                        )
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    if (isSpeaking) onStopSpeaking()
                                    else onSpeak(item.targetText, item.id, false)
                                }
                            ) {
                                Icon(
                                    imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                    contentDescription = if (isSpeaking) "থামান" else "শুনুন",
                                    tint = MaterialTheme.colorScheme.primary
                                )
                            }
                            IconButton(
                                onClick = { onRemove(item.id) },
                                modifier = Modifier.testTag("delete_saved_${item.id}")
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.DeleteOutline,
                                    contentDescription = "মুছে ফেলুন",
                                    tint = MaterialTheme.colorScheme.tertiary
                                )
                            }
                        }
                    }

                    TargetLanguageText(
                        text = item.targetText,
                        language = language,
                        arabicFontSize = 24.sp,
                        arabicLineHeight = 42.sp,
                        englishFontSize = 17.sp,
                        englishLineHeight = 24.sp,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )

                    if (item.pronunciationBn.isNotBlank()) {
                        BengaliText(
                            text = "উচ্চারণ: ${item.pronunciationBn}",
                            fontSize = 12.5.sp,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    if (item.meaningBn.isNotBlank()) {
                        BengaliText(
                            text = "অর্থ: ${item.meaningBn}",
                            fontSize = 13.5.sp,
                            fontWeight = FontWeight.Medium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}
