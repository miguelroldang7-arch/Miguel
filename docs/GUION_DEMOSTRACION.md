# Guion de demostración — TicketFix (v1.2.0)

1. **Pruebas unitarias y de falla:** Ejecutar `NotificadorTicketTest`, `CanalTest` y `FallaCanalTest` con JUnit 4.
2. **Integración continua:** Verificar que `.github/workflows/ci.yml` compile y ejecute las pruebas en `ubuntu-latest`.
3. **Monitoreo de rendimiento:** Ejecutar `MonitorRendimiento` sobre los cuatro canales usando `NotificadorTicket.porCanal(...)`.
4. **Gobernanza:** Confirmar que `main` permanece protegida por `proteger-main` y recibe cambios vía Pull Request.
