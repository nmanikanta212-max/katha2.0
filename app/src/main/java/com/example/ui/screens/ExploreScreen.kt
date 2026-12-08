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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Nightlight
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.StoryCategory
import com.example.data.model.TeluguStory
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.CyanAccent
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.EmeraldOffline
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.KathaUiState

@Composable
fun ExploreScreen(
    uiState: KathaUiState,
    onSearchQueryChange: (String) -> Unit,
    onSelectCategory: (StoryCategory) -> Unit,
    onOpenStory: (String) -> Unit,
    onPlayStory: (TeluguStory) -> Unit,
    bottomPaddingDp: Int
) {
    val query = uiState.searchQuery.trim()
    val matchingStories = uiState.stories.filter { story ->
        val matchesCat = uiState.selectedCategory == StoryCategory.ALL ||
            story.category == uiState.selectedCategory
        val matchesQuery = query.isEmpty() ||
            story.teluguTitle.contains(query, ignoreCase = true) ||
            story.englishSubtitle.contains(query, ignoreCase = true) ||
            story.teluguSynopsis.contains(query, ignoreCase = true) ||
            story.narratorTelugu.contains(query, ignoreCase = true) ||
            story.category.teluguLabel.contains(query, ignoreCase = true)
        matchesCat && matchesQuery
    }

    val browsableCategories = StoryCategory.entries.filter { it != StoryCategory.ALL }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomPaddingDp.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item(key = "explore_search") {
            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onSearchQueryChange,
                placeholder = { Text("తెలుగు కథలు, వాయిస్ ఆర్టిస్ట్ వెతకండి...", color = TextMuted) },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = TextSecondary) },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onSearchQueryChange("") }) {
                            Icon(Icons.Filled.Clear, contentDescription = "తొలగించు", tint = TextSecondary)
                        }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = ElevatedCard,
                    unfocusedContainerColor = ElevatedCard,
                    focusedBorderColor = CrimsonPrimary,
                    unfocusedBorderColor = DividerSubtle,
                    focusedTextColor = TextPrimary,
                    unfocusedTextColor = TextPrimary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("explore_search_input")
            )
        }

        item(key = "explore_categories_header") {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("వర్గాలు (Categories)", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                if (uiState.selectedCategory != StoryCategory.ALL) {
                    Surface(
                        onClick = { onSelectCategory(StoryCategory.ALL) },
                        shape = RoundedCornerShape(10.dp),
                        color = CrimsonPrimary.copy(alpha = 0.2f)
                    ) {
                        Text(
                            text = "అన్నీ చూపించు",
                            style = MaterialTheme.typography.labelMedium,
                            color = CrimsonPrimary,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                }
            }
        }

        // 2-Column Category Grid
        items(browsableCategories.chunked(2), key = { row -> row.joinToString { it.id } }) { pair ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                pair.forEach { cat ->
                    val count = uiState.stories.count { it.category == cat }
                    val isSelected = uiState.selectedCategory == cat
                    val (accent, icon) = categoryVisuals(cat)
                    Card(
                        onClick = {
                            onSelectCategory(if (isSelected) StoryCategory.ALL else cat)
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(84.dp)
                            .testTag("explore_cat_${cat.id}"),
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(
                            width = if (isSelected) 1.6.dp else 1.dp,
                            color = if (isSelected) accent else DividerSubtle
                        ),
                        colors = CardDefaults.cardColors(containerColor = ElevatedCard)
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(accent.copy(alpha = 0.26f), Color.Transparent)
                                    )
                                )
                                .padding(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.align(Alignment.CenterStart),
                                verticalArrangement = Arrangement.spacedBy(3.dp)
                            ) {
                                Icon(icon, contentDescription = null, tint = accent, modifier = Modifier.size(20.dp))
                                Text(
                                    text = cat.teluguLabel,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = TextPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = "$count సిరీస్‌లు",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = TextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }

        item(key = "results_header") {
            Text(
                text = "తెలుగు ఆడియో సిరీస్‌లు (${matchingStories.size})",
                style = MaterialTheme.typography.titleMedium,
                color = TextPrimary
            )
        }

        if (matchingStories.isEmpty()) {
            item(key = "empty_explore") {
                Card(
                    colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Icon(Icons.Filled.Search, contentDescription = null, tint = TextMuted, modifier = Modifier.size(34.dp))
                        Text("ఈ శోధనకు కథలు దొరకలేదు", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                        Text("వేరే కీవర్డ్ లేదా వర్గాన్ని ప్రయత్నించండి", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                    }
                }
            }
        } else {
            items(matchingStories, key = { it.id }) { story ->
                Card(
                    onClick = { onOpenStory(story.id) },
                    shape = RoundedCornerShape(16.dp),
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
                                .size(74.dp)
                                .clip(RoundedCornerShape(12.dp))
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Text(
                                text = story.teluguTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "${story.category.teluguLabel} • ${story.episodes.size} ఎపిసోడ్‌లు",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.Star, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(13.dp))
                                    Spacer(modifier = Modifier.width(2.dp))
                                    Text(story.rating.toString(), style = MaterialTheme.typography.labelSmall, color = RoyalGold)
                                }
                                Text(story.narratorTelugu, style = MaterialTheme.typography.labelSmall, color = TextMuted)
                            }
                        }
                        Surface(
                            onClick = { onPlayStory(story) },
                            shape = CircleShape,
                            color = CrimsonPrimary,
                            modifier = Modifier.size(44.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(Icons.Filled.PlayArrow, contentDescription = "ప్లే", tint = Color.White)
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun categoryVisuals(cat: StoryCategory): Pair<Color, ImageVector> = when (cat) {
    StoryCategory.THRILLER -> CrimsonPrimary to Icons.Filled.LocalFireDepartment
    StoryCategory.ROMANCE -> Color(0xFFFF6B9D) to Icons.Filled.Favorite
    StoryCategory.HORROR -> ElectricViolet to Icons.Filled.Nightlight
    StoryCategory.MYTHOLOGY -> RoyalGold to Icons.Filled.AutoAwesome
    StoryCategory.DRAMA -> EmeraldOffline to Icons.Filled.Groups
    StoryCategory.MOTIVATION -> CyanAccent to Icons.Filled.SelfImprovement
    StoryCategory.ALL -> CrimsonPrimary to Icons.Filled.AutoAwesome
}
