package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.EmeraldOffline
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.MidnightSurface
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.KathaUiState
import kotlin.math.PI
import kotlin.math.sin

@Composable
fun AudioPlayerScreen(
    uiState: KathaUiState,
    onCollapse: () -> Unit,
    onTogglePlayPause: () -> Unit,
    onSeekTo: (Int) -> Unit,
    onSeekBy: (Int) -> Unit,
    onNextEpisode: () -> Unit,
    onPrevEpisode: () -> Unit,
    onCycleSpeed: (Float) -> Unit,
    onCycleSleepTimer: (Int?) -> Unit,
    onDownloadCurrent: () -> Unit,
    onUpgradeAdFreeClick: () -> Unit
) {
    BackHandler(onBack = onCollapse)

    val playback = uiState.playback
    val story = playback.currentStory ?: return
    val episode = playback.currentEpisode ?: return

    var showTeluguScript by remember { mutableStateOf(false) }
    val isDownloaded = uiState.episodeStates[episode.id]?.isDownloadedOffline == true
    val accent = Color(story.accentHex)

    val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
    val nextSpeed = speeds[(speeds.indexOfFirst { it == playback.playbackSpeed }.coerceAtLeast(0) + 1) % speeds.size]
    val nextSleepTimer = when (playback.sleepTimerMinutesRemaining) {
        null -> 15
        in 1..15 -> 30
        else -> null
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        accent.copy(alpha = 0.28f),
                        MidnightSurface,
                        ObsidianBg
                    )
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(
                onClick = onCollapse,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("player_collapse_button")
            ) {
                Icon(
                    Icons.Filled.KeyboardArrowDown,
                    contentDescription = "ప్లేయర్ మూసివేయి",
                    tint = Color.White,
                    modifier = Modifier.size(30.dp)
                )
            }
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.weight(1f)) {
                Text(
                    text = story.teluguTitle,
                    style = MaterialTheme.typography.titleSmall,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    if (playback.isPlayingOfflineFile) {
                        Surface(color = EmeraldSoft, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = "ఆఫ్‌లైన్ ప్లేబ్యాక్",
                                style = MaterialTheme.typography.labelSmall,
                                color = EmeraldOffline,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                    if (uiState.preferences.hasUnlimitedFreeAccess) {
                        Surface(color = RoyalGoldSoft, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = "VIP యాడ్-ఫ్రీ 👑",
                                style = MaterialTheme.typography.labelSmall,
                                color = RoyalGold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
            }
            IconButton(
                onClick = { showTeluguScript = !showTeluguScript },
                modifier = Modifier
                    .size(48.dp)
                    .testTag("player_script_toggle")
            ) {
                Icon(
                    Icons.Filled.Subtitles,
                    contentDescription = "తెలుగు కథ చదవండి",
                    tint = if (showTeluguScript) CrimsonPrimary else TextPrimary
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Center Stage: Cover Artwork + Soundwave OR Live Synchronized Telugu Script Reader
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f),
            contentAlignment = Alignment.Center
        ) {
            if (showTeluguScript) {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    colors = CardDefaults.cardColors(containerColor = ElevatedCard.copy(alpha = 0.92f)),
                    border = BorderStroke(1.dp, DividerSubtle),
                    modifier = Modifier.fillMaxSize()
                ) {
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = "లైవ్ తెలుగు కథా పాఠ్యం (Read Along)",
                                style = MaterialTheme.typography.labelMedium,
                                color = RoyalGold
                            )
                        }
                        itemsIndexed(episode.teluguSegments) { idx, segment ->
                            val isCurrent = idx == playback.activeSegmentIndex
                            Text(
                                text = segment,
                                style = MaterialTheme.typography.bodyLarge,
                                color = if (isCurrent) Color.White else TextMuted,
                                fontWeight = if (isCurrent) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isCurrent) CrimsonPrimary.copy(alpha = 0.2f) else Color.Transparent)
                                    .padding(10.dp)
                            )
                        }
                    }
                }
            } else {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Card(
                        shape = RoundedCornerShape(24.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 18.dp),
                        border = BorderStroke(1.5.dp, accent.copy(alpha = 0.55f)),
                        modifier = Modifier
                            .fillMaxWidth(0.72f)
                            .aspectRatio(0.86f)
                    ) {
                        Image(
                            painter = painterResource(id = story.coverResId),
                            contentDescription = story.teluguTitle,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    AudioWaveformVisualizer(
                        isPlaying = playback.isPlaying,
                        accentColor = CrimsonPrimary,
                        modifier = Modifier
                            .fillMaxWidth(0.7f)
                            .height(32.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Episode Title & Narrator
        Text(
            text = "ఎపిసోడ్ ${episode.episodeNumber}: ${episode.teluguTitle}",
            style = MaterialTheme.typography.titleLarge,
            color = Color.White,
            textAlign = TextAlign.Center,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
        Text(
            text = story.narratorTelugu,
            style = MaterialTheme.typography.bodySmall,
            color = TextSecondary
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Scrubber
        Slider(
            value = playback.positionSeconds.toFloat(),
            onValueChange = { onSeekTo(it.toInt()) },
            valueRange = 0f..playback.durationSeconds.coerceAtLeast(1).toFloat(),
            colors = SliderDefaults.colors(
                thumbColor = CrimsonPrimary,
                activeTrackColor = CrimsonPrimary,
                inactiveTrackColor = Color.White.copy(alpha = 0.18f)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("player_seek_slider")
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(formatDuration(playback.positionSeconds), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
            Text(formatDuration(playback.durationSeconds), style = MaterialTheme.typography.labelSmall, color = TextSecondary)
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Primary Playback Controls
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onPrevEpisode, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Filled.SkipPrevious, contentDescription = "మునుపటి ఎపిసోడ్", tint = TextPrimary, modifier = Modifier.size(30.dp))
            }
            IconButton(onClick = { onSeekBy(-10) }, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Filled.Replay10, contentDescription = "10 సెకన్లు వెనక్కి", tint = TextPrimary, modifier = Modifier.size(30.dp))
            }
            Surface(
                onClick = onTogglePlayPause,
                shape = CircleShape,
                color = CrimsonPrimary,
                shadowElevation = 10.dp,
                modifier = Modifier
                    .size(72.dp)
                    .testTag("player_play_pause_button")
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = if (playback.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                        contentDescription = if (playback.isPlaying) "పాజ్" else "ప్లే",
                        tint = Color.White,
                        modifier = Modifier.size(40.dp)
                    )
                }
            }
            IconButton(onClick = { onSeekBy(10) }, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Filled.Forward10, contentDescription = "10 సెకన్లు ముందుకు", tint = TextPrimary, modifier = Modifier.size(30.dp))
            }
            IconButton(onClick = onNextEpisode, modifier = Modifier.size(48.dp)) {
                Icon(Icons.Filled.SkipNext, contentDescription = "తదుపరి ఎపిసోడ్", tint = TextPrimary, modifier = Modifier.size(30.dp))
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Secondary Controls Row: Speed, Sleep Timer, Offline Download, Script
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            PlayerUtilityPill(
                icon = Icons.Filled.Speed,
                label = "${playback.playbackSpeed}x",
                active = playback.playbackSpeed != 1.0f,
                onClick = { onCycleSpeed(nextSpeed) }
            )
            PlayerUtilityPill(
                icon = Icons.Filled.Timer,
                label = playback.sleepTimerMinutesRemaining?.let { "${it}m" } ?: "టైమర్",
                active = playback.sleepTimerMinutesRemaining != null,
                onClick = { onCycleSleepTimer(nextSleepTimer) }
            )
            PlayerUtilityPill(
                icon = if (isDownloaded) Icons.Filled.CloudDone else Icons.Filled.Download,
                label = if (isDownloaded) "ఆఫ్‌లైన్" else "డౌన్‌లోడ్",
                active = isDownloaded,
                activeColor = EmeraldOffline,
                onClick = onDownloadCurrent
            )
            PlayerUtilityPill(
                icon = Icons.Filled.Subtitles,
                label = if (showTeluguScript) "కవర్" else "కథ చదువు",
                active = showTeluguScript,
                onClick = { showTeluguScript = !showTeluguScript }
            )
        }

        // Ad-Free Upsell Banner (Strictly hidden when VIP Password or Premium Subscription is active)
        if (!uiState.preferences.hasUnlimitedFreeAccess) {
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                onClick = onUpgradeAdFreeClick,
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.4f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 9.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Filled.WorkspacePremium, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = "ప్రకటనలు లేని యాడ్-ఫ్రీ VIP లేదా పాస్‌వర్డ్ అన్‌లాక్ పొందండి",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextSecondary,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "VIP →",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalGold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun PlayerUtilityPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    active: Boolean,
    activeColor: Color = CrimsonPrimary,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (active) activeColor.copy(alpha = 0.2f) else ElevatedCard,
        border = BorderStroke(1.dp, if (active) activeColor else DividerSubtle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (active) activeColor else TextSecondary,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = if (active) activeColor else TextSecondary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun AudioWaveformVisualizer(
    isPlaying: Boolean,
    accentColor: Color,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "waveform")
    val phase by transition.animateFloat(
        initialValue = 0f,
        targetValue = (2 * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "wave_phase"
    )

    Canvas(modifier = modifier) {
        val barCount = 24
        val barWidth = size.width / (barCount * 1.9f)
        val spacing = (size.width - barWidth * barCount) / (barCount - 1).coerceAtLeast(1)
        val centerY = size.height / 2f

        for (i in 0 until barCount) {
            val normalizedPos = i.toFloat() / barCount
            val envelope = sin(normalizedPos * PI).toFloat().coerceIn(0.25f, 1f)
            val amp = if (isPlaying) {
                (0.32f + 0.68f * ((sin(phase + i * 0.65f) + 1f) / 2f)) * envelope
            } else {
                0.22f * envelope
            }
            val barHeight = (size.height * amp).coerceAtLeast(4f)
            val left = i * (barWidth + spacing)
            drawRoundRect(
                color = if (i % 3 == 0) RoyalGold else accentColor,
                topLeft = Offset(left, centerY - barHeight / 2f),
                size = Size(barWidth, barHeight),
                cornerRadius = CornerRadius(barWidth / 2f, barWidth / 2f)
            )
        }
    }
}
