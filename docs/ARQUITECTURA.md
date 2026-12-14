# Arquitectura del videojuego (HU-01)

## Paquetes

```
com.example.spaceshooter
├── MainActivity.kt        Punto de entrada y ciclo de vida
├── model/                 Datos puros (data classes y enums), sin lógica de juego
├── controller/            Reglas de cada tipo de objeto
├── game/                  Coordinación de la partida: GameManager, GameConfig, Levels
├── data/                  Persistencia con DataStore
├── audio/                 Efectos de sonido y música
└── ui/                    Jetpack Compose: pantallas, HUD, lienzo y tema
    ├── game/              Partida: GameCanvas, Hud, GameControls, Overlays, GameScreen
    ├── screens/           Menú, Instrucciones, Configuración, Récords
    ├── components/        Botones y contenedores reutilizables
    └── theme/             Colores y tema
```

## Diagrama de componentes

```mermaid
flowchart TD
    MA[MainActivity] --> APP[SpaceShooterApp]
    MA --> VM[GameViewModel]
    APP --> CANVAS[GameCanvas]
    APP --> SCREENS[Menú · Juego · Récords · Configuración · Instrucciones]
    VM --> GM[GameManager]
    VM --> REPO[GameRepository<br/>DataStore]
    VM --> SND[SoundManager]
    GM --> PC[PlayerController]
    GM --> EF[EnemyFactory]
    GM --> EC[EnemyController]
    GM --> BC[BulletController]
    GM --> CC[CollisionController]
    GM --> BOSS[BossController]
    GM --> PU[PowerUpController]
    GM --> FX[EffectsController]
    GM -->|mutableStateOf| ST[(GameState)]
    GM -->|eventos| VM
    ST --> CANVAS
    ST --> SCREENS
```

## Diagrama de clases del modelo

```mermaid
classDiagram
    class GameObject { <<interface>> x y width height bounds }
    class GameState { status lives score level levelPhase activePowerUps }
    GameObject <|.. Player
    GameObject <|.. Enemy
    GameObject <|.. Bullet
    GameObject <|.. EnemyBullet
    GameObject <|.. Boss
    GameObject <|.. PowerUp
    Enemy --> EnemyType
    EnemyType --> MovementPattern
    PowerUp --> PowerUpType
    GameState --> Player
    GameState --> "*" Enemy
    GameState --> "*" Bullet
    GameState --> "0..1" Boss
    GameState --> Score
    GameState --> GameStatus
```

## Un cuadro del juego

1. `SpaceShooterApp` ejecuta un bucle con `withFrameNanos` y llama a `GameViewModel.onFrame(dt)`.
2. `GameManager.update(dt)` ejecuta, en orden: temporizadores → enemigos → proyectiles → jefe → colisiones → progreso de nivel → disparo automático.
3. Cada paso crea un `GameState` nuevo con `copy()`. Como está en un `mutableStateOf`, Compose redibuja.
4. `GameManager` deja eventos (`GameEvent`): el ViewModel reproduce sonidos y guarda el resultado al terminar.

## Responsabilidades

| Clase | Responsabilidad |
|---|---|
| `GameState` | Foto completa e inmutable de la partida |
| `GameManager` | Orden de las acciones y consecuencias (puntos, vidas, niveles, estados) |
| `CollisionController` | Detectar intersecciones; no cambia vidas ni puntos |
| `EnemyFactory` | Crear enemigos según su tipo y el nivel |
| `EnemyController` / `BossController` | Movimiento y ataques |
| `PowerUpController` / `EffectsController` | Mejoras, estrellas y explosiones |
| `Levels` | Reglas de dificultad de cada nivel |
| `GameRepository` | Guardar y leer historial y preferencias |
| `SoundManager` | Reproducir efectos y música |
| `GameViewModel` | Unir lógica, Android y navegación |
| `ui/*` | Dibujar y capturar toques, sin reglas de juego |

## Decisiones técnicas

- **Estado inmutable + `mutableStateOf`**: Compose observa una sola variable y nunca dibuja un estado a medias.
- **`GameManager` sin Android**: toda la lógica se prueba con JUnit (66 pruebas).
- **Movimiento por tiempo (`dt`)**: misma velocidad a 60 Hz y 120 Hz; `dt` se limita a 0.05 s para evitar saltos.
- **Tamaños proporcionales a la pantalla** (`GameConfig`): mismo juego en cualquier resolución.
- **Eventos en vez de llamadas directas a audio**: la lógica no sabe que existe el sonido.
- **DataStore y no Room**: pocos datos y simples (historial y 3 preferencias), sin necesidad de tablas.
