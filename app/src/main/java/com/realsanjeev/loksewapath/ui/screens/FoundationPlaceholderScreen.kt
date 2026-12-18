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
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Construction
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.realsanjeev.loksewapath.data.DemoContent
import com.realsanjeev.loksewapath.ui.components.LokSewaTag
import com.realsanjeev.loksewapath.ui.components.PaperTexture
import com.realsanjeev.loksewapath.ui.components.SectionHeader
import com.realsanjeev.loksewapath.ui.theme.LokSewaTheme
import com.realsanjeev.loksewapath.ui.theme.LokSewaType

@Composable
fun FoundationPlaceholderScreen(
    eyebrow: String,
    title: String,
    description: String,
    nextLabel: String,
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
            contentPadding = PaddingValues(18.dp),
        ) {
            item {
                Text(
                    text = eyebrow.uppercase(),
                    style = LokSewaType.eyebrow,
                    color = colors.muted,
                )
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = colors.ink,
                    modifier = Modifier.padding(top = 7.dp),
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.muted,
                    modifier = Modifier.padding(top = 6.dp),
                )
            }
            item {
                Column(
                    modifier = Modifier
                        .padding(top = 20.dp)
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp))
                        .background(colors.surface)
                        .border(1.dp, colors.line, RoundedCornerShape(20.dp))
                        .padding(16.dp),
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(RoundedCornerShape(11.dp))
                                .background(colors.brandSoft),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Construction,
                                contentDescription = null,
                                tint = colors.brand,
                                modifier = Modifier.size(19.dp),
                            )
                        }
                        Column(modifier = Modifier.padding(start = 11.dp)) {
                            Text(
                                text = "Foundation is in place",
                                style = MaterialTheme.typography.titleMedium,
                                color = colors.ink,
                            )
                            Text(
                                text = "Design system · navigation · Home",
                                style = MaterialTheme.typography.bodySmall,
                                color = colors.muted,
                                modifier = Modifier.padding(top = 2.dp),
                            )
                        }
                    }
                    Text(
                        text = nextLabel,
                        style = MaterialTheme.typography.bodySmall,
                        color = colors.ink2,
                        modifier = Modifier.padding(top = 13.dp),
                    )
                    Spacer(Modifier.height(13.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(7.dp)) {
                        LokSewaTag(text = "Compose", background = colors.blueSoft, contentColor = colors.blue)
                        LokSewaTag(text = "Next slice", background = colors.goldSoft, contentColor = colors.goldInk)
                    }
                }
            }
            item {
                SectionHeader(
                    title = "NTC Level 7",
                    trailing = "Electronics & Communication",
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(colors.surface)
                        .border(1.dp, colors.line, RoundedCornerShape(16.dp))
                        .padding(13.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            text = "Paper I",
                            style = MaterialTheme.typography.labelLarge,
                            color = colors.ink,
                        )
                        Text(
                            text = "50 MCQ + 6 short + 2 long",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.muted,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                    Text(
                        text = "100",
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.brand,
                    )
                }
                Spacer(Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(colors.surface)
                        .border(1.dp, colors.line, RoundedCornerShape(16.dp))
                        .padding(13.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column {
                        Text(
                            text = "Paper II",
                            style = MaterialTheme.typography.labelLarge,
                            color = colors.ink,
                        )
                        Text(
                            text = "4 short + 8 long · fully written",
                            style = MaterialTheme.typography.bodySmall,
                            color = colors.muted,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                    Text(
                        text = "100",
                        style = MaterialTheme.typography.titleLarge,
                        color = colors.brand,
                    )
                }
            }
        }
    }
}
