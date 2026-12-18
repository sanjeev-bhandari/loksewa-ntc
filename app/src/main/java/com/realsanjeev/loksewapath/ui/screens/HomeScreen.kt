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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowForward
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.NotificationsNone
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.SignalCellularAlt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.realsanjeev.loksewapath.data.ArticlePreview
import com.realsanjeev.loksewapath.data.DemoContent
import com.realsanjeev.loksewapath.data.FocusState
import com.realsanjeev.loksewapath.data.HeroState
import com.realsanjeev.loksewapath.data.HomeUiState
import com.realsanjeev.loksewapath.data.QuickAction
import com.realsanjeev.loksewapath.ui.HomeViewModel
import com.realsanjeev.loksewapath.ui.components.ArticleRow
import com.realsanjeev.loksewapath.ui.components.BrandMark
import com.realsanjeev.loksewapath.ui.components.HeroSignalDecoration
import com.realsanjeev.loksewapath.ui.components.LokSewaTag
import com.realsanjeev.loksewapath.ui.components.PaperTexture
import com.realsanjeev.loksewapath.ui.components.ProgressRing
import com.realsanjeev.loksewapath.ui.components.QuickActionType
import com.realsanjeev.loksewapath.ui.components.SectionHeader
import com.realsanjeev.loksewapath.ui.components.StreakPill
import com.realsanjeev.loksewapath.ui.components.ThinProgressBar
import com.realsanjeev.loksewapath.ui.components.quickActionIcon
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType

@Composable
fun HomeRoute(
    onNavigate: (String) -> Unit,
    onMessage: (String) -> Unit,
    onOpenFocus: () -> Unit,
    viewModel: HomeViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsState()
    HomeScreen(
        state = state,
        onNavigate = onNavigate,
        onMessage = onMessage,
        onOpenFocus = onOpenFocus,
    )
}

@Composable
fun HomeScreen(
    state: HomeUiState,
    onNavigate: (String) -> Unit,
    onMessage: (String) -> Unit,
    onOpenFocus: () -> Unit,
) {
    val colors = LokSewaTheme.colors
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
                HomeHeader(
                    onBell = { onMessage("No new notifications in this build.") },
                )
            }
            item {
                Greeting(
                    dateLabel = state.dateLabel,
                    learnerName = state.learnerName,
                    streakDays = state.streakDays,
                )
            }
            item {
                HeroCard(
                    hero = state.hero,
                    onResume = { onNavigate("practice") },
                )
            }
            item {
                QuickActions(
                    actions = state.quickActions,
                    onAction = { type ->
                        when (type) {
                            QuickActionType.Practice -> onNavigate("practice")
                            QuickActionType.Mocks -> onNavigate("mocks")
                            QuickActionType.Syllabus -> onNavigate("learn")
                            QuickActionType.Written -> onOpenFocus()
                        }
                    },
                )
            }
            item {
                SectionHeader(title = "Today's focus", trailing = "18 min")
            }
            item {
                FocusCard(
                    focus = state.focus,
                    onOpen = onOpenFocus,
                )
            }
            item {
                SectionHeader(
                    title = "Telecom & tech briefing",
                    actionLabel = "See all",
                    onAction = { onMessage("The current-affairs screen is the next Compose slice.") },
                )
            }
            items(state.articles.size) { index ->
                val article = state.articles[index]
                ArticleRow(
                    day = article.day,
                    month = article.month,
                    category = article.category,
                    title = article.title,
                    onClick = { onMessage("Article reader is next.") },
                )
                if (index < state.articles.lastIndex) {
                    HorizontalDivider(color = colors.lineSoft, thickness = 0.7.dp)
                }
            }
        }
    }
}

@Composable
private fun HomeHeader(onBell: () -> Unit) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 18.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        BrandMark(size = 34.dp)
        Spacer(Modifier.width(9.dp))
        Column {
            Text(
                text = "LokSewa Path",
                style = MaterialTheme.typography.titleMedium.copy(
                    fontFamily = com.realsanjeev.loksewapath.ui.theme.Fraunces,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 14.sp,
                    lineHeight = 15.sp,
                ),
                color = colors.ink,
            )
            Text(
                text = "NTC LEVEL 7",
                style = LokSewaType.eyebrow.copy(fontSize = 7.5.sp, letterSpacing = 0.13.em),
                color = colors.brand,
                modifier = Modifier.padding(top = 2.dp),
            )
        }
        Spacer(Modifier.weight(1f))
        Box(
            modifier = Modifier
                .size(44.dp)
                .clip(CircleShape)
                .background(colors.surface)
                .border(1.dp, colors.line, CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            IconButton(onClick = onBell, modifier = Modifier.size(44.dp)) {
                Icon(
                    imageVector = Icons.Outlined.NotificationsNone,
                    contentDescription = "Notifications",
                    tint = colors.ink,
                    modifier = Modifier.size(19.dp),
                )
            }
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 9.dp, end = 10.dp)
                    .size(5.dp)
                    .clip(CircleShape)
                    .background(colors.brand),
            )
        }
    }
}

@Composable
private fun Greeting(dateLabel: String, learnerName: String, streakDays: Int) {
    val colors = LokSewaTheme.colors
    Column(modifier = Modifier.padding(bottom = 15.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = dateLabel.uppercase(),
                style = LokSewaType.eyebrow.copy(fontSize = 8.5.sp),
                color = colors.muted,
                modifier = Modifier.weight(1f),
            )
            StreakPill(streakDays)
        }
        Text(
            text = "Namaste, $learnerName.",
            style = MaterialTheme.typography.displayMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 6.dp),
        )
        Text(
            text = "Two papers. One clear plan for today.",
            style = MaterialTheme.typography.bodySmall,
            color = colors.muted,
            modifier = Modifier.padding(top = 5.dp),
        )
    }
}

