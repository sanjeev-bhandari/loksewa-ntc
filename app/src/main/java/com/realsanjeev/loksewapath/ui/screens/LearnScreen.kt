package com.realsanjeev.loksewapath.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.realsanjeev.loksewapath.data.LearnContent
import com.realsanjeev.loksewapath.data.LearnContentLoader
import com.realsanjeev.loksewapath.data.LearnPaper
import com.realsanjeev.loksewapath.data.LearnSection
import com.realsanjeev.loksewapath.data.LearnUnit
import com.realsanjeev.loksewapath.data.LegacyPaper
import com.realsanjeev.loksewapath.ui.components.BrandMark
import com.realsanjeev.loksewapath.ui.components.LokSewaTag
import com.realsanjeev.loksewapath.ui.components.PaperTexture
import com.realsanjeev.loksewapath.ui.components.SectionHeader
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType

@Composable
fun LearnRoute(
    onOpenUnit: (paperId: String, unitId: String) -> Unit,
    onOpenPaper: (paperId: String) -> Unit,
) {
    val context = LocalContext.current
    val content = remember(context) { LearnContentLoader.load(context) }
    LearnScreen(
        content = content,
        onOpenUnit = onOpenUnit,
        onOpenPaper = onOpenPaper,
    )
}

@Composable
fun LearnScreen(
    content: LearnContent,
    onOpenUnit: (paperId: String, unitId: String) -> Unit,
    onOpenPaper: (paperId: String) -> Unit,
) {
    val colors = LokSewaTheme.colors
    val defaultPaperId = content.syllabus.papers.lastOrNull()?.id ?: "paper-2"
    var selectedPaperId by rememberSaveable { mutableStateOf(defaultPaperId) }
    val selectedPaper = content.syllabus.findPaper(selectedPaperId)
        ?: content.syllabus.papers.lastOrNull()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colors.paper),
    ) {
        PaperTexture()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 26.dp),
        ) {
            item {
                LearnHeader()
            }
            item {
                TrackCard(content)
            }
            item {
                PaperPicker(
                    content = content,
                    selectedPaperId = selectedPaper?.id,
                    onSelect = { selectedPaperId = it },
                )
            }
            if (selectedPaper == null) {
                item {
                    Text(
                        text = "No papers were found in the bundled syllabus.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.muted,
                        modifier = Modifier.padding(top = 20.dp),
                    )
                }
            } else {
                item {
                    Text(
                        text = paperSummary(selectedPaper),
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.muted,
                        modifier = Modifier.padding(top = 12.dp, bottom = 2.dp),
                    )
                }
                selectedPaper.sections.forEach { section ->
                    item(key = "section-${selectedPaper.id}-${section.id}") {
                        LearnSectionHeader(section)
                    }
                    items(
                        items = section.units,
                        key = { "${selectedPaper.id}:${section.id}:${it.id}" },
                    ) { unit ->
                        UnitCard(
                            unit = unit,
                            hasModelAnswer = content.hasQuestions(selectedPaper.id, unit.id),
                            onClick = { onOpenUnit(selectedPaper.id, unit.id) },
                        )
                    }
                }
            }
            if (content.papers.isNotEmpty()) {
                item {
                    SectionHeader(
                        title = "Past papers",
                        trailing = "Legacy",
                        modifier = Modifier.padding(top = 8.dp),
                    )
                }
                items(
                    items = content.papers,
                    key = { it.id },
                ) { paper ->
                    LegacyPaperCard(
                        paper = paper,
                        onClick = { onOpenPaper(paper.id) },
                    )
                }
            }
            item {
                LearnFooter(content)
            }
        }
    }
}

@Composable
private fun LearnHeader() {
    val colors = LokSewaTheme.colors
    Column(modifier = Modifier.padding(bottom = 15.dp)) {
        Text(
            text = "LEARN",
            style = LokSewaType.eyebrow,
            color = colors.muted,
        )
        Text(
            text = "Study unit by unit.",
            style = MaterialTheme.typography.headlineMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 6.dp),
        )
        Text(
            text = "The official NTC Level 7 syllabus, arranged for focused study. Each unit opens its topics, questions and model answers.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 6.dp),
        )
    }
}

@Composable
private fun TrackCard(content: LearnContent) {
    val colors = LokSewaTheme.colors
    val syllabus = content.syllabus
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(18.dp))
            .padding(13.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            BrandMark(size = 34.dp)
            Spacer(Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Active track",
                    style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
                    color = colors.brand,
                )
                Text(
                    text = syllabus.exam,
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.ink,
                    modifier = Modifier.padding(top = 2.dp),
                )
            }
        }
        Text(
            text = syllabus.post,
            style = MaterialTheme.typography.bodySmall,
            color = colors.ink2,
            modifier = Modifier.padding(top = 10.dp),
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = "Official syllabus · approved ${syllabus.approvedDate}",
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
                modifier = Modifier.weight(1f),
            )
            LokSewaTag(
                text = "${syllabus.papers.sumOf { paper -> paper.sections.sumOf { it.units.size } }} units",
                background = colors.brandSoft,
                contentColor = colors.brandInk,
            )
        }
    }
}

