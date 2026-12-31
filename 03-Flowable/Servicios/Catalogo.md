> Propuesta inicial. El código 201 está pendiente de conciliación con el 200 observado en Postman. Ver [integración](../Integracion-Java.md).

# Actividad 5 · Catálogo inicial de servicios Java REST

Se propone una API Java con operaciones agrupadas por recurso. El primer desarrollo corresponde a **Hist**. Las demás operaciones se proyectan para el producto y no requieren implementación en esta entrega. Las decisiones y esperas pertenecen al proceso BPMN.

Las claves entre llaves son enteros de ruta. Las demás entradas viajan en un cuerpo JSON. Los datos se describen en [OpenAPI](openapi.json). Las fechas usan AAAA-MM-DD y los seguimientos incluyen hora y zona.

| Actividad BPMN | Operación y propósito | Método y ruta | Entrada JSON | Salida correcta |
|---|---|---|---|---|
| Registrar | Crear la ficha de empresa | `POST /api/empresas` | razonSocial, ciudad | 201 · empresaId, estadoEmpresa |
| Clasificar | Clasificar la empresa | `PATCH /api/empresas/{empresaId}` | rubro, actividad | 200 · empresaId, estadoEmpresa |
| Clasificar | Identificar al interlocutor | `POST /api/empresas/{empresaId}/contactos` | nombreContacto, cargo | 201 · contactoId, nombreContacto |
| Contacto | Consultar la ficha antes de contactar | `GET /api/empresas/{empresaId}` | Sin cuerpo | 200 · empresaId, razonSocial, ciudad, rubro, actividad, estadoEmpresa |
| Hist | Registrar el acercamiento y su respuesta | `POST /api/interacciones` | empresaId, nombreContacto, canal, fecha, respuesta, observaciones | 201 · interaccionId, empresaId, registroExitoso, estadoEmpresa |
| Contacto | Recuperar el historial de acercamientos | `GET /api/empresas/{empresaId}/interacciones` | Sin cuerpo | 200 · lista de interaccionId, nombreContacto, fecha, canal, respuesta, observaciones |
| Seguimiento | Agendar la próxima acción | `POST /api/empresas/{empresaId}/seguimientos` | proximaAccion, fechaSeguimiento | 201 · seguimientoId, estadoEmpresa |
| Descartar FinProspecto | Registrar el descarte del prospecto | `PATCH /api/empresas/{empresaId}/descarte` | motivo | 200 · empresaId, estadoEmpresa |
| Entrevista | Documentar la entrevista | `POST /api/empresas/{empresaId}/entrevistas` | fechaEntrevista, interlocutor, resumen | 201 · entrevistaId, estadoEmpresa |
| Necesidad | Guardar una necesidad de la entrevista | `POST /api/entrevistas/{entrevistaId}/necesidades` | descripcionNecesidad, impacto, hayOportunidad | 201 · necesidadId |
| CrearOportunidad | Vincular una oportunidad con la empresa y la necesidad | `POST /api/oportunidades` | empresaId, necesidadId, titulo | 201 · oportunidadId, estadoOportunidad, estadoEmpresa |
| Evaluar | Consultar el avance de la oportunidad | `GET /api/oportunidades/{oportunidadId}` | Sin cuerpo | 200 · oportunidadId, empresaId, necesidadId, titulo, estadoOportunidad |
| Evaluar | Guardar la evaluación de viabilidad | `PATCH /api/oportunidades/{oportunidadId}/viabilidad` | fundamento, viable | 200 · oportunidadId, estadoOportunidad |
| Proponer | Agregar una versión de la propuesta | `POST /api/oportunidades/{oportunidadId}/propuestas` | versionPropuesta, solucion, condicionesPropuestas | 201 · propuestaId, estadoOportunidad |
| Acuerdo | Registrar la decisión de la empresa | `PATCH /api/propuestas/{propuestaId}/respuesta` | decisionEmpresa, condicionesAcordadas | 200 · propuestaId, estadoOportunidad |
| Piloto | Registrar un intento de piloto aceptado | `POST /api/propuestas/{propuestaId}/pilotos` | intento, criterioExito, fechaPiloto | 201 · pilotoId, estadoOportunidad |
| Resultados | Guardar la evaluación del intento | `PATCH /api/pilotos/{pilotoId}/resultados` | resultados, comentarios, validada, siguienteAccion | 200 · pilotoId, estadoOportunidad |
| Validar | Confirmar validación y próximos pasos | `PATCH /api/oportunidades/{oportunidadId}/validacion` | proximosPasos | 200 · oportunidadId, estadoOportunidad |
| Cerrar FinPiloto | Cerrar la oportunidad con motivo | `PATCH /api/oportunidades/{oportunidadId}/cierre` | motivo | 200 · oportunidadId, estadoOportunidad |

## Primer servicio · Registrar interacción

El worker RegistrarInteraccionWorker obtiene el trabajo del tópico **registrar-interaccion** y envía la [solicitud](solicitud.json) a POST /api/interacciones. Debe comprobar HTTP 201, registroExitoso verdadero, empresaId coincidente e interaccionId válido antes de completar Hist. Devolver interaccionId, registroExitoso y estadoEmpresa al motor. Conservar respuesta para la compuerta. La [respuesta](respuesta.json) es un ejemplo simulado. En caso de error registrar el fallo sin completar el trabajo. Evitar duplicados al reintentar el mismo trabajo.

## Reglas de negocio

- Al aceptar se exigen condicionesAcordadas. Solo una versión aceptada habilita el piloto. Si se modifica la solución, registrar otra versión y pedir aceptación.
- Con validada=false se exige siguienteAccion. Cada repetición genera un nuevo intento. El estado final se confirma en Validar o en el cierre.
- En Descartar se envía el motivo SIN_INTERES. En FinProspecto se usa el motivo que ingresó el emprendedor.
- Para este prototipo los identificadores de empresa, necesidad y oportunidad se cargan a mano. En el diseño futuro provienen de la respuesta de creación. Los estados se definen en el documento de análisis del equipo.
