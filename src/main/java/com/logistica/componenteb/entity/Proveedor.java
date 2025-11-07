package com.logistica.componenteb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Proveedor para el sistema de logística.
 * Representa a los proveedores que suministran bienes y servicios.
 */
@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del proveedor es obligatorio")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;

    @NotBlank(message = "El RUC es obligatorio")
    @Pattern(regexp = "\\d{11}", message = "El RUC debe tener exactamente 11 dígitos")
    @Column(nullable = false, unique = true, length = 11)
    private String ruc;

    @Email(message = "El email debe tener un formato válido")
    @Size(max = 100, message = "El email no debe exceder 100 caracteres")
    @Column(length = 100)
    private String email;

    @Pattern(regexp = "\\+?[0-9]{9,15}", message = "El teléfono debe tener entre 9 y 15 dígitos")
    @Column(length = 15)
    private String telefono;

    @Size(max = 200, message = "La dirección no debe exceder 200 caracteres")
    @Column(length = 200)
    private String direccion;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @Builder.Default
    @Column(nullable = false)
    private Boolean activo = true;

    @OneToMany(mappedBy = "proveedor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @Builder.Default
    private List<Factura> facturas = new ArrayList<>();

    /**
     * Método de conveniencia para agregar una factura al proveedor
     */
    public void agregarFactura(Factura factura) {
        facturas.add(factura);
        factura.setProveedor(this);
    }

    /**
     * Método de conveniencia para remover una factura del proveedor
     */
    public void removerFactura(Factura factura) {
        facturas.remove(factura);
        factura.setProveedor(null);
    }
}
