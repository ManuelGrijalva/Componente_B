package com.logistica.componenteb.mapper;

import com.logistica.componenteb.dto.FacturaCreateDTO;
import com.logistica.componenteb.dto.FacturaResponseDTO;
import com.logistica.componenteb.entity.Factura;
import com.logistica.componenteb.entity.Proveedor;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre entidades Factura y DTOs
 */
@Component
public class FacturaMapper {

    /**
     * Convierte un FacturaCreateDTO a entidad Factura
     */
    public Factura toEntity(FacturaCreateDTO dto, Proveedor proveedor) {
        if (dto == null) {
            return null;
        }

        return Factura.builder()
                .proveedor(proveedor)
                .descripcion(dto.getDescripcion())
                .monto(dto.getMonto())
                .numeroFactura(dto.getNumeroFactura())
                .estado(Factura.EstadoFactura.PENDIENTE) // Por defecto pendiente
                .build();
    }

    /**
     * Convierte una entidad Factura a FacturaResponseDTO
     */
    public FacturaResponseDTO toResponseDTO(Factura factura) {
        if (factura == null) {
            return null;
        }

        FacturaResponseDTO.ProveedorInfo proveedorInfo = null;
        if (factura.getProveedor() != null) {
            proveedorInfo = FacturaResponseDTO.ProveedorInfo.builder()
                    .id(factura.getProveedor().getId())
                    .nombre(factura.getProveedor().getNombre())
                    .ruc(factura.getProveedor().getRuc())
                    .build();
        }

        return FacturaResponseDTO.builder()
                .id(factura.getId())
                .proveedor(proveedorInfo)
                .descripcion(factura.getDescripcion())
                .monto(factura.getMonto())
                .numeroFactura(factura.getNumeroFactura())
                .estado(factura.getEstado())
                .fechaCreacion(factura.getFechaCreacion())
                .build();
    }

    /**
     * Actualiza una entidad existente con los datos del DTO
     */
    public void updateEntityFromDTO(Factura factura, FacturaCreateDTO dto, Proveedor proveedor) {
        if (factura == null || dto == null) {
            return;
        }

        factura.setProveedor(proveedor);
        factura.setDescripcion(dto.getDescripcion());
        factura.setMonto(dto.getMonto());
        factura.setNumeroFactura(dto.getNumeroFactura());
    }
}
