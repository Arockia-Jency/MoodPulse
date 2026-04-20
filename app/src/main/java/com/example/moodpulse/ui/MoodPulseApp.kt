package com.example.moodpulse.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
@Composable
fun MoodPulseApp(modifier: Modifier = Modifier) {
    var input by remember { mutableStateOf(TextFieldValue("")) }
    var currentMoodText by remember { mutableStateOf("calm") }
    val context = LocalContext.current
    val palette = remember(currentMoodText) { inferMoodPalette(currentMoodText) }

    MoodPulseScaffold(
        modifier = modifier.fillMaxSize(),
        palette = palette,
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 18.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .imePadding(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "MoodPulse",
                style = MaterialTheme.typography.headlineMedium,
                color = palette.onTopText,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Type a mood (or a sentence) and watch the background pulse.",
                style = MaterialTheme.typography.bodyMedium,
                color = palette.onTopText.copy(alpha = 0.85f),
            )

            Spacer(Modifier.height(22.dp))

            // CORRECTED TEXTFIELD START
            OutlinedTextField(
                value = input,
                onValueChange = { input = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(MaterialTheme.shapes.medium),
                label = { Text("How are you feeling?") },
                placeholder = { Text("e.g. anxious, excited, sad, peaceful…") },
                singleLine = false,
                minLines = 3,
                maxLines = 6,
                textStyle = TextStyle(color = Color.White, fontWeight = FontWeight.Bold),
                colors = OutlinedTextFieldDefaults.colors(
                    // Label Colors
                    focusedLabelColor = Color.Yellow,
                    unfocusedLabelColor = Color.Gray,

                    // Placeholder Colors
                    focusedPlaceholderColor = Color.LightGray,
                    unfocusedPlaceholderColor = Color.DarkGray,

                    // Border/Indicator Colors
                    focusedBorderColor = Color.Cyan,
                    unfocusedBorderColor = Color.White,

                    // Cursor Color
                    cursorColor = Color.White
                )
            )
            // CORRECTED TEXTFIELD END

            Spacer(Modifier.height(12.dp))

            Button(
                onClick = {
                    val text = input.text.trim()

                    if (text.isEmpty()){
                        Toast.makeText(
                            context,
                            "Please enter how you are feeling!",
                            Toast.LENGTH_SHORT
                        ).show()
                    } else {
                        currentMoodText = text
                    }

                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = palette.accent,
                    contentColor = palette.onAccent,
                ),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Text("Pulse")
            }

            Spacer(Modifier.height(16.dp))

            Text(
                text = "Detected vibe: ${palette.label}",
                style = MaterialTheme.typography.titleMedium,
                color = palette.onTopText,
            )
        }
    }
}

