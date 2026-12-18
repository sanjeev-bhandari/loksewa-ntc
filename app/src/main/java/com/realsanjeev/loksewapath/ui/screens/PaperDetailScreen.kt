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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.realsanjeev.loksewapath.data.LegacyPaper
import com.realsanjeev.loksewapath.data.LegacyPaperSection
import com.realsanjeev.loksewapath.data.LearnContent
import com.realsanjeev.loksewapath.data.LearnContentLoader
import com.realsanjeev.loksewapath.ui.components.LokSewaTag
import com.realsanjeev.loksewapath.ui.components.PaperTexture
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType

@Composable
fun PaperDetailScreen(
    paperId: String,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    val content = remember(context) { LearnContentLoader.load(context) }
    val paper = content.findPaperRecord(paperId)
    if (paper == null) {
        PaperNotFound(onBack)
    } else {
        PaperDetailContent(paper = paper, onBack = onBack)
    }
}

@Composable
private fun PaperDetailContent(
    paper: LegacyPaper,
    onBack: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    val uriHandler = LocalUriHandler.current
    val pattern = paper.sections.joinToString(" + ") { section ->
        if (section.type == "objective") {
            "${section.questionCount} MCQs"
        } else {
            "${section.questionCount} ${section.title.lowercase()}s"
        }
    }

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
                PaperBackHeader(paper, onBack)
            }
            item {
                Text(
                    text = paper.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = colors.ink,
                    modifier = Modifier.padding(top = 6.dp),
                )
                Text(
                    text = "${paper.yearBs} · ${paper.paper} · ${paper.durationMinutes} min · ${paper.totalMarks} marks",
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.muted,
                    modifier = Modifier.padding(top = 6.dp),
                )
                Row(
                    modifier = Modifier.padding(top = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    LokSewaTag(
                        text = "Legacy paper",
                        background = colors.goldSoft,
                        contentColor = colors.goldInk,
                    )
                    LokSewaTag(
                        text = paper.patternVersion,
                        background = colors.blueSoft,
                        contentColor = colors.blue,
                    )
                    LokSewaTag(
                        text = "Ready for transcription",
                        background = colors.greenSoft,
                        contentColor = colors.green,
                    )
                }
            }
            item {
                LegacyWarning(paper, pattern)
            }
            item {
                Text(
                    text = "Sections",
                    style = MaterialTheme.typography.titleMedium,
                    color = colors.ink,
                    modifier = Modifier.padding(top = 20.dp, bottom = 9.dp),
                )
            }
            items(
                items = paper.sections,
                key = { "${paper.id}:${it.id}" },
            ) { section ->
                PaperSectionCard(section)
            }
            item {
                PaperSourceCard(
                    paper = paper,
                    onOpenSource = {
                        if (paper.sourceUrl.isNotBlank()) {
                            uriHandler.openUri(paper.sourceUrl)
                        }
                    },
                )
            }
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = "Old pattern · use for subject practice only",
                        style = LokSewaType.meta.copy(fontSize = 9.sp),
                        color = colors.muted,
                    )
                    Text(
                        text = "Question text and answers have not been transcribed yet.",
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.muted,
                        modifier = Modifier.padding(top = 3.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun PaperBackHeader(paper: LegacyPaper, onBack: () -> Unit) {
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
                text = "PAST PAPERS · ${paper.yearBs}",
                style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
                color = colors.brand,
            )
            Text(
                text = "Legacy paper",
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun LegacyWarning(paper: LegacyPaper, pattern: String) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 16.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(colors.goldSoft.copy(alpha = 0.55f))
            .border(1.dp, colors.gold.copy(alpha = 0.35f), RoundedCornerShape(18.dp))
            .padding(14.dp),
    ) {
        Text(
            text = "OLD PATTERN",
            style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
            color = colors.goldInk,
        )
        Text(
            text = pattern,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 5.dp),
        )
        Text(
            text = "Current Paper II is fully written: 4 short answers + 8 long answers, with no MCQs. Use this paper for subject practice, not current-pattern mocks.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.ink2,
            modifier = Modifier.padding(top = 6.dp),
        )
    }
}

@Composable
private fun PaperSectionCard(section: LegacyPaperSection) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 8.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(16.dp))
            .padding(13.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(CircleShape)
                .background(colors.brandSoft),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = section.id,
                style = MaterialTheme.typography.titleSmall,
                color = colors.brand,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = section.title,
                style = MaterialTheme.typography.titleSmall.copy(fontSize = 12.sp),
                color = colors.ink,
            )
            Text(
                text = buildString {
                    append("${section.questionCount} questions")
                    section.marksEach?.let {
                        append(" · $it mark")
                        if (it != 1) append("s")
                        append(" each")
                    }
                    append(" · ${section.questionRefs.size} transcribed")
                },
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
    }
}

@Composable
private fun PaperSourceCard(
    paper: LegacyPaper,
    onOpenSource: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 12.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(18.dp))
            .padding(14.dp),
    ) {
        Text(
            text = "SOURCE SCAN",
            style = LokSewaType.eyebrow.copy(fontSize = 8.sp),
            color = colors.muted,
        )
        Text(
            text = paper.source,
            style = MaterialTheme.typography.bodySmall,
            color = colors.ink2,
            modifier = Modifier.padding(top = 5.dp),
        )
        Text(
            text = "Third-party archive. The scan has questions but no official answer key.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 4.dp),
        )
        if (paper.sourceUrl.isNotBlank()) {
            OutlinedButton(
                onClick = onOpenSource,
                shape = RoundedCornerShape(10.dp),
                contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
                modifier = Modifier.padding(top = 10.dp),
            ) {
                Text(
                    text = "Open source scan",
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
                )
            }
        }
    }
}

@Composable
private fun PaperNotFound(onBack: () -> Unit) {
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
                text = "Paper not found",
                style = MaterialTheme.typography.headlineMedium,
                color = colors.ink,
            )
            Text(
                text = "This past paper is not part of the bundled content.",
                style = MaterialTheme.typography.bodyMedium,
                color = colors.muted,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}
