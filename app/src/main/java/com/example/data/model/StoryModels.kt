package com.example.data.model

import androidx.annotation.DrawableRes

enum class StoryCategory(
    val id: String,
    val teluguLabel: String,
    val englishLabel: String
) {
    ALL("all", "అన్నీ", "All"),
    THRILLER("thriller", "సస్పెన్స్ & థ్రిల్లర్", "Thriller"),
    ROMANCE("romance", "ప్రేమ కథలు", "Romance"),
    HORROR("horror", "హారర్ & మిస్టరీ", "Horror"),
    MYTHOLOGY("mythology", "పురాణం & చరిత్ర", "Mythology"),
    DRAMA("drama", "ఫ్యామిలీ & డ్రామా", "Drama"),
    MOTIVATION("motivation", "ప్రేరణ & జీవితం", "Motivation")
}

data class TeluguEpisode(
    val id: String,
    val storyId: String,
    val episodeNumber: Int,
    val teluguTitle: String,
    val durationSeconds: Int,
    val isFreeByDefault: Boolean,
    val coinCost: Int = 15,
    val teluguSegments: List<String>
) {
    val fullTeluguScript: String
        get() = teluguSegments.joinToString(separator = " ")
}

data class TeluguStory(
    val id: String,
    val teluguTitle: String,
    val englishSubtitle: String,
    val narratorTelugu: String,
    val category: StoryCategory,
    val rating: Float,
    val playsDisplay: String,
    val badgeText: String?,
    val isFeatured: Boolean,
    val isTrendingRank: Int?,
    val teluguSynopsis: String,
    @DrawableRes val coverResId: Int,
    val accentHex: Long,
    val episodes: List<TeluguEpisode>
)

data class SubscriptionPlan(
    val id: String,
    val teluguTitle: String,
    val englishSubtitle: String,
    val priceInr: Int,
    val durationDays: Int,
    val badge: String?,
    val perMonthLabel: String,
    val highlights: List<String>
)

data class CoinPack(
    val id: String,
    val coins: Int,
    val bonusCoins: Int,
    val priceInr: Int,
    val tag: String?
)

data class AppNotificationItem(
    val id: String,
    val title: String,
    val body: String,
    val timestampLabel: String,
    val storyId: String?,
    val isUnread: Boolean = true
)
