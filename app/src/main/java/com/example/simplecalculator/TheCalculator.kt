package com.example.simplecalculator

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.tooling.preview.Preview

@Composable
fun ThisCalculator() {
    var input by remember {
        mutableStateOf("")
    }
    Column {

        ThisScreen(
            input = input
        )

        ThisKeypad(
            input = input, onKeyPressed = { key ->
                if(key == "C"){
                    input = ""
                }
                else if(key == "CE"){
                    input = input.dropLast(1)
                }
                else if(key == "="){
                    if(input.contains("+")){
                        val numbers = input.split("+")
                        val firstNumber = numbers[0].toInt()
                        val secondNumber = numbers[1].toInt()
                        val answer = firstNumber + secondNumber
                        input = answer.toString()
                    }
                    else if(input.contains("-")){
                        val numbers = input.split("-")
                        val firstNumber = numbers[0].toInt()
                        val secondNumber = numbers[1].toInt()
                        val answer = firstNumber - secondNumber
                        input = answer.toString()
                    }
                    else if(input.contains("x")){
                        val numbers = input.split("x")
                        val firstNumber = numbers[0].toInt()
                        val secondNumber = numbers[1].toInt()
                        val answer = firstNumber * secondNumber
                        input = answer.toString()
                    }
                    else if(input.contains("/")){
                        val numbers = input.split("/")
                        val firstNumber = numbers[0].toInt()
                        val secondNumber = numbers[1].toInt()
                        val answer = firstNumber / secondNumber
                        input = answer.toString()
                    }
                }
                else{
                    input += key
                }
            }
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewThisCalculator(){
    ThisCalculator()
}