package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.unit.sp
import com.example.data.catalog.TeluguStoryCatalog
import com.example.data.model.StoryCategory
import com.example.data.model.TeluguStory
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.ElevatedCardHighlight
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.OutfitFontFamily
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldSoft
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.KathaUiState
import kotlinx.coroutines.delay

@Composable
fun HomeScreen(
    uiState: KathaUiState,
    onSelectCategory: (StoryCategory) -> Unit,
    onOpenStory: (String) -> Unit,
    onPlayStory: (TeluguStory) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onOpenVipDialog: () -> Unit,
    onOpenPremiumTab: () -> Unit,
    bottomPaddingDp: Int
) {
    val featuredStories = uiState.stories.filter { it.isFeatured }
    val filteredStories = if (uiState.selectedCategory == StoryCategory.ALL) {
        uiState.stories
    } else {
        uiState.stories.filter { it.category == uiState.selectedCategory }
    }
    val trendingStories = uiState.stories
        .filter { it.isTrendingRank != null }
        .sortedBy { it.isTrendingRank }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(bottom = bottomPaddingDp.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Featured Hero Carousel
        if (featuredStories.isNotEmpty()) {
            item(key = "hero_carousel") {
                FeaturedHeroCarousel(
                    stories = featuredStories,
                    bookmarkedIds = uiState.bookmarkedStoryIds,
                    onOpenStory = onOpenStory,
                    onPlayStory = onPlayStory,
                    onToggleBookmark = onToggleBookmark
                )
            }
        }

        // 2. VIP Password / Ad-Free Promo Banner (compact when unlocked, actionable when locked)
        item(key = "vip_banner") {
            VipAccessStrip(
                isVipPasswordUnlocked = uiState.preferences.isVipPasswordUnlocked,
                isSubscriptionActive = uiState.preferences.isSubscriptionActive,
                activePlanTitle = uiState.preferences.activePlanTitle,
                onOpenVipDialog = onOpenVipDialog,
                onOpenPremiumTab = onOpenPremiumTab
            )
        }

        // 3. Continue Listening Shelf (from Room history)
        if (uiState.listeningHistory.isNotEmpty()) {
            item(key = "continue_listening") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = "వినడం కొనసాగించండి",
                        subtitle = "Continue Listening"
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.listeningHistory.take(6), key = { it.episodeId }) { history ->
                            val resolved = TeluguStoryCatalog.findEpisode(history.storyId, history.episodeId)
                            if (resolved != null) {
                                val (story, ep) = resolved
                                val progress = (history.lastPositionSeconds.toFloat() /
                                    ep.durationSeconds.coerceAtLeast(1)).coerceIn(0f, 1f)
                                Card(
                                    onClick = { onPlayStory(story) },
                                    modifier = Modifier.width(248.dp),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                                    border = BorderStroke(1.dp, DividerSubtle)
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
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = story.teluguTitle,
                                                style = MaterialTheme.typography.titleSmall,
                                                color = TextPrimary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = "Ep ${ep.episodeNumber}: ${ep.teluguTitle}",
                                                style = MaterialTheme.typography.bodySmall,
                                                color = TextSecondary,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(6.dp))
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

        // 4. Category Filter Chips
        item(key = "category_chips") {
            LazyRow(
                contentPadding = PaddingValues(horizontal = 16.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(StoryCategory.entries, key = { it.id }) { cat ->
                    val selected = uiState.selectedCategory == cat
                    FilterChip(
                        selected = selected,
                        onClick = { onSelectCategory(cat) },
                        label = {
                            Text(
                                text = cat.teluguLabel,
                                style = MaterialTheme.typography.labelLarge
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = CrimsonPrimary,
                            selectedLabelColor = Color.White,
                            containerColor = ElevatedCard,
                            labelColor = TextSecondary
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = DividerSubtle,
                            selectedBorderColor = CrimsonPrimary
                        ),
                        modifier = Modifier.testTag("category_chip_${cat.id}")
                    )
                }
            }
        }

        // 5. Filtered Collection Shelf (if a specific category is chosen)
        if (uiState.selectedCategory != StoryCategory.ALL) {
            item(key = "filtered_category_shelf") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        title = uiState.selectedCategory.teluguLabel,
                        subtitle = "${filteredStories.size} తెలుగు సిరీస్‌లు"
                    )
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(filteredStories, key = { it.id }) { story ->
                            StoryPosterCard(
                                story = story,
                                onClick = { onOpenStory(story.id) }
                            )
                        }
                    }
                }
            }
        }

        // 6. Trending Top Charts Shelf
        item(key = "trending_shelf") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "ట్రెండింగ్ తెలుగు కథలు 🔥",
                    subtitle = "Top Audio Series in Telugu"
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(trendingStories, key = { it.id }) { story ->
                        StoryPosterCard(
                            story = story,
                            rankBadge = story.isTrendingRank,
                            onClick = { onOpenStory(story.id) }
                        )
                    }
                }
            }
        }

        // 7. Suspense & Horror Shelf
        item(key = "thriller_horror_shelf") {
            val suspenseStories = uiState.stories.filter {
                it.category == StoryCategory.THRILLER || it.category == StoryCategory.HORROR
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "ఉత్కంఠభరిత థ్రిల్లర్ & హారర్",
                    subtitle = "Midnight Suspense Collection"
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(suspenseStories, key = { it.id }) { story ->
                        StoryPosterCard(
                            story = story,
                            onClick = { onOpenStory(story.id) }
                        )
                    }
                }
            }
        }

        // 8. Romance, Drama & Mythology Shelf
        item(key = "romance_mythology_shelf") {
            val heartStories = uiState.stories.filter {
                it.category == StoryCategory.ROMANCE ||
                    it.category == StoryCategory.MYTHOLOGY ||
                    it.category == StoryCategory.DRAMA ||
                    it.category == StoryCategory.MOTIVATION
            }
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(
                    title = "ప్రేమ, పురాణం & కుటుంబ గాథలు",
                    subtitle = "Curated Telugu Originals"
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(heartStories, key = { it.id }) { story ->
                        StoryPosterCard(
                            story = story,
                            onClick = { onOpenStory(story.id) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FeaturedHeroCarousel(
    stories: List<TeluguStory>,
    bookmarkedIds: Set<String>,
    onOpenStory: (String) -> Unit,
    onPlayStory: (TeluguStory) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    val pagerState = rememberPagerState(pageCount = { stories.size })

    LaunchedEffect(pagerState.pageCount) {
        while (true) {
            delay(5000L)
            val next = (pagerState.currentPage + 1) % pagerState.pageCount
            pagerState.animateScrollToPage(next)
        }
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        HorizontalPager(
            state = pagerState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            pageSpacing = 12.dp,
            modifier = Modifier.fillMaxWidth()
        ) { page ->
            val story = stories[page]
            val isBookmarked = story.id in bookmarkedIds
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .clip(RoundedCornerShape(22.dp))
                    .clickable { onOpenStory(story.id) }
                    .testTag("hero_card_${story.id}")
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
                                    Color.Black.copy(alpha = 0.25f),
                                    Color.Black.copy(alpha = 0.45f),
                                    ObsidianBg.copy(alpha = 0.96f)
                                )
                            )
                        )
                )

                // Top badges
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        color = CrimsonPrimary,
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = "KATHA FM ORIGINAL",
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            color = Color.White,
                            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                        )
                    }
                    Surface(
                        color = Color.Black.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Filled.Star, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(13.dp))
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "${story.rating} • ${story.playsDisplay}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White
                            )
                        }
                    }
                }

                // Bottom title & CTAs
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = story.category.teluguLabel,
                        style = MaterialTheme.typography.labelMedium,
                        color = RoyalGold
                    )
                    Text(
                        text = story.teluguTitle,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = story.teluguSynopsis,
                        style = MaterialTheme.typography.bodySmall,
                        color = TextSecondary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { onPlayStory(story) },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = CrimsonPrimary),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_play_button_${story.id}")
                        ) {
                            Icon(Icons.Filled.PlayArrow, contentDescription = null)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("ఇప్పుడే వినండి", fontWeight = FontWeight.Bold)
                        }
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White.copy(alpha = 0.14f)
                        ) {
                            IconButton(
                                onClick = { onToggleBookmark(story.id) },
                                modifier = Modifier.size(48.dp)
                            ) {
                                Icon(
                                    imageVector = if (isBookmarked) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                    contentDescription = "బుక్‌మార్క్",
                                    tint = if (isBookmarked) RoyalGold else Color.White
                                )
                            }
                        }
                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            repeat(stories.size) { index ->
                val active = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .height(6.dp)
                        .width(if (active) 22.dp else 6.dp)
                        .clip(CircleShape)
                        .background(if (active) CrimsonPrimary else DividerSubtle)
                )
            }
        }
    }
}

