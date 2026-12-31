# Actividad 4 · Prototipo en Flowable Enterprise

**Responsable de implementación • Integrante 2**  
**Coordinación • Integrante 3 para el servicio y el worker**

El [TO-BE](BPMN/TO-BE.bpmn) es el modelo de análisis. Las [vistas del proceso](Evidencias/04_TO-BE_General.png) se generaron desde sus coordenadas y sirven para revisar el diseño. La ejecución sigue pendiente. Los nombres y campos de esta guía son propuestas del equipo para probar con datos ficticios.

## Primer recorrido

1. Conservar el original en BPMN y trabajar en una copia dentro del proyecto de Flowable Enterprise. Al importar, comprobar que se mantienen los dos carriles, el temporizador y la tarea CrearOportunidad. Si el editor cambia los identificadores, registrar su equivalencia.
2. Configurar las tareas humanas de la tabla como tareas de usuario con Flowable Forms. Asignarlas a la cuenta de prueba del emprendedor. Guardar los valores que usan las compuertas como variables de proceso. Usar valores obligatorios y listas cerradas.
3. Configurar las dos tareas automáticas, las condiciones y el temporizador. Antes de desplegar, comprobar que cada salida de decisión tiene una condición y cada tarea automática una implementación.
4. Con el integrante 3, probar primero el tramo Contacto → Hist → Respuesta. Luego recorrer el caso completo. Exportar el proceso y los formularios editables junto con la configuración necesaria para repetir la prueba.

## Formularios propuestos

Cada fila identifica una tarea del modelo. Los campos de referencia ya capturados deben mostrarse precargados. Pueden reutilizarse formularios entre tareas de cierre.

| ID | Datos que registrar o mostrar |
|---|---|
| Registrar | empresaId (entero), razonSocial, ciudad |
| Clasificar | rubro, actividad, nombreContacto, cargo |
| Contacto | empresaId, nombreContacto, canal, fecha, respuesta, observaciones |
| Seguimiento | proximaAccion, fechaSeguimiento (fecha y hora futura con zona horaria) |
| Entrevista | fechaEntrevista, interlocutor, resumen |
| Necesidad | necesidadId, descripcionNecesidad, impacto, hayOportunidad (booleano) |
| CrearOportunidad | Mostrar empresaId y necesidadId. Registrar oportunidadId y titulo. Inicializar estadoOportunidad en EVALUACION. |
| Evaluar | fundamento, viable (booleano) |
| Proponer | versionPropuesta, solucion, condicionesPropuestas |
| Acuerdo | decisionEmpresa, condicionesAcordadas si acepta |
| Piloto | intento, criterioExito, fechaPiloto |
| Resultados | resultados, comentarios, validada (booleano), siguienteAccion obligatoria si validada es falso |
| Validar | proximosPasos |
| FinProspecto, Cerrar, FinPiloto | motivo obligatorio, referencia al prospecto u oportunidad correspondiente |

Para la prueba, usar identificadores de ejemplo distintos. Consultar los [estados definidos](Analisis-y-diseno.md) en cada transición. Conservar por separado la respuesta del contacto y la decisión sobre la propuesta.

## Decisiones y esperas

| Compuerta | Variable | Valor → destino |
|---|---|---|
| Respuesta | respuesta | INTERES → Entrevista · PENDIENTE → Seguimiento · SIN_INTERES → Descartar |
| Potencial | hayOportunidad | true → CrearOportunidad · false → FinProspecto |
| Viable | viable | true → Preparar · false → Cerrar |
| Decision | decisionEmpresa | ACEPTA → Ensayo · RECHAZA → Cerrar |
| Balance | validada | true → Validar · false → Revision |
| Revision | siguienteAccion | REPETIR → Ensayo · MODIFICAR → Preparar · CERRAR → FinPiloto |

Retomar, Preparar y Ensayo reúnen caminos. En Fecha, vincular el temporizador a fechaSeguimiento. Al vencer debe volver a Contacto. En Descartar, configurar la actualización automática de estadoEmpresa a DESCARTADA. Registrar la falta de interés como motivo. En cada repetición limpiar las decisiones anteriores del formulario sin borrar el historial.

## Acuerdo de integración para Hist

El integrante 2 configura el trabajo externo en Hist con el tópico **registrar-interaccion**. El integrante 3 implementa **RegistrarInteraccionWorker** y el servicio Java **POST /api/interacciones**. Usar estos ejemplos para comprobar juntos el intercambio.

Solicitud de prueba

~~~json
{"empresaId":1,"nombreContacto":"Ana Pérez","canal":"CORREO","fecha":"2026-12-30","respuesta":"INTERES","observaciones":"Acepta entrevista"}
~~~

Respuesta de prueba

~~~json
{"interaccionId":101,"empresaId":1,"registroExitoso":true,"estadoEmpresa":"CONTACTADA"}
~~~

El worker devuelve interaccionId, registroExitoso y estadoEmpresa al proceso. Conservar respuesta para decidir la ruta. Si el servicio falla o no confirma el registro, informar el fallo al motor y evitar que la instancia avance como si se hubiera guardado. Para los reintentos, usar el mismo identificador del trabajo para evitar duplicados. Si la API responde datos fijos, declarar la simulación en la demostración.

## Pruebas pendientes

| Caso | Entradas o acción | Resultado esperado |
|---|---|---|
| Principal | INTERES, hayOportunidad=true, viable=true, ACEPTA, validada=true | Se crea la oportunidad antes de evaluarla y finaliza en Validada. |
| Seguimiento | PENDIENTE, fecha próxima y luego INTERES | Se espera hasta la fecha y se registran dos contactos. |
| Descarte | SIN_INTERES | Estado DESCARTADA sin entrevista. |
| Sin potencial | hayOportunidad=false | Se exige motivo y no se crea oportunidad. |
| Rechazo | RECHAZA | Se cierra sin iniciar piloto. |
| Revisión | validada=false, MODIFICAR | Se presenta otra versión y se pide nueva aceptación. |
| Repetición | validada=false, REPETIR | Se inicia otro intento sin perder el anterior. |
| Fallo | Interrumpir la API de prueba durante Hist | Se identifica el trabajo fallido y se evita continuar con datos sin confirmar. |

Guardar como evidencia el identificador de instancia, el formulario de contacto, la petición y respuesta de la API, el registro del worker, la tarea siguiente y el final alcanzado. Anotar el resultado observado y la fecha por cada prueba ejecutada. La guía cubre la preparación del prototipo y su integración con las actividades 5 a 7.
