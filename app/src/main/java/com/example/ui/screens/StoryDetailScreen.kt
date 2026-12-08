package com.example.ui.screens

import android.content.Intent
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.TeluguEpisode
import com.example.data.model.TeluguStory
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.ElevatedCardHighlight
import com.example.ui.theme.EmeraldOffline
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.KathaUiState

@Composable
fun StoryDetailScreen(
    story: TeluguStory,
    uiState: KathaUiState,
    onBack: () -> Unit,
    onToggleBookmark: () -> Unit,
    onPlayEpisode: (TeluguEpisode) -> Unit,
    onDownloadEpisode: (TeluguEpisode) -> Unit,
    onDeleteOfflineEpisode: (String) -> Unit,
    onOpenVipDialog: () -> Unit,
    bottomPaddingDp: Int
) {
    BackHandler(onBack = onBack)
    val context = LocalContext.current
    val isBookmarked = story.id in uiState.bookmarkedStoryIds
    val hasAnyLockedEpisode = story.episodes.any { !uiState.isEpisodeUnlocked(it) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(bottom = bottomPaddingDp.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Full-bleed poster header
        item(key = "detail_hero") {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(340.dp)
            ) {
                Image(
                    painter = painterResource(id = story.coverResId),
                    contentDescription = story.teluguTitle,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color.Black.copy(alpha = 0.55f),
                                    Color.Black.copy(alpha = 0.35f),
                                    ObsidianBg
                                )
                            )
                        )
                )

                // Top controls
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = CircleShape,
                        color = Color.Black.copy(alpha = 0.5f)
                    ) {
                        IconButton(
                            onClick = onBack,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("story_detail_back")
                        ) {
                            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "వెనక్కి", tint = Color.White)
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        Surface(shape = CircleShape, color = Color.Black.copy(alpha = 0.5f)) {
                            IconButton(
                                onClick = onToggleBookmark,
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("story_detail_bookmark")
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                    contentDescription = "బుక్‌మార్క్",
                                    tint = if (isBookmarked) RoyalGold else Color.White
                                )
                            }
                        }
                        Surface(shape = CircleShape, color = Color.Black.copy(alpha = 0.5f)) {
                            IconButton(
                                onClick = {
                                    val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(
                                            Intent.EXTRA_TEXT,
                                            "Katha FM లో అద్భుతమైన తెలుగు ఆడియో సిరీస్ '${story.teluguTitle}' వినండి! 🎧"
                                        )
                                    }
                                    context.startActivity(Intent.createChooser(shareIntent, "షేర్ చేయండి"))
                                },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(Icons.Filled.Share, contentDescription = "షేర్", tint = Color.White)
                            }
                        }
                    }
                }

                // Bottom info overlay
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(color = CrimsonPrimary, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = story.category.teluguLabel,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Star, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text("${story.rating}", style = MaterialTheme.typography.labelMedium, color = RoyalGold)
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Filled.Headphones, contentDescription = null, tint = TextSecondary, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text("${story.playsDisplay} విన్నారు", style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                    Text(story.teluguTitle, style = MaterialTheme.typography.displaySmall, color = Color.White)
                    Text(story.narratorTelugu, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                }
            }
        }

        // Synopsis & Primary Play CTA
        item(key = "detail_actions") {
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = story.teluguSynopsis,
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Button(
                        onClick = { story.episodes.firstOrNull()?.let(onPlayEpisode) },
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("story_play_first_button")
                    ) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("ఎపిసోడ్ 1 వినండి", fontWeight = FontWeight.Bold)
                    }
                    if (hasAnyLockedEpisode) {
                        OutlinedButton(
                            onClick = onOpenVipDialog,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.2.dp, RoyalGold),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = RoyalGold),
                            modifier = Modifier
                                .height(50.dp)
                                .testTag("story_detail_vip_pass_button")
                        ) {
                            Icon(Icons.Filled.Key, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(5.dp))
                            Text("VIP పాస్", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Episodes header
        item(key = "episodes_header") {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "ఎపిసోడ్‌లు (${story.episodes.size})",
                    style = MaterialTheme.typography.titleLarge,
                    color = TextPrimary
                )
                Text(
                    text = if (uiState.preferences.hasUnlimitedFreeAccess) "VIP అన్నీ ఉచితం 👑" else "మొదటి 2 ఉచితం",
                    style = MaterialTheme.typography.labelMedium,
                    color = RoyalGold
                )
            }
        }

        // Episode List
        items(story.episodes, key = { it.id }) { ep ->
            val unlocked = uiState.isEpisodeUnlocked(ep)
            val entity = uiState.episodeStates[ep.id]
            val isDownloaded = entity?.isDownloadedOffline == true
            val isDownloading = ep.id in uiState.downloadingEpisodeIds
            val isCurrentlyPlaying = uiState.playback.currentEpisode?.id == ep.id
            val progress = if (entity != null && ep.durationSeconds > 0) {
                (entity.lastPositionSeconds.toFloat() / ep.durationSeconds).coerceIn(0f, 1f)
            } else 0f

            Card(
                onClick = { onPlayEpisode(ep) },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .testTag("episode_row_${ep.id}"),
                shape = RoundedCornerShape(14.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isCurrentlyPlaying) ElevatedCardHighlight else ElevatedCard
                ),
                border = BorderStroke(
                    width = if (isCurrentlyPlaying) 1.3.dp else 1.dp,
                    color = if (isCurrentlyPlaying) CrimsonPrimary else DividerSubtle
                )
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCurrentlyPlaying -> CrimsonPrimary
                                        unlocked -> CrimsonPrimary.copy(alpha = 0.16f)
                                        else -> Color.White.copy(alpha = 0.08f)
                                    }
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = when {
                                    isCurrentlyPlaying -> Icons.Filled.GraphicEq
                                    unlocked -> Icons.Filled.PlayArrow
                                    else -> Icons.Filled.Lock
                                },
                                contentDescription = null,
                                tint = when {
                                    isCurrentlyPlaying -> Color.White
                                    unlocked -> CrimsonPrimary
                                    else -> RoyalGold
                                }
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "ఎపిసోడ్ ${ep.episodeNumber}: ${ep.teluguTitle}",
                                style = MaterialTheme.typography.titleSmall,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = formatDuration(ep.durationSeconds),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextMuted
                                )
                                Surface(
                                    color = when {
                                        ep.isFreeByDefault -> EmeraldOffline.copy(alpha = 0.16f)
                                        uiState.preferences.hasUnlimitedFreeAccess -> RoyalGoldSoft
                                        unlocked -> EmeraldOffline.copy(alpha = 0.16f)
                                        else -> RoyalGoldSoft
                                    },
                                    shape = RoundedCornerShape(6.dp)
                                ) {
                                    Text(
                                        text = when {
                                            ep.isFreeByDefault -> "ఉచితం"
                                            uiState.preferences.isVipPasswordUnlocked -> "VIP ఉచితం"
                                            uiState.preferences.isSubscriptionActive -> "ప్రీమియం"
                                            unlocked -> "అన్‌లాక్"
                                            else -> "${ep.coinCost} కాయిన్స్"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = when {
                                            ep.isFreeByDefault || (!uiState.preferences.hasUnlimitedFreeAccess && unlocked) -> EmeraldOffline
                                            else -> RoyalGold
                                        },
                                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                                    )
                                }
                                if (isDownloaded) {
                                    Text(
                                        text = "ఆఫ్‌లైన్ ✓",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = EmeraldOffline
                                    )
                                }
                            }
                        }

                        // Offline Download Action Button
                        if (isDownloading) {
                            CircularProgressIndicator(
                                color = CrimsonPrimary,
                                strokeWidth = 2.dp,
                                modifier = Modifier
                                    .padding(10.dp)
                                    .size(22.dp)
                            )
                        } else {
                            IconButton(
                                onClick = {
                                    if (isDownloaded) {
                                        onDeleteOfflineEpisode(ep.id)
                                    } else {
                                        onDownloadEpisode(ep)
                                    }
                                },
                                modifier = Modifier
                                    .size(48.dp)
                                    .testTag("download_episode_${ep.id}")
                            ) {
                                Icon(
                                    imageVector = if (isDownloaded) Icons.Filled.CloudDone else Icons.Filled.Download,
                                    contentDescription = "ఆఫ్‌లైన్ డౌన్‌లోడ్",
                                    tint = if (isDownloaded) EmeraldOffline else TextSecondary
                                )
                            }
                        }
                    }

                    if (progress > 0.02f) {
                        Spacer(modifier = Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { progress },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(3.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = CrimsonPrimary,
                            trackColor = Color.White.copy(alpha = 0.1f)
                        )
                    }
                }
            }
        }
    }
}
