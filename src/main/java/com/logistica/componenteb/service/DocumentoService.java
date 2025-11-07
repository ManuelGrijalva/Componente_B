package com.logistica.componenteb.service;

import com.logistica.componenteb.client.ComponenteAClient;
import com.logistica.componenteb.client.ProyectoComponenteADTO;
import com.logistica.componenteb.dto.DocumentoCreateDTO;
import com.logistica.componenteb.dto.DocumentoResponseDTO;
import com.logistica.componenteb.entity.Documento;
import com.logistica.componenteb.entity.Documento.TipoDocumento;
import com.logistica.componenteb.entity.Documento.EstadoDocumento;
import com.logistica.componenteb.entity.Documento.PrioridadDocumento;
import com.logistica.componenteb.mapper.DocumentoMapper;
import com.logistica.componenteb.repository.DocumentoRepository;
import com.logistica.componentec.exception.RecursoNoEncontradoException;
import com.logistica.componentec.exception.SolicitudInvalidaException;
import com.logistica.componentec.validation.ValidacionUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servicio para gestión de documentos empresariales
 */
@Service
@Transactional
public class DocumentoService {

    private final DocumentoRepository documentoRepository;
    private final DocumentoMapper documentoMapper;
    private final ComponenteAClient componenteAClient;

    public DocumentoService(DocumentoRepository documentoRepository,
                           DocumentoMapper documentoMapper,
                           ComponenteAClient componenteAClient) {
        this.documentoRepository = documentoRepository;
        this.documentoMapper = documentoMapper;
        this.componenteAClient = componenteAClient;
    }

    /**
     * Crear nuevo documento
     */
    public DocumentoResponseDTO crearDocumento(DocumentoCreateDTO dto) {
        // Validaciones
        validarDatosDocumento(dto);

        // Validar que el proyecto existe en Componente A
        validarProyectoAsociado(dto.getProyectoAsociado()).block();

        Documento documento = documentoMapper.toEntity(dto);

        // Obtener información del proyecto del Componente A
        actualizarInformacionProyecto(documento).block();

        documento = documentoRepository.save(documento);

        // Notificar al Componente A sobre la creación del documento
        componenteAClient.notificarDocumentoCreado(
            documento.getProyectoAsociado(),
            documento.getId(),
            documento.getTipoDocumento().name()
        ).subscribe();

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Obtener documento por ID
     */
    @Transactional(readOnly = true)
    public DocumentoResponseDTO obtenerDocumentoPorId(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Actualizar documento
     */
    public DocumentoResponseDTO actualizarDocumento(Long id, DocumentoCreateDTO dto) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");
        validarDatosDocumento(dto);

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        // Si cambió el proyecto asociado, validar el nuevo
        if (!documento.getProyectoAsociado().equals(dto.getProyectoAsociado())) {
            validarProyectoAsociado(dto.getProyectoAsociado()).block();
        }

        documentoMapper.updateEntity(documento, dto);

        // Actualizar información del proyecto si cambió
        if (!documento.getProyectoAsociado().equals(dto.getProyectoAsociado())) {
            documento.setProyectoAsociado(dto.getProyectoAsociado());
            actualizarInformacionProyecto(documento).block();
        }

        documento = documentoRepository.save(documento);

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Eliminar documento
     */
    public void eliminarDocumento(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        documentoRepository.delete(documento);
    }

    /**
     * Listar todos los documentos con paginación
     */
    @Transactional(readOnly = true)
    public Page<DocumentoResponseDTO> listarDocumentos(int pagina, int tamaño, String ordenarPor, String direccion) {
        Sort.Direction dir = "desc".equalsIgnoreCase(direccion) ? Sort.Direction.DESC : Sort.Direction.ASC;
        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by(dir, ordenarPor));

        Page<Documento> documentos = documentoRepository.findAll(pageable);
        return documentos.map(documentoMapper::toResponseDTOSinReportes);
    }

    /**
     * Buscar documentos por múltiples criterios
     */
    @Transactional(readOnly = true)
    public Page<DocumentoResponseDTO> buscarDocumentos(String titulo, TipoDocumento tipoDocumento,
                                                      EstadoDocumento estado, String autor, Long proyectoAsociado,
                                                      int pagina, int tamaño) {
        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by("fechaCreacion").descending());

        Page<Documento> documentos = documentoRepository.findByCriteriosMultiples(
            titulo, tipoDocumento, estado, autor, proyectoAsociado, pageable);

        return documentos.map(documentoMapper::toResponseDTOSinReportes);
    }

