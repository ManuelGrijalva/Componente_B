package com.logistica.componenteb.controller;

import com.logistica.componenteb.dto.EstadisticasFacturasDTO;
import com.logistica.componenteb.dto.FacturaCreateDTO;
import com.logistica.componenteb.dto.FacturaResponseDTO;
import com.logistica.componenteb.entity.Factura.EstadoFactura;
import com.logistica.componenteb.service.FacturaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * Controlador REST para la gestión de facturas
 */
@RestController
@RequestMapping("/api/facturas")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Facturas", description = "API para la gestión de facturas")
public class FacturaController {

    private final FacturaService facturaService;

    @Operation(
        summary = "Crear una nueva factura",
        description = "Crea una nueva factura en el sistema asociada a un proveedor"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "201", description = "Factura creada exitosamente",
                content = @Content(schema = @Schema(implementation = FacturaResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado"),
        @ApiResponse(responseCode = "409", description = "Número de factura ya existe")
    })
    @PostMapping
    public ResponseEntity<FacturaResponseDTO> crearFactura(
            @Valid @RequestBody FacturaCreateDTO facturaCreateDTO) {
        log.info("Solicitud para crear factura: {}", facturaCreateDTO.getNumeroFactura());

        FacturaResponseDTO factura = facturaService.crearFactura(facturaCreateDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(factura);
    }

    @Operation(
        summary = "Obtener factura por ID",
        description = "Recupera la información de una factura específica por su ID"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Factura encontrada",
                content = @Content(schema = @Schema(implementation = FacturaResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Factura no encontrada")
    })
    @GetMapping("/{id}")
    public ResponseEntity<FacturaResponseDTO> obtenerFacturaPorId(
            @Parameter(description = "ID de la factura", example = "1")
            @PathVariable Long id) {
        log.info("Solicitud para obtener factura con ID: {}", id);

        FacturaResponseDTO factura = facturaService.obtenerFacturaPorId(id);
        return ResponseEntity.ok(factura);
    }

    @Operation(
        summary = "Listar todas las facturas",
        description = "Obtiene una lista paginada de todas las facturas del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Lista de facturas obtenida exitosamente")
    })
    @GetMapping
    public ResponseEntity<Page<FacturaResponseDTO>> listarFacturas(
            @Parameter(description = "Parámetros de paginación")
            @PageableDefault(size = 20, sort = "fechaCreacion") Pageable pageable,

            @Parameter(description = "ID del proveedor para filtrar")
            @RequestParam(required = false) Long proveedorId,

            @Parameter(description = "Estado de la factura")
            @RequestParam(required = false) EstadoFactura estado,

            @Parameter(description = "Monto mínimo")
            @RequestParam(required = false) BigDecimal montoMinimo,

            @Parameter(description = "Monto máximo")
            @RequestParam(required = false) BigDecimal montoMaximo,

            @Parameter(description = "Buscar en descripción")
            @RequestParam(required = false) String descripcion) {

        log.info("Solicitud para listar facturas con filtros - proveedor: {}, estado: {}", proveedorId, estado);

        Page<FacturaResponseDTO> facturas = facturaService.buscarFacturas(
            proveedorId, estado, montoMinimo, montoMaximo, descripcion, pageable);

        return ResponseEntity.ok(facturas);
    }

    @Operation(
        summary = "Obtener facturas por proveedor",
        description = "Obtiene todas las facturas asociadas a un proveedor específico"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Facturas del proveedor obtenidas exitosamente"),
        @ApiResponse(responseCode = "404", description = "Proveedor no encontrado")
    })
    @GetMapping("/proveedor/{proveedorId}")
    public ResponseEntity<Page<FacturaResponseDTO>> obtenerFacturasPorProveedor(
            @Parameter(description = "ID del proveedor", example = "1")
            @PathVariable Long proveedorId,
            @Parameter(description = "Parámetros de paginación")
            @PageableDefault(size = 20, sort = "fechaCreacion") Pageable pageable) {

        log.info("Solicitud para obtener facturas del proveedor: {}", proveedorId);

        Page<FacturaResponseDTO> facturas = facturaService.obtenerFacturasPorProveedor(proveedorId, pageable);
        return ResponseEntity.ok(facturas);
    }

