package com.logistica.componenteb.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Cliente para integración con Componente A (Gestión de Operaciones)
 */
@Component
public class ComponenteAClient {

    private final WebClient webClient;

    public ComponenteAClient(@Value("${integration.componente-a.base-url}") String baseUrl,
                            @Value("${integration.componente-a.timeout:30000}") int timeout) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    /**
     * Obtiene información de un proyecto del Componente A
     */
    public Mono<ProyectoComponenteADTO> obtenerProyecto(Long proyectoId) {
        return webClient.get()
                .uri("/proyectos/{id}", proyectoId)
                .retrieve()
                .bodyToMono(Map.class)
                .map(this::mapToProyectoDTO)
                .onErrorReturn(null);
    }

    /**
     * Valida si existe un proyecto en el Componente A
     */
    public Mono<Boolean> validarExistenciaProyecto(Long proyectoId) {
        return webClient.get()
                .uri("/proyectos/{id}", proyectoId)
                .retrieve()
                .bodyToMono(Object.class)
                .map(response -> true)
                .onErrorReturn(false);
    }

    /**
     * Notifica al Componente A sobre la creación de un documento
     */
    public Mono<Void> notificarDocumentoCreado(Long proyectoId, Long documentoId, String tipoDocumento) {
        Map<String, Object> notificacion = Map.of(
            "documentoId", documentoId,
            "tipoDocumento", tipoDocumento,
            "accion", "CREADO"
        );

        return webClient.post()
                .uri("/proyectos/{id}/notificar-documento", proyectoId)
                .bodyValue(notificacion)
                .retrieve()
                .bodyToMono(Void.class)
                .onErrorReturn(null);
    }

    /**
     * Obtiene estadísticas de proyectos del Componente A
     */
    @SuppressWarnings("unchecked")
    public Mono<Map<String, Object>> obtenerEstadisticasProyectos() {
        return webClient.get()
                .uri("/proyectos/estadisticas")
                .retrieve()
                .bodyToMono(Map.class)
                .map(map -> (Map<String, Object>) map)
                .onErrorReturn(Map.of());
    }

    /**
     * Convierte respuesta del API a DTO interno
     */
    private ProyectoComponenteADTO mapToProyectoDTO(Map<String, Object> response) {
        if (response == null || !response.containsKey("datos")) {
            return null;
        }

        Map<String, Object> datos = (Map<String, Object>) response.get("datos");

        ProyectoComponenteADTO dto = new ProyectoComponenteADTO();
        dto.setId(((Number) datos.get("id")).longValue());
        dto.setNombre((String) datos.get("nombre"));
        dto.setCodigoProyecto((String) datos.get("codigoProyecto"));
        dto.setEstado((String) datos.get("estado"));
        dto.setClienteResponsable((String) datos.get("clienteResponsable"));

        return dto;
    }
}
