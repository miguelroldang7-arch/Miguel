# Estrategia de ramas de TicketFix

| Rama | Propósito | Reglas |
|------|-----------|--------|
| main | Versión estable del sistema | Solo recibe cambios por pull request con CI en verde |
| feature/<nombre> | Nuevas mejoras (ej. feature/canal-telegram) | Se crea desde main y se elimina al fusionar |
| fix/<nombre> | Correcciones de errores | Se crea desde main y se elimina al fusionar |

## Convención de commits
Formato: tipo: descripción en minúscula.
Tipos: feat (nueva funcionalidad), fix (corrección), docs (documentación), ci (flujo de integración), test (pruebas).

## Flujo de integración
1. Crear rama desde main.
2. Hacer commits pequeños y descriptivos.
3. Abrir pull request hacia main.
4. Esperar el flujo CI TicketFix en verde y revisar los cambios (Files changed).
5. Fusionar (Merge) y eliminar la rama.
6. Etiquetar versiones estables con versionado semántico (vMAYOR.MENOR.PARCHE).
