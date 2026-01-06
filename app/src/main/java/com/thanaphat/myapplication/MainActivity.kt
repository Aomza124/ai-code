package com.thanaphat.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.thanaphat.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState) // แก้ไขจุดที่ผิด: ลบเครื่องหมาย ? ออกจาก Bundle
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // เรียกใช้งาน UI หลักที่เราสร้างไว้
                    MySimpleApp(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun MySimpleApp(modifier: Modifier = Modifier) {
    // 1. TextView: ใช้ state เก็บข้อความเพื่อแสดงผล
    var message by remember { mutableStateOf("กดปุ่มเพื่อดูข้อความ") }

    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // แสดงข้อความ (TextView)
        Text(
            text = message,
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // 2. Button & 3. Event เมื่อกดปุ่ม
        Button(onClick = {
            // เมื่อกดปุ่ม จะเปลี่ยนข้อความในตัวแปร message
            message = "สวัสดี!"
        }) {
            Text(text = "คลิกที่นี่")
        }
    }
}