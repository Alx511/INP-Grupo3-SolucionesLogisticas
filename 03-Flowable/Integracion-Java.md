# Prueba integrada de la primera entrega

Alexis Sanhueza lidera la conexión con Java. Gabriel Méndez apoya los cambios en Flowable. Según el acta, Alexis ya probó los servicios por separado en Postman.

1. Acordar el código de éxito de `POST /api/interacciones`. El [contrato inicial](Servicios/openapi.json) propone 201 y Postman devolvió 200. Ajustar contrato, servicio y validación del worker al mismo criterio. Documentar también la correspondencia de `POST /api/empresas/evaluar` con el catálogo.
2. Conservar el ZIP original. En una versión de integración, cambiar la tarea `Hist` que hoy guarda `registroSimulado = true` por una tarea externa del tópico `registrar-interaccion`. Mantener las conexiones de entrada y salida. Publicar la nueva versión e iniciar una instancia nueva.
3. Verificar que `RegistrarInteraccionWorker` (puerto previsto 8081) tenga acceso autorizado a Sandbox y pueda tomar el trabajo. En el entorno local previsto el worker llama a `POST http://localhost:8080/api/interacciones`. Esa dirección se interpreta desde el equipo donde corre el worker.
4. Enviar `empresaId`, `nombreContacto`, `canal`, `fecha`, `respuesta` y `observaciones`. Los ejemplos de [solicitud](Servicios/solicitud.json) y [respuesta](Servicios/respuesta.json) son simulados. Usar el ID de la nueva prueba.
5. Verificar el código acordado, la empresa, el identificador de interacción y el éxito del registro. Devolver `interaccionId`, `registroExitoso` y `estadoEmpresa` al completar el trabajo. Preservar `respuesta`. Ante fallos, registrar el error y evitar duplicados en los reintentos.

## Criterio de cierre

Con `respuesta = INTERES` la misma instancia debe abrir «Coordinar y realizar entrevista» tras la respuesta de Java. Conservar el identificador de instancia y trabajo, el registro del worker, la solicitud y respuesta HTTP y la captura de la tarea siguiente. Excluir credenciales y datos personales de las evidencias.
