package com.abdifatah.myfirst.ui.theme.Safaricom

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

// Refined Safaricom Colors based on the image
val SafaricomGreen = Color(0xFF43B02A)
val SafaricomRed = Color(0xFFE31B23)
val DarkBackground = Color(0xFF0F0F0F)
val CardBackground = Color(0xFF1A1A1A)

@Composable
fun SafaricomScreen(navController: NavController) {
    Scaffold(
        containerColor = DarkBackground,
        floatingActionButton = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 32.dp),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.Bottom
            ) {
                // Scan to Pay Button
                Button(
                    onClick = { },
                    modifier = Modifier
                        .height(50.dp)
                        .weight(1f, fill = false),
                    shape = RoundedCornerShape(25.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1A1A1A)),
                    elevation = ButtonDefaults.buttonElevation(8.dp)
                ) {
                    Icon(Icons.Default.QrCodeScanner, contentDescription = null, tint = SafaricomGreen)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Scan to pay", color = Color.White, fontSize = 14.sp)
                }
                
                Spacer(modifier = Modifier.width(8.dp))

                // Zuri Bot Avatar
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(1.dp, Color.Gray, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(Icons.Default.Face, contentDescription = null, tint = Color.Black)
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
        ) {
            // --- HEADER ---
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    // Profile Image
                    Box(
                        modifier = Modifier
                            .size(45.dp)
                            .clip(CircleShape)
                            .background(Color.Gray)
                    ) {
                        Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.fillMaxSize(), tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = "Good afternoon,", color = Color.Gray, fontSize = 12.sp)
                        Text(text = "Abdifatah 👋", color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    }
                }
                Row {
                    // Notification with Badge
                    Box {
                        IconButton(onClick = { }) {
                            Icon(Icons.Default.NotificationsNone, contentDescription = null, tint = SafaricomGreen)
                        }
                        Box(
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                                .padding(top = 8.dp, end = 8.dp)
                                .size(16.dp)
                                .background(SafaricomRed, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = "10", color = Color.White, fontSize = 9.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Default.Search, contentDescription = null, tint = SafaricomGreen)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- BALANCE CARDS ---
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
            ) {
                BalanceCardRefined(
                    title = "M-PESA Balance",
                    amount = "Ksh 48,840.",
                    borderColor = SafaricomGreen
                )
                Spacer(modifier = Modifier.width(16.dp))
                BalanceCardRefined(
                    title = "My Balance",
                    subtitle = "Airtime",
                    amount = "Ksh 26",
                    borderColor = Color.Cyan
                )
            }

            Spacer(modifier = Modifier.height(12.dp))
            // Page Indicators
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
                Box(modifier = Modifier.size(16.dp, 4.dp).background(SafaricomGreen, RoundedCornerShape(2.dp)))
                Spacer(modifier = Modifier.width(4.dp))
                Box(modifier = Modifier.size(8.dp, 4.dp).background(Color.DarkGray, RoundedCornerShape(2.dp)))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- QUICK ACTIONS ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Quick Actions", color = Color.White, fontWeight = FontWeight.Bold)
                        Text(text = "View all >", color = SafaricomGreen, fontSize = 12.sp)
                    }
                    Spacer(modifier = Modifier.height(20.dp))

                    val actions = listOf(
                        ActionItem("Send Money", Icons.Outlined.Send),
                        ActionItem("Lipa na M-PESA", Icons.Outlined.ShoppingBasket),
                        ActionItem("Withdraw Money", Icons.Outlined.FileDownload),
                        ActionItem("Buy Bundles", Icons.Outlined.SwapVert),
                        ActionItem("Airtime Top up", Icons.Outlined.Call),
                        ActionItem("Tunukiwa Bundles", Icons.Outlined.CardGiftcard),
                        ActionItem("International Transfers", Icons.Outlined.Public),
                        ActionItem("Home Internet", Icons.Outlined.Home)
                    )

                    // 2x4 Grid
                    Column {
                        for (i in 0 until 2) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                for (j in 0 until 4) {
                                    val index = i * 4 + j
                                    QuickActionItemRefined(actions[index])
                                }
                            }
                            if (i == 0) Spacer(modifier = Modifier.height(24.dp))
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- FREQUENTS ---
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = CardBackground),
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "Frequents", color = Color.White, fontWeight = FontWeight.Bold)
                        Icon(Icons.Default.KeyboardArrowUp, contentDescription = null, tint = Color.Gray)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    // Tab Bar Style Selector
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(20.dp))
                            .background(Color(0xFF252525))
                    ) {
                        Box(modifier = Modifier.weight(1f).height(40.dp).clip(RoundedCornerShape(20.dp)).background(SafaricomGreen), contentAlignment = Alignment.Center) {
                            Text("Apps", color = Color.White, fontSize = 14.sp)
                        }
                        Box(modifier = Modifier.weight(1f).height(40.dp), contentAlignment = Alignment.Center) {
                            Text("Send", color = Color.Gray, fontSize = 14.sp)
                        }
                        Box(modifier = Modifier.weight(1f).height(40.dp), contentAlignment = Alignment.Center) {
                            Text("Pay", color = Color.Gray, fontSize = 14.sp)
                        }
                        Box(modifier = Modifier.weight(1f).height(40.dp), contentAlignment = Alignment.Center) {
                            Text("Bundles", color = Color.Gray, fontSize = 14.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.GridView, contentDescription = null, tint = SafaricomGreen, modifier = Modifier.size(40.dp))
                        Spacer(modifier = Modifier.width(16.dp))
                        Column {
                            Text(text = "It looks like you're starting fresh here. Explore Apps now", color = Color.LightGray, fontSize = 12.sp)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "Explore Apps ->", color = SafaricomGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // --- EXPLORE & DISCOVER ---
            Text(text = "Explore & Discover Deals 🔥", color = Color.White, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SafaricomGreen)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(20.dp)) {
                    Text(
                        text = "WHY YOU MAY NEED TO LOG IN AGAIN TO MINI APPS",
                        color = Color.White,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 18.sp,
                        modifier = Modifier.fillMaxWidth(0.7f)
                    )
                }
            }
            Spacer(modifier = Modifier.height(100.dp)) // Padding for floating buttons
        }
    }
}

