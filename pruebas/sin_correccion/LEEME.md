# Carpeta `sin_correccion`

Esta carpeta conserva evidencias y pruebas de referencia del estado anterior al cierre de **TicketFix** (`v1.2.0`), por lo que **no** se modifica como parte de las correcciones activas.

## Estado actual
- **Pruebas vigentes y CI:** `pruebas/ticketfix/notificacion/` y `pruebas/mejora/ticketfix/notificacion/` (incluyendo `FallaCanalTest.java` ejecutado en `.github/workflows/ci.yml`).
- **Monitoreo de rendimiento:** `pruebas/rendimiento/ticketfix/notificacion/MonitorRendimiento.java` (ejecuta `NotificadorTicket.porCanal(...)` sobre los cuatro canales).
- **Rama de cierre:** `feature/cierre-pendientes` (protegiendo `main` mediante `proteger-main`).
