package com.logistica.componenteb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Factura para el sistema de logística.
 * Representa las facturas emitidas por los proveedores.
 */
@Entity
@Table(name = "facturas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Factura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = false)
    @NotNull(message = "El proveedor es obligatorio")
    private Proveedor proveedor;

    @NotBlank(message = "La descripción es obligatoria")
    @Size(min = 5, max = 500, message = "La descripción debe tener entre 5 y 500 caracteres")
    @Column(nullable = false, length = 500)
    private String descripcion;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a 0")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal monto;

    @NotBlank(message = "El número de factura es obligatorio")
    @Size(max = 50, message = "El número de factura no debe exceder 50 caracteres")
    @Column(name = "numero_factura", nullable = false, unique = true, length = 50)
    private String numeroFactura;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(nullable = false, length = 20)
    private EstadoFactura estado = EstadoFactura.PENDIENTE;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    /**
     * Enumeración para los estados de la factura
     */
    public enum EstadoFactura {
        PENDIENTE("Pendiente"),
        PAGADA("Pagada"),
        VENCIDA("Vencida"),
        CANCELADA("Cancelada");

        private final String descripcion;

        EstadoFactura(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    /**
     * Método de conveniencia para marcar como pagada
     */
    public void marcarComoPagada() {
        this.estado = EstadoFactura.PAGADA;
    }

    /**
     * Método de conveniencia para marcar como vencida
     */
    public void marcarComoVencida() {
        this.estado = EstadoFactura.VENCIDA;
    }

    /**
     * Método de conveniencia para cancelar
     */
    public void cancelar() {
        this.estado = EstadoFactura.CANCELADA;
    }

    /**
     * Verifica si la factura está pendiente
     */
    public boolean esPendiente() {
        return EstadoFactura.PENDIENTE.equals(this.estado);
    }

    /**
     * Verifica si la factura está pagada
     */
    public boolean estaPagada() {
        return EstadoFactura.PAGADA.equals(this.estado);
    }
}
