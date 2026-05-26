package com.example.simplecalculator

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

@Composable
fun CalculatorScreen() {
    var input by remember { mutableStateOf("") }

    // Then you pass input to your UI and handle button clicks to modify it.
    Text(text = input)

    // Your keypad buttons here, each updating 'input' when clicked.
}
