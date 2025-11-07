package com.logistica.componenteb.dto;

import com.logistica.componenteb.entity.Factura.EstadoFactura;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para facturas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Información de una factura")
public class FacturaResponseDTO {

    @Schema(description = "ID único de la factura", example = "1")
    private Long id;

    @Schema(description = "Información del proveedor")
    private ProveedorInfo proveedor;

    @Schema(description = "Descripción de la factura", example = "Compra de materiales de oficina")
    private String descripcion;

    @Schema(description = "Monto de la factura", example = "1250.75")
    private BigDecimal monto;

    @Schema(description = "Número único de la factura", example = "FAC-2024-001")
    private String numeroFactura;

    @Schema(description = "Estado de la factura", example = "PENDIENTE")
    private EstadoFactura estado;

    @Schema(description = "Fecha de creación de la factura", example = "2024-01-15T10:30:00")
    private LocalDateTime fechaCreacion;

    /**
     * DTO interno para información básica del proveedor
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Información básica del proveedor")
    public static class ProveedorInfo {
        @Schema(description = "ID del proveedor", example = "1")
        private Long id;

        @Schema(description = "Nombre del proveedor", example = "Distribuidora Lima S.A.C.")
        private String nombre;

        @Schema(description = "RUC del proveedor", example = "20123456789")
        private String ruc;
    }
}
