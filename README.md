# Portafolio Android

Portafolio de tareas y proyectos del curso de Desarrollo de Aplicaciones Móviles
(Android) — Rafael Gómez, 1er semestre 2026.

Cada carpeta contiene un proyecto independiente con su propio `README.md`
explicando qué hace y qué tecnologías usa.

## Contenido

| # | Proyecto | Descripción | Stack |
|---|---|---|---|
| 01 | [Registro de Pasajeros](01-registro-pasajeros) | Ejercicio de consola: registro de pasajero y compra de boleto con descuentos | Kotlin |
| 02 | [Lista de Países](02-lista-de-paises) | Listado de países con favoritos y detalles en Toast | Compose |
| 03 | [Adivina el Número + Ranking](03-adivina-numero-ranking) | Juego de adivinar un número con ranking de tiempos | Compose, SharedPreferences |
| 04 | [Navegación con Compose](04-navegacion-compose) | Navegación entre pantallas con bottom bar y paso de parámetros | Navigation Compose |
| 05 | [Taller Text to Speech](05-taller-text-to-speech) | 🚧 Pendiente de agregar | Compose, TextToSpeech |
| 06 | [App de Gestión de Tareas](06-app-de-gestion) | CRUD de tareas con persistencia local, arquitectura MVVM | Compose, Room |
| 07 | [PetTrack (Examen Final)](07-examen-final-pettrack) | Red comunitaria para reunir mascotas perdidas con su familia | Compose, Supabase, OpenStreetMap |

## Tecnologías generales

- **Kotlin** como lenguaje principal.
- **Jetpack Compose** + Material 3 para las interfaces.
- Arquitectura **MVVM** en los proyectos más avanzados.
- Persistencia local con **Room** / `SharedPreferences`.
- Backend en la nube con **Supabase** en el proyecto final.

## Cómo abrir un proyecto

Cada carpeta (excepto la 01, que es un script de consola) es un proyecto de
Android Studio independiente: ábrela directamente desde Android Studio
(`Open` → seleccionar la carpeta del proyecto) y ejecuta `Run ▶`.
