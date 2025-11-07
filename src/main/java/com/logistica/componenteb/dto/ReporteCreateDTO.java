package com.logistica.componenteb.dto;

import com.logistica.componenteb.entity.Reporte.TipoReporte;
import com.logistica.componenteb.entity.Reporte.EstadoReporte;
import com.logistica.componenteb.entity.Reporte.FormatoReporte;
import jakarta.validation.constraints.*;

/**
 * DTO para crear/actualizar reportes
 */
public class ReporteCreateDTO {

    @NotBlank(message = "El título del reporte es obligatorio")
    @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
    private String titulo;

    @NotNull(message = "El tipo de reporte es obligatorio")
    private TipoReporte tipoReporte;

    @Size(max = 1000, message = "La descripción no debe exceder 1000 caracteres")
    private String descripcion;

    @NotNull(message = "El documento es obligatorio")
    private Long documentoId;

    private String datosJson;
    private String metricasCalculadas;

    @NotBlank(message = "El generado por es obligatorio")
    @Size(max = 150, message = "El generado por no debe exceder 150 caracteres")
    private String generadoPor;

    @Email(message = "El email del generador debe tener un formato válido")
    private String emailGenerador;

    private EstadoReporte estado;
    private FormatoReporte formato;

    @Size(max = 255, message = "La ruta del archivo no debe exceder 255 caracteres")
    private String rutaArchivo;

    private Long tamañoArchivo;
    private Integer totalRegistros;

    @Size(max = 1000, message = "Las observaciones no deben exceder 1000 caracteres")
    private String observaciones;

    @Size(max = 500, message = "Los parámetros no deben exceder 500 caracteres")
    private String parametros;

    // Constructores
    public ReporteCreateDTO() {}

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public TipoReporte getTipoReporte() { return tipoReporte; }
    public void setTipoReporte(TipoReporte tipoReporte) { this.tipoReporte = tipoReporte; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Long getDocumentoId() { return documentoId; }
    public void setDocumentoId(Long documentoId) { this.documentoId = documentoId; }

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

    public Integer getTotalRegistros() { return totalRegistros; }
    public void setTotalRegistros(Integer totalRegistros) { this.totalRegistros = totalRegistros; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public String getParametros() { return parametros; }
    public void setParametros(String parametros) { this.parametros = parametros; }
}
