package edu.rit.bm9955.typesprint

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.patrykandpatrick.vico.compose.cartesian.CartesianChartHost
import com.patrykandpatrick.vico.compose.cartesian.axis.HorizontalAxis
import com.patrykandpatrick.vico.compose.cartesian.axis.VerticalAxis
import com.patrykandpatrick.vico.compose.cartesian.data.CartesianChartModelProducer
import com.patrykandpatrick.vico.compose.cartesian.data.lineSeries
import com.patrykandpatrick.vico.compose.cartesian.layer.rememberLineCartesianLayer
import com.patrykandpatrick.vico.compose.cartesian.rememberCartesianChart
import com.patrykandpatrick.vico.compose.cartesian.rememberVicoScrollState

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgressScreen(
    language: AppLanguage = AppLanguage.EN,
    allResults: List<RoundResult>,
    onBackClick: () -> Unit
) {
    val text = uiText(language)

    val difficultyOptions = listOf("easy", "medium", "hard")
    var selectedDifficulty by remember { mutableStateOf("easy") }
    var expanded by remember { mutableStateOf(false) }

    val filteredResults = remember(allResults, selectedDifficulty) {
        allResults.filter { it.difficulty.equals(selectedDifficulty, ignoreCase = true) }
    }

    val averageWpm = remember(filteredResults) {
        if (filteredResults.isEmpty()) 0
        else filteredResults.map { it.wpm }.average().toInt()
    }

    val averageAccuracy = remember(filteredResults) {
        if (filteredResults.isEmpty()) 0
        else filteredResults.map { it.accuracy }.average().toInt()
    }

    val latestRuns = remember(filteredResults) {
        filteredResults.takeLast(20)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 20.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = text.progress,
            fontSize = 42.sp,
            fontWeight = FontWeight.Normal,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(24.dp))

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = !expanded }
        ) {
            OutlinedTextField(
                value = difficultyLabel(selectedDifficulty, language),
                onValueChange = {},
                readOnly = true,
                label = { Text(text.difficulty) },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                difficultyOptions.forEach { option ->
                    DropdownMenuItem(
                        text = { Text(difficultyLabel(option, language)) },
                        onClick = {
                            selectedDifficulty = option
                            expanded = false
                        }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            StatCard(
                title = "WPM",
                value = averageWpm.toString(),
                modifier = Modifier.weight(1f)
            )

            StatCard(
                title = text.accuracy,
                value = "$averageAccuracy%",
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(28.dp))

        WpmChartCard(
            language = language,
            runs = latestRuns,
            difficulty = selectedDifficulty
        )

        Spacer(modifier = Modifier.height(36.dp))

        Button(onClick = onBackClick) {
            Text(text.back)
        }
    }
}

@Composable
private fun StatCard(
    title: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(140.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = title,
                fontSize = 20.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = value,
                fontSize = 22.sp
            )
        }
    }
}

@Composable
private fun WpmChartCard(
    language: AppLanguage,
    runs: List<RoundResult>,
    difficulty: String
) {
    val text = uiText(language)
    val modelProducer = remember { CartesianChartModelProducer() }
    val scrollState = rememberVicoScrollState()

    LaunchedEffect(runs) {
        modelProducer.runTransaction {
            lineSeries {
                if (runs.isEmpty()) {
                    series(y = listOf(0f))
                } else {
                    series(
                        x = runs.indices.map { it.toFloat() },
                        y = runs.map { it.wpm.toFloat() }
                    )
                }
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(260.dp)
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = RoundedCornerShape(0.dp)
            )
            .padding(12.dp)
    ) {
        Text(
            text = text.wpmHistory(difficultyLabel(difficulty, language)),
            style = MaterialTheme.typography.titleMedium
        )

        Spacer(modifier = Modifier.height(12.dp))

        if (runs.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(text.noRunsForDifficulty)
            }
        } else {
            CartesianChartHost(
                chart = rememberCartesianChart(
                    rememberLineCartesianLayer(),
                    startAxis = VerticalAxis.rememberStart(),
                    bottomAxis = HorizontalAxis.rememberBottom()
                ),
                modelProducer = modelProducer,
                scrollState = scrollState,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}