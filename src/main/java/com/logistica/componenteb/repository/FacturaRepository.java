package com.logistica.componenteb.repository;

import com.logistica.componenteb.entity.Factura;
import com.logistica.componenteb.entity.Factura.EstadoFactura;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Factura
 */
@Repository
public interface FacturaRepository extends JpaRepository<Factura, Long> {

    /**
     * Busca una factura por número de factura
     */
    Optional<Factura> findByNumeroFactura(String numeroFactura);

    /**
     * Verifica si existe una factura con el número especificado
     */
    boolean existsByNumeroFactura(String numeroFactura);

    /**
     * Busca facturas por proveedor ID
     */
    Page<Factura> findByProveedorId(Long proveedorId, Pageable pageable);

    /**
     * Busca facturas por estado
     */
    Page<Factura> findByEstado(EstadoFactura estado, Pageable pageable);

    /**
     * Busca facturas por rango de fechas
     */
    @Query("SELECT f FROM Factura f WHERE f.fechaCreacion BETWEEN :fechaInicio AND :fechaFin")
    Page<Factura> findByFechaCreacionBetween(@Param("fechaInicio") LocalDateTime fechaInicio,
                                           @Param("fechaFin") LocalDateTime fechaFin,
                                           Pageable pageable);

    /**
     * Busca facturas por rango de montos
     */
    Page<Factura> findByMontoBetween(BigDecimal montoMinimo, BigDecimal montoMaximo, Pageable pageable);

    /**
     * Cuenta facturas por estado
     */
    @Query("SELECT COUNT(f) FROM Factura f WHERE f.estado = :estado")
    Long countByEstado(@Param("estado") EstadoFactura estado);

    /**
     * Suma el monto total de facturas por estado
     */
    @Query("SELECT COALESCE(SUM(f.monto), 0) FROM Factura f WHERE f.estado = :estado")
    BigDecimal sumMontoByEstado(@Param("estado") EstadoFactura estado);

    /**
     * Obtiene el monto total de todas las facturas
     */
    @Query("SELECT COALESCE(SUM(f.monto), 0) FROM Factura f")
    BigDecimal sumMontoTotal();

    /**
     * Busca facturas por descripción (búsqueda parcial)
     */
    Page<Factura> findByDescripcionContainingIgnoreCase(String descripcion, Pageable pageable);

    /**
     * Busca facturas por proveedor y estado
     */
    Page<Factura> findByProveedorIdAndEstado(Long proveedorId, EstadoFactura estado, Pageable pageable);

    /**
     * Obtiene las últimas facturas creadas
     */
    List<Factura> findTop10ByOrderByFechaCreacionDesc();

    /**
     * Busca facturas por múltiples criterios
     */
    @Query("SELECT f FROM Factura f WHERE " +
           "(:proveedorId IS NULL OR f.proveedor.id = :proveedorId) AND " +
           "(:estado IS NULL OR f.estado = :estado) AND " +
           "(:montoMinimo IS NULL OR f.monto >= :montoMinimo) AND " +
           "(:montoMaximo IS NULL OR f.monto <= :montoMaximo) AND " +
           "(:descripcion IS NULL OR LOWER(f.descripcion) LIKE LOWER(CONCAT('%', :descripcion, '%')))")
    Page<Factura> buscarFacturas(@Param("proveedorId") Long proveedorId,
                                @Param("estado") EstadoFactura estado,
                                @Param("montoMinimo") BigDecimal montoMinimo,
                                @Param("montoMaximo") BigDecimal montoMaximo,
                                @Param("descripcion") String descripcion,
                                Pageable pageable);

    /**
     * Obtiene estadísticas generales de facturas
     */
    @Query("SELECT " +
           "COUNT(f) as total, " +
           "SUM(CASE WHEN f.estado = 'PENDIENTE' THEN 1 ELSE 0 END) as pendientes, " +
           "SUM(CASE WHEN f.estado = 'PAGADA' THEN 1 ELSE 0 END) as pagadas, " +
           "SUM(CASE WHEN f.estado = 'VENCIDA' THEN 1 ELSE 0 END) as vencidas, " +
           "SUM(CASE WHEN f.estado = 'CANCELADA' THEN 1 ELSE 0 END) as canceladas " +
           "FROM Factura f")
    Object[] obtenerEstadisticasFacturas();
}
