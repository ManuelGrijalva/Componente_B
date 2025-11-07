package com.logistica.componenteb.service;

import com.logistica.componenteb.dto.ProveedorCreateDTO;
import com.logistica.componenteb.dto.ProveedorResponseDTO;
import com.logistica.componenteb.entity.Proveedor;
import com.logistica.componenteb.exception.ResourceAlreadyExistsException;
import com.logistica.componenteb.exception.ResourceNotFoundException;
import com.logistica.componenteb.mapper.ProveedorMapper;
import com.logistica.componenteb.repository.ProveedorRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Servicio para la gestión de proveedores
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class ProveedorService {

    private final ProveedorRepository proveedorRepository;
    private final ProveedorMapper proveedorMapper;

    /**
     * Crea un nuevo proveedor
     */
    public ProveedorResponseDTO crearProveedor(ProveedorCreateDTO proveedorCreateDTO) {
        log.info("Creando nuevo proveedor con RUC: {}", proveedorCreateDTO.getRuc());

        // Verificar que no exista un proveedor con el mismo RUC
        if (proveedorRepository.existsByRuc(proveedorCreateDTO.getRuc())) {
            throw new ResourceAlreadyExistsException(
                "Ya existe un proveedor con RUC: " + proveedorCreateDTO.getRuc());
        }

        // Verificar que no exista un proveedor con el mismo email (si se proporciona)
        if (proveedorCreateDTO.getEmail() != null &&
            proveedorRepository.findByEmail(proveedorCreateDTO.getEmail()).isPresent()) {
            throw new ResourceAlreadyExistsException(
                "Ya existe un proveedor con email: " + proveedorCreateDTO.getEmail());
        }

        Proveedor proveedor = proveedorMapper.toEntity(proveedorCreateDTO);
        Proveedor proveedorGuardado = proveedorRepository.save(proveedor);

        log.info("Proveedor creado exitosamente con ID: {}", proveedorGuardado.getId());
        return proveedorMapper.toResponseDTO(proveedorGuardado);
    }

    /**
     * Obtiene un proveedor por ID
     */
    @Transactional(readOnly = true)
    public ProveedorResponseDTO obtenerProveedorPorId(Long id) {
        log.info("Obteniendo proveedor con ID: {}", id);

        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));

        return proveedorMapper.toResponseDTO(proveedor);
    }

    /**
     * Obtiene todos los proveedores con paginación
     */
    @Transactional(readOnly = true)
    public Page<ProveedorResponseDTO> obtenerTodosLosProveedores(Pageable pageable) {
        log.info("Obteniendo proveedores con paginación: {}", pageable);

        Page<Proveedor> proveedores = proveedorRepository.findAll(pageable);
        return proveedores.map(proveedorMapper::toResponseDTO);
    }

    /**
     * Obtiene proveedores activos con paginación
     */
    @Transactional(readOnly = true)
    public Page<ProveedorResponseDTO> obtenerProveedoresActivos(Pageable pageable) {
        log.info("Obteniendo proveedores activos con paginación: {}", pageable);

        Page<Proveedor> proveedores = proveedorRepository.findByActivoTrue(pageable);
        return proveedores.map(proveedorMapper::toResponseDTO);
    }

    /**
     * Busca proveedores por nombre
     */
    @Transactional(readOnly = true)
    public Page<ProveedorResponseDTO> buscarProveedoresPorNombre(String nombre, Pageable pageable) {
        log.info("Buscando proveedores por nombre: {}", nombre);

        Page<Proveedor> proveedores = proveedorRepository.findByNombreContainingIgnoreCase(nombre, pageable);
        return proveedores.map(proveedorMapper::toResponseDTO);
    }

    /**
     * Busca proveedores por criterios múltiples
     */
    @Transactional(readOnly = true)
    public Page<ProveedorResponseDTO> buscarProveedores(String busqueda, Boolean activo, Pageable pageable) {
        log.info("Buscando proveedores con criterios - busqueda: {}, activo: {}", busqueda, activo);

        Page<Proveedor> proveedores = proveedorRepository.buscarProveedores(busqueda, activo, pageable);
        return proveedores.map(proveedorMapper::toResponseDTO);
    }

    /**
     * Actualiza un proveedor existente
     */
    public ProveedorResponseDTO actualizarProveedor(Long id, ProveedorCreateDTO proveedorCreateDTO) {
        log.info("Actualizando proveedor con ID: {}", id);

        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));

        // Verificar que no exista otro proveedor con el mismo RUC
        proveedorRepository.findByRuc(proveedorCreateDTO.getRuc())
            .filter(p -> !p.getId().equals(id))
            .ifPresent(p -> {
                throw new ResourceAlreadyExistsException("Ya existe otro proveedor con RUC: " + proveedorCreateDTO.getRuc());
            });

        // Verificar que no exista otro proveedor con el mismo email
        if (proveedorCreateDTO.getEmail() != null) {
            proveedorRepository.findByEmail(proveedorCreateDTO.getEmail())
                .filter(p -> !p.getId().equals(id))
                .ifPresent(p -> {
                    throw new ResourceAlreadyExistsException("Ya existe otro proveedor con email: " + proveedorCreateDTO.getEmail());
                });
        }

        proveedorMapper.updateEntityFromDTO(proveedor, proveedorCreateDTO);
        Proveedor proveedorActualizado = proveedorRepository.save(proveedor);

        log.info("Proveedor actualizado exitosamente con ID: {}", id);
        return proveedorMapper.toResponseDTO(proveedorActualizado);
    }

    /**
     * Elimina un proveedor (marcado como inactivo)
     */
    public void eliminarProveedor(Long id) {
        log.info("Eliminando proveedor con ID: {}", id);

        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));

        proveedor.setActivo(false);
        proveedorRepository.save(proveedor);

        log.info("Proveedor marcado como inactivo con ID: {}", id);
    }

    /**
     * Activa un proveedor
     */
    public ProveedorResponseDTO activarProveedor(Long id) {
        log.info("Activando proveedor con ID: {}", id);

        Proveedor proveedor = proveedorRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Proveedor no encontrado con ID: " + id));

        proveedor.setActivo(true);
        Proveedor proveedorActivado = proveedorRepository.save(proveedor);

        log.info("Proveedor activado exitosamente con ID: {}", id);
        return proveedorMapper.toResponseDTO(proveedorActivado);
    }

    /**
     * Obtiene el conteo de proveedores activos
     */
    @Transactional(readOnly = true)
    public Long contarProveedoresActivos() {
        return proveedorRepository.countProveedoresActivos();
    }
}
