# Informe de verificacion de requisitos

## Ejercicio 1: refactorizacion y reglas de negocio
Cumple el calculo requerido: tarifas de software/hardware, descuento por volumen, descuento corporativo sobre el subtotal sin urgencia y recargo normal/urgente/critico. `ValidadorCotizacion` separa la validacion; `Cotizador` retorna el desglose con BigDecimal y redondea el total con HALF_UP. El examen pide seis problemas y dos relaciones justificadas con STUPID; los seis estan descritos aqui: nombres no expresivos, duplicacion, responsabilidades mezcladas, condicionales sin rechazo de tipos invalidos, uso de double y validacion incompleta. Se justifican Tight coupling y Untestability.

Pruebas: 11 casos JUnit para limites, entradas invalidas, cliente corporativo critico y componentes del desglose. Los importes esperados estan fijados como valores independientes calculados con las reglas.

## Ejercicio 2: patrones y flujo
Adapter conecta el contrato propio con el notificador legado; los estados concretos encapsulan transiciones y condiciones. Observer notifica mediante Adapter y registra auditoria en consola; el historial persistido registra el detalle del cambio. Se publica despues del commit y se verifica que los rechazos no emiten eventos. Hay ocho pruebas de estados, tres pruebas transaccionales y diagramas UML de clases/secuencia.

## Ejercicio 3: web y persistencia
El modelo incluye Cliente, Tecnico, Solicitud, HistorialEstado e Idempotencia. Se implementan CRUD de clientes y tecnicos por API, restricciones de borrado, MVC Thymeleaf, servicios/repositorios, asignacion compatible, transacciones, `@Version`, filtros combinables, paginacion de diez y orden descendente. El dashboard muestra metricas, distribucion por estado y carga de cada tecnico por estado. El seed genera 12 clientes, 6 tecnicos y 60 solicitudes con historiales.

Pruebas de integracion sobre H2 verifican render web/API, rollback de la solicitud e historial y rechazo de una version obsoleta. Falta ejecutar el seed y comprobar persistencia con MySQL XAMPP; el puerto local 3306 no estaba disponible durante esta revision.

## Ejercicio 4: API y hosting
Los endpoints requeridos se exponen con DTO de entrada y salida, errores estandarizados, encabezado idempotente persistido con restriccion unica y un caso para reintentos simultaneos. La coleccion Postman cubre alta/reintento/conflicto, invalidos, ID inexistente, asignacion compatible e incompatible, transiciones, version obsoleta, filtros, historial y dashboard.

Se incluyen Dockerfile y configuracion Railway, pero no hay URL HTTPS ni repositorio publicados y la coleccion no se ejecuto contra produccion. El panel Railway indica que termino el periodo de prueba y requiere activar un plan. No se cambio el plan ni se realizo pago.

## Resultado de verificacion
La ultima ejecucion `mvn test` compilo y aprobo 25 pruebas, con 0 fallas, 0 errores y 0 omitidas: 11 de cotizacion, 8 del flujo, 3 transaccionales y 3 de web/API. La entrega de codigo esta lista para revision local. Para cumplir toda la rubrica faltan validacion real de XAMPP, ejecucion Postman en produccion, hosting HTTPS activo, repositorio accesible y evidencias de despliegue.
