package com.example.a30daysapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.a30daysapp.ui.theme.A30DaysAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            A30DaysAppTheme {
                A30dayApp()
            }
        }
    }
}

@Composable
fun A30dayApp(){

}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    A30dayApp()
}