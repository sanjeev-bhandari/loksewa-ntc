package com.realsanjeev.loksewapath.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Layers
import androidx.compose.material.icons.outlined.LocalFireDepartment
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import androidx.compose.ui.unit.sp
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType
import com.realsanjeev.loksewapath.ui.theme.Manrope
import com.realsanjeev.loksewapath.ui.theme.Mukta

enum class QuickActionType {
    Practice,
    Mocks,
    Written,
    Syllabus,
}

fun quickActionIcon(type: QuickActionType): ImageVector = when (type) {
    QuickActionType.Practice -> Icons.Outlined.CenterFocusStrong
    QuickActionType.Mocks -> Icons.AutoMirrored.Outlined.Assignment
    QuickActionType.Written -> Icons.Outlined.Edit
    QuickActionType.Syllabus -> Icons.Outlined.Layers
}

@Composable
fun PaperTexture(modifier: Modifier = Modifier) {
    val colors = LokSewaTheme.colors
    Canvas(modifier.fillMaxSize()) {
        val step = 9.dp.toPx()
        val dotRadius = 0.55.dp.toPx()
        val dotColor = colors.ink.copy(alpha = 0.075f)
        var y = 0f
        while (y < size.height) {
            var x = 0f
            while (x < size.width) {
                drawCircle(color = dotColor, radius = dotRadius, center = Offset(x, y))
                x += step
            }
            y += step
        }
    }
}

@Composable
fun BrandMark(modifier: Modifier = Modifier, size: Dp = 34.dp) {
    val colors = LokSewaTheme.colors
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(10.dp))
            .background(colors.brand),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.size(size * 0.55f)) {
            val w = this.size.width
            val h = this.size.height
            val stroke = Stroke(
                width = 1.8.dp.toPx(),
                cap = StrokeCap.Round,
                join = StrokeJoin.Round,
            )
            val path = Path().apply {
                moveTo(w * 0.16f, h * 0.82f)
                lineTo(w * 0.38f, h * 0.82f)
                lineTo(w * 0.38f, h * 0.58f)
                lineTo(w * 0.64f, h * 0.58f)
                lineTo(w * 0.64f, h * 0.34f)
                lineTo(w * 0.86f, h * 0.34f)
            }
            drawPath(path = path, color = Color(0xFFFFF8EF), style = stroke)
            drawCircle(
                color = Color(0xFFFFF8EF),
                radius = 1.9.dp.toPx(),
                center = Offset(w * 0.86f, h * 0.18f),
            )
        }
    }
}

@Composable
fun LokSewaTag(
    text: String,
    modifier: Modifier = Modifier,
    background: Color = LokSewaTheme.colors.brandSoft,
    contentColor: Color = LokSewaTheme.colors.brandInk,
    icon: ImageVector? = null,
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(999.dp))
            .background(background)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        if (icon != null) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier.size(11.dp),
            )
        }
        Text(
            text = text,
            style = LokSewaType.eyebrow.copy(fontSize = 7.5.sp, letterSpacing = 0.1.em),
            color = contentColor,
            maxLines = 1,
        )
    }
}

@Composable
fun StreakPill(days: Int) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(999.dp))
            .background(colors.goldSoft)
            .padding(horizontal = 9.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Icon(
            imageVector = Icons.Outlined.LocalFireDepartment,
            contentDescription = null,
            tint = colors.goldInk,
            modifier = Modifier.size(12.dp),
        )
        Text(
            text = "$days-day streak",
            style = LokSewaType.meta.copy(fontSize = 8.5.sp, fontWeight = FontWeight.ExtraBold),
            color = colors.goldInk,
        )
    }
}

@Composable
fun SectionHeader(
    title: String,
    modifier: Modifier = Modifier,
    actionLabel: String? = null,
    onAction: (() -> Unit)? = null,
    trailing: String? = null,
) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 20.dp, bottom = 9.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
            color = colors.ink,
            modifier = Modifier.weight(1f),
        )
        if (trailing != null) {
            Text(
                text = trailing,
                style = LokSewaType.meta.copy(fontSize = 9.sp),
                color = colors.muted,
            )
        }
        if (actionLabel != null && onAction != null) {
            Spacer(Modifier.width(12.dp))
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(6.dp))
                    .clickable(onClick = onAction)
                    .padding(vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Text(
                    text = actionLabel,
                    style = LokSewaType.meta.copy(fontSize = 10.sp, fontWeight = FontWeight.ExtraBold),
                    color = colors.brand,
                )
                Icon(
                    imageVector = Icons.Outlined.ChevronRight,
                    contentDescription = null,
                    tint = colors.brand,
                    modifier = Modifier.size(13.dp),
                )
            }
        }
    }
}

