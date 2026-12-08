package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.kathaDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "katha_fm_preferences"
)

data class UserPreferences(
    val coinsBalance: Int = 60,
    val isVipPasswordUnlocked: Boolean = false,
    val activePlanTitle: String? = null,
    val subscriptionExpiryMillis: Long = 0L,
    val notifNewEpisodes: Boolean = true,
    val notifDailyReminder: Boolean = true,
    val notifVipOffers: Boolean = true
) {
    val isSubscriptionActive: Boolean
        get() = activePlanTitle != null && subscriptionExpiryMillis > System.currentTimeMillis()

    val hasUnlimitedFreeAccess: Boolean
        get() = isVipPasswordUnlocked || isSubscriptionActive
}

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val COINS_BALANCE = intPreferencesKey("coins_balance")
        val VIP_PASSWORD_UNLOCKED = booleanPreferencesKey("vip_password_unlocked")
        val ACTIVE_PLAN_TITLE = stringPreferencesKey("active_plan_title")
        val SUBSCRIPTION_EXPIRY = longPreferencesKey("subscription_expiry_millis")
        val NOTIF_NEW_EPISODES = booleanPreferencesKey("notif_new_episodes")
        val NOTIF_DAILY_REMINDER = booleanPreferencesKey("notif_daily_reminder")
        val NOTIF_VIP_OFFERS = booleanPreferencesKey("notif_vip_offers")
    }

    val preferencesFlow: Flow<UserPreferences> = context.kathaDataStore.data.map { prefs ->
        UserPreferences(
            coinsBalance = prefs[Keys.COINS_BALANCE] ?: 60,
            isVipPasswordUnlocked = prefs[Keys.VIP_PASSWORD_UNLOCKED] ?: false,
            activePlanTitle = prefs[Keys.ACTIVE_PLAN_TITLE],
            subscriptionExpiryMillis = prefs[Keys.SUBSCRIPTION_EXPIRY] ?: 0L,
            notifNewEpisodes = prefs[Keys.NOTIF_NEW_EPISODES] ?: true,
            notifDailyReminder = prefs[Keys.NOTIF_DAILY_REMINDER] ?: true,
            notifVipOffers = prefs[Keys.NOTIF_VIP_OFFERS] ?: true
        )
    }

    suspend fun setVipPasswordUnlocked(unlocked: Boolean) {
        context.kathaDataStore.edit { prefs ->
            prefs[Keys.VIP_PASSWORD_UNLOCKED] = unlocked
        }
    }

    suspend fun activateSubscription(planTitle: String, durationDays: Int) {
        val expiryMillis = System.currentTimeMillis() + durationDays.toLong() * 24L * 60L * 60L * 1000L
        context.kathaDataStore.edit { prefs ->
            prefs[Keys.ACTIVE_PLAN_TITLE] = planTitle
            prefs[Keys.SUBSCRIPTION_EXPIRY] = expiryMillis
        }
    }

    suspend fun addCoins(amount: Int) {
        context.kathaDataStore.edit { prefs ->
            val current = prefs[Keys.COINS_BALANCE] ?: 60
            prefs[Keys.COINS_BALANCE] = (current + amount).coerceAtLeast(0)
        }
    }

    suspend fun spendCoins(amount: Int): Boolean {
        var success = false
        context.kathaDataStore.edit { prefs ->
            val current = prefs[Keys.COINS_BALANCE] ?: 60
            if (current >= amount) {
                prefs[Keys.COINS_BALANCE] = current - amount
                success = true
            }
        }
        return success
    }

    suspend fun updateNotificationSettings(
        newEpisodes: Boolean? = null,
        dailyReminder: Boolean? = null,
        vipOffers: Boolean? = null
    ) {
        context.kathaDataStore.edit { prefs ->
            newEpisodes?.let { prefs[Keys.NOTIF_NEW_EPISODES] = it }
            dailyReminder?.let { prefs[Keys.NOTIF_DAILY_REMINDER] = it }
            vipOffers?.let { prefs[Keys.NOTIF_VIP_OFFERS] = it }
        }
    }
}
