# Plan de pruebas

## Pruebas unitarias (automáticas)

`./gradlew test` ejecuta 66 pruebas:

| Archivo | Qué prueba |
|---|---|
| `BulletControllerTest` | Creación, movimiento, disparo triple, salida de pantalla, frecuencia |
| `PlayerControllerTest` | Posición inicial y límites de la nave |
| `CollisionControllerTest` | AABB, sin impactos repetidos, resistencia, colisiones múltiples, punto débil |
| `EnemyTest` | Tipos distintos, límites de aparición, patrones de movimiento, dificultad por nivel |
| `BossControllerTest` | Entrada, fases y patrones de ataque |
| `GameManagerTest` | Sistema de disparos dentro de una partida |
| `GameFlowTest` | Vidas, invulnerabilidad, game over, pausa, reinicio, power-ups, jefe, niveles, victoria |
| `PersistenceTest` | Guardar/leer historial, datos dañados, estadísticas, clasificación, récord |

## Pruebas manuales (tomar captura o video de cada una)

| # | Historia | Pasos | Resultado esperado |
|---|---|---|---|
| 1 | HU-10 | Abrir la app | Menú con título, récord y 4 botones; estrellas en movimiento |
| 2 | HU-02 | Jugar, tocar FUEGO | Proyectil amarillo sube desde la punta |
| 3 | HU-03 | Disparar a un enemigo rojo | Explosión, sonido y +10 puntos |
| 4 | HU-06 | Disparar a un enemigo morado (nivel 2) | Necesita 3 impactos; su barra verde baja |
| 5 | HU-04 | Dejar que un enemigo choque | Se pierde 1 ♥ y la nave parpadea; no se pierden más mientras parpadea |
| 6 | HU-04 | Tocar II | Menú de pausa; el juego se detiene. Continuar lo reanuda |
| 7 | HU-08 | Recoger un círculo de color | Aparece la mejora en el HUD con su tiempo |
| 8 | HU-09 | Destruir 15 enemigos | Aviso de alerta, entra el jefe con barra de vida |
| 9 | HU-09 | Disparar al núcleo rojo del jefe | La barra baja más rápido que al disparar al cuerpo |
| 10 | HU-07 | Derrotar al jefe | "NIVEL 2", enemigos más rápidos y variados |
| 11 | HU-04 | Perder las 3 vidas | Game Over con puntuación y récord |
| 12 | HU-05 | Jugar de nuevo | Marcador en 0, récord conservado |
| 13 | HU-11 | Configuración → apagar Música y Efectos | Silencio total |
| 14 | HU-12 | Cerrar la app por completo y volver a abrir | Récord, historial y configuración se conservan |
| 15 | HU-10 | Probar en otro emulador de distinto tamaño | Se ve proporcionado |
