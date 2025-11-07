package com.logistica.componenteb.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para proveedores
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Información de un proveedor")
public class ProveedorResponseDTO {

    @Schema(description = "ID único del proveedor", example = "1")
    private Long id;

    @Schema(description = "Nombre del proveedor", example = "Distribuidora Lima S.A.C.")
    private String nombre;

    @Schema(description = "RUC del proveedor", example = "20123456789")
    private String ruc;

    @Schema(description = "Correo electrónico del proveedor", example = "contacto@distribuidoralima.com")
    private String email;

    @Schema(description = "Teléfono del proveedor", example = "+51987654321")
    private String telefono;

    @Schema(description = "Dirección del proveedor", example = "Av. Industrial 123, Lima, Perú")
    private String direccion;

    @Schema(description = "Fecha de creación del proveedor", example = "2024-01-15T10:30:00")
    private LocalDateTime fechaCreacion;

    @Schema(description = "Indica si el proveedor está activo", example = "true")
    private Boolean activo;

    @Schema(description = "Número total de facturas del proveedor", example = "5")
    private Integer totalFacturas;
}
