package com.logistica.componenteb.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO para crear un nuevo proveedor
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Datos para crear un nuevo proveedor")
public class ProveedorCreateDTO {

    @NotBlank(message = "El nombre del proveedor es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Schema(description = "Nombre del proveedor", example = "Distribuidora Lima S.A.C.", required = true)
    private String nombre;

    @NotBlank(message = "El RUC es obligatorio")
    @Pattern(regexp = "\\d{11}", message = "El RUC debe tener exactamente 11 dígitos")
    @Schema(description = "RUC del proveedor", example = "20123456789", required = true)
    private String ruc;

    @Email(message = "El email debe tener un formato válido")
    @Size(max = 100, message = "El email no debe exceder 100 caracteres")
    @Schema(description = "Correo electrónico del proveedor", example = "contacto@distribuidoralima.com")
    private String email;

    @Pattern(regexp = "\\+?[0-9]{9,15}", message = "El teléfono debe tener entre 9 y 15 dígitos")
    @Schema(description = "Teléfono del proveedor", example = "+51987654321")
    private String telefono;

    @Size(max = 200, message = "La dirección no debe exceder 200 caracteres")
    @Schema(description = "Dirección del proveedor", example = "Av. Industrial 123, Lima, Perú")
    private String direccion;
}
