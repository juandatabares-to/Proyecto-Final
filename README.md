# Space Shooter — Kotlin + Jetpack Compose

Videojuego tipo *Space Shooter* para Android. Proyecto final con IA como asistente de desarrollo.

## Estado actual

| Etapa | Historias | Estado |
|---|---|---|
| 1. Fundamentación | HU-01 Arquitectura, HU-02 Disparos | ✅ Implementado y con pruebas unitarias |
| 2. Mecánicas básicas | HU-03, HU-04, HU-05 | Pendiente |
| 3. Jugabilidad | HU-06, HU-07 | Pendiente |
| 4. Experiencia avanzada | HU-08, HU-09, HU-10 | Pendiente |
| 5. Producto final | HU-11, HU-12 | Pendiente |

## Cómo abrirlo

1. Android Studio → **File › Open** → seleccionar la carpeta `SpaceShooter`.
2. Esperar la sincronización de Gradle (descarga Gradle 8.9 y las dependencias la primera vez).
   Si Android Studio propone actualizar AGP o Kotlin, se puede aceptar.
3. Ejecutar en un emulador o teléfono (mínimo Android 7.0, API 24).

## Cómo jugar

- **Arrastrar el dedo** sobre la pantalla: mueve la nave (mitad inferior).
- **FUEGO**: dispara un proyectil (máximo 4 por segundo).
- **Disparo automático**: dispara solo mientras está activado.
- **Barra de velocidad**: cambia la velocidad de los próximos proyectiles.

## Pruebas

```bash
./gradlew test          # Windows: gradlew.bat test
```
o en Android Studio: clic derecho sobre `app/src/test` › **Run 'Tests in…'**.

## Documentación

- [Arquitectura (HU-01)](docs/ARQUITECTURA.md)
- [Sistema de disparos (HU-02)](docs/HU-02_DISPAROS.md)
- [Backlog para GitHub Projects](docs/BACKLOG_GITHUB.md)
- [Evidencias del uso de IA](docs/EVIDENCIAS_IA.md)
