package com.abdifatah.myfirst.ui.theme.screens.homescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abdifatah.myfirst.R
import com.abdifatah.myfirst.navigation.ROUTE_CALCULATOR
import com.abdifatah.myfirst.navigation.ROUTE_DASHBOARD
import com.abdifatah.myfirst.navigation.ROUTE_INTENT
import com.abdifatah.myfirst.navigation.ROUTE_REGISTER
import com.abdifatah.myfirst.navigation.ROUTE_SAFARICOM

import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ElevatedButton
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign

@Composable
fun Homescreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color.White, Color(0xFFF5F5F5))
                )
            )
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        Spacer(modifier = Modifier.height(40.dp))

        Text(
            text = "MANCHESTER UNITED",
            color = Color(0xFFDA291C),
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            textAlign = TextAlign.Center
        )

        Text(
            text = "OFFICIAL APP",
            color = Color.DarkGray,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 4.sp
        )

        Spacer(modifier = Modifier.height(40.dp))

        Image(
            painter = painterResource(id = R.drawable.man_u),
            contentDescription = "Logo",
            modifier = Modifier.size(200.dp)
        )

        Spacer(modifier = Modifier.height(60.dp))

        HomeMenuButton(
            text = "START JOURNEY",
            color = Color(0xFFDA291C),
            onClick = { navController.navigate(ROUTE_REGISTER) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeMenuButton(
            text = "DASHBOARD",
            color = Color.Black,
            onClick = { navController.navigate(ROUTE_DASHBOARD) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeMenuButton(
            text = "SYSTEM INTENTS",
            color = Color(0xFF333333),
            onClick = { navController.navigate(ROUTE_INTENT) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeMenuButton(
            text = "SMART CALCULATOR",
            color = Color(0xFF0052CC),
            onClick = { navController.navigate(ROUTE_CALCULATOR) }
        )

        Spacer(modifier = Modifier.height(16.dp))

        HomeMenuButton(
            text = "SAFARICOM UI",
            color = Color(0xFF43B02A),
            onClick = { navController.navigate(ROUTE_SAFARICOM) }
        )
        
        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun HomeMenuButton(text: String, color: Color, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp),
        colors = ButtonDefaults.buttonColors(containerColor = color),
        shape = RoundedCornerShape(12.dp),
        elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
    }
}

@Preview(showBackground = true)
@Composable
fun HomescreenPreview() {
    Homescreen(rememberNavController())
}

