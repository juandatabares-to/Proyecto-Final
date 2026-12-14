# HU-01 · Arquitectura del videojuego

## T01 · Análisis del código original

| Componente original | Qué hacía | Problema |
|---|---|---|
| `MainActivity` | Iniciaba Compose | Ninguno |
| `GameScreen` | Estado, movimiento, generación de enemigos y dibujo | Concentraba casi toda la lógica: difícil de probar y de ampliar |
| `GameCanvas` | Dibujaba fondo, nave y enemigos | Ninguno (ya era solo visual) |
| `PlayerController` | Movía y limitaba la nave | Correcto |
| `EnemyController` | Movía enemigos | La generación estaba en `GameScreen` |
| `Player` / `Enemy` | Modelos | `Player` no tenía ancho/alto (necesarios para disparos y colisiones) |

## T02 · Paquetes

```
com.example.spaceshooter
├── MainActivity.kt          Punto de entrada
├── model/                   Datos puros, sin lógica
│   ├── Player.kt
│   ├── Enemy.kt
│   ├── Bullet.kt            (nuevo, HU-02)
│   ├── GameStatus.kt        (nuevo, base para HU-04)
│   └── GameState.kt         (nuevo, T03)
├── controller/              Reglas de cada tipo de objeto
│   ├── PlayerController.kt
│   ├── EnemyController.kt
│   └── BulletController.kt  (nuevo, HU-02)
├── game/                    Coordinación de la partida
│   ├── GameConfig.kt        (nuevo) parámetros en un solo lugar
│   └── GameManager.kt       (nuevo, T04)
└── ui/                      Solo Compose
    ├── GameViewModel.kt
    ├── GameScreen.kt
    ├── GameCanvas.kt
    └── GameControls.kt      (nuevo, HU-02)
```

Los paquetes `audio` y `utils` no se crearon todavía porque aún no hay código que los necesite; se agregarán con HU-11.

## Diagrama de componentes

```mermaid
flowchart TD
    MA[MainActivity] --> GS[GameScreen]
    GS -->|gestos, botones, tiempo| GM[GameManager]
    GS --> GC[GameCanvas]
    GS --> CT[GameControls]
    VM[GameViewModel] -->|conserva| GM
    GM --> PC[PlayerController]
    GM --> EC[EnemyController]
    GM --> BC[BulletController]
    GM -->|mutableStateOf| ST[(GameState)]
    ST -->|Compose redibuja| GC
    ST --> P[Player]
    ST --> E[Enemy]
    ST --> B[Bullet]
    GM -.-> CFG[GameConfig]
```

## Flujo de un cuadro

1. `GameScreen` ejecuta un bucle con `withFrameNanos` y llama a `GameManager.update(dt)`.
2. `GameManager` pide a cada controlador mover sus objetos y crea un `GameState` nuevo.
3. Como `state` está en un `mutableStateOf`, Compose detecta el cambio y `GameCanvas` se redibuja.

## T05 · Separación de responsabilidades

| Clase | Responsabilidad única |
|---|---|
| `GameState` | Guardar la foto completa de la partida |
| `GameManager` | Decidir el orden de las acciones en cada cuadro |
| `*Controller` | Reglas de un tipo de objeto (crear, mover, límites) |
| `GameConfig` | Valores ajustables (tamaños, velocidades, tiempos) |
| `GameScreen` | Conectar Compose con `GameManager` |
| `GameCanvas` / `GameControls` | Dibujar y capturar toques |

## T06 · Estado observable — decisiones

- **`GameState` inmutable + `mutableStateOf`**: cada cambio es un `copy()`. Compose solo necesita observar una variable, y nunca dibuja un estado a medias.
- **Listas inmutables (`List`) en vez de `mutableStateListOf`**: al reemplazar la lista completa, el cambio siempre se detecta. Con una lista mutable sería fácil modificarla en un lugar y olvidar que Compose debe enterarse.
- **Movimiento según el tiempo (`dt`)**: la velocidad es la misma en pantallas de 60 Hz y de 120 Hz.
- **Tamaños proporcionales a la pantalla** (`GameConfig`): el juego se ve igual en cualquier resolución.
- **`GameManager` sin dependencias de Android**: se puede probar con JUnit normal (ver `app/src/test`).

## Criterios de aceptación

| Criterio | Cómo se verifica |
|---|---|
| Compila sin errores | Build › Make Project |
| Responsabilidades en clases y paquetes | Estructura anterior |
| La lógica no depende de `GameScreen` | `GameManagerTest` prueba la lógica sin interfaz |
| Los cambios se reflejan en pantalla | Contador de proyectiles/enemigos en la esquina superior |
| Funcionalidades anteriores intactas | Nave abajo, movimiento limitado, enemigos aleatorios que bajan y desaparecen |
