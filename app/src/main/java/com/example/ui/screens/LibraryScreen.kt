package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.catalog.TeluguStoryCatalog
import com.example.data.model.TeluguEpisode
import com.example.data.model.TeluguStory
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.EmeraldOffline
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.KathaUiState

@Composable
fun LibraryScreen(
    uiState: KathaUiState,
    onPlayEpisode: (TeluguStory, TeluguEpisode) -> Unit,
    onDeleteOfflineEpisode: (String) -> Unit,
    onOpenStory: (String) -> Unit,
    onExploreClick: () -> Unit,
    bottomPaddingDp: Int
) {
    var selectedSection by remember { mutableIntStateOf(0) }
    val tabs = listOf(
        "ఆఫ్‌లైన్ (${uiState.offlineEpisodes.size})",
        "నా లిస్ట్ (${uiState.bookmarkedStoryIds.size})",
        "చరిత్ర (${uiState.listeningHistory.size})"
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomPaddingDp.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Offline storage overview banner
        item(key = "offline_banner") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                border = BorderStroke(1.dp, EmeraldOffline.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(EmeraldSoft, Color.Transparent)
                            )
                        )
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(CircleShape)
                            .background(EmeraldOffline.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Filled.CloudDone, contentDescription = null, tint = EmeraldOffline)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "ఆఫ్‌లైన్ ప్లేబ్యాక్ లైబ్రరీ",
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                        Text(
                            text = "${uiState.offlineEpisodes.size} ఎపిసోడ్‌లు సేవ్ చేయబడ్డాయి • ${formatFileSize(uiState.totalOfflineBytes)}",
                            style = MaterialTheme.typography.bodySmall,
                            color = EmeraldOffline
                        )
                        Text(
                            text = "ఇంటర్నెట్ లేకుండానే ఎప్పుడైనా వినవచ్చు",
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        // Segmented pill switcher
        item(key = "library_tabs") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                tabs.forEachIndexed { idx, label ->
                    val selected = selectedSection == idx
                    Surface(
                        onClick = { selectedSection = idx },
                        modifier = Modifier
                            .weight(1f)
                            .testTag("library_tab_$idx"),
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) CrimsonPrimary else ElevatedCard,
                        border = BorderStroke(1.dp, if (selected) CrimsonPrimary else DividerSubtle)
                    ) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color.White else TextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 11.dp),
                            textAlign = androidx.compose.ui.text.style.TextAlign.Center
                        )
                    }
                }
            }
        }

        when (selectedSection) {
            0 -> {
                if (uiState.offlineEpisodes.isEmpty()) {
                    item(key = "empty_offline") {
                        EmptyLibraryCard(
                            icon = Icons.Filled.CloudOff,
                            title = "ఆఫ్‌లైన్ డౌన్‌లోడ్‌లు ఇంకా లేవు",
                            subtitle = "ఏదైనా తెలుగు కథను తెరిచి, డౌన్‌లోడ్ ఐకాన్ నొక్కి ఇంటర్నెట్ లేకుండా వినండి.",
                            actionText = "కథలు చూడండి",
                            onAction = onExploreClick
                        )
                    }
                } else {
                    items(uiState.offlineEpisodes, key = { it.episodeId }) { entity ->
                        val resolved = TeluguStoryCatalog.findEpisode(entity.storyId, entity.episodeId)
                        if (resolved != null) {
                            val (story, ep) = resolved
                            Card(
                                onClick = { onPlayEpisode(story, ep) },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                                border = BorderStroke(1.dp, DividerSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = story.coverResId),
                                        contentDescription = story.teluguTitle,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(58.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = "Ep ${ep.episodeNumber} • ${ep.teluguTitle}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = story.teluguTitle,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = TextSecondary
                                        )
                                        Text(
                                            text = "ఆఫ్‌లైన్ సిద్ధం • ${formatFileSize(entity.offlineFileSizeBytes)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = EmeraldOffline
                                        )
                                    }
                                    IconButton(
                                        onClick = { onPlayEpisode(story, ep) },
                                        modifier = Modifier.size(44.dp)
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = "ప్లే", tint = CrimsonPrimary)
                                    }
                                    IconButton(
                                        onClick = { onDeleteOfflineEpisode(ep.id) },
                                        modifier = Modifier.size(44.dp)
                                    ) {
                                        Icon(Icons.Filled.DeleteOutline, contentDescription = "తొలగించు", tint = TextMuted)
                                    }
                                }
                            }
                        }
                    }
                }
            }

            1 -> {
                val savedStories = uiState.stories.filter { it.id in uiState.bookmarkedStoryIds }
                if (savedStories.isEmpty()) {
                    item(key = "empty_bookmarks") {
                        EmptyLibraryCard(
                            icon = Icons.Filled.Bookmark,
                            title = "మీ లిస్ట్ ఖాళీగా ఉంది",
                            subtitle = "మీకు నచ్చిన తెలుగు ఆడియో సిరీస్‌లను బుక్‌మార్క్ చేసి ఇక్కడ సులభంగా పొందండి.",
                            actionText = "కథలు అన్వేషించండి",
                            onAction = onExploreClick
                        )
                    }
                } else {
                    items(savedStories, key = { it.id }) { story ->
                        Card(
                            onClick = { onOpenStory(story.id) },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                            border = BorderStroke(1.dp, DividerSubtle),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Image(
                                    painter = painterResource(id = story.coverResId),
                                    contentDescription = story.teluguTitle,
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier
                                        .size(62.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(story.teluguTitle, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                                    Text(
                                        text = "${story.category.teluguLabel} • ${story.episodes.size} ఎపిసోడ్‌లు",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = TextSecondary
                                    )
                                    Text(story.narratorTelugu, style = MaterialTheme.typography.labelSmall, color = RoyalGold)
                                }
                            }
                        }
                    }
                }
            }

            else -> {
                if (uiState.listeningHistory.isEmpty()) {
                    item(key = "empty_history") {
                        EmptyLibraryCard(
                            icon = Icons.Filled.History,
                            title = "శ్రవణ చరిత్ర ఇంకా లేదు",
                            subtitle = "మీరు విన్న తెలుగు ఎపిసోడ్‌లు ఇక్కడ ఆటోమేటిక్‌గా సేవ్ అవుతాయి.",
                            actionText = "వినడం ప్రారంభించండి",
                            onAction = onExploreClick
                        )
                    }
                } else {
                    items(uiState.listeningHistory, key = { it.episodeId }) { hist ->
                        val resolved = TeluguStoryCatalog.findEpisode(hist.storyId, hist.episodeId)
                        if (resolved != null) {
                            val (story, ep) = resolved
                            val progress = (hist.lastPositionSeconds.toFloat() / ep.durationSeconds.coerceAtLeast(1))
                                .coerceIn(0f, 1f)
                            Card(
                                onClick = { onPlayEpisode(story, ep) },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                                border = BorderStroke(1.dp, DividerSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Image(
                                        painter = painterResource(id = story.coverResId),
                                        contentDescription = story.teluguTitle,
                                        contentScale = ContentScale.Crop,
                                        modifier = Modifier
                                            .size(56.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text(
                                            text = "${story.teluguTitle} • Ep ${ep.episodeNumber}",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = TextPrimary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = "${formatDuration(hist.lastPositionSeconds)} / ${formatDuration(ep.durationSeconds)}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = TextSecondary
                                        )
                                        LinearProgressIndicator(
                                            progress = { progress },
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .height(4.dp)
                                                .clip(RoundedCornerShape(4.dp)),
                                            color = CrimsonPrimary,
                                            trackColor = Color.White.copy(alpha = 0.12f)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyLibraryCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    actionText: String,
    onAction: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = ElevatedCard),
        border = BorderStroke(1.dp, DividerSubtle),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = TextMuted, modifier = Modifier.size(40.dp))
            Text(title, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = TextSecondary,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
            Spacer(modifier = Modifier.height(4.dp))
            Surface(
                onClick = onAction,
                shape = RoundedCornerShape(12.dp),
                color = CrimsonPrimary
            ) {
                Text(
                    text = actionText,
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp)
                )
            }
        }
    }
}
