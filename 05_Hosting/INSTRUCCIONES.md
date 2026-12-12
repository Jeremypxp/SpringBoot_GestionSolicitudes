# Publicación en hosting

La raíz incluye `Dockerfile` y `railway.toml`. En Railway, crear un proyecto, añadir un servicio MySQL persistente y desplegar el repositorio. Configurar `MYSQLHOST`, `MYSQLPORT`, `MYSQLDATABASE`, `MYSQLUSER` y `MYSQLPASSWORD` del plugin MySQL como variables del servicio web (o definir `DB_URL`, `DB_USER`, `DB_PASSWORD`). La app escucha `PORT`.

Crear una instancia MySQL persistente en el mismo hosting o proveedor compatible. Configurar secretos como variables de entorno del servicio. Activar HTTPS en el dominio del proveedor. Configurar health check en `/` y confirmar persistencia después de reiniciar.

Pendiente de completar con datos reales: nombre del proveedor, URL HTTPS de la web, URL base de API, URL del repositorio accesible al docente, capturas de despliegue y resultado de las pruebas Postman. No se publicaron recursos ni se inventaron enlaces, porque se requiere conexión a una cuenta del estudiante.
