package com.logistica.componenteb.dto;

import com.logistica.componenteb.entity.Documento.TipoDocumento;
import com.logistica.componenteb.entity.Documento.EstadoDocumento;
import com.logistica.componenteb.entity.Documento.PrioridadDocumento;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO para respuestas de documentos
 */
public class DocumentoResponseDTO {

    private Long id;
    private String titulo;
    private TipoDocumento tipoDocumento;
    private String contenido;
    private String autor;
    private String emailAutor;
    private Long proyectoAsociado;
    private String proyectoNombre;
    private String proyectoCodigo;
    private EstadoDocumento estado;
    private PrioridadDocumento prioridad;
    private String version;
    private String rutaArchivo;
    private Long tamañoArchivo;
    private String tipoMime;
    private String observaciones;
    private String etiquetas;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private LocalDateTime fechaAprobacion;
    private String aprobadoPor;

    // Campos calculados
    private Boolean estaActivo;
    private Integer totalReportes;
    private List<ReporteResponseDTO> reportes;

    // Constructores
    public DocumentoResponseDTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getContenido() { return contenido; }
    public void setContenido(String contenido) { this.contenido = contenido; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getEmailAutor() { return emailAutor; }
    public void setEmailAutor(String emailAutor) { this.emailAutor = emailAutor; }

    public Long getProyectoAsociado() { return proyectoAsociado; }
    public void setProyectoAsociado(Long proyectoAsociado) { this.proyectoAsociado = proyectoAsociado; }

    public String getProyectoNombre() { return proyectoNombre; }
    public void setProyectoNombre(String proyectoNombre) { this.proyectoNombre = proyectoNombre; }

    public String getProyectoCodigo() { return proyectoCodigo; }
    public void setProyectoCodigo(String proyectoCodigo) { this.proyectoCodigo = proyectoCodigo; }

    public EstadoDocumento getEstado() { return estado; }
    public void setEstado(EstadoDocumento estado) { this.estado = estado; }

    public PrioridadDocumento getPrioridad() { return prioridad; }
    public void setPrioridad(PrioridadDocumento prioridad) { this.prioridad = prioridad; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    public Long getTamañoArchivo() { return tamañoArchivo; }
    public void setTamañoArchivo(Long tamañoArchivo) { this.tamañoArchivo = tamañoArchivo; }

    public String getTipoMime() { return tipoMime; }
    public void setTipoMime(String tipoMime) { this.tipoMime = tipoMime; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getEtiquetas() { return etiquetas; }
    public void setEtiquetas(String etiquetas) { this.etiquetas = etiquetas; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public LocalDateTime getFechaAprobacion() { return fechaAprobacion; }
    public void setFechaAprobacion(LocalDateTime fechaAprobacion) { this.fechaAprobacion = fechaAprobacion; }

    public String getAprobadoPor() { return aprobadoPor; }
    public void setAprobadoPor(String aprobadoPor) { this.aprobadoPor = aprobadoPor; }

    public Boolean getEstaActivo() { return estaActivo; }
    public void setEstaActivo(Boolean estaActivo) { this.estaActivo = estaActivo; }

    public Integer getTotalReportes() { return totalReportes; }
    public void setTotalReportes(Integer totalReportes) { this.totalReportes = totalReportes; }

    public List<ReporteResponseDTO> getReportes() { return reportes; }
    public void setReportes(List<ReporteResponseDTO> reportes) { this.reportes = reportes; }
}
