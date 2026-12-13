package com.example.dailyjoytracker.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.dailyjoytracker.ui.components.RoutineItem

@Preview(showSystemUi = true)
@Composable
fun RoutinesScreenPreview() {
    RoutinesScreen()
}

@Composable
fun RoutinesScreen() {
    val routines = listOf(
        "Wake up",
        "Morning Exercise",
        "Breakfast",
        "Go to Office",
        "Lunch",
        "Evening Walk",
        "Dinner",
        "Sleep",
        "Wake up",
        "Morning Exercise",
        "Breakfast",
        "Go to Office",
        "Lunch",
        "Evening Walk",
        "Dinner",
        "Sleep"
    )

    Scaffold(

    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {

            item {
                Column {
                    Text(text = "SATURDAY, NOV 14")

                    Text(
                        text = "Your routines",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = Color.White
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 4.dp
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Add a routine",
                            fontWeight = FontWeight.Bold
                        )

                        val textRoutineState = rememberTextFieldState()

                        OutlinedTextField(
                            modifier = Modifier.fillMaxWidth(),
                            state = textRoutineState,
                            placeholder = { Text("e.g. Drink a glass of milk") },
                            lineLimits = TextFieldLineLimits.SingleLine,
                            shape = RoundedCornerShape(16.dp),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF0099D6),
                                unfocusedBorderColor = Color.Gray,
                                errorBorderColor = Color.Red,
                                disabledBorderColor = Color.LightGray
                            )
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Time")
                                val textTimeState = rememberTextFieldState()
                                OutlinedTextField(
                                    modifier = Modifier.fillMaxWidth(),
                                    state = textTimeState,
                                    lineLimits = TextFieldLineLimits.SingleLine,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF0099D6),
                                        unfocusedBorderColor = Color.Gray,
                                        errorBorderColor = Color.Red,
                                        disabledBorderColor = Color.LightGray
                                    )
                                )
                            }

                            Column(
                                modifier = Modifier.weight(1f)
                            ) {
                                Text("Minutes")
                                val textMinuteState = rememberTextFieldState()
                                OutlinedTextField(
                                    modifier = Modifier.fillMaxWidth(),
                                    state = textMinuteState,
                                    lineLimits = TextFieldLineLimits.SingleLine,
                                    shape = RoundedCornerShape(16.dp),
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = Color(0xFF0099D6),
                                        unfocusedBorderColor = Color.Gray,
                                        errorBorderColor = Color.Red,
                                        disabledBorderColor = Color.LightGray
                                    )
                                )
                            }
                        }

                        Button(
                            onClick = {},
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text("Add routine")
                        }
                    }
                }
            }

            items(routines) { routine ->
                RoutineItem(false, routine)
            }
        }
    }
}