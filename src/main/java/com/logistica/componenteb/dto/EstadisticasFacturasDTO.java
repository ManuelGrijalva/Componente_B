package com.logistica.componenteb.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para estadísticas de facturas
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Estadísticas de facturas del sistema")
public class EstadisticasFacturasDTO {

    @Schema(description = "Número total de facturas", example = "150")
    private Long totalFacturas;

    @Schema(description = "Número de facturas pendientes", example = "45")
    private Long facturasPendientes;

    @Schema(description = "Número de facturas pagadas", example = "95")
    private Long facturasPagadas;

    @Schema(description = "Número de facturas vencidas", example = "8")
    private Long facturasVencidas;

    @Schema(description = "Número de facturas canceladas", example = "2")
    private Long facturasCanceladas;

    @Schema(description = "Monto total de todas las facturas", example = "125750.50")
    private BigDecimal montoTotal;

    @Schema(description = "Monto total de facturas pendientes", example = "45250.25")
    private BigDecimal montoPendiente;

    @Schema(description = "Monto total de facturas pagadas", example = "78500.25")
    private BigDecimal montoPagado;

    @Schema(description = "Número total de proveedores activos", example = "25")
    private Long totalProveedoresActivos;
}
