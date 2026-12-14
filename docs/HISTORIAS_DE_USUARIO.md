# Historias de usuario implementadas

Cada tabla relaciona las tareas del documento del proyecto con el código que las resuelve.
Rutas relativas a `app/src/main/java/com/example/spaceshooter/`.

---

## HU-01 · Reestructuración y arquitectura
Ver [ARQUITECTURA.md](ARQUITECTURA.md).

| Tarea | Implementación |
|---|---|
| T01 Analizar código | Tabla de análisis y diagrama de componentes |
| T02 Paquetes | `model`, `controller`, `game`, `data`, `audio`, `ui` |
| T03 GameState | `model/GameState.kt` |
| T04 GameManager | `game/GameManager.kt` |
| T05 Separar responsabilidades | Un controlador por tipo de objeto; `ui` solo dibuja |
| T06 Estado observable | `GameManager.state` con `mutableStateOf` |
| T07 Documentar | Este documento y `ARQUITECTURA.md` |

## HU-02 · Sistema de disparos

| Tarea | Implementación |
|---|---|
| T01 Modelo Bullet | `model/Bullet.kt` |
| T02 BulletController | `controller/BulletController.kt` |
| T03 Colección | `GameState.bullets` |
| T04 Disparo con botón | Botón **FUEGO** (`ui/game/GameControls.kt`) → `GameManager.shoot()` |
| T05 Disparo automático | Interruptor **Auto** |
| T06 Dibujar | `GameCanvas.drawBullet()` con resplandor |
| T07 Velocidad | Barra en **Configuración**, se guarda en DataStore |
| T08 Eliminar | Se retiran al salir por arriba o por los lados |
| T09 Frecuencia | 0.25 s entre disparos (0.12 s con Disparo rápido), máximo 30 en pantalla |

## HU-03 · Sistema de colisiones

| Tarea | Implementación |
|---|---|
| T01 Áreas | `model/GameObject.kt`: `Box`; la nave usa un área 20 % menor porque es un triángulo |
| T02 CollisionController | `controller/CollisionController.kt` |
| T03 Rectangular | `intersects()`: AABB; tocarse solo en el borde no cuenta |
| T04 Proyectil-enemigo | `resolveBulletsVsEnemies()` |
| T05 Destruir | El enemigo se elimina cuando su vida llega a 0 |
| T06 Sin impactos repetidos | El proyectil queda `active = false` y se retira en el mismo cuadro |
| T07 Enemigo-nave | `enemyHittingPlayer()`; también balas del jefe y el propio jefe |
| T08 Explosión | `model/Effects.kt` + `GameCanvas.drawExplosion()` |
| T09 Múltiples | Prueba *varios proyectiles y enemigos a la vez* |

## HU-04 · Vidas y estados

| Tarea | Implementación |
|---|---|
| T01 Estados | `GameStatus`: MENU, PLAYING, PAUSED, GAME_OVER, VICTORY |
| T02 Vidas | `GameState.lives` (3 al inicio, máximo 5) |
| T03 Descontar | `GameManager.damagePlayer()` |
| T04 Invulnerabilidad | 1.5 s; la nave parpadea |
| T05 Derrota | 0 vidas → `GAME_OVER` |
| T06 Pausa | Botón **II**, botón atrás del teléfono, o salir de la app |
| T07 Reinicio | `startGame()` restablece todo excepto el récord |
| T08 Game Over | `ResultOverlay` con puntuación, récord y "Jugar de nuevo" |
| T09 Victoria | Derrotar al jefe del nivel 3 → `VICTORY` |

## HU-05 · Puntuación y récords

| Tarea | Implementación |
|---|---|
| T01 Modelo Score | `model/Score.kt` (actual y récord) |
| T02 Valor por enemigo | `EnemyType.points`: de 10 (Básico) a 50 (Resistente) |
| T03 Actualizar | `GameManager.onEnemyDestroyed()`; el jefe da 500 / 1000 / 2000 |
| T04 Marcador | HUD superior derecho |
| T05 Registrar final | Al terminar, `GameViewModel.saveResult()` |
| T06 Récord | Máximo del historial guardado; se muestra en menú y HUD |
| T07 Clasificación | Pantalla **Récords**: top 10 |

## HU-06 · Enemigos con diferentes comportamientos

| Tipo | Movimiento | Vida | Puntos |
|---|---|---|---|
| Básico | Vertical | 1 | 10 |
| Rápido | Vertical rápido | 1 | 20 |
| Resistente | Vertical lento | 3 | 50 |
| Zigzag | Horizontal (rebota) | 1 | 25 |
| Diagonal | Diagonal (rebota) | 2 | 30 |
| Perseguidor | Sigue a la nave | 2 | 40 |

T01 `model/Enemy.kt` · T02 `model/EnemyType.kt` · T03–T06 `controller/EnemyController.kt` · T07 `Enemy.health` y barra de vida · T08 `controller/EnemyFactory.kt` · T09 `EnemyFactory.randomType()` con los pesos de cada nivel.

