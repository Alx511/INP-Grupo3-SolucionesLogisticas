# Listado Inicial de Servicios Web (Web Services REST)

## Proyecto
Plataforma de Prospección y Validación de Soluciones Logísticas — Grupo 3.

## Resumen de Servicios Implementados (Entrega 1)

| ID | Nombre del Servicio | Método | Ruta (Endpoint) | Puerto Local | Estado |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **WS-01** | Evaluación Preliminar de Empresas | `POST` | `/api/empresas/evaluar` | `8080` | Implementado |
| **WS-02** | Registro de Interacciones Comerciales | `POST` | `/api/interacciones` | `8080` | Implementado |

---

## Detalle Técnico de Operaciones

### 1. WS-01: Evaluación Preliminar de Empresas
* **Propósito:** Analizar los antecedentes iniciales de una empresa prospectada para determinar si pasa a etapa de evaluación técnica o requiere seguimiento previo.
* **URL:** `http://localhost:8080/api/empresas/evaluar`
* **Método HTTP:** `POST`
* **Content-Type:** `application/json`

**Ejemplo de Solicitud (Request Body):**
```json
{
  "nombre": "Transportes Talca SpA",
  "necesidad": "Falta control de inventario en bodega",
  "interesColaboracion": true
}
```

**Ejemplo de Respuesta (Response Body — `200 OK`):**
```json
{
  "empresa": "Transportes Talca SpA",
  "estado": "PENDIENTE_EVALUACION"
}
```

---

### 2. WS-02: Registro de Interacciones Comerciales
* **Propósito:** Registrar el resultado del contacto comercial con una empresa prospectada y actualizar su estado dentro del flujo BPMN mediante el External Worker (`RegistrarInteraccionWorker`, tópico `registrar-interaccion`).
* **URL:** `http://localhost:8080/api/interacciones`
* **Método HTTP:** `POST`
* **Content-Type:** `application/json`

**Ejemplo de Solicitud (Request Body):**
```json
{
  "empresaId": 1,
  "nombreContacto": "Ana Pérez",
  "canal": "CORREO",
  "fecha": "2026-12-30",
  "respuesta": "INTERES",
  "observaciones": "Acepta entrevista"
}
```

**Ejemplo de Respuesta (Response Body — `200 OK`):**
```json
{
  "interaccionId": 101,
  "empresaId": 1,
  "registroExitoso": true,
  "estadoEmpresa": "CONTACTADA"
}
```

---

## Servicios Planificados para Próximas Entregas (Entrega 2)

| ID | Nombre del Servicio | Método | Ruta Propuesta | Propósito |
| :--- | :--- | :--- | :--- | :--- |
| **WS-03** | Consulta de Historial de Empresas | `GET` | `/api/empresas/{id}` | Consultar datos persistidos y trazabilidad en base de datos relacional. |
| **WS-04** | Validación Técnica de Solución | `POST` | `/api/validaciones` | Registrar la factibilidad operativa y propuesta logística final. |
