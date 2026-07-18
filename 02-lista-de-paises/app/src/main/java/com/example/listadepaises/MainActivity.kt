// Nombre: Rafael Gomez
// Lo que mas me costo fue ver como hacer los detalles de los paises,
// asi que hice esa lista gigante jajaja
 package com.example.listadepaises

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listadepaises.ui.theme.ListadePaisesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ListadePaisesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    CountryListScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun CountryListScreen(modifier: Modifier = Modifier) {

    // cada pais tiene nombre y una descripcion corta
    val listaPaises = mapOf(
        "Argentina" to "Tierra del tango y el asado",
        "Bolivia" to "El país más alto del mundo",
        "Brasil" to "Famoso por el carnaval y el fútbol",
        "Chile" to "País largo y angosto en Sudamérica",
        "Colombia" to "Tierra de café y flores",
        "Costa Rica" to "Pura vida y naturaleza",
        "Cuba" to "Isla famosa por su música y ron",
        "Ecuador" to "Tiene las islas Galápagos",
        "El Salvador" to "El país más pequeño de Centroamérica",
        "España" to "Famosa por la paella y el flamenco",
        "Estados Unidos" to "La economía más grande del mundo",
        "Francia" to "Hogar de la Torre Eiffel",
        "Guatemala" to "Tierra de los mayas",
        "Honduras" to "Tiene las ruinas de Copán",
        "Italia" to "Cuna de la pizza y la pasta",
        "Japón" to "Tecnología y tradición samurái",
        "México" to "Famoso por los tacos y el mariachi",
        "Nicaragua" to "Tiene el lago más grande de Centroamérica",
        "Panamá" to "Hogar del canal más famoso del mundo",
        "Paraguay" to "País sin salida al mar",
        "Perú" to "Tierra de Machu Picchu",
        "Portugal" to "Exploradores del siglo XV",
        "República Dominicana" to "Playas de arena blanca",
        "Uruguay" to "El país más tranquilo de Sudamérica",
        "Venezuela" to "Tiene el Salto Ángel más alto del mundo",
        "Alemania" to "Famosa por la cerveza y los autos",
        "Australia" to "Hogar del canguro y el koala",
        "Canadá" to "El segundo país más grande del mundo",
        "China" to "La muralla más larga del mundo",
        "Corea del Sur" to "Famosa por el K-pop y el kimchi",
        "India" to "Tiene el Taj Mahal",
        "Rusia" to "El país más grande del mundo",
        "Turquía" to "Entre Europa y Asia",
        "Egipto" to "Tierra de las pirámides",
        "Sudáfrica" to "Tiene tres capitales",
        "Nigeria" to "El país más poblado de África",
        "Kenia" to "Famosa por el safari",
        "Marruecos" to "Puerta de entrada a África"
    )

    val favoritos = remember { mutableStateListOf<String>() }
    var verFavoritos by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {

        Button(
            onClick = { verFavoritos = !verFavoritos },
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Text(if (verFavoritos) "Ver todos" else "Ver favoritos")
        }

        if (verFavoritos && favoritos.isEmpty()) {
            Text("No tienes favoritos todavia", modifier = Modifier.padding(10.dp))
        } else {
            val listaActual = if (verFavoritos) favoritos else listaPaises.keys.toList()

            LazyColumn {
                items(listaActual) { pais ->
                    CountryCard(
                        pais = pais,
                        descripcion = listaPaises[pais] ?: "",
                        esFavorito = favoritos.contains(pais),
                        onFavoritoClick = {
                            if (favoritos.contains(pais)) {
                                favoritos.remove(pais)
                            } else {
                                favoritos.add(pais)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun CountryCard(pais: String, descripcion: String, esFavorito: Boolean, onFavoritoClick: () -> Unit) {

    val context = LocalContext.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (esFavorito) Color(0xFFFFE082) else Color.White
        )
    ) {
        Row(
            modifier = Modifier.padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text = pais)
            }

            Button(
                onClick = {
                    // muestra el nombre y la descripcion en el toast
                    Toast.makeText(context, "$pais: $descripcion", Toast.LENGTH_LONG).show()
                }
            ) {
                Text("Detalles")
            }

            Spacer(modifier = Modifier.width(6.dp))

            Button(
                onClick = onFavoritoClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (esFavorito) Color.Red else Color.Gray
                )
            ) {
                Text(if (esFavorito) "♥" else "♡")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewPantalla() {
    ListadePaisesTheme {
        CountryListScreen()
    }
}