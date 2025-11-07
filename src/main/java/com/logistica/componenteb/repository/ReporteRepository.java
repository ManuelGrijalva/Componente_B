package com.logistica.componenteb.repository;

import com.logistica.componenteb.entity.Reporte;
import com.logistica.componenteb.entity.Reporte.TipoReporte;
import com.logistica.componenteb.entity.Reporte.EstadoReporte;
import com.logistica.componenteb.entity.Reporte.FormatoReporte;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio para la entidad Reporte
 */
@Repository
public interface ReporteRepository extends JpaRepository<Reporte, Long> {

    /**
     * Busca reportes por documento
     */
    List<Reporte> findByDocumentoId(Long documentoId);

    /**
     * Busca reportes por documento con paginación
     */
    Page<Reporte> findByDocumentoId(Long documentoId, Pageable pageable);

    /**
     * Busca reportes por tipo
     */
    List<Reporte> findByTipoReporte(TipoReporte tipoReporte);

    /**
     * Busca reportes por estado
     */
    List<Reporte> findByEstado(EstadoReporte estado);

    /**
     * Busca reportes por generador
     */
    List<Reporte> findByGeneradoPorContainingIgnoreCase(String generadoPor);

    /**
     * Busca reportes en proceso
     */
    @Query("SELECT r FROM Reporte r WHERE r.estado = 'GENERANDO'")
    List<Reporte> findReportesEnProceso();

    /**
     * Busca reportes completados
     */
    @Query("SELECT r FROM Reporte r WHERE r.estado = 'COMPLETADO'")
    List<Reporte> findReportesCompletados();

    /**
     * Busca reportes fallidos
     */
    @Query("SELECT r FROM Reporte r WHERE r.estado = 'FALLIDO'")
    List<Reporte> findReportesFallidos();

    /**
     * Busca reportes por rango de fechas de creación
     */
    List<Reporte> findByFechaCreacionBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    /**
     * Busca reportes por rango de progreso
     */
    List<Reporte> findByProgresoBetween(BigDecimal progresoMinimo, BigDecimal progresoMaximo);

    /**
     * Busca reportes por formato
     */
    List<Reporte> findByFormato(FormatoReporte formato);

    /**
     * Busca reportes por título (búsqueda parcial)
     */
    List<Reporte> findByTituloContainingIgnoreCase(String titulo);

    /**
     * Conta reportes por estado
     */
    @Query("SELECT r.estado, COUNT(r) FROM Reporte r GROUP BY r.estado")
    List<Object[]> countReportesPorEstado();

    /**
     * Conta reportes por tipo
     */
    @Query("SELECT r.tipoReporte, COUNT(r) FROM Reporte r GROUP BY r.tipoReporte")
    List<Object[]> countReportesPorTipo();

    /**
     * Conta reportes por formato
     */
    @Query("SELECT r.formato, COUNT(r) FROM Reporte r GROUP BY r.formato")
    List<Object[]> countReportesPorFormato();

    /**
     * Obtiene estadísticas generales de reportes
     */
    @Query("SELECT " +
           "COUNT(r) as totalReportes, " +
           "COUNT(CASE WHEN r.estado = 'COMPLETADO' THEN 1 END) as reportesCompletados, " +
           "COUNT(CASE WHEN r.estado = 'GENERANDO' THEN 1 END) as reportesEnProceso, " +
           "COUNT(CASE WHEN r.estado = 'FALLIDO' THEN 1 END) as reportesFallidos, " +
           "AVG(r.tiempoGeneracionMs) as tiempoPromedioGeneracion " +
           "FROM Reporte r")
    Object[] getEstadisticasGenerales();

    /**
     * Busca reportes por múltiples criterios
     */
    @Query("SELECT r FROM Reporte r WHERE " +
           "(:titulo IS NULL OR LOWER(r.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))) AND " +
           "(:tipoReporte IS NULL OR r.tipoReporte = :tipoReporte) AND " +
           "(:estado IS NULL OR r.estado = :estado) AND " +
           "(:generadoPor IS NULL OR LOWER(r.generadoPor) LIKE LOWER(CONCAT('%', :generadoPor, '%'))) AND " +
           "(:documentoId IS NULL OR r.documento.id = :documentoId)")
    Page<Reporte> findByCriteriosMultiples(@Param("titulo") String titulo,
                                          @Param("tipoReporte") TipoReporte tipoReporte,
                                          @Param("estado") EstadoReporte estado,
                                          @Param("generadoPor") String generadoPor,
                                          @Param("documentoId") Long documentoId,
                                          Pageable pageable);

    /**
     * Obtiene reportes más recientes
     */
    @Query("SELECT r FROM Reporte r ORDER BY r.fechaCreacion DESC")
    List<Reporte> findReportesRecientes(Pageable pageable);

    /**
     * Obtiene reportes con mayor tiempo de generación
     */
    @Query("SELECT r FROM Reporte r WHERE r.tiempoGeneracionMs IS NOT NULL ORDER BY r.tiempoGeneracionMs DESC")
    List<Reporte> findReportesMasLentos(Pageable pageable);

    /**
     * Busca reportes por proyecto (a través del documento)
     */
    @Query("SELECT r FROM Reporte r WHERE r.documento.proyectoAsociado = :proyectoId")
    List<Reporte> findReportesPorProyecto(@Param("proyectoId") Long proyectoId);

    /**
     * Obtiene progreso promedio de reportes en proceso
     */
    @Query("SELECT AVG(r.progreso) FROM Reporte r WHERE r.estado = 'GENERANDO'")
    BigDecimal getProgresoPromedioEnProceso();

    /**
     * Busca reportes que tardaron más del tiempo especificado
     */
    @Query("SELECT r FROM Reporte r WHERE r.tiempoGeneracionMs > :tiempoMaximo")
    List<Reporte> findReportesLentos(@Param("tiempoMaximo") Long tiempoMaximo);
}
