package edu.rit.bm9955.typesprint

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PrepareTestScreen(
    language: AppLanguage = AppLanguage.EN,
    onBackClick: () -> Unit = {},
    onStartClick: (durationSeconds: Int, difficulty: String, practice: Boolean) -> Unit = { _, _, _ -> }
) {
    val text = uiText(language)

    val durationOptions = listOf(30, 60, 120)
    val difficultyOptions = listOf("easy", "medium", "hard")

    var selectedDuration by remember { mutableStateOf(60) }
    var selectedDifficulty by remember { mutableStateOf("easy") }
    var practiceEnabled by remember { mutableStateOf(false) }
    var showPracticeInfo by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(28.dp))

            Text(
                text = text.chooseDuration,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(20.dp))

            DurationSegmentedControl(
                options = durationOptions,
                selectedOption = selectedDuration,
                onOptionSelected = { selectedDuration = it }
            )

            Spacer(modifier = Modifier.height(80.dp))

            Text(
                text = text.chooseDifficulty,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )

            Spacer(modifier = Modifier.height(20.dp))

            DifficultySelector(
                difficulties = difficultyOptions,
                selectedDifficulty = selectedDifficulty,
                language = language,
                onDifficultySelected = { selectedDifficulty = it }
            )

            Spacer(modifier = Modifier.height(56.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    text = text.practice,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Spacer(modifier = Modifier.width(12.dp))

                Switch(
                    checked = practiceEnabled,
                    onCheckedChange = { practiceEnabled = it },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = MaterialTheme.colorScheme.onPrimary,
                        checkedTrackColor = MaterialTheme.colorScheme.primary,
                        uncheckedThumbColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                )

                Spacer(modifier = Modifier.width(6.dp))

                IconButton(onClick = { showPracticeInfo = true }) {
                    Icon(
                        imageVector = Icons.Outlined.Info,
                        contentDescription = text.practiceInfo
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
            ) {
                Button(
                    onClick = onBackClick,
                    modifier = Modifier
                        .width(130.dp)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(text.back, fontSize = 16.sp)
                }

                Button(
                    onClick = {
                        onStartClick(selectedDuration, selectedDifficulty, practiceEnabled)
                    },
                    modifier = Modifier
                        .width(130.dp)
                        .height(48.dp),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Text(text.start, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }

    if (showPracticeInfo) {
        AlertDialog(
            onDismissRequest = { showPracticeInfo = false },
            title = { Text(text.practice) },
            text = { Text(text.practiceInfo) },
            confirmButton = {
                TextButton(onClick = { showPracticeInfo = false }) {
                    Text(text.ok)
                }
            }
        )
    }
}

@Composable
private fun DurationSegmentedControl(
    options: List<Int>,
    selectedOption: Int,
    onOptionSelected: (Int) -> Unit
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val selectedColor = MaterialTheme.colorScheme.primary
    val unselectedColor = MaterialTheme.colorScheme.surfaceVariant
    val textColor = MaterialTheme.colorScheme.onSurface

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .border(
                width = 1.dp,
                color = borderColor,
                shape = RoundedCornerShape(14.dp)
            )
    ) {
        options.forEachIndexed { index, option ->
            val isSelected = option == selectedOption

            val shape = when (index) {
                0 -> RoundedCornerShape(
                    topStart = 14.dp,
                    bottomStart = 14.dp,
                    topEnd = 0.dp,
                    bottomEnd = 0.dp
                )
                options.lastIndex -> RoundedCornerShape(
                    topStart = 0.dp,
                    bottomStart = 0.dp,
                    topEnd = 14.dp,
                    bottomEnd = 14.dp
                )
                else -> RoundedCornerShape(ZeroCornerSize)
            }

            Box(
                modifier = Modifier
                    .background(if (isSelected) selectedColor else unselectedColor, shape)
                    .clickable { onOptionSelected(option) }
                    .padding(horizontal = 28.dp, vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${option}s",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                    color = if (isSelected) MaterialTheme.colorScheme.onPrimary else textColor
                )
            }

            if (index != options.lastIndex) {
                Box(
                    modifier = Modifier
                        .width(1.dp)
                        .height(56.dp)
                        .background(borderColor)
                )
            }
        }
    }
}

@Composable
private fun DifficultySelector(
    difficulties: List<String>,
    selectedDifficulty: String,
    language: AppLanguage,
    onDifficultySelected: (String) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth(0.8f)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(0.dp)
            )
            .background(MaterialTheme.colorScheme.surface)
    ) {
        difficulties.forEachIndexed { index, difficulty ->
            val isSelected = difficulty == selectedDifficulty

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)
                        else Color.Transparent
                    )
                    .clickable { onDifficultySelected(difficulty) }
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(
                    text = difficultyLabel(difficulty, language),
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }

            if (index != difficulties.lastIndex) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(1.dp)
                        .background(MaterialTheme.colorScheme.outlineVariant)
                )
            }
        }
    }
}
