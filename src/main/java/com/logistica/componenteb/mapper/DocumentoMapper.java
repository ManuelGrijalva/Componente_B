package com.logistica.componenteb.mapper;

import com.logistica.componenteb.dto.DocumentoCreateDTO;
import com.logistica.componenteb.dto.DocumentoResponseDTO;
import com.logistica.componenteb.dto.ReporteResponseDTO;
import com.logistica.componenteb.entity.Documento;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre entidades Documento y DTOs
 */
@Component
public class DocumentoMapper {

    private final ReporteMapper reporteMapper;

    public DocumentoMapper(ReporteMapper reporteMapper) {
        this.reporteMapper = reporteMapper;
    }

    /**
     * Convierte DTO de creación a entidad
     */
    public Documento toEntity(DocumentoCreateDTO dto) {
        if (dto == null) {
            return null;
        }

        return Documento.builder()
                .titulo(dto.getTitulo())
                .tipoDocumento(dto.getTipoDocumento())
                .contenido(dto.getContenido())
                .autor(dto.getAutor())
                .emailAutor(dto.getEmailAutor())
                .proyectoAsociado(dto.getProyectoAsociado())
                .estado(dto.getEstado() != null ? dto.getEstado() : Documento.EstadoDocumento.BORRADOR)
                .prioridad(dto.getPrioridad() != null ? dto.getPrioridad() : Documento.PrioridadDocumento.MEDIA)
                .version(dto.getVersion() != null ? dto.getVersion() : "1.0")
                .rutaArchivo(dto.getRutaArchivo())
                .tamañoArchivo(dto.getTamañoArchivo())
                .tipoMime(dto.getTipoMime())
                .observaciones(dto.getObservaciones())
                .etiquetas(dto.getEtiquetas())
                .build();
    }

    /**
     * Convierte entidad a DTO de respuesta
     */
    public DocumentoResponseDTO toResponseDTO(Documento entity) {
        if (entity == null) {
            return null;
        }

        DocumentoResponseDTO dto = new DocumentoResponseDTO();
        dto.setId(entity.getId());
        dto.setTitulo(entity.getTitulo());
        dto.setTipoDocumento(entity.getTipoDocumento());
        dto.setContenido(entity.getContenido());
        dto.setAutor(entity.getAutor());
        dto.setEmailAutor(entity.getEmailAutor());
        dto.setProyectoAsociado(entity.getProyectoAsociado());
        dto.setProyectoNombre(entity.getProyectoNombre());
        dto.setProyectoCodigo(entity.getProyectoCodigo());
        dto.setEstado(entity.getEstado());
        dto.setPrioridad(entity.getPrioridad());
        dto.setVersion(entity.getVersion());
        dto.setRutaArchivo(entity.getRutaArchivo());
        dto.setTamañoArchivo(entity.getTamañoArchivo());
        dto.setTipoMime(entity.getTipoMime());
        dto.setObservaciones(entity.getObservaciones());
        dto.setEtiquetas(entity.getEtiquetas());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setFechaActualizacion(entity.getFechaActualizacion());
        dto.setFechaAprobacion(entity.getFechaAprobacion());
        dto.setAprobadoPor(entity.getAprobadoPor());

        // Campos calculados
        dto.setEstaActivo(entity.estaActivo());

        // Reportes si están cargados
        if (entity.getReportes() != null) {
            List<ReporteResponseDTO> reportesDTO = entity.getReportes().stream()
                    .map(reporteMapper::toResponseDTO)
                    .collect(Collectors.toList());
            dto.setReportes(reportesDTO);
            dto.setTotalReportes(reportesDTO.size());
        }

        return dto;
    }

    /**
     * Convierte entidad a DTO de respuesta sin reportes (para listas)
     */
    public DocumentoResponseDTO toResponseDTOSinReportes(Documento entity) {
        if (entity == null) {
            return null;
        }

        DocumentoResponseDTO dto = toResponseDTO(entity);
        dto.setReportes(null); // No incluir reportes en listas
        return dto;
    }

    /**
     * Actualiza entidad existente con datos del DTO
     */
    public void updateEntity(Documento entity, DocumentoCreateDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setTitulo(dto.getTitulo());
        entity.setTipoDocumento(dto.getTipoDocumento());
        entity.setContenido(dto.getContenido());
        entity.setAutor(dto.getAutor());
        entity.setEmailAutor(dto.getEmailAutor());
        entity.setProyectoAsociado(dto.getProyectoAsociado());

        if (dto.getEstado() != null) {
            entity.setEstado(dto.getEstado());
        }
        if (dto.getPrioridad() != null) {
            entity.setPrioridad(dto.getPrioridad());
        }

        if (dto.getVersion() != null) {
            entity.setVersion(dto.getVersion());
        }
        entity.setRutaArchivo(dto.getRutaArchivo());
        entity.setTamañoArchivo(dto.getTamañoArchivo());
        entity.setTipoMime(dto.getTipoMime());
        entity.setObservaciones(dto.getObservaciones());
        entity.setEtiquetas(dto.getEtiquetas());
    }

    /**
     * Convierte lista de entidades a lista de DTOs
     */
    public List<DocumentoResponseDTO> toResponseDTOList(List<Documento> entities) {
        if (entities == null) {
            return null;
        }

        return entities.stream()
                .map(this::toResponseDTOSinReportes)
                .collect(Collectors.toList());
    }
}
