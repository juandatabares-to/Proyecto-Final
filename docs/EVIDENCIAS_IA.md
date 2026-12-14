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

## Etapas 2 a 5 · HU-03 a HU-12

### Prompt utilizado
> Amigo, cambiaron las cosas, este es el repositorio de GitHub que vamos a usar, hazme las historias de usuario por favor.

### Respuesta obtenida (resumen)
- Se implementaron HU-03 a HU-12 sobre la arquitectura de la Etapa 1.
- Se agregaron 47 pruebas unitarias nuevas (66 en total), todas aprobadas.
- Se documentó cada tarea en `docs/HISTORIAS_DE_USUARIO.md` y el plan de pruebas en `docs/PRUEBAS.md`.
- La IA detectó dos problemas del documento del proyecto: la tabla de HU-07 repite las tareas de HU-09, y HU-08 no tiene tareas. Se propuso una solución para ambas (ver `HISTORIAS_DE_USUARIO.md`).

### Errores que aparecieron durante el desarrollo y cómo se corrigieron
| Error | Causa | Solución |
|---|---|---|
| Prueba "un proyectil que impacta…" fallaba | El proyectil quedaba inactivo pero seguía en la lista hasta el siguiente cuadro | Retirar los proyectiles inactivos al final de `resolveCollisions()` |
| Prueba del jefe fallaba | La prueba ponía el proyectil fuera de la pantalla (el jefe aún estaba arriba) | Colocar al jefe en su posición final antes de dispararle |

### Cambios realizados en el código
| Paquete | Archivos nuevos o modificados |
|---|---|
| `model` | `GameObject`, `EnemyType`, `Enemy`, `Boss`, `EnemyBullet`, `PowerUp`, `Effects`, `Score`, `GameEvent`, `GameRecord`, `GameState` |
| `controller` | `CollisionController`, `EnemyFactory`, `BossController`, `PowerUpController`, `EffectsController` (y ampliados los existentes) |
| `game` | `GameManager` (ampliado), `LevelConfig` |
| `data` | `GameRecordCodec`, `GameRepository` |
| `audio` | `SoundManager` + sonidos en `res/raw` |
| `ui` | `SpaceShooterApp`, pantallas, HUD, overlays, tema |

### ✍️ Modificaciones que hice a la propuesta de la IA
_Por ejemplo: cambié puntos o colores, ajusté la dificultad en `LevelConfig.kt`, corregí un error al compilar…_

### ✍️ Explicación de cómo funciona (elige una historia por integrante)
_Explica con tus palabras el recorrido del código. Ejemplos:_
- _HU-03: ¿qué pasa desde que un proyectil toca un enemigo hasta que suben los puntos?_
- _HU-04: ¿por qué un choque no quita varias vidas?_
- _HU-09: ¿cómo decide el jefe en qué fase está y qué ataque usa?_
- _HU-12: ¿cómo se guarda una partida y cómo se lee al abrir la app?_

### ✍️ Evidencias de pruebas
- [ ] Captura de `./gradlew test` en verde (66 pruebas)
- [ ] Capturas o video de las 15 pruebas manuales de `docs/PRUEBAS.md`

### Preguntas para la sustentación
1. ¿Por qué `CollisionController` no resta vidas ni suma puntos directamente?
2. ¿Qué hace `active = false` en un proyectil y qué pasaría sin eso?
3. ¿Cómo agregarías un séptimo tipo de enemigo? ¿Qué archivos cambiarías?
4. ¿Por qué `GameManager` emite `GameEvent` en lugar de reproducir sonidos?
5. ¿Por qué se eligió DataStore y no Room?
6. ¿Qué pasa con la partida si recibes una llamada mientras juegas?

---

## Plantilla para las siguientes historias

### HU-XX · Nombre
**Prompt utilizado:**
**Respuesta obtenida (resumen):**
**Cambios realizados en el código:**
**Modificaciones que hice a la propuesta de la IA:**
**Explicación de cómo funciona:**
**Evidencias de pruebas:**
