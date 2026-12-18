package com.realsanjeev.loksewapath.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.realsanjeev.loksewapath.data.LearnContent
import com.realsanjeev.loksewapath.data.LearnContentLoader
import com.realsanjeev.loksewapath.data.QuestionContent
import com.realsanjeev.loksewapath.data.UnitLocation
import com.realsanjeev.loksewapath.ui.components.LokSewaTag
import com.realsanjeev.loksewapath.ui.components.PaperTexture
import com.realsanjeev.loksewapath.ui.components.SectionHeader
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType

@Composable
fun UnitDetailScreen(
    paperId: String,
    unitId: String,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val content = remember(context) { LearnContentLoader.load(context) }
    val location = content.syllabus.findUnit(paperId, unitId)
    if (location == null) {
        UnitNotFound(onBack)
    } else {
        UnitDetailContent(
            content = content,
            location = location,
            onBack = onBack,
        )
    }
}

@Composable
private fun UnitDetailContent(
    content: LearnContent,
    location: UnitLocation,
    onBack: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    val answers = content.questionsFor(location.paper.id, location.unit.id)
    var showAnswers by rememberSaveable { mutableStateOf(true) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.paper),
    ) {
        PaperTexture()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 6.dp, bottom = 28.dp),
        ) {
            item {
                UnitBackHeader(location, onBack)
            }
            item {
                UnitHero(location)
            }
            item {
                SectionHeader(
                    title = "Topics",
                    trailing = "${location.unit.topics.size}",
                    modifier = Modifier.padding(bottom = 0.dp),
                )
            }
            item {
                TopicsCard(location)
            }
            item {
                Spacer(Modifier.size(20.dp))
                SectionHeader(
                    title = "Question & model answer",
                    trailing = when {
                        answers.isEmpty() -> "Coming"
                        answers.size == 1 -> "1 sample"
                        else -> "${answers.size} samples"
                    },
                )
            }
            if (answers.isEmpty()) {
                item {
                    EmptyQuestionCard(location)
                }
            } else {
                item {
                    AnswersHeader(
                        count = answers.size,
                        visible = showAnswers,
                        onToggle = { showAnswers = !showAnswers },
                    )
                }
                if (showAnswers) {
                    item {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            answers.forEach { answer ->
                                ModelAnswerCard(answer)
                            }
                        }
                    }
                }
            }
            item {
                UnitFooter(content)
            }
        }
    }
}

@Composable
private fun UnitBackHeader(location: UnitLocation, onBack: () -> Unit) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        IconButton(onClick = onBack) {
            Icon(
                imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                contentDescription = "Back to Learn",
                tint = colors.ink,
            )
        }
        Column(modifier = Modifier.padding(start = 2.dp)) {
            Text(
                text = "${unitPaperShortLabel(location.paper)} · UNIT ${location.unit.id}",
                style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
                color = colors.brand,
            )
            Text(
                text = "Learning unit",
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun UnitHero(location: UnitLocation) {
    val colors = LokSewaTheme.colors
    val unit = location.unit
    val section = location.section
    Column(modifier = Modifier.padding(bottom = 6.dp)) {
        Text(
            text = "${location.paper.title} · ${section.title}",
            style = LokSewaType.meta.copy(fontSize = 9.sp),
            color = colors.muted,
        )
        Text(
            text = unit.title,
            style = MaterialTheme.typography.headlineMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 6.dp),
        )
        Text(
            text = "${unit.topics.size} topics · Section ${section.id}",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 6.dp),
        )
        Row(
            modifier = Modifier.padding(top = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            LokSewaTag(text = "NTC Level 7")
            unit.marks?.let { marks ->
                LokSewaTag(
                    text = "$marks marks",
                    background = colors.goldSoft,
                    contentColor = colors.goldInk,
                )
            }
            if (section.type == "objective") {
                LokSewaTag(
                    text = "Objective",
                    background = colors.blueSoft,
                    contentColor = colors.blue,
                )
            } else if (section.type == "subjective") {
                LokSewaTag(
                    text = "Written",
                    background = colors.greenSoft,
                    contentColor = colors.green,
                )
            }
        }
    }
}

@Composable
private fun TopicsCard(location: UnitLocation) {
    val colors = LokSewaTheme.colors
    val topics = location.unit.topics
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(18.dp))
            .padding(horizontal = 13.dp, vertical = 3.dp),
    ) {
        topics.forEachIndexed { index, topic ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 10.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(22.dp)
                        .clip(CircleShape)
                        .background(colors.paper2),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "${index + 1}",
                        style = LokSewaType.meta.copy(fontSize = 9.sp),
                        color = colors.ink2,
                    )
                }
                Text(
                    text = topic,
                    style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                    color = colors.ink,
                    modifier = Modifier.weight(1f),
                )
            }
            if (index < topics.lastIndex) {
                HorizontalDivider(color = colors.lineSoft, thickness = 0.7.dp)
            }
        }
    }
}

