# Lista de evidencias (todo en un solo lugar)

Esta es la lista completa de lo que debes evidenciar. Ve de arriba hacia abajo.

**Cómo usarla:**

1. Haz lo que dice **Qué hacer** en el emulador.
2. Toma la captura (botón 📷 del emulador) o el video (Win + Alt + R), y guárdala con el nombre que aparece en **Nombre del archivo**.
3. Haz clic en el enlace **Subir aquí**: te lleva directo al Issue de esa historia en GitHub.
4. Baja hasta el final de la página, al cuadro **Add a comment**. Escribe el número de la prueba, arrastra el archivo al cuadro y dale **Comment**.
5. Sube a la descripción del Issue y marca la casilla **Prueba manual N realizada**.
6. Cuando un Issue tenga todas sus casillas marcadas, dale **Close issue** al final de la página.

---

## Paso 0 · Pruebas unitarias (una sola vez)

| Qué hacer | Qué tomar | Nombre del archivo | Dónde subir |
|---|---|---|---|
| En Android Studio, panel izquierdo: **app › kotlin+java › com.example.spaceshooter (test)** → clic derecho → **Run 'Tests in spaceshooter'** | Captura del panel de abajo con **66 tests passed** | `pruebas_unitarias.png` | Un comentario en cada Issue del #1 al #9 y en el #12 |

---

