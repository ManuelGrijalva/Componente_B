package com.logistica.componenteb.dto;

import com.logistica.componenteb.entity.Documento.TipoDocumento;
import com.logistica.componenteb.entity.Documento.EstadoDocumento;
import com.logistica.componenteb.entity.Documento.PrioridadDocumento;
import jakarta.validation.constraints.*;

/**
 * DTO para crear/actualizar documentos
 */
public class DocumentoCreateDTO {

    @NotBlank(message = "El título del documento es obligatorio")
    @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
    private String titulo;

    @NotNull(message = "El tipo de documento es obligatorio")
    private TipoDocumento tipoDocumento;

    @Size(max = 5000, message = "El contenido no debe exceder 5000 caracteres")
    private String contenido;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 150, message = "El autor no debe exceder 150 caracteres")
    private String autor;

    @Email(message = "El email del autor debe tener un formato válido")
    private String emailAutor;

    @NotNull(message = "El proyecto asociado es obligatorio")
    private Long proyectoAsociado;

    private EstadoDocumento estado;
    private PrioridadDocumento prioridad;

    @Size(max = 100, message = "La versión no debe exceder 100 caracteres")
    private String version;

    @Size(max = 255, message = "La ruta del archivo no debe exceder 255 caracteres")
    private String rutaArchivo;

    private Long tamañoArchivo;

    @Size(max = 50, message = "El tipo MIME no debe exceder 50 caracteres")
    private String tipoMime;

    @Size(max = 1000, message = "Las observaciones no deben exceder 1000 caracteres")
    private String observaciones;

    @Size(max = 500, message = "Las etiquetas no deben exceder 500 caracteres")
    private String etiquetas;

    // Constructores
    public DocumentoCreateDTO() {}

    // Getters y Setters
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
}
