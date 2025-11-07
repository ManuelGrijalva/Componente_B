package com.logistica.componenteb.repository;

import com.logistica.componenteb.entity.Proveedor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Proveedor
 */
@Repository
public interface ProveedorRepository extends JpaRepository<Proveedor, Long> {

    /**
     * Busca un proveedor por RUC
     */
    Optional<Proveedor> findByRuc(String ruc);

    /**
     * Verifica si existe un proveedor con el RUC especificado
     */
    boolean existsByRuc(String ruc);

    /**
     * Busca proveedores por nombre (búsqueda parcial, ignorando mayúsculas)
     */
    Page<Proveedor> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);

    /**
     * Busca proveedores activos
     */
    Page<Proveedor> findByActivoTrue(Pageable pageable);

    /**
     * Busca proveedores por estado activo
     */
    Page<Proveedor> findByActivo(Boolean activo, Pageable pageable);

    /**
     * Busca proveedores por email
     */
    Optional<Proveedor> findByEmail(String email);

    /**
     * Cuenta el número total de proveedores activos
     */
    @Query("SELECT COUNT(p) FROM Proveedor p WHERE p.activo = true")
    Long countProveedoresActivos();

    /**
     * Busca proveedores con al menos una factura
     */
    @Query("SELECT DISTINCT p FROM Proveedor p JOIN p.facturas f WHERE p.activo = true")
    List<Proveedor> findProveedoresConFacturas();

    /**
     * Busca proveedores por nombre o RUC (búsqueda general)
     */
    @Query("SELECT p FROM Proveedor p WHERE " +
           "(LOWER(p.nombre) LIKE LOWER(CONCAT('%', :busqueda, '%')) OR " +
           "p.ruc LIKE CONCAT('%', :busqueda, '%')) AND " +
           "(:activo IS NULL OR p.activo = :activo)")
    Page<Proveedor> buscarProveedores(@Param("busqueda") String busqueda,
                                     @Param("activo") Boolean activo,
                                     Pageable pageable);
}
