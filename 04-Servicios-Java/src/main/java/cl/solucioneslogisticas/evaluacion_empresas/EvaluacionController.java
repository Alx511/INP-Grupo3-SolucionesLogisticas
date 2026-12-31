package cl.solucioneslogisticas.evaluacion_empresas;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/empresas")
public class EvaluacionController {

    public record Empresa(
        String nombre,
        String necesidad,
        boolean interesColaboracion
    ) {}

    public record Resultado(
        String empresa,
        String estado
    ) {}

    @PostMapping("/evaluar")
    public Resultado evaluar(@RequestBody Empresa empresa) {

        boolean tieneNecesidad =
            empresa.necesidad() != null &&
            !empresa.necesidad().isBlank();

        String estado =
            tieneNecesidad && empresa.interesColaboracion()
            ? "PENDIENTE_EVALUACION"
            : "REQUIERE_SEGUIMIENTO";

        return new Resultado(empresa.nombre(), estado);
    }
}