## HU-07 · Niveles y dificultad progresiva

> Nota: en el documento del proyecto la tabla de HU-07 repite las tareas de HU-09 (jefes). Se implementó lo que pide el título y la historia: niveles con dificultad creciente.

| Nivel | Intervalo de aparición | Velocidad | Enemigos para el jefe | Tipos |
|---|---|---|---|---|
| 1 | 1.10 s | ×1.0 | 15 | Básico, Rápido, Zigzag |
| 2 | 0.85 s | ×1.2 | 22 | Todos |
| 3 | 0.65 s | ×1.4 | 30 | Todos, más Resistentes y Perseguidores |

Configuración en `game/LevelConfig.kt`. Al empezar cada nivel aparece el aviso "NIVEL N".

## HU-08 · Power-Ups y mejoras

> El documento no detalla tareas para HU-08; se definieron estas mejoras.

| Mejora | Efecto | Duración |
|---|---|---|
| Escudo | Absorbe un golpe | 10 s o hasta usarse |
| Triple | Tres disparos en abanico | 8 s |
| Rápido | Dispara el doble de rápido | 8 s |
| Vida | +1 vida (máximo 5) | Inmediato |

12 % de probabilidad al destruir un enemigo. El HUD muestra las mejoras activas y su tiempo. Código en `controller/PowerUpController.kt`.

## HU-09 · Jefes finales

| Tarea | Implementación |
|---|---|
| T01 Modelo Boss | `model/Boss.kt` |
| T02 BossController | `controller/BossController.kt` |
| T03 Barra de vida | HUD: "JEFE · Fase N" con barra roja |
| T04 Ataques | Fase 1: disparo dirigido · Fase 2: abanico de 3 · Fase 3: abanico de 5 + dirigido |
| T05 Fases | Cambian al 66 % y al 33 % de vida: más velocidad y ataques más seguidos |
| T06 Punto débil | Núcleo rojo inferior: doble de daño |
| T07 Derrota | Vida 0 → explosión grande |
| T08 Recompensa | Puntos + vida extra + siguiente nivel (o victoria en el nivel 3) |
| T09 Presentación | Aviso "¡ALERTA! Se acerca el jefe" con sonido; el jefe entra bajando y es inmune mientras entra |

## HU-10 · Interfaz gráfica y experiencia de usuario

| Tarea | Implementación |
|---|---|
| T01 Menú principal | `ui/screens/MenuScreen.kt` |
| T02 Navegación | Jugar, Instrucciones, Récords, Configuración (`Screen` en `GameViewModel`) |
| T03 HUD | Vidas (♥), puntos, récord, nivel, mejoras activas y vida del jefe |
| T04 Controles | Arrastre en toda la pantalla + botón FUEGO grande al alcance del pulgar |
| T05 Pausa | `PauseOverlay`: Continuar, Reiniciar, Menú |
| T06 Game Over | `ResultOverlay`: puntuación, récord, "¡Nuevo récord!", reinicio |
| T07 Resoluciones | Todo proporcional a la pantalla; textos en `sp` |
| T08 Accesibilidad | Botones de 48–84 dp, texto blanco o claro sobre fondo oscuro, `contentDescription` en botones sin texto claro |

## HU-11 · Efectos visuales y sonoros

| Tarea | Implementación |
|---|---|
| T01 Fondo animado | 70 estrellas con paralaje (`EffectsController`) |
| T02 Disparo | Resplandor en los proyectiles, llama del motor que parpadea |
| T03 Explosiones | Círculos que crecen y se desvanecen |
| T04 Sonidos | `res/raw/*.wav`: disparo, impacto, explosión, daño, mejora, jefe, nivel, game over, victoria |
| T05 Música | `res/raw/music.wav` en bucle |
| T06 Controlar audio | Interruptores de Música y Efectos en Configuración (se guardan) |
| T07 Optimizar | SoundPool precargado y máximo 8 sonidos a la vez; solo figuras simples; la música se pausa en segundo plano |

Los sonidos se generaron por síntesis (sin derechos de autor).

## HU-12 · Persistencia y estadísticas

| Tarea | Implementación |
|---|---|
| T01 Datos | Fecha, puntuación, nivel, enemigos, duración, victoria + preferencias |
| T02 GameRecord | `model/GameRecord.kt` |
| T03 Almacenamiento | DataStore Preferences (`data/GameRepository.kt`) |
| T04 Guardar | Al terminar cada partida |
| T05 Consultar | `GameRepository.records` (Flow) |
| T06 Estadísticas | Partidas, mejor puntaje, nivel máximo, victorias |
| T07 Clasificación | De mayor a menor (`Statistics.ranking`) |
| T08 Validar | Ver [PRUEBAS.md](PRUEBAS.md) |