    @Operation(
        summary = "Obtener facturas por estado",
        description = "Obtiene todas las facturas que tienen un estado específico"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Facturas por estado obtenidas exitosamente")
    })
    @GetMapping("/estado/{estado}")
    public ResponseEntity<Page<FacturaResponseDTO>> obtenerFacturasPorEstado(
            @Parameter(description = "Estado de la factura", example = "PENDIENTE")
            @PathVariable EstadoFactura estado,
            @Parameter(description = "Parámetros de paginación")
            @PageableDefault(size = 20, sort = "fechaCreacion") Pageable pageable) {

        log.info("Solicitud para obtener facturas con estado: {}", estado);

        Page<FacturaResponseDTO> facturas = facturaService.obtenerFacturasPorEstado(estado, pageable);
        return ResponseEntity.ok(facturas);
    }

    @Operation(
        summary = "Actualizar factura",
        description = "Actualiza la información de una factura existente"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Factura actualizada exitosamente",
                content = @Content(schema = @Schema(implementation = FacturaResponseDTO.class))),
        @ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
        @ApiResponse(responseCode = "404", description = "Factura o proveedor no encontrado"),
        @ApiResponse(responseCode = "409", description = "Conflicto con datos existentes")
    })
    @PutMapping("/{id}")
    public ResponseEntity<FacturaResponseDTO> actualizarFactura(
            @Parameter(description = "ID de la factura", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody FacturaCreateDTO facturaCreateDTO) {
        log.info("Solicitud para actualizar factura con ID: {}", id);

        FacturaResponseDTO factura = facturaService.actualizarFactura(id, facturaCreateDTO);
        return ResponseEntity.ok(factura);
    }

    @Operation(
        summary = "Cambiar estado de factura",
        description = "Actualiza el estado de una factura específica"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estado de factura actualizado exitosamente",
                content = @Content(schema = @Schema(implementation = FacturaResponseDTO.class))),
        @ApiResponse(responseCode = "404", description = "Factura no encontrada")
    })
    @PatchMapping("/{id}/estado")
    public ResponseEntity<FacturaResponseDTO> cambiarEstadoFactura(
            @Parameter(description = "ID de la factura", example = "1")
            @PathVariable Long id,
            @Parameter(description = "Nuevo estado", example = "PAGADA")
            @RequestParam EstadoFactura estado) {
        log.info("Solicitud para cambiar estado de factura {} a: {}", id, estado);

        FacturaResponseDTO factura = facturaService.cambiarEstadoFactura(id, estado);
        return ResponseEntity.ok(factura);
    }

    @Operation(
        summary = "Eliminar factura",
        description = "Elimina una factura del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Factura eliminada exitosamente"),
        @ApiResponse(responseCode = "404", description = "Factura no encontrada")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarFactura(
            @Parameter(description = "ID de la factura", example = "1")
            @PathVariable Long id) {
        log.info("Solicitud para eliminar factura con ID: {}", id);

        facturaService.eliminarFactura(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
        summary = "Obtener estadísticas de facturas",
        description = "Obtiene estadísticas generales de todas las facturas del sistema"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Estadísticas obtenidas exitosamente",
                content = @Content(schema = @Schema(implementation = EstadisticasFacturasDTO.class)))
    })
    @GetMapping("/estadisticas")
    public ResponseEntity<EstadisticasFacturasDTO> obtenerEstadisticasFacturas() {
        log.info("Solicitud para obtener estadísticas de facturas");

        EstadisticasFacturasDTO estadisticas = facturaService.obtenerEstadisticasFacturas();
        return ResponseEntity.ok(estadisticas);
    }

    @Operation(
        summary = "Calcular total de facturas",
        description = "Calcula el monto total de un conjunto de facturas utilizando el Componente C"
    )
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Total calculado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Una o más facturas no encontradas")
    })
    @PostMapping("/calcular-total")
    public ResponseEntity<BigDecimal> calcularTotalFacturas(
            @Parameter(description = "Lista de IDs de facturas")
            @RequestBody List<Long> facturaIds) {
        log.info("Solicitud para calcular total de facturas: {}", facturaIds);

        BigDecimal total = facturaService.calcularTotalFacturas(facturaIds);
        return ResponseEntity.ok(total);
    }
}
