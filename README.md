# INP-Grupo3-SolucionesLogisticas
Proyecto de Integración de Plataformas - Grupo 3 - Iplacex

# Plataforma de Prospección y Validación de Soluciones Logísticas

Proyecto semestral correspondiente a la asignatura **Integración de Plataformas** (Iplacex) — **Grupo 3**.

## Descripción del Proyecto
Solución orientada a digitalizar y automatizar el proceso de prospección, contacto y validación técnica de empresas con necesidades logísticas, integrando modelamiento de procesos BPMN en **Flowable Enterprise**, servicios web REST en **Java (Spring Boot)** y un **External Worker** para la orquestación de tareas automatizadas.

## Integrantes y Distribución de Roles

| Rol | Integrante | Actividades Asignadas | Responsabilidades Principales |
| :--- | :--- | :--- | :--- |
| **Integrante 1** | Ignacio Aracena Cortez | Actividades 1, 2 y 3 | Diagnóstico del emprendimiento, levantamiento de brechas y modelamiento BPMN AS-IS / TO-BE. |
| **Integrante 2** | Gabriel Méndez Marchant | Actividades 4 y 5 | Implementación del proceso TO-BE en Flowable Enterprise, formularios e identificación de servicios web. |
| **Integrante 3** | Alexis Sanhueza Parra| Actividades 6, 7 y 8 | Desarrollo de Web Services en Java, implementación del External Worker y diagrama de arquitectura. |

## Estructura del Repositorio

* **`01-Diagnostico/`**: Análisis del caso, problemática actual y propuesta de solución.
* **`02-BPMN/`**: Diagramas de procesos AS-IS y TO-BE (archivos exportados y fuentes editables).
* **`03-Flowable/`**: Exportación del proyecto, formularios y configuración en Flowable Enterprise.
* **`04-Servicios-Java/`**: Código fuente de los servicios web REST desarrollados en Java (Spring Boot).
* **`05-External-Worker/`**: Implementación del External Worker en Java que conecta Flowable con los servicios web.
* **`06-Arquitectura/`**: Diagrama de arquitectura de la solución y su archivo fuente editable.
* **`07-Evidencias/`**: Capturas de pantalla de pruebas en Postman, ejecución de instancias en Flowable y logs del worker.
* **`08-Documentacion/`**: Listado de servicios web identificados y documentación técnica de apoyo.
* **`Actas/`**: Registro semanal de reuniones, acuerdos y avances del equipo en formato Markdown.
* **`Videos/Entrega-1/`**: Enlaces a los videos de presentación para el emprendedor y revisión técnica para el docente.

## Instrucciones de Ejecución (Entorno Local)

### 1. Servicio Web en Java (`04-Servicios-Java`)
1. Abrir el proyecto en Visual Studio Code o terminal.
2. Ejecutar la aplicación Spring Boot con Maven (`mvn spring-boot:run`) o desde la clase principal.
3. El servicio quedará disponible en `http://localhost:8080`.

### 2. External Worker (`05-External-Worker`)
1. Asegurar que el servicio web Java y la instancia de Flowable Enterprise estén activos.
2. Ejecutar el worker para iniciar la escucha del tópico configurado en el proceso BPMN.
