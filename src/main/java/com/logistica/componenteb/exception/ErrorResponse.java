package com.logistica.componenteb.exception;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Clase para estructurar las respuestas de error de la API
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Respuesta de error de la API")
public class ErrorResponse {

    @Schema(description = "Código de estado HTTP", example = "404")
    private int status;

    @Schema(description = "Mensaje de error principal", example = "Proveedor no encontrado")
    private String message;

    @Schema(description = "Descripción detallada del error", example = "No se encontró un proveedor con ID: 123")
    private String details;

    @Schema(description = "Timestamp del error", example = "2024-01-15T10:30:00")
    @Builder.Default
    private LocalDateTime timestamp = LocalDateTime.now();

    @Schema(description = "Ruta de la petición que causó el error", example = "/api/proveedores/123")
    private String path;

    @Schema(description = "Lista de errores de validación")
    private List<ValidationError> validationErrors;

    /**
     * Clase interna para errores de validación
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Error de validación específico")
    public static class ValidationError {
        @Schema(description = "Campo que tiene el error", example = "email")
        private String field;

        @Schema(description = "Valor rechazado", example = "email-invalido")
        private Object rejectedValue;

        @Schema(description = "Mensaje del error", example = "El email debe tener un formato válido")
        private String message;
    }
}
