# PlataformaSolucionesLogisticas · Ensayo en Sandbox

Gabriel Méndez · Actividades 4 y 5 · 31 de diciembre de 2026

El proceso ejecutable `LogisticaEnsayoLocal` asigna las 16 tareas de usuario a quien inicia el proceso. El ensayo usa expresiones para simular el registro y el descarte. Los formularios incluyen desplegables y casillas ajustados para Sandbox.

## Archivos

- [Exportación original](PlataformaSolucionesLogisticas.zip) para restaurar la aplicación en Flowable Design en un espacio de prueba sin claves duplicadas. La aplicación publicada ya funciona en Sandbox.
- [BPMN editable](Fuentes/LogisticaEnsayoLocal.bpmn) y formularios extraídos sin cambios para revisar versiones en GitHub.
- [Catálogo inicial](Servicios/Catalogo.md) y [contrato OpenAPI](Servicios/openapi.json) para acordar la integración.
- [Ensayo CP01](../07-Evidencias/CP01/CP01.md) y [próxima prueba con Java](Integracion-Java.md).

## Verificación de la exportación

Los 17 modelos declarados en la aplicación coinciden con los archivos del ZIP. Se cotejaron las claves de las 16 tareas con sus formularios. El proceso contiene 14 condiciones de salida. La revisión de archivos no comprueba la ejecución de cada ruta.

| Tarea | Formulario |
|---|---|
| Registrar empresa y antecedentes | [logRegistrar](Fuentes/form-logRegistrar.form) |
| Investigar, clasificar e identificar contacto | [logClasificar](Fuentes/form-logClasificar.form) |
| Contactar y registrar canal y respuesta | [logContacto](Fuentes/form-logContacto.form) |
| Atender consultas y agendar seguimiento | [logSeguimiento](Fuentes/form-logSeguimiento.form) |
| Coordinar y realizar entrevista | [logEntrevista](Fuentes/form-logEntrevista.form) |
| Documentar las necesidades identificadas | [logNecesidad](Fuentes/form-logNecesidad.form) |
| Registrar motivo de descarte | [logFinProspecto](Fuentes/form-logFinProspecto.form) |
| Registrar oportunidad y vincular necesidad | [logCrearOportunidad](Fuentes/form-logCrearOportunidad.form) |
| Evaluar viabilidad de la oportunidad | [logEvaluar](Fuentes/form-logEvaluar.form) |
| Elaborar y presentar propuesta | [logProponer](Fuentes/form-logProponer.form) |
| Registrar respuesta y condiciones | [logAcuerdo](Fuentes/form-logAcuerdo.form) |
| Registrar motivo de cierre | [logCerrar](Fuentes/form-logCerrar.form) |
| Coordinar y realizar prueba piloto | [logPiloto](Fuentes/form-logPiloto.form) |
| Registrar resultados y evaluar la solución | [logResultados](Fuentes/form-logResultados.form) |
| Registrar validación y próximos pasos | [logValidar](Fuentes/form-logValidar.form) |
| Registrar motivo de cierre del piloto | [logFinPiloto](Fuentes/form-logFinPiloto.form) |
