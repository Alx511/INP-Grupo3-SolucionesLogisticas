# Prospección y validación de soluciones logísticas

**Integración de Plataformas · IPLACEX · Entrega 1**

**Proyecto grupal**

**Área de responsabilidad**: Análisis y diseño (actividades 1, 2 y 3)  

**Análisis y diseño original:** Ignacio Aracena

## 1. Diagnóstico del emprendimiento

El emprendimiento nace de la iniciativa de un profesional de Ingeniería en Logística que busca trabajar inicialmente con pequeñas empresas de Talca. Aún debe descubrir qué problema vale la pena resolver, en qué tipo de empresa se presenta y si existe interés en probar una solución.

La dificultad aparece en dos momentos. Primero, falta una forma ordenada de saber a quién se contactó, qué se conversó y qué quedó pendiente. Después, aunque se detecte una necesidad, falta un mecanismo para evaluar una propuesta con la empresa y decidir qué hacer con los resultados. Una lista de contactos por sí sola dejaría ambas decisiones sin respaldo.

### Hechos confirmados

| Ámbito | Antecedente del caso | Riesgo que se busca evitar |
|---|---|---|
| Mercado | No se ha definido un producto comercial ni un rubro específico. Inventario, transporte y distribución son ejemplos de áreas por explorar. | Dar por conocida una necesidad antes de conversar con las empresas. |
| Prospección | No hay un mecanismo formal de registro, investigación, contacto y seguimiento. | Perder el hilo de una conversación o dejar una respuesta pendiente sin atender. |
| Validación | No existe un mecanismo formal para gestionar oportunidades, propuestas, pilotos y resultados. | Continuar con una idea sin evidencia de que resuelva el problema identificado. |

Los riesgos son consecuencias posibles. Los antecedentes no indican que ya hayan ocurrido.

### Preguntas pendientes para el emprendedor

- ¿Ya se han contactado empresas? Si es así, ¿cómo se conserva hoy la información y quién hace el seguimiento?
- ¿Cuándo conviene volver a contactar a una empresa y cuándo corresponde descartarla?
- ¿Qué condiciones hacen viable una oportunidad y quién toma esa decisión?
- ¿Cómo se acordará con la empresa qué resultado permite considerar exitoso un piloto?

### Supuestos y efecto en el diseño

| ID | Supuesto y fundamento | Decisión e impacto |
|---|---|---|
| S1 | El emprendedor podría identificar una empresa e intentar conversar con ella. El caso señala esa necesidad, pero no confirma contactos previos. | Se ilustra un acercamiento posible en el AS-IS. Si aún no hubo contactos, el punto de partida se limita a la exploración pendiente. |
| S2 | Una conversación podría revelar una necesidad y motivar que se considere colaborar. El caso describe ese objetivo sin acreditar que ya ocurra. | Se distinguen dos desenlaces hipotéticos en el AS-IS. Ninguno presupone una propuesta enviada o un piloto realizado. |
| S3 | Una respuesta pendiente puede retomarse. El caso pide seguimiento sin fijar plazos. | En el TO-BE se propone acordar la próxima fecha y retomar el contacto cuando corresponda. No se descarta automáticamente por falta de respuesta. |
| S4 | Para el recorrido inicial se evalúa una oportunidad por vez, ya que cada necesidad puede tener un resultado diferente. | Si aparecen varias necesidades, se conservan en la ficha de la empresa y cada oportunidad se evalúa por separado. |
| S5 | Para separar las responsabilidades se supone que el emprendedor toma las decisiones y la plataforma mantiene el historial. Aún falta confirmar quién operará la plataforma. | Se proponen dos carriles. El sistema conserva los contactos y marca el descarte por falta de interés. El emprendedor evalúa y acuerda las pruebas. |

## 2. Situación actual · AS-IS

[Modelo editable](BPMN/AS-IS.bpmn)

El caso confirma la ausencia de mecanismos formales en ambas etapas. No establece una secuencia de trabajo habitual. Por eso el diagrama identifica con S1 y S2 las acciones inferidas y separa los hechos mediante anotaciones. El recorrido muestra hasta dónde se podría llegar con un contacto exploratorio. Queda pendiente verificar si ese recorrido ya ocurre en la práctica.

El modelo no atribuye al emprendedor herramientas, canales de contacto, cargos adicionales ni pruebas piloto en curso.

## 3. Proceso propuesto · TO-BE

[Modelo editable](BPMN/TO-BE.bpmn)

La propuesta permite responder dos preguntas para cada empresa. ¿Qué problema comunicó su representante? ¿Qué evidencia existe para seguir trabajando en una solución?

### Prospección y descubrimiento

Se registra la empresa, se investigan sus características y se identifica al interlocutor. Cada acercamiento conserva fecha, canal y respuesta. Cuando hay consultas o falta respuesta, se registra la próxima acción y se retoma el contacto en la fecha acordada. Si la empresa señala que no tiene interés, la plataforma conserva la respuesta en el historial y marca el descarte.

Cuando hay interés, se coordina una entrevista y se documentan las necesidades en palabras de la empresa. Si no aparece una necesidad con potencial, se registra el motivo del descarte. Si aparece, la empresa pasa a evaluación y se abre una oportunidad vinculada a la necesidad.

### Evaluación y prueba piloto

Se revisa si el problema está suficientemente descrito y si se puede probar una solución en condiciones razonables. Estos criterios son una propuesta para validar con el emprendedor. Si la oportunidad resulta viable, se presenta una propuesta con el problema, las características de la solución y las condiciones de colaboración. Se registra la respuesta de la empresa. Una oportunidad inviable o rechazada se cierra dejando el motivo.