    /**
     * Obtener documentos por proyecto
     */
    @Transactional(readOnly = true)
    public Page<DocumentoResponseDTO> obtenerDocumentosPorProyecto(Long proyectoId, int pagina, int tamaño) {
        ValidacionUtils.validarIdObligatorio(proyectoId, "Proyecto");

        Pageable pageable = PageRequest.of(pagina, tamaño, Sort.by("fechaCreacion").descending());
        Page<Documento> documentos = documentoRepository.findByProyectoAsociado(proyectoId, pageable);

        return documentos.map(documentoMapper::toResponseDTOSinReportes);
    }

    /**
     * Obtener documentos activos
     */
    @Transactional(readOnly = true)
    public List<DocumentoResponseDTO> obtenerDocumentosActivos() {
        List<Documento> documentos = documentoRepository.findDocumentosActivos();
        return documentoMapper.toResponseDTOList(documentos);
    }

    /**
     * Obtener documentos pendientes de aprobación
     */
    @Transactional(readOnly = true)
    public List<DocumentoResponseDTO> obtenerDocumentosPendientesAprobacion() {
        List<Documento> documentos = documentoRepository.findDocumentosPendientesAprobacion();
        return documentoMapper.toResponseDTOList(documentos);
    }

    /**
     * Aprobar documento
     */
    public DocumentoResponseDTO aprobarDocumento(Long id, String aprobadoPor) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");
        ValidacionUtils.validarNombreEmpresarialObligatorio(aprobadoPor, "aprobadoPor");

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        documento.aprobar(aprobadoPor);
        documento = documentoRepository.save(documento);

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Rechazar documento
     */
    public DocumentoResponseDTO rechazarDocumento(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        documento.rechazar();
        documento = documentoRepository.save(documento);

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Publicar documento
     */
    public DocumentoResponseDTO publicarDocumento(Long id) {
        ValidacionUtils.validarIdObligatorio(id, "Documento");

        Documento documento = documentoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Documento", id));

        try {
            documento.publicar();
            documento = documentoRepository.save(documento);
        } catch (IllegalStateException e) {
            throw new SolicitudInvalidaException(e.getMessage());
        }

        return documentoMapper.toResponseDTO(documento);
    }

    /**
     * Obtener estadísticas de documentos
     */
    @Transactional(readOnly = true)
    public Map<String, Object> obtenerEstadisticas() {
        Map<String, Object> estadisticas = new HashMap<>();

        // Estadísticas generales
        Object[] stats = documentoRepository.getEstadisticasGenerales();
        if (stats != null && stats.length >= 4) {
            estadisticas.put("totalDocumentos", stats[0]);
            estadisticas.put("documentosPublicados", stats[1]);
            estadisticas.put("documentosEnRevision", stats[2]);
            estadisticas.put("documentosBorrador", stats[3]);
        }

        // Conteo por estado
        List<Object[]> conteoPorEstado = documentoRepository.countDocumentosPorEstado();
        Map<String, Long> estadoMap = new HashMap<>();
        for (Object[] fila : conteoPorEstado) {
            estadoMap.put(fila[0].toString(), (Long) fila[1]);
        }
        estadisticas.put("documentosPorEstado", estadoMap);

        // Conteo por tipo
        List<Object[]> conteoPorTipo = documentoRepository.countDocumentosPorTipo();
        Map<String, Long> tipoMap = new HashMap<>();
        for (Object[] fila : conteoPorTipo) {
            tipoMap.put(fila[0].toString(), (Long) fila[1]);
        }
        estadisticas.put("documentosPorTipo", tipoMap);

        return estadisticas;
    }

    // Métodos privados
    private void validarDatosDocumento(DocumentoCreateDTO dto) {
        if (dto == null) {
            throw new SolicitudInvalidaException("Los datos del documento son obligatorios");
        }

        ValidacionUtils.validarNombreEmpresarialObligatorio(dto.getTitulo(), "titulo");
        ValidacionUtils.validarNombreEmpresarialObligatorio(dto.getAutor(), "autor");
        ValidacionUtils.validarEmailObligatorio(dto.getEmailAutor(), "emailAutor");
        ValidacionUtils.validarIdObligatorio(dto.getProyectoAsociado(), "proyectoAsociado");

        if (dto.getTipoDocumento() == null) {
            throw new SolicitudInvalidaException("El tipo de documento es obligatorio");
        }
    }

    private Mono<Void> validarProyectoAsociado(Long proyectoId) {
        return componenteAClient.validarExistenciaProyecto(proyectoId)
                .map(existe -> {
                    if (!existe) {
                        throw new RecursoNoEncontradoException("Proyecto", proyectoId);
                    }
                    return null;
                });
    }

    private Mono<Void> actualizarInformacionProyecto(Documento documento) {
        return componenteAClient.obtenerProyecto(documento.getProyectoAsociado())
                .map(proyecto -> {
                    if (proyecto != null) {
                        documento.setProyectoNombre(proyecto.getNombre());
                        documento.setProyectoCodigo(proyecto.getCodigoProyecto());
                    }
                    return null;
                });
    }
}
