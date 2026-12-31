package cl.solucioneslogisticas.registrar_interaccion_worker;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.*;

@Component
@EnableScheduling
public class RegistrarInteraccionWorker {

    private final RestClient restClient = RestClient.create();

    @Value("${flowable.external-worker.url}")
    private String flowableUrl;

    @Value("${flowable.external-worker.username}")
    private String username;

    @Value("${flowable.external-worker.password}")
    private String password;

    @Value("${flowable.external-worker.topic}")
    private String topic;

    @Value("${servicio.interacciones.url}")
    private String servicioUrl;

    @Scheduled(fixedDelay = 10000)
    public void procesarTrabajosExternos() {
        try {
            String tokenLimpio = password.trim();
            String authHeader = tokenLimpio.startsWith("eyJ")
                ? "Bearer " + tokenLimpio
                : "Basic " + Base64.getEncoder().encodeToString((username + ":" + tokenLimpio).getBytes());

            // 1. Verificamos qué trabajos externos existen en el tenant 'iplacex'
            String extJobs = restClient.get()
                .uri(flowableUrl + "/jobs?tenantId=iplacex")
                .header("Authorization", authHeader)
                .retrieve()
                .body(String.class);
            System.out.println("JOBS DISPONIBLES EN FLOWABLE: " + extJobs);

            // 2. Intentamos adquirir el trabajo
            Map<String, Object> acquireRequest = Map.of(
                "topic", topic,
                "lockDuration", "PT1M",
                "numberOfTasks", 1,
                "workerId", "worker-interacciones-grupo3",
                "tenantId", "iplacex"
            );

            List<Map<String, Object>> jobs = restClient.post()
                .uri(flowableUrl + "/acquire/jobs")
                .header("Authorization", authHeader)
                .contentType(MediaType.APPLICATION_JSON)
                .body(acquireRequest)
                .retrieve()
                .body(new ParameterizedTypeReference<>() {});

            System.out.println("Consultando tópico '" + topic + "'... tareas adquiridas: " + (jobs != null ? jobs.size() : 0));

            if (jobs == null || jobs.isEmpty()) {
                return;
            }

            for (Map<String, Object> job : jobs) {
                String jobId = (String) job.get("id");
                System.out.println(">>> Trabajo adquirido desde Flowable! ID: " + jobId);

                try {
                    Map<String, Object> variables = extraerVariables(job);
                    Map<String, Object> payloadApi = Map.of(
                        "empresaId", variables.getOrDefault("empresaId", 1),
                        "nombreContacto", variables.getOrDefault("nombreContacto", "Sin contacto"),
                        "canal", variables.getOrDefault("canal", "TELEFONO"),
                        "fecha", variables.getOrDefault("fecha", "2026-12-31"),
                        "respuesta", variables.getOrDefault("respuesta", "INTERES"),
                        "observaciones", variables.getOrDefault("observaciones", "")
                    );

                    Map<String, Object> respuestaApi = restClient.post()
                        .uri(servicioUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(payloadApi)
                        .retrieve()
                        .body(new ParameterizedTypeReference<>() {});

                    if (respuestaApi == null) {
                        throw new RuntimeException("Respuesta vacía desde el servicio web");
                    }

                    List<Map<String, Object>> variablesSalida = List.of(
                        Map.of("name", "interaccionId", "value", respuestaApi.get("interaccionId")),
                        Map.of("name", "registroExitoso", "value", respuestaApi.get("registroExitoso")),
                        Map.of("name", "estadoEmpresa", "value", respuestaApi.get("estadoEmpresa"))
                    );

                    restClient.post()
                        .uri(flowableUrl + "/jobs/" + jobId + "/complete")
                        .header("Authorization", authHeader)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of("workerId", "worker-interacciones-grupo3", "variables", variablesSalida))
                        .retrieve()
                        .toBodilessEntity();

                    System.out.println(">>> ÉXITO: Trabajo completado y variables devueltas a Flowable: " + respuestaApi);

                } catch (Exception e) {
                    System.err.println("Error al procesar trabajo " + jobId + ": " + e.getMessage());
                    restClient.post()
                        .uri(flowableUrl + "/jobs/" + jobId + "/fail")
                        .header("Authorization", authHeader)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of(
                            "workerId", "worker-interacciones-grupo3",
                            "errorMessage", "Fallo al invocar servicio de interacciones: " + e.getMessage(),
                            "retries", 1
                        ))
                        .retrieve()
                        .toBodilessEntity();
                }
            }
        } catch (Exception e) {
            System.out.println("Error de conexión con Flowable: " + e.getMessage());
        }
    }

    private Map<String, Object> extraerVariables(Map<String, Object> job) {
        Map<String, Object> resultado = new HashMap<>();
        Object varsObj = job.get("variables");
        if (varsObj instanceof List<?> lista) {
            for (Object item : lista) {
                if (item instanceof Map<?, ?> varMap) {
                    String nombre = String.valueOf(varMap.get("name"));
                    resultado.put(nombre, varMap.get("value"));
                }
            }
        }
        return resultado;
    }
}

