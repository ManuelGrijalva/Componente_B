package com.logistica.componenteb.service;

import com.logistica.componenteb.dto.ReporteCreateDTO;
import com.logistica.componenteb.dto.ReporteResponseDTO;
import com.logistica.componenteb.entity.Documento;
import com.logistica.componenteb.entity.Reporte;
import com.logistica.componenteb.entity.Reporte.TipoReporte;
import com.logistica.componenteb.entity.Reporte.EstadoReporte;
import com.logistica.componenteb.entity.Reporte.FormatoReporte;
import com.logistica.componenteb.mapper.ReporteMapper;
import com.logistica.componenteb.repository.DocumentoRepository;
import com.logistica.componenteb.repository.ReporteRepository;
import com.logistica.componentec.exception.RecursoNoEncontradoException;
import com.logistica.componentec.exception.SolicitudInvalidaException;
import com.logistica.componentec.validation.ValidacionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio para gestión de reportes empresariales
 */
@Service
@Transactional
public class ReporteService {

    private final ReporteRepository reporteRepository;
    private final DocumentoRepository documentoRepository;
    private final ReporteMapper reporteMapper;

    public ReporteService(ReporteRepository reporteRepository,
                         DocumentoRepository documentoRepository,
                         ReporteMapper reporteMapper) {
        this.reporteRepository = reporteRepository;
        this.documentoRepository = documentoRepository;
        this.reporteMapper = reporteMapper;
    }

    /**
     * Crear nuevo reporte
     */
    public ReporteResponseDTO crearReporte(ReporteCreateDTO dto) {
        validarDatosReporte(dto);

        // Verificar que el documento existe
        Documento documento = documentoRepository.findById(dto.getDocumentoId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", dto.getDocumentoId()));

        Reporte reporte = reporteMapper.toEntity(dto);
        reporte.setDocumento(documento);

        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Obtener reporte por ID
     */
    @Transactional(readOnly = true)
    public ReporteResponseDTO obtenerReportePorId(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Actualizar reporte
     */
    public ReporteResponseDTO actualizarReporte(Long id, ReporteCreateDTO dto) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");
        validarDatosReporte(dto);

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        // Si cambió el documento, validar el nuevo
        if (!reporte.getDocumento().getId().equals(dto.getDocumentoId())) {
            Documento nuevoDocumento = documentoRepository.findById(dto.getDocumentoId())
                    .orElseThrow(() -> new RecursoNoEncontradoException("Documento", dto.getDocumentoId()));
            reporte.setDocumento(nuevoDocumento);
        }

        reporteMapper.updateEntity(reporte, dto);
        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Eliminar reporte
     */
    public void eliminarReporte(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        reporteRepository.delete(reporte);
    }

    /**
     * Listar todos los reportes con paginación
     */
    @Transactional(readOnly = true)
    public Page<ReporteResponseDTO> listarReportes(int pagina, int tamaño, String ordenarPor, String direccion) {
        Sort.Direction dir = "desc".equalsIgnoreCase(direccion) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by(dir, ordenarPor));

        Page<Reporte> reportes = reporteRepository.findAll(pageable);
        return reportes.map(reporteMapper::toResponseDTO);
    }

    /**
     * Obtener reportes por documento
     */
    @Transactional(readOnly = true)
    public Page<ReporteResponseDTO> obtenerReportesPorDocumento(Long documentoId, int pagina, int tamaño) {
        ValidacionUtils.validarIdObligatorio(documentoId, "Documento");

        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by("fechaCreacion").descending());
        Page<Reporte> reportes = reporteRepository.findByDocumentoId(documentoId, pageable);

        return reportes.map(reporteMapper::toResponseDTO);
    }

    /**
     * Buscar reportes por múltiples criterios
     */
    @Transactional(readOnly = true)
    public Page<ReporteResponseDTO> buscarReportes(String titulo, TipoReporte tipoReporte,
                                                  EstadoReporte estado, String generadoPor, Long documentoId,
                                                  int pagina, int tamaño) {
        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by("fechaCreacion").descending());

        Page<Reporte> reportes = reporteRepository.findByCriteriosMultiples(
            titulo, tipoReporte, estado, generadoPor, documentoId, pageable);

        return reportes.map(reporteMapper::toResponseDTO);
    }

    /**
     * Obtener reportes en proceso
     */
    @Transactional(readOnly = true)
    public List<ReporteResponseDTO> obtenerReportesEnProceso() {
        List<Reporte> reportes = reporteRepository.findReportesEnProceso();
        return reporteMapper.toResponseDTOList(reportes);
    }

