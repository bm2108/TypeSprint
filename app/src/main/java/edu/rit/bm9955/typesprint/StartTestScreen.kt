package edu.rit.bm9955.typesprint

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.text.input.TextFieldValue.Companion.Saver
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun StartTestScreen(
    language: AppLanguage = AppLanguage.EN,
    durationSeconds: Int,
    difficulty: String,
    practice: Boolean,
    onExitClick: () -> Unit = {},
    onRoundFinished: () -> Unit = {}
) {
    val text = uiText(language)
    val keyboardController = LocalSoftwareKeyboardController.current
    val focusRequester = remember { FocusRequester() }
    val scrollState = rememberScrollState()

    val targetText = remember(difficulty, language) {
        val baseText = TypingTextRepository.getTextForDifficulty(
            difficulty = difficulty,
            language = language
        )
        randomizeText(baseText)
    }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()

    var inputValue by rememberSaveable(stateSaver = Saver) {
        mutableStateOf(TextFieldValue(""))
    }

    var timeLeft by rememberSaveable { mutableIntStateOf(durationSeconds) }
    var finished by rememberSaveable { mutableStateOf(false) }
    var textLayoutResult by remember { mutableStateOf<TextLayoutResult?>(null) }

    val userInput = inputValue.text
    val currentIndex = userInput.length.coerceAtMost(targetText.length)

    val typingStats by remember(userInput, targetText, durationSeconds) {
        derivedStateOf {
            calculateTypingStats(
                userInput = userInput,
                targetText = targetText,
                totalDurationSeconds = durationSeconds
            )
        }
    }

    val coloredText = remember(userInput, targetText) {
        buildColoredText(targetText, userInput)
    }

    LaunchedEffect(Unit) {
        delay(250)
        focusRequester.requestFocus()
        keyboardController?.show()
    }

    LaunchedEffect(timeLeft, finished) {
        if (!finished && timeLeft > 0) {
            delay(1000)
            timeLeft--
        } else if (!finished && timeLeft == 0) {
            finished = true
            keyboardController?.hide()
        }
    }

    LaunchedEffect(currentIndex, textLayoutResult) {
        val layout = textLayoutResult ?: return@LaunchedEffect
        val safeOffset = currentIndex.coerceIn(0, (targetText.length - 1).coerceAtLeast(0))
        val currentLine = layout.getLineForOffset(safeOffset)
        val targetScroll = layout.getLineTop(currentLine).toInt()
        scrollState.animateScrollTo(targetScroll.coerceAtLeast(0))
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable(enabled = !finished) {
                    focusRequester.requestFocus()
                    keyboardController?.show()
                }
                .imePadding()
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "✕",
                        fontSize = 28.sp,
                        modifier = Modifier.clickable {
                            keyboardController?.hide()
                            onExitClick()
                        }
                    )

                    Text(
                        text = "${timeLeft}s",
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .weight(1f)
                ) {
                    Spacer(modifier = Modifier.weight(0.28f))

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(136.dp)
                    ) {
                        Text(
                            text = coloredText,
                            modifier = Modifier
                                .fillMaxWidth()
                                .verticalScroll(scrollState),
                            fontSize = 24.sp,
                            lineHeight = 34.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            onTextLayout = { textLayoutResult = it }
                        )
                    }

                    Spacer(modifier = Modifier.weight(0.72f))
                }

                BasicTextField(
                    value = inputValue,
                    onValueChange = { newValue ->
                        if (!finished) {
                            inputValue = newValue
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .alpha(0.01f)
                        .focusRequester(focusRequester)
                        .background(Color.Transparent),
                    textStyle = MaterialTheme.typography.bodyMedium.copy(color = Color.Transparent),
                    cursorBrush = SolidColor(Color.Transparent),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Ascii,
                        imeAction = ImeAction.None,
                        autoCorrectEnabled = false
                    ),
                    singleLine = true
                )
            }
        }

        if (finished) {
            AlertDialog(
                onDismissRequest = {},
                title = {
                    Text(
                        text = text.summary,
                        modifier = Modifier.fillMaxWidth(),
                        textAlign = TextAlign.Center,
                        style = MaterialTheme.typography.headlineMedium
                    )
                },
                text = {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = text.wordsPerMinute,
                            fontSize = 28.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${typingStats.wpm}",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        Text(
                            text = text.accuracy,
                            fontSize = 28.sp,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${typingStats.accuracy}%",
                            fontSize = 30.sp,
                            fontWeight = FontWeight.Medium
                        )

                        if (practice) {
                            Spacer(modifier = Modifier.height(20.dp))
                            Text(
                                text = text.practiceRun,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            coroutineScope.launch {
                                if (!practice) {
                                    RoundResultDataStore.saveRoundResult(
                                        context = context,
                                        result = RoundResult(
                                            wpm = typingStats.wpm,
                                            accuracy = typingStats.accuracy,
                                            difficulty = difficulty.lowercase()
                                        )
                                    )
                                }
                                onRoundFinished()
                            }
                        }
                    ) {
                        Text(text.ok, fontSize = 22.sp)
                    }
                }
            )
        }
    }
}

