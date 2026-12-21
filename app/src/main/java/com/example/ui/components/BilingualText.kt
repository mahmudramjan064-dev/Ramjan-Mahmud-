package com.example.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.StudyLanguage
import com.example.ui.theme.NotoNaskhArabicFamily
import com.example.ui.theme.NotoSansBengaliFamily
import com.example.ui.theme.PlusJakartaSansFamily

private val ArabicCharRegex = Regex("[\\u0600-\\u06FF\\u0750-\\u077F\\u08A0-\\u08FF]")
private val LatinCharRegex = Regex("[A-Za-z]")

fun containsArabic(text: String): Boolean = ArabicCharRegex.containsMatchIn(text)

/**
 * Extracts target-language lines from mixed Bengali/Arabic or Bengali/English AI Tutor replies
 * so Android TTS reads only the language matching the active TTS locale.
 */
fun extractTargetSpeechText(text: String, language: StudyLanguage): String {
    val lines = text.split("\n").map { it.replace("**", "").trim() }.filter { it.isNotEmpty() }
    val matching = if (language == StudyLanguage.ARABIC) {
        lines.filter { line ->
            val ar = ArabicCharRegex.findAll(line).count()
            ar >= 3 && ar >= line.count { it.isLetter() } / 2
        }
    } else {
        lines.filter { line ->
            val en = LatinCharRegex.findAll(line).count()
            en >= 4 && en >= line.count { it.isLetter() } / 2
        }
    }
    return matching.joinToString(". ").ifBlank { text }
}

/**
 * Always renders Arabic text strictly RTL with Noto Naskh Arabic font,
 * large font size, and generous line height per design requirements.
 */
@Composable
fun ArabicText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontSize: TextUnit = 26.sp,
    lineHeight: TextUnit = 48.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        Text(
            text = text,
            modifier = modifier,
            color = color,
            maxLines = maxLines,
            overflow = overflow,
            style = LocalTextStyle.current.merge(
                TextStyle(
                    fontFamily = NotoNaskhArabicFamily,
                    fontSize = fontSize,
                    lineHeight = lineHeight,
                    fontWeight = fontWeight,
                    textAlign = textAlign,
                    textDirection = TextDirection.Rtl
                )
            )
        )
    }
}

/**
 * Always renders English text strictly LTR with Plus Jakarta Sans.
 */
@Composable
fun EnglishText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontSize: TextUnit = 19.sp,
    lineHeight: TextUnit = 29.sp,
    fontWeight: FontWeight = FontWeight.Medium,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    overflow: TextOverflow = TextOverflow.Clip
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = text,
            modifier = modifier,
            color = color,
            maxLines = maxLines,
            overflow = overflow,
            style = LocalTextStyle.current.merge(
                TextStyle(
                    fontFamily = PlusJakartaSansFamily,
                    fontSize = fontSize,
                    lineHeight = lineHeight,
                    fontWeight = fontWeight,
                    textAlign = textAlign,
                    textDirection = TextDirection.Ltr
                )
            )
        )
    }
}

/**
 * Always renders Bengali text strictly LTR with Noto Sans Bengali.
 */
@Composable
fun BengaliText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    fontSize: TextUnit = 14.sp,
    lineHeight: TextUnit = 22.sp,
    fontWeight: FontWeight = FontWeight.Normal,
    textAlign: TextAlign = TextAlign.Start,
    maxLines: Int = Int.MAX_VALUE,
    softWrap: Boolean = true,
    overflow: TextOverflow = TextOverflow.Clip
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Text(
            text = text,
            modifier = modifier,
            color = color,
            maxLines = maxLines,
            softWrap = softWrap,
            overflow = overflow,
            style = LocalTextStyle.current.merge(
                TextStyle(
                    fontFamily = NotoSansBengaliFamily,
                    fontSize = fontSize,
                    lineHeight = lineHeight,
                    fontWeight = fontWeight,
                    textAlign = textAlign,
                    textDirection = TextDirection.Ltr
                )
            )
        )
    }
}

/**
 * Renders target learning text according to active language:
 * Arabic -> RTL + Noto Naskh Arabic (large, generous line-height)
 * English -> LTR + Plus Jakarta Sans
 */
@Composable
fun TargetLanguageText(
    text: String,
    language: StudyLanguage,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.onSurface,
    arabicFontSize: TextUnit = 27.sp,
    arabicLineHeight: TextUnit = 50.sp,
    englishFontSize: TextUnit = 19.sp,
    englishLineHeight: TextUnit = 29.sp,
    textAlign: TextAlign = TextAlign.Start,
    fontWeight: FontWeight = FontWeight.Normal
) {
    if (language.isRtl) {
        ArabicText(
            text = text,
            modifier = modifier,
            color = color,
            fontSize = arabicFontSize,
            lineHeight = arabicLineHeight,
            fontWeight = fontWeight,
            textAlign = textAlign
        )
    } else {
        EnglishText(
            text = text,
            modifier = modifier,
            color = color,
            fontSize = englishFontSize,
            lineHeight = englishLineHeight,
            fontWeight = if (fontWeight == FontWeight.Normal) FontWeight.Medium else fontWeight,
            textAlign = textAlign
        )
    }
}

/**
 * Splits multi-line AI Tutor replies so Arabic lines display RTL in large Noto Naskh Arabic,
 * while Bengali/English lines stay crisp LTR.
 */
@Composable
fun MixedTutorMessageText(
    text: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    val lines = text.split("\n")
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        lines.forEach { rawLine ->
            val trimmed = rawLine.trim()
            if (trimmed.isEmpty()) return@forEach
            val arabicChars = ArabicCharRegex.findAll(trimmed).count()
            val cleanLine = trimmed.replace("**", "").replace("### ", "").replace("## ", "")
            if (arabicChars >= 3 && arabicChars >= cleanLine.count { it.isLetter() } / 2) {
                ArabicText(
                    text = cleanLine,
                    modifier = Modifier.fillMaxWidth(),
                    color = color,
                    fontSize = 23.sp,
                    lineHeight = 42.sp,
                    textAlign = TextAlign.Start
                )
            } else {
                BengaliText(
                    text = cleanLine,
                    modifier = Modifier.fillMaxWidth(),
                    color = color,
                    fontSize = 15.sp,
                    lineHeight = 23.sp
                )
            }
        }
    }
}
