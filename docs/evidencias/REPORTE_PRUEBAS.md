# Reporte de pruebas unitarias

Generado el 14/12/2026 15:08 (hora de Colombia) ejecutando las clases de `app/src/test` con JUnit 4.

**Resultado: 66/66 pruebas aprobadas.**

### BossControllerTest
- [x] cada fase tiene un patron de ataque distinto
- [x] la fase cambia segun la vida
- [x] el jefe entra desde arriba y se detiene en su posicion
- [x] no ataca mientras entra ni antes de tiempo
- [x] despues de atacar reinicia el temporizador

### BulletControllerTest
- [x] fuera del area cuando sale por arriba o por los lados
- [x] el disparo triple crea tres proyectiles en abanico con ids distintos
- [x] el proyectil sube segun su velocidad y el tiempo
- [x] el proyectil nace centrado sobre la punta de la nave
- [x] canShoot respeta el tiempo minimo y el maximo de proyectiles
- [x] el tamano del proyectil es proporcional a la pantalla

### CollisionControllerTest
- [x] varios proyectiles y enemigos a la vez
- [x] detecta al enemigo que choca con la nave
- [x] los enemigos sin impacto no desaparecen
- [x] un proyectil destruye a un enemigo basico y queda inactivo
- [x] rectangulos que se cruzan colisionan
- [x] un proyectil inactivo ya no hace dano
- [x] un mismo proyectil no destruye a dos enemigos superpuestos
- [x] un enemigo resistente necesita tres impactos
- [x] rectangulos separados o que solo se tocan en el borde no colisionan
- [x] el punto debil del jefe recibe el doble de dano
- [x] el jefe es inmune mientras entra

### EnemyTest
- [x] la dificultad aumenta con cada nivel
- [x] el enemigo horizontal rebota en los bordes
- [x] el perseguidor se acerca a la nave
- [x] la fabrica nunca crea enemigos fuera del ancho de pantalla
- [x] existen al menos tres tipos con caracteristicas distintas
- [x] la vida inicial depende del tipo
- [x] el tipo aleatorio respeta los pesos
- [x] el enemigo vertical solo baja

### PlayerControllerTest
- [x] la nave no sale por abajo ni sube de la mitad
- [x] la nave no sale por los lados
- [x] la nave aparece centrada en la parte inferior

### PersistenceTest
- [x] el historial se guarda y se recupera igual
- [x] clasificacion de mayor a menor puntuacion
- [x] estadisticas del historial
- [x] el marcador se reinicia pero el record se conserva
- [x] texto vacio o danado no rompe la app

### GameFlowTest
- [x] disparo triple y rapido
- [x] el jefe aparece tras destruir suficientes enemigos y deja de haber oleadas
- [x] el jefe dispara al jugador
- [x] al terminar la invulnerabilidad otro choque si quita vida
- [x] con cero vidas termina la partida
- [x] el enemigo resistente sobrevive al primer impacto
- [x] el escudo absorbe un impacto sin quitar vida
- [x] en pausa el juego no avanza y se puede reanudar
- [x] derrotar al jefe da recompensa y pasa al siguiente nivel
- [x] un choque quita una sola vida aunque dure varios cuadros
- [x] el record cargado se respeta y el resumen de partida es correcto
- [x] un proyectil que impacta destruye al enemigo, crea explosion y da puntos
- [x] vida extra suma una vida sin pasar del maximo
- [x] derrotar al jefe del ultimo nivel es victoria
- [x] reiniciar restablece todo menos el record
- [x] el jugador empieza con las vidas definidas
- [x] los power-ups expiran

### GameManagerTest
- [x] la app empieza en el menu y no se dispara
- [x] los enemigos aparecen dentro del ancho de pantalla
- [x] mayor velocidad hace que el proyectil suba mas rapido
- [x] disparar agrega un proyectil al estado
- [x] nunca hay mas proyectiles que el maximo
- [x] no se puede disparar dos veces seguidas sin esperar
- [x] los proyectiles se eliminan al salir de la pantalla
- [x] el disparo automatico dispara periodicamente
- [x] la velocidad de proyectil se limita al rango permitido
- [x] los proyectiles suben
- [x] sin disparo automatico no se dispara solo

