package com.logistica.componenteb.controller;

import com.logistica.componenteb.service.IntegracionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.Map;

/**
 * Controlador REST para la integración circular con el Componente A
 */
@RestController
@RequestMapping("/api/integracion")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Integración", description = "API para la integración circular con el Componente A")
public class IntegracionController {

    private final IntegracionService integracionService;

    @Operation(
        summary = "Obtener estadísticas de pedidos del Componente A",
        description = "Endpoint de integración circular que obtiene estadísticas de pedidos del Componente A " +
                     "y las combina con las estadísticas locales de facturas. Este es el endpoint principal " +
                     "de la integración circular mencionada en la arquitectura."
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas exitosamente",
                content = @Content(schema = @Schema(implementation = Map.class))),
        @ApiResponse(responseCode = "503", description = "Componente A no disponible - se retornan datos de fallback")
    })
    @GetMapping("/pedidos-stats")
    public Mono<ResponseEntity<Map<String, Object>>> obtenerEstadisticasPedidos() {
        log.info("Solicitud de integración circular - obteniendo estadísticas de pedidos del Componente A");

        return integracionService.obtenerEstadisticasCombinadasConPedidos()
                .map(estadisticas -> {
                    log.info("Estadísticas combinadas obtenidas exitosamente");
                    return ResponseEntity.ok(estadisticas);
                })
                .onErrorResume(error -> {
                    log.error("Error en integración circular: {}", error.getMessage());
                    Map<String, Object> errorResponse = Map.of(
                        "error", "Error en la integración circular",
                        "mensaje", "No se pudo conectar con el Componente A",
                        "estado", "DEGRADADO",
                        "detalles", error.getMessage()
                    );
                    return Mono.just(ResponseEntity.status(503).body(errorResponse));
                });
    }

    @Operation(
        summary = "Verificar estado del sistema completo",
        description = "Verifica el estado de conectividad entre ambos componentes del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estado del sistema verificado",
                content = @Content(schema = @Schema(implementation = Map.class)))
    })
    @GetMapping("/estado-sistema")
    public Mono<ResponseEntity<Map<String, Object>>> verificarEstadoSistema() {
        log.info("Solicitud para verificar estado del sistema completo");

        return integracionService.verificarEstadoSistema()
                .map(estado -> {
                    log.info("Verificación de estado completada: {}", estado.get("estadoGeneral"));
                    return ResponseEntity.ok(estado);
                })
                .onErrorResume(error -> {
                    log.error("Error al verificar estado del sistema: {}", error.getMessage());
                    Map<String, Object> errorResponse = Map.of(
                        "estadoGeneral", "ERROR_VERIFICACION",
                        "error", error.getMessage(),
                        "componenteB", "ACTIVO",
                        "componenteA", "NO_VERIFICADO"
                    );
                    return Mono.just(ResponseEntity.ok(errorResponse));
                });
    }

    @Operation(
        summary = "Obtener resumen ejecutivo",
        description = "Genera un resumen ejecutivo combinando datos de ambos componentes"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Resumen ejecutivo generado exitosamente",
                content = @Content(schema = @Schema(implementation = Map.class)))
    })
    @GetMapping("/resumen-ejecutivo")
    public Mono<ResponseEntity<Map<String, Object>>> obtenerResumenEjecutivo() {
        log.info("Solicitud para generar resumen ejecutivo del sistema");

        return integracionService.obtenerResumenEjecutivo()
                .map(resumen -> {
                    log.info("Resumen ejecutivo generado exitosamente");
                    return ResponseEntity.ok(resumen);
                })
                .onErrorResume(error -> {
                    log.error("Error al generar resumen ejecutivo: {}", error.getMessage());
                    Map<String, Object> errorResponse = Map.of(
                        "titulo", "Error en Resumen Ejecutivo",
                        "error", error.getMessage(),
                        "estado", "ERROR_GENERACION"
                    );
                    return Mono.just(ResponseEntity.status(500).body(errorResponse));
                });
    }

    @Operation(
        summary = "Endpoint de salud para integración",
        description = "Endpoint simple para verificar que el servicio de integración está funcionando"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Servicio de integración activo")
    })
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> healthCheck() {
        log.info("Health check de integración solicitado");

        Map<String, Object> health = Map.of(
            "servicio", "Componente B - Integración",
            "estado", "ACTIVO",
            "version", "1.0.0",
            "puerto", "8082",
            "endpoints_disponibles", Map.of(
                "pedidos_stats", "/api/integracion/pedidos-stats",
                "estado_sistema", "/api/integracion/estado-sistema",
                "resumen_ejecutivo", "/api/integracion/resumen-ejecutivo"
            ),
            "timestamp", java.time.LocalDateTime.now()
        );

        return ResponseEntity.ok(health);
    }
}
