package com.example.moodpulse

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.moodpulse.ui.theme.MoodPulseTheme
import com.example.moodpulse.ui.MoodPulseApp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MoodPulseTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    MoodPulseApp()
                }
            }
        }
    }
}