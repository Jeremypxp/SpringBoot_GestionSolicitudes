# Bitácora de uso de IA

La IA asistió en el diseño inicial de paquetes, entidades JPA, repositorios, servicios, controladores REST, reglas de cotización, flujo de estados, datos demostrativos, documentación y casos de prueba.

## Verificación humana requerida

- Compilar con JDK 17 y Maven y ejecutar `mvn test`.
- Revisar independientemente los cálculos límite del ejercicio 1 y las transiciones del ejercicio 2.
- Ejecutar el SQL de semilla sobre una base creada por Hibernate y comprobar 12 clientes, 6 técnicos, 60 solicitudes e historiales.
- Revisar las validaciones REST, la idempotencia bajo concurrencia y la reversión transaccional.
- Ejecutar la colección Postman contra el hosting público y completar las capturas/resultados reales.
- Revisar configuración de hosting, HTTPS, persistencia y variables secretas antes de publicar.

La salida generada por IA no se considera verificada hasta completar estas comprobaciones. No se ingresaron credenciales reales en los archivos.
