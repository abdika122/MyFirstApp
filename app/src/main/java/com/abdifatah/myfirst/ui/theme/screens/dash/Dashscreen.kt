package com.abdifatah.myfirst.ui.theme.screens.dash

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.abdifatah.myfirst.R
import com.abdifatah.myfirst.navigation.ROUTE_HOME
import com.abdifatah.myfirst.ui.theme.blue
import com.abdifatah.myfirst.ui.theme.green
import com.abdifatah.myfirst.ui.theme.neworange
import com.abdifatah.myfirst.ui.theme.yellow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashScreen(navController: NavController) {
    var selectedIndex by remember { mutableStateOf(0) }

    Scaffold(
        bottomBar = {
            NavigationBar(containerColor = neworange) {
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                    label = { Text("Home") },
                    selected = selectedIndex == 0,
                    onClick = {
                        selectedIndex = 0
                        navController.navigate(ROUTE_HOME)
                    }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.AddCircle, contentDescription = "Add") },
                    label = { Text("Add") },
                    selected = selectedIndex == 1,
                    onClick = { selectedIndex = 1 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Favorite, contentDescription = "Favorites") },
                    label = { Text("Favorites") },
                    selected = selectedIndex == 2,
                    onClick = { selectedIndex = 2 }
                )
                NavigationBarItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                    label = { Text("Profile") },
                    selected = selectedIndex == 3,
                    onClick = { selectedIndex = 3 }
                )
            }
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { /* Add action */ },
                containerColor = neworange
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add")
            }
        },
        content = { paddingValues ->
            Column(
                modifier = Modifier
                    .padding(paddingValues)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
            ) {
                // Header Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(380.dp),
                    shape = RoundedCornerShape(bottomStart = 20.dp, bottomEnd = 20.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(text = "Hi Abdifatah", fontSize = 28.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(text = "Here are my projects", fontSize = 18.sp, color = Color.Gray)

                        Spacer(modifier = Modifier.height(20.dp))

                        // Horizontal Scrolling Row
                        Row(
                            modifier = Modifier
                                .horizontalScroll(rememberScrollState())
                        ) {
                            // Project Card 1
                            ProjectCard(
                                title = "Cryptocurrency",
                                subTitle = "Landing Page",
                                links = "12 Links",
                                color = blue,
                                icon = Icons.Default.CurrencyExchange
                            )

                            Spacer(modifier = Modifier.width(16.dp))

                            // Project Card 2
                            ProjectCard(
                                title = "Statistics",
                                subTitle = "Dashboard",
                                links = "12 Links",
                                color = yellow,
                                icon = Icons.Default.BarChart
                            )

                            Spacer(modifier = Modifier.width(16.dp))

                            // Project Card 3
                            ProjectCard(
                                title = "About",
                                subTitle = "Company Info",
                                links = "5 Links",
                                color = green,
                                icon = Icons.Default.Info
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "Personal Tasks",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Task Card 1
                    TaskCard(
                        title = "NDA Review for website",
                        time = "Today . 10pm",
                        icon = Icons.Default.VideoCall
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Task Card 2
                    TaskCard(
                        title = "Email Reply for Green Project",
                        time = "Today . 11pm",
                        icon = Icons.Default.Email
                    )
                }
            }
        }
    )
}

@Composable
fun ProjectCard(title: String, subTitle: String, links: String, color: Color, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(
        modifier = Modifier
            .width(160.dp)
            .height(250.dp),
        colors = CardDefaults.cardColors(containerColor = color),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(60.dp),
                tint = Color.White
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = title, color = Color.White, fontSize = 16.sp, fontWeight = FontWeight.Bold)
            Text(text = subTitle, color = Color.White, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = links, color = Color.White, fontSize = 14.sp)
        }
    }
}

@Composable
fun TaskCard(title: String, time: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(80.dp),
        elevation = CardDefaults.cardElevation(2.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(40.dp),
                tint = Color.Gray
            )
            Spacer(modifier = Modifier.width(16.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = time, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DashPreview() {
    DashScreen(rememberNavController())
}
