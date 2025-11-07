package com.logistica.componenteb.service;

import com.logistica.componenteb.client.ComponenteAClient;
import com.logistica.componenteb.dto.EstadisticasFacturasDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.Map;

/**
 * Servicio de integración para comunicarse con el Componente A
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class IntegracionService {

    private final ComponenteAClient componenteAClient;
    private final FacturaService facturaService;

    /**
     * Obtiene estadísticas combinadas de ambos componentes (integración circular)
     */
    public Mono<Map<String, Object>> obtenerEstadisticasCombinadasConPedidos() {
        log.info("Obteniendo estadísticas combinadas con datos de pedidos del Componente A");

        // Obtener estadísticas locales de facturas
        EstadisticasFacturasDTO estadisticasFacturas = facturaService.obtenerEstadisticasFacturas();

        // Obtener estadísticas de proyectos del Componente A
        return componenteAClient.obtenerEstadisticasProyectos()
                .map(estadisticasProyectos -> combinarEstadisticas(estadisticasFacturas, estadisticasProyectos))
                .doOnSuccess(resultado ->
                    log.info("Estadísticas combinadas obtenidas exitosamente"))
                .doOnError(error ->
                    log.error("Error al obtener estadísticas combinadas: {}", error.getMessage()));
    }

    /**
     * Verifica el estado del sistema completo
     */
    public Mono<Map<String, Object>> verificarEstadoSistema() {
        log.info("Verificando estado del sistema completo");

        return componenteAClient.obtenerEstadisticasProyectos()
                .map(this::crearReporteEstadoSistema)
                .doOnSuccess(estado ->
                    log.info("Verificación de estado completada: {}", estado.get("estadoGeneral")))
                .doOnError(error ->
                    log.error("Error al verificar estado del sistema: {}", error.getMessage()));
    }

    /**
     * Obtiene un resumen ejecutivo del sistema
     */
    public Mono<Map<String, Object>> obtenerResumenEjecutivo() {
        log.info("Generando resumen ejecutivo del sistema");

        EstadisticasFacturasDTO estadisticasFacturas = facturaService.obtenerEstadisticasFacturas();

        return componenteAClient.obtenerEstadisticasProyectos()
                .map(estadisticasProyectos -> crearResumenEjecutivo(estadisticasFacturas, estadisticasProyectos))
                .doOnSuccess(resumen ->
                    log.info("Resumen ejecutivo generado exitosamente"))
                .doOnError(error ->
                    log.error("Error al generar resumen ejecutivo: {}", error.getMessage()));
    }

    /**
     * Combina las estadísticas de facturas y pedidos
     */
    private Map<String, Object> combinarEstadisticas(EstadisticasFacturasDTO estadisticasFacturas,
                                                    Map<String, Object> estadisticasPedidos) {
        Map<String, Object> estadisticasCombinadas = new HashMap<>();

        // Estadísticas del Componente B (Facturas)
        Map<String, Object> componenteB = new HashMap<>();
        componenteB.put("totalFacturas", estadisticasFacturas.getTotalFacturas());
        componenteB.put("facturasPendientes", estadisticasFacturas.getFacturasPendientes());
        componenteB.put("facturasPagadas", estadisticasFacturas.getFacturasPagadas());
        componenteB.put("montoTotalFacturas", estadisticasFacturas.getMontoTotal());
        componenteB.put("totalProveedoresActivos", estadisticasFacturas.getTotalProveedoresActivos());

        // Estadísticas del Componente A (Pedidos)
        Map<String, Object> componenteA = new HashMap<>();
        componenteA.putAll(estadisticasPedidos);

        // Información combinada
        estadisticasCombinadas.put("componenteB", componenteB);
        estadisticasCombinadas.put("componenteA", componenteA);
        estadisticasCombinadas.put("tipoIntegracion", "CIRCULAR");
        estadisticasCombinadas.put("servicioConsultado", "Componente A - Estadísticas de Pedidos");
        estadisticasCombinadas.put("fechaConsulta", java.time.LocalDateTime.now());

        // Métricas combinadas
        Long totalOperaciones = estadisticasFacturas.getTotalFacturas() +
                               (estadisticasPedidos.get("totalPedidos") != null ?
                                ((Number) estadisticasPedidos.get("totalPedidos")).longValue() : 0L);

        estadisticasCombinadas.put("totalOperacionesGlobales", totalOperaciones);
        estadisticasCombinadas.put("estadoIntegracion", "ACTIVA");

        return estadisticasCombinadas;
    }

    /**
     * Crea un reporte del estado del sistema
     */
    private Map<String, Object> crearReporteEstadoSistema(Map<String, Object> estadisticasComponenteA) {
        Map<String, Object> reporte = new HashMap<>();

        boolean componenteADisponible = estadisticasComponenteA != null && !estadisticasComponenteA.isEmpty();

        reporte.put("componenteB", "ACTIVO");
        reporte.put("componenteA", componenteADisponible ? "ACTIVO" : "NO_DISPONIBLE");
        reporte.put("integracion", componenteADisponible ? "FUNCIONAL" : "DEGRADADA");
        reporte.put("estadoGeneral", componenteADisponible ? "SISTEMA_OPERATIVO" : "FUNCIONAMIENTO_PARCIAL");
        reporte.put("fechaVerificacion", java.time.LocalDateTime.now());

        // Estadísticas locales siempre disponibles
        EstadisticasFacturasDTO estadisticasLocales = facturaService.obtenerEstadisticasFacturas();
        reporte.put("operacionesLocales", Map.of(
            "facturas", estadisticasLocales.getTotalFacturas(),
            "proveedores", estadisticasLocales.getTotalProveedoresActivos()
        ));

        return reporte;
    }

    /**
     * Crea un resumen ejecutivo del sistema
     */
    private Map<String, Object> crearResumenEjecutivo(EstadisticasFacturasDTO estadisticasFacturas,
                                                     Map<String, Object> estadisticasProyectos) {
        Map<String, Object> resumen = new HashMap<>();

        resumen.put("titulo", "Resumen Ejecutivo - Sistema de Logística");
        resumen.put("fechaGeneracion", java.time.LocalDateTime.now());

        // Métricas principales
        Map<String, Object> metricas = new HashMap<>();
        metricas.put("totalFacturas", estadisticasFacturas.getTotalFacturas());
        metricas.put("estadisticasProyectos", estadisticasProyectos);
        metricas.put("totalProveedores", estadisticasFacturas.getTotalProveedoresActivos());
        metricas.put("montoTotalFacturas", estadisticasFacturas.getMontoTotal());

        // Indicadores de rendimiento
        Map<String, Object> indicadores = new HashMap<>();
        if (estadisticasFacturas.getTotalFacturas() > 0) {
            double tasaPagadas = (double) estadisticasFacturas.getFacturasPagadas() /
                                estadisticasFacturas.getTotalFacturas() * 100;
            indicadores.put("tasaFacturasPagadas", String.format("%.2f%%", tasaPagadas));
        }

        indicadores.put("facturasPendientes", estadisticasFacturas.getFacturasPendientes());
        indicadores.put("integracionActiva", estadisticasProyectos != null && !estadisticasProyectos.isEmpty() ? "SÍ" : "VERIFICAR_COMPONENTE_A");

        resumen.put("metricas", metricas);
        resumen.put("indicadores", indicadores);
        resumen.put("estado", "GENERADO_EXITOSAMENTE");

        return resumen;
    }
}
