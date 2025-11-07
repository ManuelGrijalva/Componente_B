package com.logistica.componenteb.client;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para recibir información de pedidos del Componente A
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Información de pedido del Componente A")
public class PedidoComponenteADTO {

    @Schema(description = "ID del pedido", example = "1")
    private Long id;

    @Schema(description = "Información del cliente")
    private ClienteComponenteADTO cliente;

    @Schema(description = "Descripción del pedido", example = "Pedido de productos varios")
    private String descripcion;

    @Schema(description = "Monto del pedido", example = "1500.75")
    private BigDecimal monto;

    @Schema(description = "Estado del pedido", example = "PROCESANDO")
    private String estado;

    @Schema(description = "Fecha de creación", example = "2024-01-15T10:30:00")
    private LocalDateTime fechaCreacion;

    @Schema(description = "Código único del pedido", example = "PED-2024-001")
    private String codigoUnico;

    /**
     * DTO para información del cliente del Componente A
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    @Schema(description = "Información del cliente del Componente A")
    public static class ClienteComponenteADTO {
        @Schema(description = "ID del cliente", example = "1")
        private Long id;

        @Schema(description = "Nombre del cliente", example = "Juan Pérez")
        private String nombre;

        @Schema(description = "Email del cliente", example = "juan.perez@email.com")
        private String email;
    }
}
