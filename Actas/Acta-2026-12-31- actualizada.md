# Acta de Reunión N° 1 — Entrega 1

## Información general

* **Proyecto:** Plataforma de Prospección y Validación de Soluciones Logísticas
* **Asignatura:** Integración de Plataformas (Iplacex) — Grupo 3
* **Fecha:** 31 de diciembre de 2026
* **Modalidad:** Coordinación remota / asíncrona
* **Participantes:**
  * Ignacio Aracena Cortez (Integrante 1)
  * Gabriel Méndez Marchant (Integrante 2)
  * Alexis Sanhueza Parra (Integrante 3)

---

## 1. Avances por integrante

**Estado al cierre del 31 de diciembre.** Gabriel completó el escenario principal del prototipo en Sandbox. Alexis puede iniciar la integración con Java. La instancia de ensayo simuló el registro del contacto, por lo que aún falta demostrar la llamada al servicio desde Flowable.

### Ignacio Aracena Cortez · Actividades 1 a 3

- Completó el diagnóstico y análisis del caso en `Analisis-y-diseno.md`.
- Finalizó los modelos BPMN AS-IS y TO-BE y exportó las fuentes editables y las imágenes.
- Documentó la propuesta de integración en `Actividad-4.md`.

### Gabriel Méndez Marchant · Actividades 4 y 5

- Implementó el proceso TO-BE y sus 16 formularios en Flowable Enterprise. Publicó `PlataformaSolucionesLogisticas` en Work Sandbox.
- Configuró los permisos de inicio, la asignación de tareas, las variables y las condiciones de decisión. Corrigió las expresiones de las tareas automáticas y el tipo de dato de las casillas de verificación.
- Completó el caso de prueba CP01 en `Logística · EnsayoLocal` con la empresa ficticia Distribuidora Los Andes SpA, ID 3. El recorrido abarcó el registro, la entrevista, la evaluación de la oportunidad, la propuesta y la validación del piloto. La instancia se inició a las 19:58 y finalizó a las 20:02 del 31 de diciembre de 2026 con estado **Completed**.
- Preparó el catálogo inicial de 19 operaciones REST y la especificación `openapi.json`. Queda por conciliar el contrato inicial con los servicios implementados.

### Alexis Sanhueza Parra · Actividades 6 a 8

- Estructuró el repositorio del equipo en GitHub, `INP-Grupo3-SolucionesLogisticas`.
- Desarrolló los servicios REST en Java Spring Boot y reportó pruebas satisfactorias en Postman con `200 OK` para `POST /api/empresas/evaluar` y `POST /api/interacciones`.
- Implementó `RegistrarInteraccionWorker` con el tópico `registrar-interaccion` y diseñó la arquitectura en `modelo-arquitectura.drawio` y su versión PNG.

## 2. Acuerdos y alcance de la entrega

Se mantiene la distribución de actividades indicada en la sección anterior. Para la primera entrega, los servicios operan en memoria con respuestas estructuradas. La persistencia en una base de datos relacional se mantiene para la segunda evaluación.

**Integración pendiente de la primera evaluación.** Alexis liderará la prueba con apoyo de Gabriel en Flowable. Se conservará el ensayo funcional como respaldo. En la versión de integración, la tarea `Hist` deberá generar un trabajo externo con el tópico `registrar-interaccion`. El worker, configurado en el puerto 8081, invocará `POST http://localhost:8080/api/interacciones` en el entorno local previsto.

Antes de la prueba, Gabriel y Alexis deben acordar el código de éxito de esa operación. El contrato inicial especifica `201 Created` y Postman registró `200 OK`. También deben incorporar al catálogo la operación implementada `POST /api/empresas/evaluar` o documentar su correspondencia con la operación prevista.

**Criterio de cierre.** Una misma instancia debe generar el trabajo, recibir la respuesta de Java mediante el worker y continuar a la siguiente tarea. Con la respuesta `INTERES`, debe abrirse «Coordinar y realizar entrevista». Se conservarán el identificador de la instancia, el registro del worker, la solicitud y respuesta de la API y la captura de la tarea siguiente.

## 3. Compromisos y próximos pasos

| Responsable | Compromiso | Estado |
|---|---|---|
| Gabriel Méndez | Implementar el prototipo, completar CP01 y preparar el catálogo inicial. | Completado |
| Gabriel Méndez | Entregar a Alexis la exportación actualizada. Subir las fuentes a `03-Flowable/` y las capturas de CP01 a `07-Evidencias/`. | Carga por confirmar |
| Alexis Sanhueza y Gabriel Méndez | Conciliar la respuesta HTTP y actualizar el catálogo y el contrato técnico. | Pendiente |
| Alexis Sanhueza | Coordinar la configuración de la tarea externa con Gabriel, conectar el worker a Sandbox y ejecutar la prueba integrada con Java. Guardar las evidencias. | Listo para iniciar |
| Equipo completo | Grabar los videos para el emprendedor y el docente y registrar sus enlaces en `Videos/Entrega-1/`. | Pendiente |
| Alexis Sanhueza | Publicar el tag `Entrega-1` cuando el repositorio incluya las fuentes, las evidencias y los videos. | Pendiente |
| Cada integrante | Enviar individualmente el enlace al repositorio de la entrega. | Pendiente |

## 4. Bloqueos y segunda evaluación

La espera por la implementación del prototipo quedó resuelta. Sigue pendiente comprobar la conexión del worker con Sandbox y la continuidad del proceso tras la respuesta de la API.

Por disponibilidad de tiempo, se posponen para la segunda evaluación las pruebas alternativas CP02 a CP09. Incluyen descarte por falta de interés, seguimiento con temporizador, ausencia de oportunidad, inviabilidad, rechazo, modificación de propuesta, repetición del piloto y cierre tras el piloto. La prueba integrada con Java se mantiene en la primera entrega.
