# Adivina el Número + Ranking

Juego Android hecho con Jetpack Compose: adivina un número secreto entre 1 y 100
en 3 intentos, contra el reloj, con un ranking de mejores tiempos.

## Qué hace

- Genera un número secreto aleatorio (1-100) y cronometra el tiempo de juego.
- Da pistas de "mayor" / "menor" en cada intento fallido, hasta agotar los 3 intentos.
- Al ganar, guarda el tiempo en un ranking persistente (`SharedPreferences`).
- Pantalla de **Ranking** con el historial de partidas ganadas.

## Tecnologías

- Kotlin + Jetpack Compose (Material 3).
- `SharedPreferences` para persistir el ranking entre sesiones.
- `LaunchedEffect` + coroutines para el cronómetro.

## Cómo correrlo

Abre la carpeta en Android Studio y ejecuta la app (`Run ▶`) en un emulador o
dispositivo físico.
