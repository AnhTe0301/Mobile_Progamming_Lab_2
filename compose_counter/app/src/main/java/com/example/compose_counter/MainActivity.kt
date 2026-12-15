package com.example.compose_counter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // setContent thay cho setContentView(R.layout...): giao diện viết bằng Kotlin, không cần XML
        setContent {
            MaterialTheme {
                Scaffold { padding ->
                    CounterScreen(Modifier.padding(padding))
                }
            }
        }
    }
}

// @Composable = hàm vẽ giao diện. Khi state đổi, Compose tự gọi lại hàm (recomposition)
@OptIn(ExperimentalFoundationApi::class)
@Composable
fun CounterScreen(modifier: Modifier = Modifier) {
    // remember: giữ giá trị qua các lần vẽ lại; mutableStateOf: đổi giá trị -> UI tự cập nhật
    var count by remember { mutableStateOf(0) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Hello World – Jetpack Compose", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("Lê Nguyễn Thảo Anh", fontSize = 18.sp)
        Text("MSSV: 24090028", fontSize = 18.sp)
        Spacer(Modifier.height(32.dp))

        // Bonus: nhấn giữ vào số để reset
        Text(
            text = "$count",
            fontSize = 64.sp,
            fontWeight = FontWeight.Bold,
            color = if (count > 0) Color.Blue else Color.Black,
            modifier = Modifier.combinedClickable(onClick = {}, onLongClick = { count = 0 })
        )
        Spacer(Modifier.height(32.dp))

        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            // Bonus: không cho xuống số âm (nút bị mờ khi count = 0)
            Button(onClick = { count-- }, enabled = count > 0) { Text("−", fontSize = 24.sp) }
            Button(onClick = { count = 0 }) { Text("Reset") }
            Button(onClick = { count++ }) { Text("+", fontSize = 24.sp) }
        }
    }
}
