# Memory Match Wear OS

Un juego de memoria clásico adaptado para la pantalla circular de Wear OS, construido con **Jetpack Compose for Wear OS**, siguiendo los principios de **Clean Architecture** y **MVVM**.

## Características
- **Cuadrícula 3x4**: Perfectamente adaptada a la pantalla circular.
- **Mecánicas Clásicas**: Encuentra las 6 parejas de símbolos relacionados con Android (StateFlow, ViewModel, Room, Flow, Compose, DataLayer).
- **Animaciones 3D**: Efecto Flip realista usando `graphicsLayer` y `animateFloatAsState`.
- **Efectos Hápticos**: Vibraciones distintas al encontrar un par, fallar o ganar el juego.
- **Persistencia**: Registro de la mejor puntuación de tiempo usando `DataStore Preferences`.
- **Modo Inmersivo**: El juego evita que el reloj entre en "Modo Ambiente" (`FLAG_KEEP_SCREEN_ON`) para que puedas concentrarte.

## Arquitectura (Clean Architecture + MVVM)
1. **Capa de Dominio (`domain/`)**: Lógica pura de Kotlin sin dependencias de Android ni de Compose. Modelos inmutables (`GameState`, `Card`) y casos de uso (`FlipCardUseCase`, `ShuffleBoardUseCase`, `CheckMatchUseCase`, etc.).
2. **Capa de Datos (`data/`)**: Implementaciones de repositorios y fuentes de datos locales (usando `DataStore`).
3. **Capa de Presentación (`presentation/`)**:
   - `MemoryViewModel` para orquestar la lógica de estados asíncrona, temporizador y un `Channel` separado de efectos de una sola vez (`GameEffect`).
   - UI construida 100% en Compose for Wear OS (`LazyVerticalGrid`, `PositionIndicator`, animaciones personalizadas).

## Requisitos Previos
- Android Studio Iguana o superior.
- Emulador de Wear OS 3/4 o reloj físico para pruebas.

## Compilación y Pruebas
Ejecutar la app:
```bash
./gradlew assembleDebug
```

Ejecutar tests unitarios (sin necesidad de emulador):
```bash
./gradlew testDebugUnitTest
```

Los tests aseguran:
- La creación y mezclado correcto del tablero (12 tarjetas, 2 de cada símbolo).
- La validación del volteo de las tarjetas usando el enfoque inmutable.
- La lógica de hacer match.

## Versión
- `v1.0.0` - Versión inicial estable con todas las funcionalidades.
