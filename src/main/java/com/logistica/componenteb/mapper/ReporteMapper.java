package com.logistica.componenteb.mapper;

import com.logistica.componenteb.dto.ReporteCreateDTO;
import com.logistica.componenteb.dto.ReporteResponseDTO;
import com.logistica.componenteb.entity.Reporte;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Mapper para convertir entre entidades Reporte y DTOs
 */
@Component
public class ReporteMapper {

    /**
     * Convierte DTO de creación a entidad (sin documento, se asigna en el servicio)
     */
    public Reporte toEntity(ReporteCreateDTO dto) {
        if (dto == null) {
            return null;
        }

        return Reporte.builder()
                .titulo(dto.getTitulo())
                .tipoReporte(dto.getTipoReporte())
                .descripcion(dto.getDescripcion())
                .datosJson(dto.getDatosJson())
                .metricasCalculadas(dto.getMetricasCalculadas())
                .generadoPor(dto.getGeneradoPor())
                .emailGenerador(dto.getEmailGenerador())
                .estado(dto.getEstado() != null ? dto.getEstado() : Reporte.EstadoReporte.PENDIENTE)
                .formato(dto.getFormato() != null ? dto.getFormato() : Reporte.FormatoReporte.JSON)
                .rutaArchivo(dto.getRutaArchivo())
                .tamañoArchivo(dto.getTamañoArchivo())
                .totalRegistros(dto.getTotalRegistros())
                .observaciones(dto.getObservaciones())
                .parametros(dto.getParametros())
                .build();
    }

    /**
     * Convierte entidad a DTO de respuesta
     */
    public ReporteResponseDTO toResponseDTO(Reporte entity) {
        if (entity == null) {
            return null;
        }

        ReporteResponseDTO dto = new ReporteResponseDTO();
        dto.setId(entity.getId());
        dto.setTitulo(entity.getTitulo());
        dto.setTipoReporte(entity.getTipoReporte());
        dto.setDescripcion(entity.getDescripcion());
        dto.setDatosJson(entity.getDatosJson());
        dto.setMetricasCalculadas(entity.getMetricasCalculadas());
        dto.setGeneradoPor(entity.getGeneradoPor());
        dto.setEmailGenerador(entity.getEmailGenerador());
        dto.setEstado(entity.getEstado());
        dto.setFormato(entity.getFormato());
        dto.setRutaArchivo(entity.getRutaArchivo());
        dto.setTamañoArchivo(entity.getTamañoArchivo());
        dto.setProgreso(entity.getProgreso());
        dto.setTiempoGeneracionMs(entity.getTiempoGeneracionMs());
        dto.setTotalRegistros(entity.getTotalRegistros());
        dto.setRegistrosProcesados(entity.getRegistrosProcesados());
        dto.setMensajeError(entity.getMensajeError());
        dto.setObservaciones(entity.getObservaciones());
        dto.setParametros(entity.getParametros());
        dto.setFechaCreacion(entity.getFechaCreacion());
        dto.setFechaActualizacion(entity.getFechaActualizacion());
        dto.setFechaInicioGeneracion(entity.getFechaInicioGeneracion());
        dto.setFechaFinGeneracion(entity.getFechaFinGeneracion());

        // Información del documento
        if (entity.getDocumento() != null) {
            dto.setDocumentoId(entity.getDocumento().getId());
            dto.setDocumentoTitulo(entity.getDocumento().getTitulo());
        }

        // Campos calculados
        dto.setEstaEnProceso(entity.estaEnProceso());
        dto.setEstaCompletado(entity.estaCompletado());
        dto.setPorcentajeProgreso(entity.calcularPorcentajeProgreso());

        return dto;
    }

    /**
     * Actualiza entidad existente con datos del DTO
     */
    public void updateEntity(Reporte entity, ReporteCreateDTO dto) {
        if (entity == null || dto == null) {
            return;
        }

        entity.setTitulo(dto.getTitulo());
        entity.setTipoReporte(dto.getTipoReporte());
        entity.setDescripcion(dto.getDescripcion());
        entity.setDatosJson(dto.getDatosJson());
        entity.setMetricasCalculadas(dto.getMetricasCalculadas());
        entity.setGeneradoPor(dto.getGeneradoPor());
        entity.setEmailGenerador(dto.getEmailGenerador());

        if (dto.getEstado() != null) {
            entity.setEstado(dto.getEstado());
        }
        if (dto.getFormato() != null) {
            entity.setFormato(dto.getFormato());
        }

        entity.setRutaArchivo(dto.getRutaArchivo());
        entity.setTamañoArchivo(dto.getTamañoArchivo());
        entity.setTotalRegistros(dto.getTotalRegistros());
        entity.setObservaciones(dto.getObservaciones());
        entity.setParametros(dto.getParametros());
    }

    /**
     * Convierte lista de entidades a lista de DTOs
     */
    public List<ReporteResponseDTO> toResponseDTOList(List<Reporte> entities) {
        if (entities == null) {
            return null;
        }

        return entities.stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}
