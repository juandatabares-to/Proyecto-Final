# HU-02 · Sistema de disparos

| Tarea | Implementación |
|---|---|
| T01 Modelo `Bullet` | `model/Bullet.kt`: x, y, ancho, alto, velocidad y `active` |
| T02 `BulletController` | `create()`, `move()`, `isOutOfArea()`, `canShoot()` |
| T03 Colección de proyectiles | `GameState.bullets`, observada a través de `GameManager.state` |
| T04 Disparo con botón | Botón **FUEGO** en `GameControls` → `GameManager.shoot()` |
| T05 Disparo automático | Interruptor → `setAutoFire()`; `update()` dispara cada `autoFireInterval` |
| T06 Dibujar proyectiles | `GameCanvas.drawBullet()` (rectángulo redondeado amarillo) |
| T07 Controlar velocidad | Barra de velocidad → `setBulletSpeedRatio()` (limitada entre 0.4 y 2.0) |
| T08 Eliminar proyectiles | `update()` filtra los que salen por arriba o están inactivos |
| T09 Controlar frecuencia | `canShoot()`: mínimo 0.25 s entre disparos y máximo 20 en pantalla |

## Decisiones técnicas

- **Botón y disparo automático usan el mismo `shoot()`**, así ambos respetan el mismo límite de frecuencia.
- **Velocidad = fracción del alto de pantalla por segundo.** Con 0.9, el proyectil cruza el 90 % de la pantalla en un segundo en cualquier teléfono.
- **El cambio de velocidad aplica a los proyectiles nuevos**; los que ya están en vuelo conservan la suya.
- **`active`** queda listo para HU-03: al impactar, el proyectil se marca `active = false` y el siguiente `update()` lo retira.

## Pruebas unitarias (automáticas)

`BulletControllerTest` y `GameManagerTest`: 19 pruebas, todas aprobadas.

| Prueba | Criterio que respalda |
|---|---|
| El proyectil nace centrado sobre la nave | Puede disparar |
| Los proyectiles suben | Se desplazan hacia arriba |
| El tamaño es proporcional a la pantalla | Diferentes tamaños de pantalla |
| Se eliminan al salir de la pantalla | Desaparecen al salir |
| No se puede disparar dos veces seguidas / tope de proyectiles | Frecuencia controlada |
| El disparo automático dispara 3 veces en 1 s | Disparo automático |
| Velocidad limitada al rango / mayor velocidad sube más rápido | Velocidad modificable |

## Pruebas manuales (tomar capturas como evidencia)

1. Tocar FUEGO: aparece un proyectil sobre la punta de la nave y sube.
2. Tocar FUEGO muy rápido: el contador **Disparos** no sube más de 4 por segundo.
3. Activar **Disparo automático**: dispara sin tocar el botón.
4. Esperar: el contador **Proyectiles** baja cuando salen por arriba (no se acumulan).
5. Mover la barra de velocidad al máximo y al mínimo: los nuevos proyectiles cambian de velocidad.
6. Ejecutar en dos emuladores de distinto tamaño (p. ej. Pixel 4 y Pixel Tablet): proporciones iguales.
