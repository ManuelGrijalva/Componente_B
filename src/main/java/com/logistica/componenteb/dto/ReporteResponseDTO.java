package com.logistica.componenteb.dto;

import com.logistica.componenteb.entity.Reporte.TipoReporte;
import com.logistica.componenteb.entity.Reporte.EstadoReporte;
import com.logistica.componenteb.entity.Reporte.FormatoReporte;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO para respuestas de reportes
 */
public class ReporteResponseDTO {

    private Long id;
    private String titulo;
    private TipoReporte tipoReporte;
    private String descripcion;
    private Long documentoId;
    private String documentoTitulo;
    private String datosJson;
    private String metricasCalculadas;
    private String generadoPor;
    private String emailGenerador;
    private EstadoReporte estado;
    private FormatoReporte formato;
    private String rutaArchivo;
    private Long tamañoArchivo;
    private BigDecimal progreso;
    private Long tiempoGeneracionMs;
    private Integer totalRegistros;
    private Integer registrosProcesados;
    private String mensajeError;
    private String observaciones;
    private String parametros;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private LocalDateTime fechaInicioGeneracion;
    private LocalDateTime fechaFinGeneracion;

    // Campos calculados
    private Boolean estaEnProceso;
    private Boolean estaCompletado;
    private BigDecimal porcentajeProgreso;

    // Constructores
    public ReporteResponseDTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public TipoReporte getTipoReporte() { return tipoReporte; }
    public void setTipoReporte(TipoReporte tipoReporte) { this.tipoReporte = tipoReporte; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getDocumentoId() { return documentoId; }
    public void setDocumentoId(Long documentoId) { this.documentoId = documentoId; }

    public String getDocumentoTitulo() { return documentoTitulo; }
    public void setDocumentoTitulo(String documentoTitulo) { this.documentoTitulo = documentoTitulo; }

    public String getDatosJson() { return datosJson; }
    public void setDatosJson(String datosJson) { this.datosJson = datosJson; }

    public String getMetricasCalculadas() { return metricasCalculadas; }
    public void setMetricasCalculadas(String metricasCalculadas) { this.metricasCalculadas = metricasCalculadas; }

    public String getGeneradoPor() { return generadoPor; }
    public void setGeneradoPor(String generadoPor) { this.generadoPor = generadoPor; }

    public String getEmailGenerador() { return emailGenerador; }
    public void setEmailGenerador(String emailGenerador) { this.emailGenerador = emailGenerador; }

    public EstadoReporte getEstado() { return estado; }
    public void setEstado(EstadoReporte estado) { this.estado = estado; }

    public FormatoReporte getFormato() { return formato; }
    public void setFormato(FormatoReporte formato) { this.formato = formato; }

    public String getRutaArchivo() { return rutaArchivo; }
    public void setRutaArchivo(String rutaArchivo) { this.rutaArchivo = rutaArchivo; }

    public Long getTamañoArchivo() { return tamañoArchivo; }
    public void setTamañoArchivo(Long tamañoArchivo) { this.tamañoArchivo = tamañoArchivo; }

    public BigDecimal getProgreso() { return progreso; }
    public void setProgreso(BigDecimal progreso) { this.progreso = progreso; }

    public Long getTiempoGeneracionMs() { return tiempoGeneracionMs; }
    public void setTiempoGeneracionMs(Long tiempoGeneracionMs) { this.tiempoGeneracionMs = tiempoGeneracionMs; }

    public Integer getTotalRegistros() { return totalRegistros; }
    public void setTotalRegistros(Integer totalRegistros) { this.totalRegistros = totalRegistros; }

    public Integer getRegistrosProcesados() { return registrosProcesados; }
    public void setRegistrosProcesados(Integer registrosProcesados) { this.registrosProcesados = registrosProcesados; }

    public String getMensajeError() { return mensajeError; }
    public void setMensajeError(String mensajeError) { this.mensajeError = mensajeError; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getParametros() { return parametros; }
    public void setParametros(String parametros) { this.parametros = parametros; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public LocalDateTime getFechaInicioGeneracion() { return fechaInicioGeneracion; }
    public void setFechaInicioGeneracion(LocalDateTime fechaInicioGeneracion) { this.fechaInicioGeneracion = fechaInicioGeneracion; }

    public LocalDateTime getFechaFinGeneracion() { return fechaFinGeneracion; }
    public void setFechaFinGeneracion(LocalDateTime fechaFinGeneracion) { this.fechaFinGeneracion = fechaFinGeneracion; }

    public Boolean getEstaEnProceso() { return estaEnProceso; }
    public void setEstaEnProceso(Boolean estaEnProceso) { this.estaEnProceso = estaEnProceso; }

    public Boolean getEstaCompletado() { return estaCompletado; }
    public void setEstaCompletado(Boolean estaCompletado) { this.estaCompletado = estaCompletado; }

    public BigDecimal getPorcentajeProgreso() { return porcentajeProgreso; }
    public void setPorcentajeProgreso(BigDecimal porcentajeProgreso) { this.porcentajeProgreso = porcentajeProgreso; }
}