## HU-01 · Reestructuración y arquitectura del videojuego

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/1](https://github.com/juandatabares-to/Proyecto-Final/issues/1)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Abrir el proyecto y ejecutar Build › Make Project | Compila sin errores | 📷 Captura | `HU-01_prueba1.png` |
| 2 | Jugar y mover la nave | El HUD y la nave se actualizan al instante | 📷 Captura | `HU-01_prueba2.png` |
| 3 | Arrastrar la nave hacia los bordes | No sale de la pantalla; los enemigos bajan y desaparecen al salir | 📷 Captura | `HU-01_prueba3.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-02 · Sistema de disparos de la nave

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/2](https://github.com/juandatabares-to/Proyecto-Final/issues/2)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Tocar FUEGO | Sale un proyectil amarillo desde la punta y sube | 📷 Captura | `HU-02_prueba1.png` |
| 2 | Tocar FUEGO muy rápido | No salen más de 4 disparos por segundo | 🎥 Video | `HU-02_prueba2.mp4` |
| 3 | Activar Auto | Dispara solo | 🎥 Video | `HU-02_prueba3.mp4` |
| 4 | Configuración → mover la barra de velocidad y jugar | Los proyectiles cambian de velocidad | 📷 Captura | `HU-02_prueba4.png` |
| 5 | Ejecutar en dos emuladores de distinto tamaño | Proporciones iguales | 📷 Captura | `HU-02_prueba5.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-03 · Sistema de colisiones

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/3](https://github.com/juandatabares-to/Proyecto-Final/issues/3)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Disparar a un enemigo rojo | Explosión, sonido y +10 puntos | 🎥 Video | `HU-03_prueba1.mp4` |
| 2 | Dejar que un enemigo choque con la nave | El enemigo explota y se pierde una vida | 🎥 Video | `HU-03_prueba2.mp4` |
| 3 | Disparar con Auto a varios enemigos | Cada proyectil destruye un solo enemigo | 🎥 Video | `HU-03_prueba3.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-04 · Sistema de vidas y estados del juego

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/4](https://github.com/juandatabares-to/Proyecto-Final/issues/4)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Dejar que un enemigo choque | Se pierde 1 ♥ y la nave parpadea; mientras parpadea no pierde más | 🎥 Video | `HU-04_prueba1.mp4` |
| 2 | Tocar II y luego Continuar | El juego se detiene y se reanuda | 📷 Captura | `HU-04_prueba2.png` |
| 3 | Perder las 3 vidas | Pantalla Game Over con puntuación y récord | 📷 Captura | `HU-04_prueba3.png` |
| 4 | Tocar Jugar de nuevo | Todo vuelve a empezar: 3 vidas, 0 puntos, nivel 1 | 📷 Captura | `HU-04_prueba4.png` |
| 5 | Derrotar al jefe del nivel 3 | Pantalla de Victoria | 🎥 Video | `HU-04_prueba5.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-05 · Sistema de puntuación y récords

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/5](https://github.com/juandatabares-to/Proyecto-Final/issues/5)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Destruir enemigos de distintos tipos | El marcador sube al instante con distintos valores | 📷 Captura | `HU-05_prueba1.png` |
| 2 | Terminar una partida y jugar otra | El marcador vuelve a 0 y el récord se mantiene | 📷 Captura | `HU-05_prueba2.png` |
| 3 | Cerrar la app y volver a abrirla | El récord sigue en el menú; aparece en Récords | 📷 Captura | `HU-05_prueba3.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-06 · Enemigos con diferentes comportamientos

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/6](https://github.com/juandatabares-to/Proyecto-Final/issues/6)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Observar los enemigos del nivel 1 | Hay enemigos que bajan recto y otros verdes que van de lado a lado | 🎥 Video | `HU-06_prueba1.mp4` |
| 2 | Disparar a un enemigo morado (nivel 2) | Necesita 3 impactos; su barra verde baja | 📷 Captura | `HU-06_prueba2.png` |
| 3 | Moverse con un perseguidor rosado en pantalla | El enemigo sigue a la nave | 🎥 Video | `HU-06_prueba3.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-07 · Niveles y dificultad progresiva

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/7](https://github.com/juandatabares-to/Proyecto-Final/issues/7)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Empezar una partida | Aparece *NIVEL 1* y el HUD muestra *Nivel 1/3* | 📷 Captura | `HU-07_prueba1.png` |
| 2 | Derrotar al primer jefe | Aparece *NIVEL 2*; los enemigos salen más seguido, más rápidos y variados | 🎥 Video | `HU-07_prueba2.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-08 · Power-Ups y mejoras de la nave

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/8](https://github.com/juandatabares-to/Proyecto-Final/issues/8)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Recoger un círculo de color | Suena el efecto y aparece la mejora en el HUD con su tiempo | 📷 Captura | `HU-08_prueba1.png` |
| 2 | Con escudo, dejar que un enemigo choque | No se pierde vida y el anillo desaparece | 📷 Captura | `HU-08_prueba2.png` |
| 3 | Recoger *Triple* y disparar | Salen 3 proyectiles en abanico | 🎥 Video | `HU-08_prueba3.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-09 · Jefes finales (Boss Battles)

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/9](https://github.com/juandatabares-to/Proyecto-Final/issues/9)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Destruir 15 enemigos en el nivel 1 | Aviso *¡ALERTA!*, entra el jefe con su barra de vida | 🎥 Video | `HU-09_prueba1.mp4` |
| 2 | Disparar al núcleo rojo y luego al cuerpo | La barra baja más rápido en el núcleo | 🎥 Video | `HU-09_prueba2.mp4` |
| 3 | Bajarle la vida a la mitad | Cambia a fase 2: se mueve más rápido y dispara en abanico | 🎥 Video | `HU-09_prueba3.mp4` |
| 4 | Derrotarlo | Explosión grande, puntos extra, cae una vida y empieza el nivel 2 | 📷 Captura | `HU-09_prueba4.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-10 · Interfaz gráfica y experiencia de usuario

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/10](https://github.com/juandatabares-to/Proyecto-Final/issues/10)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Abrir la app y entrar a cada botón del menú | Se abren Instrucciones, Récords y Configuración; *Volver* y el botón atrás regresan | 📷 Captura | `HU-10_prueba1.png` |
| 2 | Jugar | El HUD muestra ♥, puntos, récord, nivel y mejoras | 📷 Captura | `HU-10_prueba2.png` |
| 3 | Tocar II / perder todas las vidas | Menú de pausa / Game Over superpuestos sobre el juego | 📷 Captura | `HU-10_prueba3.png` |
| 4 | Probar en un teléfono pequeño y en una tableta | Todo se ve proporcionado y legible | 📷 Captura | `HU-10_prueba4.png` |
| 5 | Activar TalkBack y recorrer los botones | Lee *Disparar*, *Pausar*, *Vidas: 3* | 📷 Captura | `HU-10_prueba5.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-11 · Efectos visuales y sonoros

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/11](https://github.com/juandatabares-to/Proyecto-Final/issues/11)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Abrir la app | Estrellas en movimiento detrás del menú; suena la música | 📷 Captura | `HU-11_prueba1.png` |
| 2 | Disparar, destruir, recibir daño, recoger mejora, aparición del jefe | Cada evento tiene su sonido y su efecto visual | 🎥 Video | `HU-11_prueba2.mp4` |
| 3 | Configuración → apagar Música y Efectos | Silencio total; se conserva al reabrir la app | 📷 Captura | `HU-11_prueba3.png` |
| 4 | Jugar con muchos enemigos y Auto activado | No se notan tirones | 🎥 Video | `HU-11_prueba4.mp4` |

- [ ] Todas subidas y casillas marcadas en el Issue

## HU-12 · Persistencia de información y estadísticas

👉 **Subir aquí:** [https://github.com/juandatabares-to/Proyecto-Final/issues/12](https://github.com/juandatabares-to/Proyecto-Final/issues/12)

| Prueba | Qué hacer | Qué debe pasar (y debe verse en la evidencia) | Tipo | Nombre del archivo |
|---|---|---|---|---|
| 1 | Jugar 3 partidas y abrir Récords | Aparecen las 3, ordenadas de mayor a menor, con estadísticas | 📷 Captura | `HU-12_prueba1.png` |
| 2 | Cerrar la app por completo (quitarla de recientes) y abrirla | Historial, récord y configuración siguen igual | 📷 Captura | `HU-12_prueba2.png` |

- [ ] Todas subidas y casillas marcadas en el Issue

---

**Total: 42 pruebas manuales + 1 captura de pruebas unitarias.**

Consejo: en una misma partida salen evidencias de varias historias a la vez. Graba un video largo y luego recorta los pedazos, o toma capturas a medida que pasan las cosas.

## Último paso · Evidencias de IA

Abre en Android Studio el archivo `docs/EVIDENCIAS_IA.md` (panel izquierdo, cambia la vista de **Android** a **Project**, y abre la carpeta **docs**). Llena las partes marcadas con ✍️ con tus palabras, guarda y sube con **Git › Commit** y luego **Push**.