package com.abdifatah.myfirst.ui.theme.screens.intentscreen

import android.content.Intent
import android.net.Uri
import android.provider.MediaStore
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentScreen(navController: NavController) {
    val context = LocalContext.current
    val primaryColor = Color(0xFF6200EE)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "System Services",
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = primaryColor
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(primaryColor.copy(alpha = 0.1f), Color.White)
                    )
                )
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Inter-App Communication",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier.padding(bottom = 24.dp)
            )

            IntentCard(
                title = "Send SMS",
                description = "Quick message to support",
                icon = Icons.Default.Sms,
                color = Color(0xFF4CAF50)
            ) {
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:0700119612"))
                intent.putExtra("sms_body", "Hello from MyFirstApp!")
                context.startActivity(intent)
            }

            Spacer(modifier = Modifier.height(12.dp))

            IntentCard(
                title = "Phone Call",
                description = "Dial a contact immediately",
                icon = Icons.Default.Call,
                color = Color(0xFF2196F3)
            ) {
                val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:0712345678"))
                context.startActivity(intent)
            }

            Spacer(modifier = Modifier.height(12.dp))

            IntentCard(
                title = "Camera",
                description = "Capture a new photo",
                icon = Icons.Default.PhotoCamera,
                color = Color(0xFFFF9800)
            ) {
                val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
                context.startActivity(intent)
            }

            Spacer(modifier = Modifier.height(12.dp))

            IntentCard(
                title = "Share Content",
                description = "Send data to other apps",
                icon = Icons.Default.Share,
                color = Color(0xFF9C27B0)
            ) {
                val intent = Intent(Intent.ACTION_SEND)
                intent.type = "text/plain"
                intent.putExtra(Intent.EXTRA_TEXT, "Check out this awesome app!")
                context.startActivity(Intent.createChooser(intent, "Share via"))
            }

            Spacer(modifier = Modifier.height(12.dp))

            IntentCard(
                title = "Email Support",
                description = "Send us your feedback",
                icon = Icons.Default.Email,
                color = Color(0xFFF44336)
            ) {
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:support@example.com"))
                intent.putExtra(Intent.EXTRA_SUBJECT, "App Feedback")
                intent.putExtra(Intent.EXTRA_TEXT, "Hello Team,")
                context.startActivity(intent)
            }

            Spacer(modifier = Modifier.height(12.dp))

            IntentCard(
                title = "Sim Toolkit",
                description = "Open carrier services",
                icon = Icons.Default.SettingsCell,
                color = Color(0xFF607D8B)
            ) {
                val simToolKitLaunchIntent = context.packageManager.getLaunchIntentForPackage("com.android.stk")
                simToolKitLaunchIntent?.let { context.startActivity(it) }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IntentCard(
    title: String,
    description: String,
    icon: ImageVector,
    color: Color,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(48.dp),
                shape = RoundedCornerShape(12.dp),
                color = color.copy(alpha = 0.1f)
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    modifier = Modifier.padding(12.dp),
                    tint = color
                )
            }
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.Black
                )
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
            
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = Color.LightGray
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun IntentPreview() {
    IntentScreen(rememberNavController())
}
