package com.abdifatah.myfirst.ui.theme.screens.calculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.SentimentVeryDissatisfied
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController

@Composable
fun CalculatorScreen(navController: NavHostController) {
    var firstnum by remember { mutableStateOf(TextFieldValue("")) }
    var secondnum by remember { mutableStateOf(TextFieldValue("")) }
    var answer by remember { mutableStateOf("Ready to fail?") }
    var insult by remember { mutableStateOf("Enter numbers if you can read.") }
    
    val pinkNeon = Color(0xFFFF007F)
    val deepPurple = Color(0xFF23004D)
    val electricBlue = Color(0xFF00FFFF)

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top,
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(deepPurple, Color.Black)
                )
            )
            .verticalScroll(rememberScrollState())
            .padding(20.dp)
    ) {
        Spacer(modifier = Modifier.height(30.dp))
        
        Text(
            text = "STUPID CALCULATOR",
            color = pinkNeon,
            fontSize = 35.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.1f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = answer,
                    color = electricBlue,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = insult,
                    color = Color.Yellow,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Light
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = firstnum,
            label = { Text("Num 1 (Easy part)", color = Color.Gray) },
            textStyle = TextStyle(color = Color.White, fontSize = 20.sp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { firstnum = it },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = pinkNeon,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = pinkNeon
            )
        )
        
        Spacer(modifier = Modifier.height(20.dp))

        OutlinedTextField(
            value = secondnum,
            label = { Text("Num 2 (Concentrate!)", color = Color.Gray) },
            textStyle = TextStyle(color = Color.White, fontSize = 20.sp),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            onValueChange = { secondnum = it },
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedIndicatorColor = pinkNeon,
                unfocusedIndicatorColor = Color.Gray,
                cursorColor = pinkNeon
            )
        )

        Spacer(modifier = Modifier.height(40.dp))

        val buttonModifier = Modifier
            .weight(1f)
            .height(70.dp)
            .padding(4.dp)

        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = {
                    val n1 = firstnum.text.toDoubleOrNull()
                    val n2 = secondnum.text.toDoubleOrNull()
                    if (n1 != null && n2 != null) {
                        answer = (n1 + n2).toString()
                        insult = "Even a toddler knows that."
                    } else {
                        answer = "ERR"
                        insult = "Type numbers, genius."
                    }
                },
                modifier = buttonModifier,
                colors = ButtonDefaults.buttonColors(containerColor = pinkNeon),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("+", fontSize = 30.sp, color = Color.White)
            }

            OutlinedButton(
                onClick = {
                    val n1 = firstnum.text.toDoubleOrNull()
                    val n2 = secondnum.text.toDoubleOrNull()
                    if (n1 != null && n2 != null) {
                        answer = (n1 - n2).toString()
                        insult = "Hard math for you, huh?"
                    } else {
                        answer = "ERR"
                        insult = "Brain not found?"
                    }
                },
                modifier = buttonModifier,
                colors = ButtonDefaults.buttonColors(containerColor = pinkNeon),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("-", fontSize = 30.sp, color = Color.White)
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            OutlinedButton(
                onClick = {
                    val n1 = firstnum.text.toDoubleOrNull()
                    val n2 = secondnum.text.toDoubleOrNull()
                    if (n1 != null && n2 != null) {
                        answer = (n1 * n2).toString()
                        insult = "Impressive... for a bot."
                    } else {
                        answer = "ERR"
                        insult = "Empty head, empty fields."
                    }
                },
                modifier = buttonModifier,
                colors = ButtonDefaults.buttonColors(containerColor = pinkNeon),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("*", fontSize = 30.sp, color = Color.White)
            }

            OutlinedButton(
                onClick = {
                    val n1 = firstnum.text.toDoubleOrNull()
                    val n2 = secondnum.text.toDoubleOrNull()
                    if (n1 != null && n2 != null) {
                        if (n2 != 0.0) {
                            answer = (n1 / n2).toString()
                            insult = "Is that all you got?"
                        } else {
                            answer = "∞"
                            insult = "Trying to break reality?"
                        }
                    } else {
                        answer = "ERR"
                        insult = "Just... wow."
                    }
                },
                modifier = buttonModifier,
                colors = ButtonDefaults.buttonColors(containerColor = pinkNeon),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("/", fontSize = 30.sp, color = Color.White)
            }
        }
        
        Spacer(modifier = Modifier.height(30.dp))
        
        Icon(
            imageVector = Icons.Default.SentimentVeryDissatisfied,
            contentDescription = null,
            tint = Color.Gray.copy(alpha = 0.5f),
            modifier = Modifier.size(50.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun CalculatorScreenPreview() {
    CalculatorScreen(rememberNavController())
}
