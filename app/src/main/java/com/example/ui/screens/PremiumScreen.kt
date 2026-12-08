package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MonetizationOn
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.catalog.TeluguStoryCatalog
import com.example.ui.theme.CrimsonPrimary
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ElevatedCard
import com.example.ui.theme.ElevatedCardHighlight
import com.example.ui.theme.EmeraldOffline
import com.example.ui.theme.EmeraldSoft
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.OutfitFontFamily
import com.example.ui.theme.RoyalGold
import com.example.ui.theme.RoyalGoldSoft
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.viewmodel.CheckoutTarget
import com.example.viewmodel.KathaUiState

@Composable
fun PremiumScreen(
    uiState: KathaUiState,
    onVerifyVipPassword: (String) -> Unit,
    onLockVipPassword: () -> Unit,
    onSelectCheckout: (CheckoutTarget) -> Unit,
    bottomPaddingDp: Int
) {
    var inlinePassword by remember { mutableStateOf("") }
    var showPassword by remember { mutableStateOf(false) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianBg),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = bottomPaddingDp.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 1. Account / VIP Status Hero Card
        item(key = "premium_hero_status") {
            val unlocked = uiState.preferences.hasUnlimitedFreeAccess
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = ElevatedCardHighlight),
                border = BorderStroke(1.2.dp, if (unlocked) RoyalGold else CrimsonPrimary.copy(alpha = 0.6f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.linearGradient(
                                colors = if (unlocked) {
                                    listOf(RoyalGoldSoft, Color.Transparent)
                                } else {
                                    listOf(CrimsonPrimary.copy(alpha = 0.25f), Color.Transparent)
                                }
                            )
                        )
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.WorkspacePremium,
                            contentDescription = null,
                            tint = RoyalGold,
                            modifier = Modifier.size(30.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = when {
                                    uiState.preferences.isVipPasswordUnlocked -> "VIP ఉచిత పాస్ యాక్టివ్ 👑"
                                    uiState.preferences.isSubscriptionActive -> "${uiState.preferences.activePlanTitle} యాక్టివ్ 👑"
                                    else -> "Katha FM VIP ప్రీమియం"
                                },
                                style = MaterialTheme.typography.headlineSmall,
                                color = RoyalGold
                            )
                            Text(
                                text = if (unlocked) {
                                    "అన్ని తెలుగు కథలు ఉచితం • కాయిన్స్ అవసరం లేదు • 100% యాడ్-ఫ్రీ"
                                } else {
                                    "కాయిన్స్ బ్యాలెన్స్: ${uiState.preferences.coinsBalance} • ప్రకటనలు లేని ప్రీమియం అనుభవం"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }
                }
            }
        }

        // 2. VIP Password Free Unlock Card (Required Feature!)
        item(key = "vip_password_card") {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                border = BorderStroke(1.dp, RoyalGold.copy(alpha = 0.55f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .clip(CircleShape)
                                .background(RoyalGoldSoft),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = if (uiState.preferences.isVipPasswordUnlocked) {
                                    Icons.Filled.LockOpen
                                } else {
                                    Icons.Filled.Key
                                },
                                contentDescription = null,
                                tint = RoyalGold
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "VIP పాస్‌వర్డ్ అన్‌లాక్ (No Coins Required)",
                                style = MaterialTheme.typography.titleMedium,
                                color = RoyalGold
                            )
                            Text(
                                text = "పాస్‌వర్డ్ నమోదు చేసి అన్ని తెలుగు కథలను కాయిన్స్ లేకుండా ఉచితంగా వినండి",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary
                            )
                        }
                    }

                    if (uiState.preferences.isVipPasswordUnlocked) {
                        Surface(
                            color = EmeraldSoft,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = EmeraldOffline)
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = "అన్ని కథలు ఉచితంగా అన్‌లాక్ అయ్యాయి!",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = EmeraldOffline
                                    )
                                }
                                OutlinedButton(
                                    onClick = onLockVipPassword,
                                    border = BorderStroke(1.dp, DividerSubtle),
                                    contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp)
                                ) {
                                    Text("లాక్", color = TextSecondary, style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    } else {
                        OutlinedTextField(
                            value = inlinePassword,
                            onValueChange = { inlinePassword = it },
                            label = { Text("VIP పాస్‌వర్డ్ నమోదు చేయండి") },
                            singleLine = true,
                            visualTransformation = if (showPassword) VisualTransformation.None else PasswordVisualTransformation(),
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                            trailingIcon = {
                                IconButton(onClick = { showPassword = !showPassword }) {
                                    Icon(
                                        imageVector = if (showPassword) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                        contentDescription = "పాస్‌వర్డ్ చూపించు",
                                        tint = TextSecondary
                                    )
                                }
                            },
                            isError = uiState.vipPasswordError != null,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = RoyalGold,
                                unfocusedBorderColor = DividerSubtle,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("premium_vip_password_field")
                        )
                        if (uiState.vipPasswordError != null) {
                            Text(
                                text = uiState.vipPasswordError,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Button(
                            onClick = {
                                onVerifyVipPassword(inlinePassword)
                                inlinePassword = ""
                            },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = RoyalGold,
                                contentColor = Color(0xFF1A1200)
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("premium_vip_unlock_button")
                        ) {
                            Text("అన్ని కథలను ఉచితంగా అన్‌లాక్ చేయండి", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // 3. Ad-Free Subscription Plans
        item(key = "plans_heading") {
            Column {
                Text("యాడ్-ఫ్రీ VIP సబ్‌స్క్రిప్షన్ ప్లాన్‌లు", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Text("సురక్షిత UPI / కార్డ్ / నెట్ బ్యాంకింగ్ పేమెంట్ గేట్‌వే", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
            }
        }

        items(TeluguStoryCatalog.subscriptionPlans, key = { it.id }) { plan ->
            val isPopular = plan.id == "vip_annual"
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isPopular) ElevatedCardHighlight else ElevatedCard
                ),
                border = BorderStroke(
                    width = if (isPopular) 1.5.dp else 1.dp,
                    color = if (isPopular) CrimsonPrimary else DividerSubtle
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (plan.badge != null) {
                        Surface(
                            color = if (isPopular) CrimsonPrimary else RoyalGoldSoft,
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Text(
                                text = plan.badge,
                                style = MaterialTheme.typography.labelSmall,
                                color = if (isPopular) Color.White else RoyalGold,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(plan.teluguTitle, style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                            Text(plan.perMonthLabel, style = MaterialTheme.typography.bodySmall, color = RoyalGold)
                        }
                        Text(
                            text = "₹${plan.priceInr}",
                            fontFamily = OutfitFontFamily,
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 26.sp,
                            color = TextPrimary
                        )
                    }
                    Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                        plan.highlights.forEach { bullet ->
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Filled.CheckCircle,
                                    contentDescription = null,
                                    tint = EmeraldOffline,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(bullet, style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                        }
                    }
                    Button(
                        onClick = { onSelectCheckout(CheckoutTarget.Subscription(plan)) },
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = if (isPopular) CrimsonPrimary else ElevatedCardHighlight,
                            contentColor = Color.White
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("subscribe_plan_${plan.id}")
                    ) {
                        Text("₹${plan.priceInr} తో సబ్‌స్క్రైబ్ చేయండి", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // 4. Coin Packs Store
        item(key = "coin_packs_section") {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("కాయిన్స్ రీఛార్జ్ స్టోర్ 🪙", style = MaterialTheme.typography.titleLarge, color = TextPrimary)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    TeluguStoryCatalog.coinPacks.forEach { pack ->
                        Card(
                            onClick = { onSelectCheckout(CheckoutTarget.Coins(pack)) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("coin_pack_${pack.id}"),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                            border = BorderStroke(1.dp, DividerSubtle)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Icon(Icons.Filled.MonetizationOn, contentDescription = null, tint = RoyalGold, modifier = Modifier.size(26.dp))
                                Text(
                                    text = "${pack.coins}",
                                    fontFamily = OutfitFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 20.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = "+${pack.bonusCoins} బోనస్",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = EmeraldOffline
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Surface(
                                    color = CrimsonPrimary,
                                    shape = RoundedCornerShape(8.dp)
                                ) {
                                    Text(
                                        text = "₹${pack.priceInr}",
                                        fontFamily = OutfitFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = Color.White,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5. Recent Payment Receipts (Persisted in Room)
        if (uiState.transactions.isNotEmpty()) {
            item(key = "receipts_header") {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.ReceiptLong, contentDescription = null, tint = TextSecondary)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("పేమెంట్ రసీదులు", style = MaterialTheme.typography.titleMedium, color = TextPrimary)
                }
            }
            items(uiState.transactions, key = { it.transactionId }) { tx ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = ElevatedCard),
                    border = BorderStroke(1.dp, DividerSubtle),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(tx.title, style = MaterialTheme.typography.titleSmall, color = TextPrimary)
                            Text(
                                text = "${tx.paymentMethod} (${tx.maskedInstrument}) • ${tx.transactionId}",
                                style = MaterialTheme.typography.labelSmall,
                                color = TextMuted
                            )
                        }
                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "₹${tx.amountInr}",
                                fontFamily = OutfitFontFamily,
                                fontWeight = FontWeight.Bold,
                                color = EmeraldOffline
                            )
                            Text(tx.status, style = MaterialTheme.typography.labelSmall, color = TextSecondary)
                        }
                    }
                }
            }
        }
    }
}
