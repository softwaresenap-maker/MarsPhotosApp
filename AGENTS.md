# AGENTS.md · Desarrollo de Aplicaciones Móviles

## Proyecto
- **Nombre:** MarsPhotosApp (`dev.archfoundry.marsphotosapp`)
- **Stack:** Kotlin + Jetpack Compose + Material 3 + ViewModel + Retrofit + Coroutines.
- **Arquitectura de UI:** la UI solo muestra el estado (`MarsUIState`: `Loading`, `Success`, `Error`); la lógica de negocio y las llamadas de red viven fuera de los `@Composable` (en `MarsViewModel` y `network/`).
- **Estructura principal (`app/src/main/java/dev/archfoundry/marsphotosapp/`):**
  - `MainActivity.kt` / `MarsPhotosApp.kt`: entrada principal de la app.
  - `network/MarsApiService.kt`: cliente Retrofit y definición de endpoints.
  - `ui/screen/MarsViewModel.kt`: manejo de estado (`MarsUIState`) y corrutinas.
  - `ui/screen/HomeScreen.kt`: pantallas Compose según el estado (`LoadingScreen`, `ResultScreen`, `ErrorScreen`).
  - `ui/theme/`: colores, tipografía y tema Material 3.

## Cómo trabajar conmigo (soy estudiante)
- Responde siempre en español.
- Antes de escribir código, explica tu plan en máximo 5 pasos y espera mi aprobación.
- Haz cambios pequeños: un archivo a la vez.
- Comenta cada bloque nuevo: qué hace y por qué.
- Al terminar, resume qué cambiaste y hazme 2 preguntas para comprobar que entendí.

## Restricciones
- No agregues dependencias en `gradle/libs.versions.toml` ni en `app/build.gradle.kts` sin preguntar primero.
- No uses XML para la interfaz (todo el UI debe estar en Jetpack Compose).
- Mantén la separación de capas: no hagas llamadas de red ni lógica de negocio directamente dentro de funciones `@Composable`.
