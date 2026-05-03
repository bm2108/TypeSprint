package edu.rit.bm9955.typesprint

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.shape.ZeroCornerSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.draw.clip

@Composable
fun DashboardScreen(
    language: AppLanguage = AppLanguage.EN,
    onLanguageChange: (AppLanguage) -> Unit = {},
    onStartClick: () -> Unit = {},
    onProgressClick: () -> Unit = {}
) {
    val text = uiText(language)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "TypeSprint",
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = text.appSubtitle,
            fontSize = 18.sp,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(modifier = Modifier.weight(1f))

        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Button(
                onClick = onStartClick,
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(52.dp)
            ) {
                Text(text.start, fontSize = 20.sp)
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = onProgressClick,
                modifier = Modifier
                    .fillMaxWidth(0.6f)
                    .height(52.dp)
            ) {
                Text(text.progress, fontSize = 20.sp)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        LanguageSegmentedControl(
            selectedLanguage = language,
            onLanguageSelected = onLanguageChange
        )
    }
}

@Composable
private fun LanguageSegmentedControl(
    selectedLanguage: AppLanguage,
    onLanguageSelected: (AppLanguage) -> Unit
) {
    val borderColor = MaterialTheme.colorScheme.outline
    val selectedColor = MaterialTheme.colorScheme.primary
    val unselectedColor = MaterialTheme.colorScheme.surfaceVariant
    val textColor = MaterialTheme.colorScheme.onSurface

    val options = listOf(AppLanguage.EN, AppLanguage.HR)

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
            val isSelected = option == selectedLanguage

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
                    .clickable { onLanguageSelected(option) }
                    .padding(horizontal = 28.dp, vertical = 16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = option.name,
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