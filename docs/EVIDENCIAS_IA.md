# Evidencias del uso de inteligencia artificial

> Regla del proyecto: el código generado por IA no se considera terminado hasta que esté
> integrado, probado y comprendido por el aprendiz. Completa las secciones marcadas con ✍️
> con tus propias palabras y capturas.

---

## Etapa 1 · HU-01 y HU-02

### Prompt utilizado
> Hola, necesito desarrollar este proyecto, usamos Android Studio y GitHub.
> (Se adjuntó el documento del proyecto final con las 12 historias de usuario.)

### Respuesta obtenida (resumen)
- La IA reconstruyó el proyecto base descrito en el diagnóstico (nave, enemigos, `GameCanvas`, `GameScreen`).
- Propuso la arquitectura por paquetes `model`, `controller`, `game`, `ui` con `GameState` y `GameManager`.
- Implementó el sistema de disparos (`Bullet`, `BulletController`, botón, disparo automático, velocidad y límite de frecuencia).
- Generó 19 pruebas unitarias y la documentación en `docs/`.

### Cambios realizados en el código
| Archivo | Cambio |
|---|---|
| `model/Player.kt` | Se agregó ancho y alto |
| `model/Bullet.kt`, `GameState.kt`, `GameStatus.kt` | Nuevos |
| `controller/BulletController.kt` | Nuevo |
| `game/GameManager.kt`, `GameConfig.kt` | Nuevos: la lógica sale de `GameScreen` |
| `ui/GameScreen.kt` | Solo bucle de cuadros, gestos y composición |
| `ui/GameControls.kt` | Nuevo: botón FUEGO, interruptor y barra de velocidad |

### ✍️ Modificaciones que hice a la propuesta de la IA
_Ejemplos: ajustar valores en `GameConfig`, cambiar colores, adaptar nombres a mi código original…_

### ✍️ Explicación de cómo funciona la solución
_Explica con tus palabras: qué pasa desde que tocas FUEGO hasta que el proyectil desaparece.
Pista: `GameControls` → `GameManager.shoot()` → `BulletController.canShoot()` / `create()` →
`GameState.bullets` → `update()` → `GameCanvas`._

### ✍️ Evidencias de pruebas
- [ ] Captura de `./gradlew test` en verde
- [ ] Capturas o video de las pruebas manuales de `docs/HU-02_DISPAROS.md`

### Preguntas para comprobar que entiendes el código
1. ¿Por qué `GameState` es inmutable y se reemplaza con `copy()`?
2. ¿Qué pasaría si `update()` moviera los proyectiles una cantidad fija de píxeles por cuadro?
3. ¿Por qué `lastShotAt` empieza en `Float.NEGATIVE_INFINITY`?
4. ¿Cómo usará HU-03 el campo `active` de `Bullet`?

---

## Plantilla para las siguientes historias

### HU-XX · Nombre
**Prompt utilizado:**
**Respuesta obtenida (resumen):**
**Cambios realizados en el código:**
**Modificaciones que hice a la propuesta de la IA:**
**Explicación de cómo funciona:**
**Evidencias de pruebas:**