@Composable
private fun HeroCard(hero: HeroState, onResume: () -> Unit) {
    val colors = LokSewaTheme.colors
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(colors.hero, colors.hero2)))
            .padding(16.dp),
    ) {
        HeroSignalDecoration(Modifier.matchParentSize())
        Column(modifier = Modifier.fillMaxWidth()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                LokSewaTag(
                    text = hero.trackLabel,
                    background = Color.White.copy(alpha = 0.08f),
                    contentColor = Color(0xFFE9DFCF),
                    icon = Icons.Outlined.SignalCellularAlt,
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = hero.cycle,
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontFamily = com.realsanjeev.loksewapath.ui.theme.Fraunces,
                        fontWeight = FontWeight.Medium,
                        fontSize = 12.sp,
                    ),
                    color = colors.heroMuted,
                )
            }
            Text(
                text = hero.title,
                style = LokSewaType.heroTitle,
                color = colors.heroInk,
                modifier = Modifier.padding(top = 11.dp),
            )
            Text(
                text = hero.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = colors.heroMuted,
                modifier = Modifier.padding(top = 3.dp),
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 14.dp, bottom = 12.dp),
                verticalAlignment = Alignment.Bottom,
            ) {
                Row(verticalAlignment = Alignment.Bottom) {
                    Text(
                        text = hero.daysToTarget.toString(),
                        style = LokSewaType.countdown,
                        color = colors.heroInk,
                    )
                    Column(modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)) {
                        Text(
                            text = "days",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.5.sp),
                            color = colors.heroMuted,
                        )
                        Text(
                            text = "to target",
                            style = MaterialTheme.typography.bodySmall.copy(fontSize = 9.5.sp),
                            color = colors.heroMuted,
                        )
                    }
                }
                Spacer(Modifier.weight(1f))
                ProgressRing(
                    progress = hero.syllabusProgress,
                    color = colors.gold,
                    track = colors.heroInk.copy(alpha = 0.14f),
                    label = "${(hero.syllabusProgress * 100).toInt()}%",
                    caption = "Syllabus",
                )
            }
            Button(
                onClick = onResume,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(44.dp),
                shape = RoundedCornerShape(11.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFF4ECDD),
                    contentColor = Color(0xFF18212B),
                ),
                contentPadding = PaddingValues(horizontal = 13.dp),
            ) {
                Text(
                    text = "Resume today's study",
                    style = MaterialTheme.typography.labelLarge.copy(fontSize = 11.5.sp),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start,
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Outlined.ArrowForward,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
private fun QuickActions(actions: List<QuickAction>, onAction: (QuickActionType) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 9.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        actions.forEach { action ->
            QuickActionItem(
                action = action,
                modifier = Modifier.weight(1f),
                onClick = { onAction(action.type) },
            )
        }
    }
}

@Composable
private fun QuickActionItem(
    action: QuickAction,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    val (background, content) = when (action.type) {
        QuickActionType.Practice -> colors.brandSoft to colors.brand
        QuickActionType.Mocks -> colors.goldSoft to colors.goldInk
        QuickActionType.Written -> colors.blueSoft to colors.blue
        QuickActionType.Syllabus -> colors.greenSoft to colors.green
    }
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(15.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(15.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(33.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(background),
            contentAlignment = Alignment.Center,
        ) {
            Icon(
                imageVector = quickActionIcon(action.type),
                contentDescription = null,
                tint = content,
                modifier = Modifier.size(17.dp),
            )
        }
        Text(
            text = action.label,
            style = MaterialTheme.typography.labelMedium.copy(fontSize = 9.5.sp),
            color = colors.ink,
            modifier = Modifier.padding(top = 7.dp),
            maxLines = 1,
        )
    }
}

@Composable
private fun FocusCard(focus: FocusState, onOpen: () -> Unit) {
    val colors = LokSewaTheme.colors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(colors.surface)
            .border(1.dp, colors.line, RoundedCornerShape(18.dp))
            .padding(13.dp),
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            LokSewaTag(
                text = focus.tag,
                background = colors.goldSoft,
                contentColor = colors.goldInk,
            )
            Spacer(Modifier.weight(1f))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Icon(
                    imageVector = Icons.Outlined.Edit,
                    contentDescription = null,
                    tint = colors.muted,
                    modifier = Modifier.size(12.dp),
                )
                Text(
                    text = focus.marksLabel,
                    style = LokSewaType.meta.copy(fontSize = 9.sp),
                    color = colors.muted,
                )
            }
        }
        Text(
            text = focus.title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.padding(top = 9.dp),
        )
        Text(
            text = focus.subtitle,
            style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp),
            color = colors.muted,
            modifier = Modifier.padding(top = 2.dp),
        )
        ThinProgressBar(
            progress = focus.progress,
            modifier = Modifier.padding(top = 11.dp),
            color = colors.gold,
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 9.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = focus.meta,
                style = LokSewaType.meta.copy(fontSize = 9.5.sp),
                color = colors.muted,
                modifier = Modifier.weight(1f),
            )
            Button(
                onClick = onOpen,
                modifier = Modifier.height(40.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = colors.brand,
                    contentColor = Color(0xFFFFFAF2),
                ),
                contentPadding = PaddingValues(horizontal = 13.dp),
            ) {
                Text(
                    text = focus.cta,
                    style = MaterialTheme.typography.labelMedium.copy(fontSize = 10.sp),
                )
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 390, heightDp = 844)
@Composable
private fun HomeScreenPreview() {
    LokSewaTheme {
        HomeScreen(
            state = DemoContent.home,
            onNavigate = {},
            onMessage = {},
            onOpenFocus = {},
        )
    }
}
