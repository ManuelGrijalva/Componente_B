package com.logistica.componenteb.controller;

import com.logistica.componenteb.dto.DocumentoCreateDTO;
import com.logistica.componenteb.dto.DocumentoResponseDTO;
import com.logistica.componenteb.entity.Documento.TipoDocumento;
import com.logistica.componenteb.entity.Documento.EstadoDocumento;
import com.logistica.componenteb.entity.Documento.PrioridadDocumento;
import com.logistica.componenteb.service.DocumentoService;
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

import java.util.List;
import java.util.Map;

/**
 * Controlador REST para gestión de documentos empresariales
 */
@RestController
@RequestMapping("/api/documentos")
@Tag(name = "Documentos", description = "Gestión de documentos empresariales")
@CrossOrigin(origins = "*")
public class DocumentoController {

    private final DocumentoService documentoService;

    public DocumentoController(DocumentoService documentoService) {
        this.documentoService = documentoService;
    }

    @Operation(summary = "Crear nuevo documento", description = "Crea un nuevo documento empresarial")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Documento creado exitosamente"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos"),
        @ApiResponse(responseCode = "404", description = "Proyecto asociado no encontrado")
    })
    @PostMapping
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> crearDocumento(
            @Valid @RequestBody DocumentoCreateDTO dto) {

        DocumentoResponseDTO documento = documentoService.crearDocumento(dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(RespuestaExitosaDTO.exito(documento, "Documento creado exitosamente"));
    }

    @Operation(summary = "Obtener documento por ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Documento encontrado"),
        @ApiResponse(responseCode = "404", description = "Documento no encontrado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> obtenerDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id) {

        DocumentoResponseDTO documento = documentoService.obtenerDocumentoPorId(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documento));
    }

    @Operation(summary = "Actualizar documento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Documento actualizado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Documento no encontrado"),
        @ApiResponse(responseCode = "400", description = "Datos inválidos")
    })
    @PutMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> actualizarDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id,
            @Valid @RequestBody DocumentoCreateDTO dto) {

        DocumentoResponseDTO documento = documentoService.actualizarDocumento(id, dto);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documento, "Documento actualizado exitosamente"));
    }

    @Operation(summary = "Eliminar documento")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Documento eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Documento no encontrado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<RespuestaExitosaDTO<Void>> eliminarDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id) {

        documentoService.eliminarDocumento(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exitoSinDatos("Documento eliminado exitosamente"));
    }

    @Operation(summary = "Listar documentos con paginación")
    @GetMapping
    public ResponseEntity<RespuestaExitosaDTO<Page<DocumentoResponseDTO>>> listarDocumentos(
            @Parameter(description = "Número de página (0-indexed)") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño,
            @Parameter(description = "Campo para ordenar") @RequestParam(defaultValue = "fechaCreacion") String ordenarPor,
            @Parameter(description = "Dirección de orden (asc/desc)") @RequestParam(defaultValue = "desc") String direccion) {

        Page<DocumentoResponseDTO> documentos = documentoService.listarDocumentos(pagina, tamaño, ordenarPor, direccion);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documentos));
    }

    @Operation(summary = "Buscar documentos por criterios")
    @GetMapping("/buscar")
    public ResponseEntity<RespuestaExitosaDTO<Page<DocumentoResponseDTO>>> buscarDocumentos(
            @Parameter(description = "Título del documento") @RequestParam(required = false) String titulo,
            @Parameter(description = "Tipo de documento") @RequestParam(required = false) TipoDocumento tipoDocumento,
            @Parameter(description = "Estado del documento") @RequestParam(required = false) EstadoDocumento estado,
            @Parameter(description = "Autor del documento") @RequestParam(required = false) String autor,
            @Parameter(description = "ID del proyecto asociado") @RequestParam(required = false) Long proyectoAsociado,
            @Parameter(description = "Número de página") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño) {

        Page<DocumentoResponseDTO> documentos = documentoService.buscarDocumentos(
            titulo, tipoDocumento, estado, autor, proyectoAsociado, pagina, tamaño);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documentos));
    }

    @Operation(summary = "Obtener documentos por proyecto")
    @GetMapping("/proyecto/{proyectoId}")
    public ResponseEntity<RespuestaExitosaDTO<Page<DocumentoResponseDTO>>> obtenerDocumentosPorProyecto(
            @Parameter(description = "ID del proyecto") @PathVariable Long proyectoId,
            @Parameter(description = "Número de página") @RequestParam(defaultValue = "0") int pagina,
            @Parameter(description = "Tamaño de página") @RequestParam(defaultValue = "10") int tamaño) {

        Page<DocumentoResponseDTO> documentos = documentoService.obtenerDocumentosPorProyecto(proyectoId, pagina, tamaño);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documentos));
    }

    @Operation(summary = "Obtener documentos activos")
    @GetMapping("/activos")
    public ResponseEntity<RespuestaExitosaDTO<List<DocumentoResponseDTO>>> obtenerDocumentosActivos() {
        List<DocumentoResponseDTO> documentos = documentoService.obtenerDocumentosActivos();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documentos));
    }

    @Operation(summary = "Obtener documentos pendientes de aprobación")
    @GetMapping("/pendientes-aprobacion")
    public ResponseEntity<RespuestaExitosaDTO<List<DocumentoResponseDTO>>> obtenerDocumentosPendientesAprobacion() {
        List<DocumentoResponseDTO> documentos = documentoService.obtenerDocumentosPendientesAprobacion();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documentos));
    }

    @Operation(summary = "Aprobar documento")
    @PostMapping("/{id}/aprobar")
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> aprobarDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id,
            @Parameter(description = "Nombre del aprobador") @RequestParam String aprobadoPor) {

        DocumentoResponseDTO documento = documentoService.aprobarDocumento(id, aprobadoPor);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documento, "Documento aprobado exitosamente"));
    }

    @Operation(summary = "Rechazar documento")
    @PostMapping("/{id}/rechazar")
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> rechazarDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id) {

        DocumentoResponseDTO documento = documentoService.rechazarDocumento(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documento, "Documento rechazado"));
    }

    @Operation(summary = "Publicar documento")
    @PostMapping("/{id}/publicar")
    public ResponseEntity<RespuestaExitosaDTO<DocumentoResponseDTO>> publicarDocumento(
            @Parameter(description = "ID del documento") @PathVariable Long id) {

        DocumentoResponseDTO documento = documentoService.publicarDocumento(id);

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(documento, "Documento publicado exitosamente"));
    }

    @Operation(summary = "Obtener estadísticas de documentos")
    @GetMapping("/estadisticas")
    public ResponseEntity<RespuestaExitosaDTO<Map<String, Object>>> obtenerEstadisticas() {
        Map<String, Object> estadisticas = documentoService.obtenerEstadisticas();

        return ResponseEntity.ok(RespuestaExitosaDTO.exito(estadisticas));
    }

    @Operation(summary = "Obtener tipos de documentos disponibles")
    @GetMapping("/tipos")
    public ResponseEntity<RespuestaExitosaDTO<TipoDocumento[]>> obtenerTiposDocumentos() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(TipoDocumento.values()));
    }

    @Operation(summary = "Obtener estados de documentos disponibles")
    @GetMapping("/estados")
    public ResponseEntity<RespuestaExitosaDTO<EstadoDocumento[]>> obtenerEstadosDocumentos() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(EstadoDocumento.values()));
    }

    @Operation(summary = "Obtener prioridades de documentos disponibles")
    @GetMapping("/prioridades")
    public ResponseEntity<RespuestaExitosaDTO<PrioridadDocumento[]>> obtenerPrioridadesDocumentos() {
        return ResponseEntity.ok(RespuestaExitosaDTO.exito(PrioridadDocumento.values()));
    }
}
