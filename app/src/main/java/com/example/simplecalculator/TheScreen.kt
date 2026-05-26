package com.example.simplecalculator

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ColumnScope.ThisScreen(
    input: String
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .weight(0.35f)
            .background(Color(0xFFE5E5E5))
            .padding(16.dp),

        contentAlignment = Alignment.BottomEnd
    ) {

        Text(
            text = input,
            fontSize = 48.sp,
            textAlign = TextAlign.End
        )
    }
}



@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PreviewThisScreen(){
    Column(Modifier.fillMaxSize()){
        ThisScreen("")
        Box(Modifier.weight(0.65f)){

        }
    }
}