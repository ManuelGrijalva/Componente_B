package com.logistica.componenteb.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * DTO para crear una nueva factura
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Datos para crear una nueva factura")
public class FacturaCreateDTO {

    @NotNull(message = "El ID del proveedor es obligatorio")
    @Schema(description = "ID del proveedor", example = "1", required = true)
    private Long proveedorId;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    @Schema(description = "Descripción de la factura", example = "Compra de materiales de oficina", required = true)
    private String descripcion;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    @Schema(description = "Monto de la factura", example = "1250.75", required = true)
    private BigDecimal monto;

    @NotBlank(message = "El número de factura es obligatorio")
    @Size(max = 50, message = "El número de factura no debe exceder 50 caracteres")
    @Schema(description = "Número único de la factura", example = "FAC-2024-001", required = true)
    private String numeroFactura;
}