@Composable
fun ThinProgressBar(
    progress: Float,
    modifier: Modifier = Modifier,
    color: Color = LokSewaTheme.colors.gold,
    track: Color = LokSewaTheme.colors.paper2,
    height: Dp = 5.dp,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(height)
            .clip(RoundedCornerShape(999.dp))
            .background(track),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth(progress.coerceIn(0f, 1f))
                .fillMaxHeight()
                .background(color),
        )
    }
}

@Composable
fun ProgressRing(
    progress: Float,
    modifier: Modifier = Modifier,
    size: Dp = 68.dp,
    strokeWidth: Dp = 4.dp,
    color: Color = LokSewaTheme.colors.gold,
    track: Color = LokSewaTheme.colors.heroInk.copy(alpha = 0.14f),
    label: String,
    caption: String,
) {
    Box(
        modifier = modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(Modifier.fillMaxSize()) {
            val stroke = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            drawArc(
                color = track,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                style = stroke,
            )
            drawArc(
                color = color,
                startAngle = -90f,
                sweepAngle = 360f * progress.coerceIn(0f, 1f),
                useCenter = false,
                style = stroke,
            )
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = label,
                style = com.realsanjeev.loksewapath.ui.theme.LokSewaType.score.copy(fontSize = 15.sp, lineHeight = 15.sp),
                color = Color(0xFFFCF7EC),
                fontWeight = FontWeight.SemiBold,
            )
            Text(
                text = caption.uppercase(),
                style = LokSewaType.eyebrow.copy(fontSize = 6.5.sp, letterSpacing = 0.08.em),
                color = Color(0xFFC4BEB2),
            )
        }
    }
}

@Composable
fun HeroSignalDecoration(modifier: Modifier = Modifier) {
    Canvas(modifier.fillMaxSize()) {
        val center = Offset(size.width * 0.92f, size.height * 0.08f)
        val dash = PathEffect.dashPathEffect(floatArrayOf(2.dp.toPx(), 7.dp.toPx()))
        val stroke = Stroke(width = 1.dp.toPx(), pathEffect = dash)
        listOf(36.dp, 64.dp, 92.dp).forEach { radius ->
            drawCircle(
                color = Color.White.copy(alpha = 0.14f),
                radius = radius.toPx(),
                center = center,
                style = stroke,
            )
        }
        drawCircle(color = Color(0xFFD8B16A), radius = 2.5.dp.toPx(), center = center)
        drawLine(
            color = Color.White.copy(alpha = 0.1f),
            start = center,
            end = Offset(center.x - 90.dp.toPx(), center.y + 110.dp.toPx()),
            strokeWidth = 1.dp.toPx(),
            pathEffect = dash,
        )
    }
}

@Composable
fun ArticleRow(
    day: String,
    month: String,
    category: String,
    title: String,
    onClick: () -> Unit,
) {
    val colors = LokSewaTheme.colors
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(11.dp),
    ) {
        Column(
            modifier = Modifier
                .size(42.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.paper2),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = day,
                style = MaterialTheme.typography.titleLarge.copy(fontFamily = com.realsanjeev.loksewapath.ui.theme.Fraunces, fontSize = 16.sp, lineHeight = 16.sp),
                color = colors.ink,
            )
            Text(
                text = month.uppercase(),
                style = LokSewaType.eyebrow.copy(fontSize = 6.5.sp, letterSpacing = 0.08.em),
                color = colors.muted,
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = category.uppercase(),
                style = LokSewaType.eyebrow.copy(fontSize = 7.5.sp),
                color = colors.brand,
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                color = colors.ink,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
        Icon(
            imageVector = Icons.Outlined.ChevronRight,
            contentDescription = null,
            tint = colors.muted,
            modifier = Modifier.size(16.dp),
        )
    }
}

@Composable
fun NepaliText(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        modifier = modifier,
        style = LokSewaType.nepali,
        color = LokSewaTheme.colors.muted,
    )
}
