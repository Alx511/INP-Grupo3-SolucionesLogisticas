package cl.solucioneslogisticas.evaluacion_empresas;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interacciones")
public class InteraccionController {

    public record InteraccionRequest(
        Integer empresaId,
        String nombreContacto,
        String canal,
        String fecha,
        String respuesta,
        String observaciones
    ) {}

    public record InteraccionResponse(
        Integer interaccionId,
        Integer empresaId,
        Boolean registroExitoso,
        String estadoEmpresa
    ) {}

    @PostMapping
    public InteraccionResponse registrarInteraccion(@RequestBody InteraccionRequest request) {
        String estado = "CONTACTADA";
        if ("SIN_INTERES".equalsIgnoreCase(request.respuesta())) {
            estado = "DESCARTADA";
        } else if ("PENDIENTE".equalsIgnoreCase(request.respuesta())) {
            estado = "SEGUIMIENTO";
        }

        return new InteraccionResponse(
            101,
            request.empresaId(),
            true,
            estado
        );
    }
}
