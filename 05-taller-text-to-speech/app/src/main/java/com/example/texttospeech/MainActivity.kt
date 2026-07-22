package com.example.texttospeech

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.Voice
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TextToSpeechScreen()
            }
        }
    }
}

@Composable
fun rememberTTS(): TextToSpeech {

    val context = LocalContext.current

    return remember {
        TextToSpeech(context, null)
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TextToSpeechScreen() {

    var text by remember { mutableStateOf("") }

    val tts = rememberTTS()

    var voices by remember { mutableStateOf(listOf<Voice>()) }
    var selectedVoice by remember { mutableStateOf<Voice?>(null) }
    var expanded by remember { mutableStateOf(false) }

    // 🔥 ESPERAR A QUE EL MOTOR ESTÉ LISTO
    LaunchedEffect(tts) {

        while (true) {

            val v = tts.voices

            if (!v.isNullOrEmpty()) {

                voices = v.filter {
                    it.locale.language == "es"
                }.sortedBy { it.name }

                break
            }

            kotlinx.coroutines.delay(300)
        }
    }

    Box(Modifier.fillMaxSize()) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text("Texto a Voz", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text("Escribe aquí...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
            )

            Spacer(Modifier.height(16.dp))

            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {

                OutlinedTextField(
                    value = selectedVoice?.let {
                        "${it.locale.displayName} - ${it.name}"
                    } ?: "Voces en español",
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    label = { Text("Voz") }
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {

                    voices.forEach { voice ->

                        DropdownMenuItem(
                            text = {
                                Text("${voice.locale.displayName} - ${voice.name}")
                            },
                            onClick = {
                                selectedVoice = voice
                                tts.voice = voice
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(Modifier.height(20.dp))

            Row {

                Button(onClick = {
                    tts.speak(text, TextToSpeech.QUEUE_FLUSH, null, "id")
                }) {
                    Text("Hablar")
                }

                Spacer(Modifier.width(12.dp))

                Button(onClick = {
                    text = ""
                    tts.stop()
                }) {
                    Text("Borrar")
                }
            }
        }

        Text(
            text = "Juan Zhu - Rafael Gómez",
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(12.dp)
        )
    }
}