@Composable
private fun VipAccessStrip(
    isVipPasswordUnlocked: Boolean,
    isSubscriptionActive: Boolean,
    activePlanTitle: String?,
    onOpenVipDialog: () -> Unit,
    onOpenPremiumTab: () -> Unit
) {
    Card(
        onClick = { if (isVipPasswordUnlocked || isSubscriptionActive) onOpenPremiumTab() else onOpenVipDialog() },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
            .testTag("home_vip_pass_banner"),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = ElevatedCardHighlight),
        border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(RoyalGoldSoft, Color.Transparent)
                    )
                )
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(RoyalGold.copy(alpha = 0.2f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isVipPasswordUnlocked || isSubscriptionActive) {
                        Icons.Filled.WorkspacePremium
                    } else {
                        Icons.Filled.Key
                    },
                    contentDescription = null,
                    tint = RoyalGold
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = when {
                        isVipPasswordUnlocked -> "VIP ఉచిత పాస్ యాక్టివ్ 👑"
                        isSubscriptionActive -> "${activePlanTitle ?: "VIP ప్రీమియం"} యాక్టివ్ 👑"
                        else -> "VIP పాస్‌వర్డ్‌తో అన్నీ ఉచితంగా వినండి"
                    },
                    style = MaterialTheme.typography.titleSmall,
                    color = RoyalGold,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isVipPasswordUnlocked || isSubscriptionActive) {
                        "కాయిన్స్ లేకుండా • యాడ్-ఫ్రీ • ఆఫ్‌లైన్ డౌన్‌లోడ్స్ అన్‌లాక్"
                    } else {
                        "కాయిన్స్ అవసరం లేదు — పాస్‌వర్డ్ నమోదు చేయండి లేదా ప్రీమియం పొందండి"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = TextSecondary
                )
            }
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = TextPrimary
        )
        Text(
            text = subtitle,
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary
        )
    }
}