    /**
     * Obtener reportes completados
     */
    @Transactional(readOnly = true)
    public List<ReporteResponseDTO> obtenerReportesCompletados() {
        List<Reporte> reportes = reporteRepository.findReportesCompletados();
        return reporteMapper.toResponseDTOList(reportes);
    }

    /**
     * Obtener reportes fallidos
     */
    @Transactional(readOnly = true)
    public List<ReporteResponseDTO> obtenerReportesFallidos() {
        List<Reporte> reportes = reporteRepository.findReportesFallidos();
        return reporteMapper.toResponseDTOList(reportes);
    }

    /**
     * Iniciar generación de reporte
     */
    public ReporteResponseDTO iniciarGeneracion(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        reporte.iniciarGeneracion();
        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Actualizar progreso de reporte
     */
    public ReporteResponseDTO actualizarProgreso(Long id, BigDecimal progreso, Integer registrosProcesados) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");

        if (progreso == null || progreso.compareTo(BigDecimal.ZERO) < 0 || progreso.compareTo(new BigDecimal("100")) > 0) {
            throw new SolicitudInvalidaException("El progreso debe estar entre 0 y 100");
        }

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        reporte.actualizarProgreso(progreso, registrosProcesados);
        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Marcar reporte como fallido
     */
    public ReporteResponseDTO marcarComoFallido(Long id, String mensajeError) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");
        ValidacionUtils.validarTextoNoVacio(mensajeError);

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        reporte.marcarComoFallido(mensajeError);
        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Cancelar reporte
     */
    public ReporteResponseDTO cancelarReporte(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Reporte");

        Reporte reporte = reporteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Reporte", id));

        reporte.cancelar();
        reporte = reporteRepository.save(reporte);

        return reporteMapper.toResponseDTO(reporte);
    }

    /**
     * Obtener estadísticas de reportes
     */
    @Transactional(readOnly = true)
    public Map<String, Object> obtenerEstadisticas() {
        Map<String, Object> estadisticas = new HashMap<>();

        // Estadísticas generales
        Object[] stats = reporteRepository.getEstadisticasGenerales();
        if (stats != null && stats.length >= 5) {
            estadisticas.put("totalReportes", stats[0]);
            estadisticas.put("reportesCompletados", stats[1]);
            estadisticas.put("reportesEnProceso", stats[2]);
            estadisticas.put("reportesFallidos", stats[3]);
            estadisticas.put("tiempoPromedioGeneracion", stats[4]);
        }

        // Conteo por estado
        List<Object[]> conteoPorEstado = reporteRepository.countReportesPorEstado();
        Map<String, Long> estadoMap = new HashMap<>();
        for (Object[] fila : conteoPorEstado) {
            estadoMap.put(fila[0].toString(), (Long) fila[1]);
        }
        estadisticas.put("reportesPorEstado", estadoMap);

        // Conteo por tipo
        List<Object[]> conteoPorTipo = reporteRepository.countReportesPorTipo();
        Map<String, Long> tipoMap = new HashMap<>();
        for (Object[] fila : conteoPorTipo) {
            tipoMap.put(fila[0].toString(), (Long) fila[1]);
        }
        estadisticas.put("reportesPorTipo", tipoMap);

        // Progreso promedio de reportes en proceso
        BigDecimal progresoPromedio = reporteRepository.getProgresoPromedioEnProceso();
        estadisticas.put("progresoPromedioEnProceso", progresoPromedio);

        return estadisticas;
    }

    // Métodos privados
    private void validarDatosReporte(ReporteCreateDTO dto) {
        if (dto == null) {
            throw new SolicitudInvalidaException("Los datos del reporte son obligatorios");
        }

        ValidacionUtils.validarNombreEmpresarialObligatorio(dto.getTitulo(), "titulo");
        ValidacionUtils.validarNombreEmpresarialObligatorio(dto.getGeneradoPor(), "generadoPor");
        ValidacionUtils.validarIdObligatorio(dto.getDocumentoId(), "documentoId");

        if (dto.getTipoReporte() == null) {
            throw new SolicitudInvalidaException("El tipo de reporte es obligatorio");
        }

        if (dto.getEmailGenerador() != null && !dto.getEmailGenerador().trim().isEmpty()) {
            ValidacionUtils.validarEmailObligatorio(dto.getEmailGenerador(), "emailGenerador");
        }
    }
}