@Composable
fun BalanceCardRefined(title: String, subtitle: String? = null, amount: String, borderColor: Color) {
    Card(
        modifier = Modifier
            .width(260.dp)
            .height(140.dp)
            .border(1.dp, borderColor.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = CardBackground),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = title, color = SafaricomGreen, fontSize = 12.sp)
            if (subtitle != null) {
                Text(text = subtitle, color = Color.Gray, fontSize = 11.sp)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = amount, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.width(8.dp))
                Icon(Icons.Default.Visibility, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.weight(1f))
            OutlinedButton(
                onClick = { },
                modifier = Modifier.fillMaxWidth().height(36.dp),
                border = ButtonDefaults.outlinedButtonBorder.copy(width = 1.dp, brush = androidx.compose.ui.graphics.SolidColor(if (subtitle == null) SafaricomGreen.copy(alpha = 0.5f) else Color.DarkGray)),
                shape = RoundedCornerShape(8.dp),
                contentPadding = PaddingValues(0.dp)
            ) {
                Text(text = if (subtitle == null) "View statements" else "Top up", color = if (subtitle == null) SafaricomGreen else Color.LightGray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun QuickActionItemRefined(item: ActionItem) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.width(75.dp)
    ) {
        Box(
            modifier = Modifier
                .size(45.dp)
                .border(1.dp, Color.Gray.copy(alpha = 0.2f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(item.icon, contentDescription = null, tint = SafaricomRed, modifier = Modifier.size(22.dp))
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = item.title,
            color = Color.LightGray,
            fontSize = 10.sp,
            textAlign = TextAlign.Center,
            lineHeight = 12.sp
        )
    }
}

data class ActionItem(val title: String, val icon: ImageVector)

@Preview
@Composable
fun SafaricomScreenPreview() {
    SafaricomScreen(rememberNavController())
}
