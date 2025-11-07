package com.logistica.componenteb.repository;

import com.logistica.componenteb.entity.Documento;
import com.logistica.componenteb.entity.Documento.TipoDocumento;
import com.logistica.componenteb.entity.Documento.EstadoDocumento;
import com.logistica.componenteb.entity.Documento.PrioridadDocumento;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Repositorio para la entidad Documento
 */
@Repository
public interface DocumentoRepository extends JpaRepository<Documento, Long> {

    /**
     * Busca documentos por proyecto asociado
     */
    List<Documento> findByProyectoAsociado(Long proyectoAsociado);

    /**
     * Busca documentos por proyecto asociado con paginación
     */
    Page<Documento> findByProyectoAsociado(Long proyectoAsociado, Pageable pageable);

    /**
     * Busca documentos por tipo
     */
    List<Documento> findByTipoDocumento(TipoDocumento tipoDocumento);

    /**
     * Busca documentos por estado
     */
    List<Documento> findByEstado(EstadoDocumento estado);

    /**
     * Busca documentos por autor
     */
    List<Documento> findByAutorContainingIgnoreCase(String autor);

    /**
     * Busca documentos por título (búsqueda parcial)
     */
    List<Documento> findByTituloContainingIgnoreCase(String titulo);

    /**
     * Busca documento por título exacto (para DataLoader)
     */
    Documento findByTitulo(String titulo);

    /**
     * Busca documentos activos (no archivados ni eliminados)
     */
    @Query("SELECT d FROM Documento d WHERE d.estado NOT IN ('ARCHIVADO', 'ELIMINADO')")
    List<Documento> findDocumentosActivos();

    /**
     * Busca documentos pendientes de aprobación
     */
    @Query("SELECT d FROM Documento d WHERE d.estado = 'REVISION'")
    List<Documento> findDocumentosPendientesAprobacion();

    /**
     * Busca documentos por rango de fechas de creación
     */
    List<Documento> findByFechaCreacionBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);

    /**
     * Busca documentos por prioridad
     */
    List<Documento> findByPrioridad(PrioridadDocumento prioridad);

    /**
     * Busca documentos por etiquetas
     */
    @Query("SELECT d FROM Documento d WHERE d.etiquetas LIKE %:etiqueta%")
    List<Documento> findByEtiquetasContaining(@Param("etiqueta") String etiqueta);

    /**
     * Conta documentos por estado
     */
    @Query("SELECT d.estado, COUNT(d) FROM Documento d GROUP BY d.estado")
    List<Object[]> countDocumentosPorEstado();

    /**
     * Conta documentos por tipo
     */
    @Query("SELECT d.tipoDocumento, COUNT(d) FROM Documento d GROUP BY d.tipoDocumento")
    List<Object[]> countDocumentosPorTipo();

    /**
     * Conta documentos por proyecto
     */
    @Query("SELECT d.proyectoAsociado, COUNT(d) FROM Documento d GROUP BY d.proyectoAsociado")
    List<Object[]> countDocumentosPorProyecto();

    /**
     * Obtiene estadísticas generales de documentos
     */
    @Query("SELECT " +
           "COUNT(d) as totalDocumentos, " +
           "COUNT(CASE WHEN d.estado = 'PUBLICADO' THEN 1 END) as documentosPublicados, " +
           "COUNT(CASE WHEN d.estado = 'REVISION' THEN 1 END) as documentosEnRevision, " +
           "COUNT(CASE WHEN d.estado = 'BORRADOR' THEN 1 END) as documentosBorrador " +
           "FROM Documento d")
    Object[] getEstadisticasGenerales();

    /**
     * Busca documentos por múltiples criterios
     */
    @Query("SELECT d FROM Documento d WHERE " +
           "(:titulo IS NULL OR LOWER(d.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))) AND " +
           "(:tipoDocumento IS NULL OR d.tipoDocumento = :tipoDocumento) AND " +
           "(:estado IS NULL OR d.estado = :estado) AND " +
           "(:autor IS NULL OR LOWER(d.autor) LIKE LOWER(CONCAT('%', :autor, '%'))) AND " +
           "(:proyectoAsociado IS NULL OR d.proyectoAsociado = :proyectoAsociado)")
    Page<Documento> findByCriteriosMultiples(@Param("titulo") String titulo,
                                            @Param("tipoDocumento") TipoDocumento tipoDocumento,
                                            @Param("estado") EstadoDocumento estado,
                                            @Param("autor") String autor,
                                            @Param("proyectoAsociado") Long proyectoAsociado,
                                            Pageable pageable);

    /**
     * Obtiene documentos creados recientemente
     */
    @Query("SELECT d FROM Documento d ORDER BY d.fechaCreacion DESC")
    List<Documento> findDocumentosRecientes(Pageable pageable);

    /**
     * Obtiene documentos por prioridad alta
     */
    @Query("SELECT d FROM Documento d WHERE d.prioridad IN ('ALTA', 'CRITICA') ORDER BY d.prioridad DESC, d.fechaCreacion DESC")
    List<Documento> findDocumentosAltaPrioridad();

    /**
     * Busca documentos sin proyecto asociado válido
     */
    @Query("SELECT d FROM Documento d WHERE d.proyectoAsociado IS NULL OR d.proyectoNombre IS NULL")
    List<Documento> findDocumentosSinProyecto();
}
