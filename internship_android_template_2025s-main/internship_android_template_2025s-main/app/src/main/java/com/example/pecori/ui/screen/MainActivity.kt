package com.example.pecori.ui.screen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.rememberNavController
import com.example.pecori.navigation.TopNavHost
import com.example.pecori.ui.theme.PecoriTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PecoriApp()
        }
    }
}

@Composable
fun PecoriApp() {
    PecoriTheme {
        val navController = rememberNavController()
        TopNavHost(
            navController = navController,
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMain() {
    PecoriApp()
}
