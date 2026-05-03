package edu.rit.bm9955.typesprint

enum class AppLanguage {
    EN, HR
}

data class UiText(
    val appSubtitle: String,
    val start: String,
    val progress: String,
    val chooseDuration: String,
    val chooseDifficulty: String,
    val practice: String,
    val practiceInfo: String,
    val back: String,
    val difficulty: String,
    val accuracy: String,
    val summary: String,
    val wordsPerMinute: String,
    val practiceRun: String,
    val ok: String,
    val noRunsForDifficulty: String,
    val wpmHistory: (String) -> String,
    val easy: String,
    val medium: String,
    val hard: String
)

fun uiText(language: AppLanguage): UiText {
    return when (language) {
        AppLanguage.EN -> UiText(
            appSubtitle = "Speed Typing Test",
            start = "Start",
            progress = "Progress",
            chooseDuration = "Choose duration",
            chooseDifficulty = "Choose difficulty",
            practice = "Practice",
            practiceInfo = "Practice runs don’t count towards personal stats.",
            back = "Back",
            difficulty = "Difficulty",
            accuracy = "Accuracy",
            summary = "Summary",
            wordsPerMinute = "Words per minute",
            practiceRun = "Practice run",
            ok = "OK",
            noRunsForDifficulty = "No runs yet for this difficulty.",
            wpmHistory = { difficulty -> "$difficulty WPM History" },
            easy = "Easy",
            medium = "Medium",
            hard = "Hard"
        )

        AppLanguage.HR -> UiText(
            appSubtitle = "Test brzine tipkanja",
            start = "Pokreni",
            progress = "Napredak",
            chooseDuration = "Odaberi trajanje",
            chooseDifficulty = "Odaberi težinu",
            practice = "Vježba",
            practiceInfo = "Vježbe se ne računaju u osobnu statistiku.",
            back = "Natrag",
            difficulty = "Težina",
            accuracy = "Točnost",
            summary = "Sažetak",
            wordsPerMinute = "Riječi u minuti",
            practiceRun = "Vježba",
            ok = "U redu",
            noRunsForDifficulty = "Još nema pokušaja za ovu težinu.",
            wpmHistory = { difficulty -> "Povijest WPM-a: $difficulty" },
            easy = "Lako",
            medium = "Srednje",
            hard = "Teško"
        )
    }
}

fun difficultyLabel(difficulty: String, language: AppLanguage): String {
    val text = uiText(language)
    return when (difficulty.lowercase()) {
        "easy" -> text.easy
        "medium" -> text.medium
        "hard" -> text.hard
        else -> difficulty
    }
}