Si la empresa acepta, se acuerda qué observar durante el piloto. Al terminar se registran los resultados y comentarios. Si falta evidencia, se puede repetir la prueba. Si cambia la solución, se presenta la propuesta revisada para obtener una nueva aceptación. También se puede cerrar la oportunidad o dejar la solución validada para continuar su desarrollo. Una validación favorable no implica una venta.

### Justificación de las mejoras

| Problema detectado | Mejora propuesta | Cómo verificarla |
|---|---|---|
| Contactos sin seguimiento formal | Ficha por empresa con historial y próxima acción. | Al retomar el contacto se puede consultar el intento anterior. |
| Necesidades sin un registro común | Vincular la entrevista con el problema y la oportunidad. | Desde una propuesta se puede identificar qué necesidad la originó. |
| Falta de un método para gestionar acuerdos | Conservar propuesta, respuesta y condiciones. | Solo se llega al piloto tras la aceptación de la empresa. |
| Resultados sin un criterio de continuidad | Registrar observaciones y decisión al terminar cada prueba. | Se puede explicar por qué se repite, modifica, cierra o continúa. |
| Dificultad para comparar empresas antes de contactarlas | Clasificar por rubro, actividad y antecedentes operacionales. | Revisar la ficha antes del primer contacto y explicar la selección. |
| Falta de visibilidad sobre el avance | Distinguir el estado de la empresa del estado de cada oportunidad. | Consultar ambas fichas y reconstruir los cambios a partir del historial. |

### Estados propuestos para el prototipo

Los códigos son decisiones de diseño sujetas a validación con el emprendedor. Se propone conservar la fecha, el estado anterior y el nuevo en cada cambio.

| estadoEmpresa | Cuándo se asigna |
|---|---|
| REGISTRADA | Se guarda la ficha inicial. |
| INVESTIGACION | Se inicia la clasificación y búsqueda del interlocutor. |
| CONTACTADA | Se registra un acercamiento. Cada nuevo intento se agrega al historial. |
| SEGUIMIENTO | Queda pendiente una respuesta o información adicional. Se registra la próxima fecha. |
| ENTREVISTA | Hay interés y se pasa a coordinar la entrevista. |
| OPORTUNIDAD | Se abre una oportunidad ligada a la empresa y a la necesidad seleccionada. |
| DESCARTADA | La empresa declara falta de interés o se registra que no hay potencial. |

| estadoOportunidad | Cuándo se asigna |
|---|---|
| EVALUACION | Se crea la oportunidad antes de analizar su viabilidad. |
| PROPUESTA | Se presenta una versión de la propuesta a la empresa. |
| ACEPTADA | Se registra la aceptación y las condiciones acordadas. |
| PILOTO | Se inicia un intento de prueba con un criterio de éxito acordado. |
| REVISION | El resultado requiere decidir si se repite la prueba, se modifica la propuesta o se cierra. |
| VALIDADA | El resultado cumple el criterio y se registran los próximos pasos. |
| CERRADA | Se registra el motivo por inviabilidad, rechazo o término del piloto sin validación. |

El estado de la empresa describe el resultado de la prospección. OPORTUNIDAD indica que se originó al menos una oportunidad, incluso si después se cierra. Cada oportunidad conserva su propio estado. Al modificar una propuesta se conserva la versión anterior y se exige una nueva aceptación. Cada repetición conserva los resultados previos.

### Paso de la necesidad a la oportunidad

En la rama afirmativa de «¿Hay una oportunidad?», el emprendedor registra la oportunidad (CrearOportunidad) y la vincula con la empresa y la necesidad. Luego evalúa su viabilidad. El primer punto de integración propuesto es la actualización del historial (Hist). El [plan de la actividad 4](Actividad-4.md) detalla el acuerdo de datos entre los integrantes 2 y 3.

### Cómo leer el modelo

El reloj representa la espera hasta la fecha acordada. La ficha, la propuesta y los resultados son documentos asociados a las actividades. El historial se conserva entre contactos. Las líneas punteadas muestran registros de información y las flechas continuas indican el orden de trabajo. Los rombos con una sola salida reúnen recorridos alternativos.

### Recorridos sugeridos para revisar el diseño

| Situación de prueba | Resultado esperado |
|---|---|
| La empresa solicita más información. | Queda pendiente de seguimiento con su historial. |
| La empresa acepta una entrevista, pero no aparece una necesidad relevante. | Se descarta el prospecto con motivo registrado. |
| Hay una necesidad viable y la empresa rechaza la propuesta. | Se cierra la oportunidad sin iniciar el piloto. |
| El piloto exige cambiar la solución. | Se vuelve a presentar la propuesta antes de probar la nueva versión. |
| La empresa acepta y el piloto cumple lo acordado. | Se registra la validación y el próximo paso de desarrollo. |

**Alcance.** Los diagramas son modelos de análisis. La implementación y las pruebas de ejecución en Flowable corresponden a la actividad 4. El proyecto académico llega hasta la validación inicial de oportunidades. El desarrollo de un producto logístico completo queda fuera del alcance.

**Fuentes del curso**

- *Plataforma de Prospección y Validación de Soluciones Logísticas*, pp. 1–3.
- IPLACEX. *Entrega 1 — Diagnóstico, propuesta y prototipo inicial*, actividades 1–3 y rúbrica, pp. 4 y 6.
- IPLACEX. *Integración de Plataformas, Unidad I: BPMN*, materiales de estudio de las semanas 1 y 2.
