# Backlog para GitHub Projects

Las 12 historias ya están creadas como **Issues** del repositorio, con etiquetas, prioridad, sprint (milestone), responsable, tareas, criterios de aceptación y pruebas. Status sugerido: **In Review** hasta adjuntar las evidencias de las pruebas manuales; luego **Done** (cerrar el Issue).

Crear un Issue por historia con estos datos. Campos del proyecto:
**Status** (Backlog, Ready, In Progress, In Review, Done) · **Priority** (High, Medium, Low) ·
**Story Points** (1, 2, 3, 5, 8, 13) · **Sprint** · **Labels** (HU, Backend, UI, Testing, Documentation).

Los story points son una propuesta: ajústenlos en equipo.

| Issue | Prioridad | Puntos | Sprint | Labels | Status |
|---|---|---|---|---|---|
| [HU-01](https://github.com/juandatabares-to/Proyecto-Final/issues/1) Reestructuración y arquitectura | High | 8 | Sprint 1 | HU, Backend, Documentation | In Review |
| [HU-02](https://github.com/juandatabares-to/Proyecto-Final/issues/2) Sistema de disparos | High | 5 | Sprint 1 | HU, Backend, UI, Testing | In Review |
| [HU-03](https://github.com/juandatabares-to/Proyecto-Final/issues/3) Sistema de colisiones | High | 5 | Sprint 2 | HU, Backend, Testing | In Review |
| [HU-04](https://github.com/juandatabares-to/Proyecto-Final/issues/4) Vidas y estados del juego | High | 8 | Sprint 2 | HU, Backend, UI | In Review |
| [HU-05](https://github.com/juandatabares-to/Proyecto-Final/issues/5) Puntuación y récords | High | 5 | Sprint 2 | HU, Backend, UI | In Review |
| [HU-06](https://github.com/juandatabares-to/Proyecto-Final/issues/6) Enemigos con diferentes comportamientos | High | 8 | Sprint 3 | HU, Backend | In Review |
| [HU-07](https://github.com/juandatabares-to/Proyecto-Final/issues/7) Niveles y dificultad progresiva | Medium | 5 | Sprint 3 | HU, Backend | In Review |
| [HU-08](https://github.com/juandatabares-to/Proyecto-Final/issues/8) Power-Ups y mejoras | Medium | 5 | Sprint 4 | HU, Backend, UI | In Review |
| [HU-09](https://github.com/juandatabares-to/Proyecto-Final/issues/9) Jefes finales | Medium | 13 | Sprint 4 | HU, Backend, UI | In Review |
| [HU-10](https://github.com/juandatabares-to/Proyecto-Final/issues/10) Interfaz gráfica y UX | Medium | 8 | Sprint 4 | HU, UI | In Review |
| [HU-11](https://github.com/juandatabares-to/Proyecto-Final/issues/11) Efectos visuales y sonoros | Medium | 8 | Sprint 5 | HU, UI | In Review |
| [HU-12](https://github.com/juandatabares-to/Proyecto-Final/issues/12) Persistencia y estadísticas | Medium | 8 | Sprint 5 | HU, Backend, Testing | In Review |

## Cuerpo sugerido para cada Issue

```markdown
**Como** jugador, **quiero** ..., **para** ...

### Tareas
- [ ] T01 ...
- [ ] T02 ...

### Criterios de aceptación
- [ ] ...

### Evidencias de IA
- Enlace a docs/EVIDENCIAS_IA.md (sección HU-XX)
```

Sugerencia: una rama por historia (`feature/hu-03-colisiones`) y un Pull Request que cierre el Issue con `Closes #3`.
