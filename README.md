<p align="center">
  <img src="assets/perfil.jpg" width="180" alt="Rafael Gómez" />
</p>

<h1 align="center">Portafolio Android</h1>
<p align="center"><b>Rafael Gómez</b> · Desarrollo de Aplicaciones Móviles (Android) · 1er semestre 2026</p>

---

## Presentación

Este repositorio reúne las tareas, talleres y el proyecto final del curso de
Desarrollo de Aplicaciones Móviles (Android), cursado durante el primer
semestre de 2026. A lo largo del semestre pasé de ejercicios de consola en
Kotlin puro a apps completas con Jetpack Compose, persistencia local (Room),
arquitectura MVVM y, en el proyecto final, un backend en la nube con Supabase.

Cada carpeta es un proyecto independiente con su propio `README.md` explicando
qué hace y qué tecnologías usa.

## Contenido

| # | Proyecto | Descripción | Stack |
|---|---|---|---|
| 01 | [Registro de Pasajeros](01-registro-pasajeros) | Ejercicio de consola: registro de pasajero y compra de boleto con descuentos | Kotlin |
| 02 | [Lista de Países](02-lista-de-paises) | Listado de países con favoritos y detalles en Toast | Compose |
| 03 | [Adivina el Número + Ranking](03-adivina-numero-ranking) | Juego de adivinar un número con ranking de tiempos | Compose, SharedPreferences |
| 04 | [Navegación con Compose](04-navegacion-compose) | Navegación entre pantallas con bottom bar y paso de parámetros | Navigation Compose |
| 05 | [Taller Text to Speech](05-taller-text-to-speech) | Conversor de texto a voz con selección de voces en español | Compose, TextToSpeech |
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

## Conclusión

Este portafolio muestra la progresión del semestre: empezó con lógica básica
en Kotlin y terminó con una app Android completa (PetTrack), con backend en la
nube, mapas, notificaciones y una arquitectura pensada para crecer. Cada
tarea aportó una pieza distinta —listas y estado en Compose, navegación,
persistencia local, y finalmente integración con un servicio externo— que en
conjunto terminaron formando las bases para construir apps Android reales de
principio a fin.
