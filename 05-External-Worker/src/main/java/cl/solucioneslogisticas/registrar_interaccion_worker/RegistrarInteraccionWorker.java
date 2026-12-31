package cl.solucioneslogisticas.registrar_interaccion_worker;

import org.springframework.beans.factory.annotation.Value;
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

    @Scheduled(fixedDelay = 5000)
    public void procesarTrabajosExternos() {
        try {
            String auth = Base64.getEncoder().encodeToString((username + ":" + password).getBytes());

            Map<String, Object> acquireRequest = Map.of(
                "topic", topic,
                "lockDuration", "PT1M",
                "numberOfTasks", 1,
                "workerId", "worker-interacciones-grupo3"
            );

            List<Map<String, Object>> jobs = restClient.post()
                .uri(flowableUrl + "/acquire/jobs")
                .header("Authorization", "Basic " + auth)
                .contentType(MediaType.APPLICATION_JSON)
                .body(acquireRequest)
                .retrieve()
                .body(List.class);

            if (jobs == null || jobs.isEmpty()) {
                return;
            }

            for (Map<String, Object> job : jobs) {
                String jobId = (String) job.get("id");
                System.out.println("Trabajo adquirido desde Flowable. ID: " + jobId);

                try {
                    Map<String, Object> variables = extraerVariables(job);
                    Map<String, Object> payloadApi = Map.of(
                        "empresaId", variables.getOrDefault("empresaId", 1),
                        "nombreContacto", variables.getOrDefault("nombreContacto", "Sin contacto"),
                        "canal", variables.getOrDefault("canal", "CORREO"),
                        "fecha", variables.getOrDefault("fecha", "2026-12-31"),
                        "respuesta", variables.getOrDefault("respuesta", "INTERES"),
                        "observaciones", variables.getOrDefault("observaciones", "")
                    );

                    Map<String, Object> respuestaApi = restClient.post()
                        .uri(servicioUrl)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(payloadApi)
                        .retrieve()
                        .body(Map.class);

                    List<Map<String, Object>> variablesSalida = List.of(
                        Map.of("name", "interaccionId", "value", respuestaApi.get("interaccionId")),
                        Map.of("name", "registroExitoso", "value", respuestaApi.get("registroExitoso")),
                        Map.of("name", "estadoEmpresa", "value", respuestaApi.get("estadoEmpresa"))
                    );

                    restClient.post()
                        .uri(flowableUrl + "/jobs/" + jobId + "/complete")
                        .header("Authorization", "Basic " + auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of("workerId", "worker-interacciones-grupo3", "variables", variablesSalida))
                        .retrieve()
                        .toBodilessEntity();

                    System.out.println("Trabajo completado y variables devueltas a Flowable: " + respuestaApi);

                } catch (Exception e) {
                    System.err.println("Error al procesar trabajo " + jobId + ": " + e.getMessage());
                    restClient.post()
                        .uri(flowableUrl + "/jobs/" + jobId + "/fail")
                        .header("Authorization", "Basic " + auth)
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(Map.of(
                            "workerId", "worker-interacciones-grupo3",
                            "errorMessage", "Fallo al invocar servicio de interacciones: " + e.getMessage(),
                            "retries", 0
                        ))
                        .retrieve()
                        .toBodilessEntity();
                }
            }
        } catch (Exception e) {
            System.out.println("Esperando conexión con Flowable Enterprise en " + flowableUrl + "...");
        }
    }

    @SuppressWarnings("unchecked")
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
