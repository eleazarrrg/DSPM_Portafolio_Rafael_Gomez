# App de Gestión de Tareas

App Android de gestión de tareas (CRUD) con persistencia local en base de datos,
siguiendo una arquitectura MVVM.

## Qué hace

- Lista de tareas con navegación a un formulario de creación/edición.
- Crear, editar y eliminar tareas, guardadas en una base de datos local.
- Separación en capas: `data` (Room: `AppDatabase`, `TaskDao`, `TaskRepository`),
  `ui` (pantallas Compose + `TaskViewModel`) y navegación con `TaskNavHost`.

## Tecnologías

- Kotlin + Jetpack Compose (Material 3).
- Room (SQLite) para persistencia local.
- Arquitectura MVVM (`ViewModel` + `Repository`).

## Cómo correrlo

Abre la carpeta en Android Studio y ejecuta la app (`Run ▶`) en un emulador o
dispositivo físico.