@Composable
private fun AnswersHeader(count: Int, visible: Boolean, onToggle: () -> Unit) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = if (count == 1) "1 worked answer" else "$count worked answers",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.weight(1f),
        )
        OutlinedButton(
            onClick = onToggle,
            shape = RoundedCornerShape(10.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
        ) {
            Text(
                text = if (visible) "Hide answers" else "Show answers",
                style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
            )
        }
    }
}

@Composable
private fun ModelAnswerCard(answer: QuestionContent) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(20.dp))
            .padding(14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            LokSewaTag(text = "Paper II · Written")
            LokSewaTag(
                text = "${answer.marks} marks",
                background = colors.goldSoft,
                contentColor = colors.goldInk,
            )
            if (answer.reviewStatus.startsWith("Prototype", ignoreCase = true)) {
                LokSewaTag(
                    text = "Sample",
                    background = colors.blueSoft,
                    contentColor = colors.blue,
                )
            }
        }
        Text(
            text = answer.prompt,
            style = LokSewaType.prompt.copy(fontSize = 20.sp, lineHeight = 25.sp),
            color = colors.ink,
            modifier = Modifier.padding(top = 12.dp),
        )
        HorizontalDivider(
            color = colors.lineSoft,
            thickness = 0.7.dp,
            modifier = Modifier.padding(top = 14.dp, bottom = 12.dp),
        )
        Text(
            text = "MODEL ANSWER",
            style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
            color = colors.green,
        )
        answer.points.forEachIndexed { index, point ->
            Row(
                modifier = Modifier.padding(top = 9.dp),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.spacedBy(9.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(21.dp)
                        .clip(CircleShape)
                        .background(colors.greenSoft),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "${index + 1}",
                        style = LokSewaType.meta.copy(fontSize = 9.sp),
                        color = colors.green,
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = point.heading,
                        style = MaterialTheme.typography.titleSmall.copy(fontSize = 11.5.sp),
                        color = colors.ink,
                    )
                    Text(
                        text = point.text,
                        style = MaterialTheme.typography.bodySmall.copy(lineHeight = 18.sp),
                        color = colors.ink2,
                        modifier = Modifier.padding(top = 2.dp),
                    )
                }
            }
        }
        if (answer.rubric.isNotEmpty()) {
            HorizontalDivider(
                color = colors.lineSoft,
                thickness = 0.7.dp,
                modifier = Modifier.padding(top = 14.dp, bottom = 11.dp),
            )
            Text(
                text = "MARKING GUIDE",
                style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
                color = colors.goldInk,
            )
            answer.rubric.forEach { criterion ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = criterion.label,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.ink,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "${criterion.max} mark${if (criterion.max == 1) "" else "s"}",
                        style = LokSewaType.meta.copy(fontSize = 9.sp),
                        color = colors.muted,
                    )
                }
            }
        }
        if (answer.markingNotes.isNotBlank()) {
            Text(
                text = answer.markingNotes,
                style = MaterialTheme.typography.bodySmall,
                color = colors.muted,
                modifier = Modifier.padding(top = 11.dp),
            )
        }
        if (answer.reviewStatus.isNotBlank()) {
            Text(
                text = answer.reviewStatus,
                style = LokSewaType.meta.copy(fontSize = 8.5.sp),
                color = colors.muted,
                modifier = Modifier.padding(top = 10.dp),
            )
        }
    }
}

@Composable
private fun EmptyQuestionCard(location: UnitLocation) {
    val colors = LokSewaTheme.colors
    val objective = location.section.type == "objective"
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(18.dp))
            .padding(15.dp),
    ) {
        LokSewaTag(
            text = "Being prepared",
            background = colors.goldSoft,
            contentColor = colors.goldInk,
        )
        Text(
            text = if (objective) {
                "MCQ practice for this unit is being prepared."
            } else {
                "Questions and model answers for this unit are being prepared."
            },
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 10.dp),
        )
        Text(
            text = "The topics above are ready to study. Reviewed questions and worked answers will be added unit by unit.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 5.dp),
        )
    }
}

@Composable
private fun UnitFooter(content: LearnContent) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Official ${content.syllabus.exam} syllabus · approved ${content.syllabus.approvedDate}",
            style = LokSewaType.meta.copy(fontSize = 9.sp),
            color = colors.muted,
        )
        Text(
            text = "Model answers are for learning. They are not an official NTC answer key.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 3.dp),
        )
    }
}

@Composable
private fun UnitNotFound(onBack: () -> Unit) {
    val colors = LokSewaTheme.colors
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.paper),
    ) {
        PaperTexture()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp),
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back to Learn",
                        tint = colors.ink,
                    )
                }
            }
            Spacer(Modifier.size(12.dp))
            Text(
                text = "Unit not found",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink,
            )
            Text(
                text = "This unit is not part of the bundled syllabus.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}

private fun unitPaperShortLabel(paper: com.realsanjeev.loksewapath.data.LearnPaper): String = when (paper.id) {
    "paper-1" -> "Paper I"
    "paper-2" -> "Paper II"
    else -> paper.id
}
