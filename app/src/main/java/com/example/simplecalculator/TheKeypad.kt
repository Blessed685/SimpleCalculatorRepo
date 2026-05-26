package com.example.simplecalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ColumnScope.ThisKeypad(
    input: String,
    onKeyPressed: (String) -> Unit
){
    Row(
        Modifier
            .weight(0.65f)
            .fillMaxSize()
            .background(Color.Yellow)
    ){
        Column(
            Modifier
                .fillMaxSize()
                .weight(1f)
        ){
            ThisKeys("1", onKeyPressed)
            ThisKeys("4", onKeyPressed)
            ThisKeys("7", onKeyPressed)
            ThisKeys("0", onKeyPressed, boxWeightParam = 2f)
        }

        Column(
            Modifier
                .fillMaxSize()
                .weight(1f)
        ){
            ThisKeys("2", onKeyPressed)
            ThisKeys("5", onKeyPressed)
            ThisKeys("8", onKeyPressed)
            ThisKeys("-", onKeyPressed)
            ThisKeys("/", onKeyPressed)
        }

        Column(
            Modifier
                .fillMaxSize()
                .weight(1f)
        ){
            ThisKeys("3", onKeyPressed)
            ThisKeys("6", onKeyPressed)
            ThisKeys("9", onKeyPressed)
            ThisKeys("+", onKeyPressed)
            ThisKeys("x", onKeyPressed)
        }

        Column(
            Modifier
                .fillMaxSize()
                .weight(1f)
        ){
            ThisKeys("C", onKeyPressed)
            ThisKeys("CE", onKeyPressed)
            ThisKeys(".", onKeyPressed)
            ThisKeys("=", onKeyPressed, boxWeightParam = 2f)
        }
    }
}

@Composable
fun ColumnScope.ThisKeys(
    keyLabel: String = "-",
    onKeyPressed: (String) -> Unit,
    labelColor: Color = Color.Black,
    boxWeightParam: Float = 1f
){
    Box(
        Modifier
            .fillMaxSize()
            .weight(boxWeightParam)
            .padding(horizontal = 5.dp, vertical = 5.dp)
            .background(Color.LightGray)
            .clickable {

                onKeyPressed(keyLabel)

            },

        contentAlignment = Alignment.Center
    ){
        Text(
            text = keyLabel,
            color = labelColor,
            fontSize = 25.sp
        )
    }
}


@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewThisKeypad(){
    Column(){
        Box(Modifier
            .fillMaxSize()
            .weight(0.35f)
//            .background(Color.Gray)
        ){

        }
        ThisKeypad(input = "", onKeyPressed = {})
    }
}