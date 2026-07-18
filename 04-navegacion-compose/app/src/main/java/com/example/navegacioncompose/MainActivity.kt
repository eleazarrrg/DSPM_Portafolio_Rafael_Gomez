package com.example.navegacioncompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.*
import androidx.navigation.compose.*

sealed class Screen(val route: String) {
    object Home     : Screen("home")
    object Profile  : Screen("profile")
    object Settings : Screen("settings")
    object Details  : Screen("details/{message}") {
        fun createRoute(msg: String) = "details/$msg"
    }
}

data class NavItem(val label: String, val icon: ImageVector, val route: String)

val bottomNavItems = listOf(
    NavItem("Home",   Icons.Filled.Home,     Screen.Home.route),
    NavItem("Perfil", Icons.Filled.Person,   Screen.Profile.route),
    NavItem("Config", Icons.Filled.Settings, Screen.Settings.route),
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { MaterialTheme { AppRoot() } }
    }
}

@Composable
fun AppRoot() {
    val nav   = rememberNavController()
    val entry by nav.currentBackStackEntryAsState()
    val route = entry?.destination?.route

    Scaffold(
        bottomBar = {
            if (route?.startsWith("details") == false) {
                NavigationBar {
                    bottomNavItems.forEach { item ->
                        NavigationBarItem(
                            selected = route == item.route,
                            onClick  = {
                                nav.navigate(item.route) {
                                    popUpTo(Screen.Home.route) { saveState = true }
                                    launchSingleTop = true
                                    restoreState    = true
                                }
                            },
                            icon  = { Icon(item.icon, contentDescription = item.label) },
                            label = { Text(item.label) }
                        )
                    }
                }
            }
        }
    ) { padding ->
        NavHost(
            navController      = nav,
            startDestination   = Screen.Home.route,
            modifier           = Modifier.padding(padding),
            enterTransition    = { slideInHorizontally(initialOffsetX  = {  it }) },
            exitTransition     = { slideOutHorizontally(targetOffsetX  = { -it }) },
            popEnterTransition = { slideInHorizontally(initialOffsetX  = { -it }) },
            popExitTransition  = { slideOutHorizontally(targetOffsetX  = {  it }) }
        ) {
            composable(Screen.Home.route)     { HomeScreen(nav) }
            composable(Screen.Profile.route)  { ProfileScreen(nav) }
            composable(Screen.Settings.route) { SettingsScreen(nav) }
            composable(
                route     = Screen.Details.route,
                arguments = listOf(navArgument("message") { type = NavType.StringType })
            ) {
                DetailsScreen(nav, it.arguments?.getString("message") ?: "???")
            }
        }
    }
}

@Composable
fun ColorBox(color: Color) {
    Box(
        modifier = Modifier
            .size(200.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(color)
    )
}

@Composable
fun ScreenBase(
    title     : String,
    color     : Color,
    buttonText: String,
    onButton  : () -> Unit,
    extra     : @Composable ColumnScope.() -> Unit = {}
) {
    Column(
        modifier            = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(title, fontSize = 32.sp, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(16.dp))

        OutlinedTextField(
            value         = "Rafael Gomez",
            onValueChange = {},
            readOnly      = true,
            label         = { Text("Desarrollador") },
            modifier      = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        ColorBox(color)

        Spacer(Modifier.height(16.dp))

        Button(
            onClick  = onButton,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(buttonText)
        }

        Spacer(Modifier.height(8.dp))
        extra()
    }
}

@Composable
fun HomeScreen(nav: NavController) = ScreenBase(
    title      = "Home",
    color      = Color(0xFF90CAF9),
    buttonText = "Ir a Detalles",
    onButton   = { nav.navigate(Screen.Details.createRoute("mensaje desde home")) }
)

@Composable
fun ProfileScreen(nav: NavController) = ScreenBase(
    title      = "Perfil",
    color      = Color(0xFFA5D6A7),
    buttonText = "Ver Detalles",
    onButton   = { nav.navigate(Screen.Details.createRoute("mensaje desde perfil")) }
)

@Composable
fun SettingsScreen(nav: NavController) = ScreenBase(
    title      = "Configuracion",
    color      = Color(0xFFFFCC80),
    buttonText = "Ver Detalles",
    onButton   = { nav.navigate(Screen.Details.createRoute("mensaje desde configuracion")) }
)

@Composable
fun DetailsScreen(nav: NavController, message: String) = ScreenBase(
    title      = "Detalles",
    color      = Color(0xFFF48FB1),
    buttonText = "Volver",
    onButton   = { nav.popBackStack() },
    extra      = {
        Spacer(Modifier.height(8.dp))
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Parametro recibido:", fontWeight = FontWeight.Bold)
                Spacer(Modifier.height(4.dp))
                Text(message)
            }
        }
    }
)