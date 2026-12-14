# Backlog para GitHub Projects

Crear un Issue por historia con estos datos. Campos del proyecto:
**Status** (Backlog, Ready, In Progress, In Review, Done) · **Priority** (High, Medium, Low) ·
**Story Points** (1, 2, 3, 5, 8, 13) · **Sprint** · **Labels** (HU, Backend, UI, Testing, Documentation).

Los story points son una propuesta: ajústenlos en equipo.

| Issue | Prioridad | Puntos | Sprint | Labels | Status |
|---|---|---|---|---|---|
| HU-01 Reestructuración y arquitectura | High | 8 | Sprint 1 | HU, Backend, Documentation | In Review |
| HU-02 Sistema de disparos | High | 5 | Sprint 1 | HU, Backend, UI, Testing | In Review |
| HU-03 Sistema de colisiones | High | 5 | Sprint 2 | HU, Backend, Testing | Backlog |
| HU-04 Vidas y estados del juego | High | 8 | Sprint 2 | HU, Backend, UI | Backlog |
| HU-05 Puntuación y récords | High | 5 | Sprint 2 | HU, Backend, UI | Backlog |
| HU-06 Enemigos con diferentes comportamientos | High | 8 | Sprint 3 | HU, Backend | Backlog |
| HU-07 Niveles y dificultad progresiva | Medium | 5 | Sprint 3 | HU, Backend | Backlog |
| HU-08 Power-Ups y mejoras | Medium | 5 | Sprint 4 | HU, Backend, UI | Backlog |
| HU-09 Jefes finales | Medium | 13 | Sprint 4 | HU, Backend, UI | Backlog |
| HU-10 Interfaz gráfica y UX | Medium | 8 | Sprint 4 | HU, UI | Backlog |
| HU-11 Efectos visuales y sonoros | Medium | 8 | Sprint 5 | HU, UI | Backlog |
| HU-12 Persistencia y estadísticas | Medium | 8 | Sprint 5 | HU, Backend, Testing | Backlog |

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
