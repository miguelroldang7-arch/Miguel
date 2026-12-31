# Changelog

Todas las modificaciones notables de este proyecto serán documentadas en este archivo.

## [1.2.1] - 2026-12-31
### Agregado
- Pruebas de falla del canal y de mensajes grandes (FallaCanalTest); el flujo CI ejecuta ahora 12 pruebas.
- Monitor de rendimiento que usa el notificador completo con los cuatro canales y la mediana de cinco rondas.
- Guion de demostración (docs/GUION_DEMOSTRACION.md) y aclaración de la carpeta sin_correccion.

## [1.2.0] - 2026-12-29
### Agregado
- Canal Telegram (NotificacionTelegram) y enum Canal con porCanal y setCanal.
- Flujo de integración continua con GitHub Actions (ci.yml) y 9 pruebas JUnit.
- Estrategia de ramas y convención de commits (docs/ESTRATEGIA_RAMAS.md).
- Monitoreo de rendimiento (rendimiento.yml) y salida con buffer (ConfiguracionSalida).

### Modificado
- Se eliminó el flujo antiguo pruebas.yml.

## [1.1.0] - 2026-12-12
### Agregado
- Canal Telegram, integración continua y estrategia de ramas.

## [0.1.0] - 2026-09-29
### Añadido
- Creación del archivo README.md con la descripción general, objetivos, arquitectura y componentes del sistema TicketFix.
- Configuración inicial del repositorio en GitHub para la asignatura Ingeniería de Software I (UAPA).

## [0.2.0] - 2026-10-08
### Añadido
- Documentación de requisitos funcionales y no funcionales con criterios de aceptación (RF-01 a RF-05, RNF-01 a RNF-05).
- Modelos UML del sistema: casos de uso, clases, secuencia y actividades.
- Definición de la arquitectura por capas con diagrama de componentes.
- Tablero de GitHub Projects con tareas clasificadas por prioridad, responsable y estado.

### Modificado
- README.md ampliado con problema, funcionalidades, organización frontend/backend y herramientas.