private data class TypingStats(
    val correctWords: Int,
    val wpm: Int,
    val accuracy: Int
)

private fun calculateTypingStats(
    userInput: String,
    targetText: String,
    totalDurationSeconds: Int
): TypingStats {
    val typedLength = userInput.length.coerceAtMost(targetText.length)

    var incorrectChars = 0
    for (i in 0 until typedLength) {
        if (userInput[i] != targetText[i]) {
            incorrectChars++
        }
    }

    if (userInput.length > targetText.length) {
        incorrectChars += (userInput.length - targetText.length)
    }

    val totalTypedChars = userInput.length
    val accuracy = if (totalTypedChars == 0) {
        100
    } else {
        (((totalTypedChars - incorrectChars).toFloat() / totalTypedChars.toFloat()) * 100f)
            .roundToInt()
            .coerceIn(0, 100)
    }

    val correctWords = countCorrectWords(userInput, targetText)

    val minutes = totalDurationSeconds / 60f
    val wpm = if (minutes > 0f) {
        (correctWords / minutes).roundToInt()
    } else {
        0
    }

    return TypingStats(
        correctWords = correctWords,
        wpm = wpm,
        accuracy = accuracy
    )
}

private fun countCorrectWords(userInput: String, targetText: String): Int {
    val targetWords = targetText.trim().split(Regex("\\s+"))
    val typedWords = userInput.trim().split(Regex("\\s+")).filter { it.isNotEmpty() }

    var count = 0
    val max = minOf(targetWords.size, typedWords.size)

    for (i in 0 until max) {
        if (typedWords[i] == targetWords[i]) {
            count++
        }
    }

    return count
}

private fun buildColoredText(targetText: String, userInput: String): AnnotatedString {
    val lightBlue = Color(0xFF9ED0FF)
    val red = Color(0xFFE53935)
    val caretBackground = Color(0x22000000)

    val wordRanges = findWordRanges(targetText)
    val currentIndex = userInput.length.coerceAtMost(targetText.length)

    return buildAnnotatedString {
        append(targetText)

        for (range in wordRanges) {
            val wordStart = range.first
            val wordEndExclusive = range.last + 1

            if (wordStart >= userInput.length) continue

            val typedEndExclusive = minOf(userInput.length, wordEndExclusive)
            var hasMistake = false

            for (i in wordStart until typedEndExclusive) {
                if (userInput[i] != targetText[i]) {
                    hasMistake = true
                    break
                }
            }

            if (hasMistake) {
                addStyle(
                    style = SpanStyle(color = red),
                    start = wordStart,
                    end = wordEndExclusive
                )
            } else {
                addStyle(
                    style = SpanStyle(color = lightBlue),
                    start = wordStart,
                    end = typedEndExclusive
                )
            }
        }

        val whitespaceIndices = findWhitespaceTypedRange(userInput, targetText)
        whitespaceIndices.forEach { index ->
            if (index in targetText.indices) {
                val color = if (userInput[index] == targetText[index]) lightBlue else red
                addStyle(
                    style = SpanStyle(color = color),
                    start = index,
                    end = index + 1
                )
            }
        }

        if (currentIndex < targetText.length) {
            addStyle(
                style = SpanStyle(
                    background = caretBackground,
                    textDecoration = TextDecoration.Underline
                ),
                start = currentIndex,
                end = currentIndex + 1
            )
        }
    }
}

private fun randomizeText(text: String): String {
    val sentences = text
        .split(Regex("(?<=[.!?])\\s+"))
        .toMutableList()

    sentences.shuffle()

    return sentences.joinToString(" ")
}

private fun findWordRanges(text: String): List<IntRange> {
    val ranges = mutableListOf<IntRange>()
    var start = -1

    text.forEachIndexed { index, char ->
        if (!char.isWhitespace() && start == -1) {
            start = index
        }

        if (char.isWhitespace() && start != -1) {
            ranges.add(start until index)
            start = -1
        }
    }

    if (start != -1) {
        ranges.add(start until text.length)
    }

    return ranges.map { it.first..it.last }
}

private fun findWhitespaceTypedRange(userInput: String, targetText: String): List<Int> {
    val indices = mutableListOf<Int>()
    val max = minOf(userInput.length, targetText.length)

    for (i in 0 until max) {
        if (targetText[i].isWhitespace()) {
            indices.add(i)
        }
    }

    return indices
}