@Composable
private fun PaperPicker(
    content: LearnContent,
    selectedPaperId: String?,
    onSelect: (String) -> Unit,
) {
    val colors = LokSewaTheme.colors
    Column(modifier = Modifier.padding(top = 16.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(15.dp))
                .background(colors.surface)
                .border(1.dp, colors.line, RoundedCornerShape(15.dp))
                .padding(4.dp),
            horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            content.syllabus.papers.forEach { paper ->
                val selected = paper.id == selectedPaperId
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(11.dp))
                        .background(if (selected) colors.brand else Color.Transparent)
                        .clickable { onSelect(paper.id) }
                        .padding(vertical = 9.dp, horizontal = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = paperShortLabel(paper),
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = if (selected) Color(0xFFFFFAF2) else colors.ink,
                    )
                    Text(
                        text = "${paper.sections.sumOf { it.units.size }} units",
                        style = LokSewaType.eyebrow.copy(fontSize = 7.5.sp),
                        color = if (selected) Color(0xFFFBE5E6) else colors.muted,
                        modifier = Modifier.padding(top = 3.dp),
                    )
                }
            }
        }
        val selected = content.syllabus.findPaper(selectedPaperId ?: "")
        if (selected != null) {
            Text(
                text = selected.title,
                style = MaterialTheme.typography.bodySmall,
                color = colors.ink2,
                modifier = Modifier.padding(top = 9.dp, start = 2.dp),
            )
        }
    }
}

@Composable
private fun LearnSectionHeader(section: LearnSection) {
    val colors = LokSewaTheme.colors
    val kind = when (section.type) {
        "objective" -> "Objective"
        "subjective" -> "Written"
        else -> "Technical"
    }
    Column(modifier = Modifier.padding(top = 22.dp, bottom = 9.dp)) {
        Text(
            text = "SECTION ${section.id} · ${kind.uppercase()}",
            style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
            color = colors.brand,
        )
        Text(
            text = section.title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 4.dp),
        )
        Text(
            text = "${section.units.size} units",
            style = LokSewaType.meta.copy(fontSize = 9.sp),
            color = colors.muted,
            modifier = Modifier.padding(top = 3.dp),
        )
    }
}

@Composable
private fun UnitCard(
    unit: LearnUnit,
    hasModelAnswer: Boolean,
    onClick: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    val meta = buildList {
        add("${unit.topics.size} topics")
        unit.marks?.let { add("$it marks") }
        unit.mcqs?.let { add("$it MCQs") }
    }.joinToString(" · ")
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clip(RoundedCornerShape(17.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(17.dp))
            .clickable(onClick = onClick)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(colors.brandSoft),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = unit.id,
                style = MaterialTheme.typography.titleMedium.copy(fontSize = 15.sp),
                color = colors.brand,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = unit.title,
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
                color = colors.ink,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = meta,
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
                modifier = Modifier.padding(top = 3.dp),
            )
            if (hasModelAnswer) {
                LokSewaTag(
                    text = "Model question + answer",
                    background = colors.greenSoft,
                    contentColor = colors.green,
                    icon = Icons.Outlined.Edit,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
        }
        Icon(
            imageVector = Icons.Outlined.ChevronRight,
            contentDescription = null,
            tint = colors.muted,
            modifier = Modifier.size(18.dp),
        )
    }
}

@Composable
private fun LegacyPaperCard(
    paper: LegacyPaper,
    onClick: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    val questionCount = paper.sections.sumOf { it.questionCount }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clip(RoundedCornerShape(17.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(17.dp))
            .clickable(onClick = onClick)
            .padding(13.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${paper.yearBs} · ${paper.paper}",
                    style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
                    color = colors.brand,
                )
                Text(
                    text = paper.title,
                    style = MaterialTheme.typography.titleSmall.copy(fontSize = 13.sp, lineHeight = 18.sp),
                    color = colors.ink,
                    modifier = Modifier.padding(top = 4.dp),
                )
                Text(
                    text = "$questionCount questions · ${paper.sections.size} sections · ${paper.durationMinutes} min",
                    style = LokSewaType.meta.copy(fontSize = 9.sp),
                    color = colors.muted,
                    modifier = Modifier.padding(top = 3.dp),
                )
            }
            Icon(
                imageVector = Icons.Outlined.ChevronRight,
                contentDescription = null,
                tint = colors.muted,
                modifier = Modifier.size(18.dp),
            )
        }
        Row(
            modifier = Modifier.padding(top = 9.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            LokSewaTag(
                text = "Old pattern",
                background = colors.goldSoft,
                contentColor = colors.goldInk,
            )
            LokSewaTag(
                text = "Ready for transcription",
                background = colors.blueSoft,
                contentColor = colors.blue,
            )
        }
    }
}

@Composable
private fun LearnFooter(content: LearnContent) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Official ${content.syllabus.exam} syllabus",
            style = LokSewaType.meta.copy(fontSize = 9.sp),
            color = colors.muted,
        )
        Text(
            text = "Questions and model answers are being added unit by unit.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 3.dp),
        )
    }
}

private fun paperShortLabel(paper: LearnPaper): String = when (paper.id) {
    "paper-1" -> "Paper I"
    "paper-2" -> "Paper II"
    else -> paper.id
}

private fun paperSummary(paper: LearnPaper): String = when (paper.id) {
    "paper-1" -> "Paper I · 50 MCQ + 6 short + 2 long answers · 2h 15m · pass 40"
    "paper-2" -> "Paper II · fully written · 4 short + 8 long answers · 3h · pass 40"
    else -> "${paper.title} · ${paper.marks} marks · ${paper.duration}"
}
