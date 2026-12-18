package com.realsanjeev.loksewapath.data

import com.realsanjeev.loksewapath.ui.components.QuickActionType

data class HomeUiState(
    val dateLabel: String,
    val streakDays: Int,
    val learnerName: String,
    val hero: HeroState,
    val quickActions: List<QuickAction>,
    val focus: FocusState,
    val articles: List<ArticlePreview>,
)

data class HeroState(
    val trackLabel: String,
    val cycle: String,
    val title: String,
    val subtitle: String,
    val daysToTarget: Int,
    val syllabusProgress: Float,
)

data class QuickAction(
    val label: String,
    val type: QuickActionType,
)

data class FocusState(
    val tag: String,
    val marksLabel: String,
    val title: String,
    val subtitle: String,
    val progress: Float,
    val meta: String,
    val cta: String,
)

data class ArticlePreview(
    val day: String,
    val month: String,
    val category: String,
    val title: String,
)

object DemoContent {
    val home = HomeUiState(
        dateLabel = "Mangsir 23, 2083 · Wednesday",
        streakDays = 18,
        learnerName = "Sanjeev",
        hero = HeroState(
            trackLabel = "NTC Level 7",
            cycle = "2084",
            title = "Telecom Engineer",
            subtitle = "Electronics · Paper I & II",
            daysToTarget = 268,
            syllabusProgress = 0.42f,
        ),
        quickActions = listOf(
            QuickAction("Practice", QuickActionType.Practice),
            QuickAction("Mocks", QuickActionType.Mocks),
            QuickAction("Written", QuickActionType.Written),
            QuickAction("Learn", QuickActionType.Syllabus),
        ),
        focus = FocusState(
            tag = "Paper II · Written",
            marksLabel = "5 marks",
            title = "Analog & digital communication",
            subtitle = "Paper II · Unit 5",
            progress = 0.58f,
            meta = "Model answer + marking guide",
            cta = "Read answer",
        ),
        articles = listOf(
            ArticlePreview(
                day = "23",
                month = "Mangsir",
                category = "Policy",
                title = "Spectrum, licensing and 5G: the terms every NTC aspirant should know",
            ),
            ArticlePreview(
                day = "22",
                month = "Mangsir",
                category = "NTC",
                title = "Quality-of-service rules, in plain language",
            ),
            ArticlePreview(
                day = "21",
                month = "Mangsir",
                category = "Security",
                title = "Cyber-security Bill: five provisions telecom engineers should track",
            ),
        ),
    )
}
