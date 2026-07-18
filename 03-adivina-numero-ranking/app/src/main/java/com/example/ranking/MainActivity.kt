// Rafael Gomez
package com.example.ranking

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    App()
                }
            }
        }
    }
}

@Composable
fun App() {
    var pantalla by remember { mutableStateOf("juego") }
    if (pantalla == "juego") {
        Juego(irRanking = { pantalla = "ranking" })
    } else {
        Ranking(volver = { pantalla = "juego" })
    }
}

@Composable
fun Juego(irRanking: () -> Unit) {
    val context = LocalContext.current
    var secreto by remember { mutableStateOf((1..100).random()) }
    var intentos by remember { mutableStateOf(3) }
    var tiempo by remember { mutableStateOf(0) }
    var jugando by remember { mutableStateOf(true) }
    var mensaje by remember { mutableStateOf("") }
    var entrada by remember { mutableStateOf("") }

    LaunchedEffect(jugando) {
        while (jugando) {
            delay(1000)
            tiempo++
        }
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Adivina el Numero", fontSize = 24.sp)
        Spacer(Modifier.height(8.dp))
        Text("Numero del 1 al 100", fontSize = 14.sp)
        Spacer(Modifier.height(20.dp))
        Text("Tiempo: $tiempo seg", fontSize = 18.sp)
        Spacer(Modifier.height(8.dp))
        Text("Intentos: $intentos", fontSize = 18.sp)
        Spacer(Modifier.height(20.dp))

        OutlinedTextField(
            value = entrada,
            onValueChange = { if (it.all { c -> c.isDigit() }) entrada = it },
            label = { Text("Escribe un numero") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            enabled = jugando
        )

        Spacer(Modifier.height(10.dp))

        Button(onClick = {
            if (entrada.isEmpty()) { mensaje = "Escribe un numero"; return@Button }
            val numero = entrada.toInt()
            if (numero < 1 || numero > 100) { mensaje = "Solo del 1 al 100"; return@Button }

            var acerto = false
            var i = 0
            while (i < 1) {
                if (numero == secreto) acerto = true
                i++
            }

            if (acerto) {
                mensaje = "Ganaste! El numero era $secreto"
                jugando = false
                guardar(context, tiempo)
            } else {
                intentos--
                if (intentos > 0) {
                    mensaje = if (numero < secreto) "El numero es MAYOR, intenta uno mas alto"
                    else "El numero es MENOR, intenta uno mas bajo"
                } else {
                    mensaje = "Perdiste. El numero era $secreto"
                    jugando = false
                }
            }
            entrada = ""
        }, enabled = jugando) {
            Text("Validar")
        }

        Spacer(Modifier.height(20.dp))
        Text(mensaje, fontSize = 16.sp)
        Spacer(Modifier.height(20.dp))

        Button(onClick = { irRanking() }) { Text("Ver Ranking") }
        Spacer(Modifier.height(10.dp))
        Button(onClick = {
            secreto = (1..100).random()
            intentos = 3
            tiempo = 0
            mensaje = ""
            entrada = ""
            jugando = true
        }) { Text("Nuevo Juego") }
    }
}

@Composable
fun Ranking(volver: () -> Unit) {
    val context = LocalContext.current
    val prefs = context.getSharedPreferences("ranking", Context.MODE_PRIVATE)
    val datos = prefs.getString("lista", "") ?: ""
    val lista = if (datos.isEmpty()) listOf("No hay registros todavia")
    else datos.split("|").mapIndexed { i, s -> "${i + 1}. $s" }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {
        Text("Ranking", fontSize = 22.sp)
        Spacer(Modifier.height(20.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(lista) { Text(it, fontSize = 16.sp, modifier = Modifier.padding(8.dp)) }
        }
        Button(onClick = { volver() }, modifier = Modifier.fillMaxWidth()) {
            Text("Volver")
        }
    }
}

fun guardar(context: Context, segundos: Int) {
    val prefs = context.getSharedPreferences("ranking", Context.MODE_PRIVATE)
    val datos = prefs.getString("lista", "") ?: ""
    val nuevo = "Rafael - $segundos seg"
    val resultado = if (datos.isEmpty()) nuevo else "$datos|$nuevo"
    prefs.edit().putString("lista", resultado).apply()
}