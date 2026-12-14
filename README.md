# Space Shooter — Kotlin + Jetpack Compose

Videojuego tipo *Space Shooter* para Android, desarrollado como proyecto final con la IA como asistente.

## Estado

| Etapa | Historias | Estado |
|---|---|---|
| 1. Fundamentación | HU-01 Arquitectura · HU-02 Disparos | ✅ |
| 2. Mecánicas básicas | HU-03 Colisiones · HU-04 Vidas y estados · HU-05 Puntuación | ✅ |
| 3. Jugabilidad | HU-06 Enemigos · HU-07 Niveles | ✅ |
| 4. Experiencia avanzada | HU-08 Power-Ups · HU-09 Jefes · HU-10 Interfaz | ✅ |
| 5. Producto final | HU-11 Efectos y sonido · HU-12 Persistencia | ✅ |

66 pruebas unitarias cubren la lógica del juego (`app/src/test`).

## Cómo abrirlo

1. Android Studio → **File › New › Project from Version Control** → pegar la URL del repositorio.
2. Si aparece *"Please Select Gradle JVM"*, elegir **Use JVM 21**.
3. Esperar el **Gradle sync** y pulsar **▶ Run** (Android 7.0 / API 24 o superior).

## Cómo jugar

- **Arrastrar el dedo**: mover la nave.
- **FUEGO**: disparar · **Auto**: disparo automático · **II**: pausa.
- Destruye enemigos para sumar puntos; después aparece el jefe del nivel. Derrota a los 3 jefes para ganar.
- Recoge mejoras: Escudo, Disparo triple, Disparo rápido y Vida extra.

## Pruebas

```bash
./gradlew test          # Windows: gradlew.bat test
```
O en Android Studio: clic derecho sobre `app/src/test/java` › **Run 'Tests in…'**.

## Documentación

- [Arquitectura](docs/ARQUITECTURA.md)
- [Historias de usuario implementadas (HU-01 a HU-12)](docs/HISTORIAS_DE_USUARIO.md)
- [**Lista de evidencias (empezar aquí)**](docs/LISTA_EVIDENCIAS.md)
- [Plan de pruebas manuales](docs/PRUEBAS.md)
- [Reporte de pruebas unitarias](docs/evidencias/REPORTE_PRUEBAS.md)
- [Backlog para GitHub Projects](docs/BACKLOG_GITHUB.md)
- [Evidencias del uso de IA](docs/EVIDENCIAS_IA.md)
- [Evidencias de los videos](https://drive.google.com/drive/u/0/folders/1KJU_VG5wWxiifWxA_-rxJ-40YnzOpqcM)
