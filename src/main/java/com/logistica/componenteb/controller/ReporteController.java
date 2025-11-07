package com.logistica.componenteb.controller;

import com.logistica.componenteb.dto.ReporteCreateDTO;
import com.logistica.componenteb.dto.ReporteResponseDTO;
import com.logistica.componenteb.entity.Reporte.TipoReporte;
import com.logistica.componenteb.entity.Reporte.EstadoReporte;
import com.logistica.componenteb.entity.Reporte.FormatoReporte;
import com.logistica.componenteb.service.ReporteService;
import com.logistica.componentec.dto.RespuestaExitosaDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestión de reportes empresariales
 */
@RestController
@RequestMapping("/api/reportes")
@Tag(name = "Reportes", description = "Gestión de reportes empresariales")
@CrossOrigin(origins = "*")
public class ReporteController {

    private final ReporteService reporteService;

    public ReporteController(ReporteService reporteService) {
        this.reporteService = reporteService;
    }

    @Operation(summary = "Crear nuevo reporte", description = "Crea un nuevo reporte empresarial")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Reporte creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", description = "Documento asociado no encontrado")
    })
    @PostMapping
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> crearReporte(
            @Valid @RequestBody ReporteCreateDTO dto) {

        ReporteResponseDTO reporte = reporteService.crearReporte(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RespuestaExitosaDTO.exito(reporte, "Reporte creado exitosamente"));
    }

    @Operation(summary = "Obtener reporte por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reporte encontrado"),
        @ApiResponse(responseCode = "404", description = "Reporte no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> obtenerReporte(
            @Parameter(description = "ID del reporte") @PathVariable Long id) {

        ReporteResponseDTO reporte = reporteService.obtenerReportePorId(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte));
    }

    @Operation(summary = "Actualizar reporte")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reporte actualizado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Reporte no encontrado"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PutMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> actualizarReporte(
            @Parameter(description = "ID del reporte") @PathVariable Long id,
            @Valid @RequestBody ReporteCreateDTO dto) {

        ReporteResponseDTO reporte = reporteService.actualizarReporte(id, dto);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte, "Reporte actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar reporte")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Reporte eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Reporte no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<Void>> eliminarReporte(
            @Parameter(description = "ID del reporte") @PathVariable Long id) {

        reporteService.eliminarReporte(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exitoSinDatos("Reporte eliminado exitosamente"));
    }

    @Operation(summary = "Listar reportes con paginación")
    @GetMapping
    public ResponseEntity<RespuestaExitosaDTO<Page<ReporteResponseDTO>>> listarReportes(
            @Parameter(description = "Número de página (0-indexed)") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño,
            @Parameter(description = "Campo para ordenar") @RequestParam(defaultValue = "fechaCreacion") String ordenarPor,
            @Parameter(description = "Dirección de orden (asc/desc)") @RequestParam(defaultValue = "desc") String direccion) {

        Page<ReporteResponseDTO> reportes = reporteService.listarReportes(pagina, tamaño, ordenarPor, direccion);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Obtener reportes por documento")
    @GetMapping("/documento/{documentoId}")
    public ResponseEntity<RespuestaExitosaDTO<Page<ReporteResponseDTO>>> obtenerReportesPorDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long documentoId,
            @Parameter(description = "Número de página") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño) {

        Page<ReporteResponseDTO> reportes = reporteService.obtenerReportesPorDocumento(documentoId, pagina, tamaño);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Buscar reportes por criterios")
    @GetMapping("/buscar")
    public ResponseEntity<RespuestaExitosaDTO<Page<ReporteResponseDTO>>> buscarReportes(
            @Parameter(description = "Título del reporte") @RequestParam(required = false) String titulo,
            @Parameter(description = "Tipo de reporte") @RequestParam(required = false) TipoReporte tipoReporte,
            @Parameter(description = "Estado del reporte") @RequestParam(required = false) EstadoReporte estado,
            @Parameter(description = "Generado por") @RequestParam(required = false) String generadoPor,
            @Parameter(description = "ID del documento") @RequestParam(required = false) Long documentoId,
            @Parameter(description = "Número de página") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño) {

        Page<ReporteResponseDTO> reportes = reporteService.buscarReportes(
            titulo, tipoReporte, estado, generadoPor, documentoId, pagina, tamaño);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Obtener reportes en proceso")
    @GetMapping("/en-proceso")
    public ResponseEntity<RespuestaExitosaDTO<List<ReporteResponseDTO>>> obtenerReportesEnProceso() {
        List<ReporteResponseDTO> reportes = reporteService.obtenerReportesEnProceso();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Obtener reportes completados")
    @GetMapping("/completados")
    public ResponseEntity<RespuestaExitosaDTO<List<ReporteResponseDTO>>> obtenerReportesCompletados() {
        List<ReporteResponseDTO> reportes = reporteService.obtenerReportesCompletados();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Obtener reportes fallidos")
    @GetMapping("/fallidos")
    public ResponseEntity<RespuestaExitosaDTO<List<ReporteResponseDTO>>> obtenerReportesFallidos() {
        List<ReporteResponseDTO> reportes = reporteService.obtenerReportesFallidos();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reportes));
    }

    @Operation(summary = "Iniciar generación de reporte")
    @PostMapping("/{id}/iniciar")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> iniciarGeneracion(
            @Parameter(description = "ID del reporte") @PathVariable Long id) {

        ReporteResponseDTO reporte = reporteService.iniciarGeneracion(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte, "Generación de reporte iniciada"));
    }

    @Operation(summary = "Actualizar progreso de reporte")
    @PostMapping("/{id}/progreso")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> actualizarProgreso(
            @Parameter(description = "ID del reporte") @PathVariable Long id,
            @Parameter(description = "Progreso (0-100)") @RequestParam BigDecimal progreso,
            @Parameter(description = "Registros procesados") @RequestParam(required = false) Integer registrosProcesados) {

        ReporteResponseDTO reporte = reporteService.actualizarProgreso(id, progreso, registrosProcesados);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte, "Progreso actualizado"));
    }

    @Operation(summary = "Marcar reporte como fallido")
    @PostMapping("/{id}/fallar")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> marcarComoFallido(
            @Parameter(description = "ID del reporte") @PathVariable Long id,
            @Parameter(description = "Mensaje de error") @RequestParam String mensajeError) {

        ReporteResponseDTO reporte = reporteService.marcarComoFallido(id, mensajeError);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte, "Reporte marcado como fallido"));
    }

    @Operation(summary = "Cancelar reporte")
    @PostMapping("/{id}/cancelar")
    public ResponseEntity<RespuestaExitosaDTO<ReporteResponseDTO>> cancelarReporte(
            @Parameter(description = "ID del reporte") @PathVariable Long id) {

        ReporteResponseDTO reporte = reporteService.cancelarReporte(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(reporte, "Reporte cancelado"));
    }

    @Operation(summary = "Obtener estadísticas de reportes")
    @GetMapping("/estadisticas")
    public ResponseEntity<RespuestaExitosaDTO<Map<String, Object>>> obtenerEstadisticas() {
        Map<String, Object> estadisticas = reporteService.obtenerEstadisticas();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(estadisticas));
    }

    @Operation(summary = "Obtener tipos de reportes disponibles")
    @GetMapping("/tipos")
    public ResponseEntity<RespuestaExitosaDTO<TipoReporte[]>> obtenerTiposReportes() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(TipoReporte.values()));
    }

    @Operation(summary = "Obtener estados de reportes disponibles")
    @GetMapping("/estados")
    public ResponseEntity<RespuestaExitosaDTO<EstadoReporte[]>> obtenerEstadosReportes() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(EstadoReporte.values()));
    }

    @Operation(summary = "Obtener formatos de reportes disponibles")
    @GetMapping("/formatos")
    public ResponseEntity<RespuestaExitosaDTO<FormatoReporte[]>> obtenerFormatosReportes() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(FormatoReporte.values()));
    }
}
