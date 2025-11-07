package com.logistica.componenteb.mapper;

import com.logistica.componenteb.dto.ProveedorCreateDTO;
import com.logistica.componenteb.dto.ProveedorResponseDTO;
import com.logistica.componenteb.entity.Proveedor;
import org.springframework.stereotype.Component;

/**
 * Mapper para convertir entre entidades Proveedor y DTOs
 */
@Component
public class ProveedorMapper {

    /**
     * Convierte un ProveedorCreateDTO a entidad Proveedor
     */
    public Proveedor toEntity(ProveedorCreateDTO dto) {
        if (dto == null) {
            return null;
        }

        return Proveedor.builder()
                .nombre(dto.getNombre())
                .ruc(dto.getRuc())
                .email(dto.getEmail())
                .telefono(dto.getTelefono())
                .direccion(dto.getDireccion())
                .activo(true) // Por defecto activo al crear
                .build();
    }

    /**
     * Convierte una entidad Proveedor a ProveedorResponseDTO
     */
    public ProveedorResponseDTO toResponseDTO(Proveedor proveedor) {
        if (proveedor == null) {
            return null;
        }

        return ProveedorResponseDTO.builder()
                .id(proveedor.getId())
                .nombre(proveedor.getNombre())
                .ruc(proveedor.getRuc())
                .email(proveedor.getEmail())
                .telefono(proveedor.getTelefono())
                .direccion(proveedor.getDireccion())
                .fechaCreacion(proveedor.getFechaCreacion())
                .activo(proveedor.getActivo())
                .totalFacturas(proveedor.getFacturas() != null ? proveedor.getFacturas().size() : 0)
                .build();
    }

    /**
     * Actualiza una entidad existente con los datos del DTO
     */
    public void updateEntityFromDTO(Proveedor proveedor, ProveedorCreateDTO dto) {
        if (proveedor == null || dto == null) {
            return;
        }

        proveedor.setNombre(dto.getNombre());
        proveedor.setRuc(dto.getRuc());
        proveedor.setEmail(dto.getEmail());
        proveedor.setTelefono(dto.getTelefono());
        proveedor.setDireccion(dto.getDireccion());
    }
}
