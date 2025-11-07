package com.logistica.componenteb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Entidad Documento para el sistema de gestión documental empresarial
 */
@Entity
@Table(name = "documentos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Documento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título del documento es obligatorio")
    @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
    @Column(nullable = false, length = 200)
    private String titulo;

    @NotNull(message = "El tipo de documento es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_documento", nullable = false)
    private TipoDocumento tipoDocumento;

    @Size(max = 5000, message = "El contenido no debe exceder 5000 caracteres")
    @Column(columnDefinition = "TEXT")
    private String contenido;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 150, message = "El autor no debe exceder 150 caracteres")
    @Column(nullable = false, length = 150)
    private String autor;

    @Email(message = "El email del autor debe tener un formato válido")
    @Column(name = "email_autor", length = 150)
    private String emailAutor;

    @NotNull(message = "El proyecto asociado es obligatorio")
    @Column(name = "proyecto_asociado", nullable = false)
    private Long proyectoAsociado;

    @Size(max = 100, message = "El nombre del proyecto no debe exceder 100 caracteres")
    @Column(name = "proyecto_nombre", length = 100)
    private String proyectoNombre;

    @Size(max = 20, message = "El código del proyecto no debe exceder 20 caracteres")
    @Column(name = "proyecto_codigo", length = 20)
    private String proyectoCodigo;

    @NotNull(message = "El estado del documento es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoDocumento estado = EstadoDocumento.BORRADOR;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PrioridadDocumento prioridad = PrioridadDocumento.MEDIA;

    @Size(max = 100, message = "La versión no debe exceder 100 caracteres")
    @Column(length = 100)
    private String version = "1.0";

    @Size(max = 255, message = "La ruta del archivo no debe exceder 255 caracteres")
    @Column(name = "ruta_archivo", length = 255)
    private String rutaArchivo;

    @Column(name = "tamaño_archivo")
    private Long tamañoArchivo;

    @Size(max = 50, message = "El tipo MIME no debe exceder 50 caracteres")
    @Column(name = "tipo_mime", length = 50)
    private String tipoMime;

    @Size(max = 1000, message = "Las observaciones no deben exceder 1000 caracteres")
    @Column(length = 1000)
    private String observaciones;

    @Size(max = 500, message = "Las etiquetas no deben exceder 500 caracteres")
    @Column(length = 500)
    private String etiquetas;

    @OneToMany(mappedBy = "documento", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Reporte> reportes;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "fecha_aprobacion")
    private LocalDateTime fechaAprobacion;

    @Size(max = 150, message = "El aprobador no debe exceder 150 caracteres")
    @Column(name = "aprobado_por", length = 150)
    private String aprobadoPor;

    // Métodos de negocio

    /**
     * Aprueba el documento
     */
    public void aprobar(String aprobadoPor) {
        this.estado = EstadoDocumento.APROBADO;
        this.aprobadoPor = aprobadoPor;
        this.fechaAprobacion = LocalDateTime.now();
    }

    /**
     * Rechaza el documento
     */
    public void rechazar() {
        this.estado = EstadoDocumento.RECHAZADO;
        this.fechaAprobacion = LocalDateTime.now();
    }

    /**
     * Publica el documento
     */
    public void publicar() {
        if (this.estado == EstadoDocumento.APROBADO) {
            this.estado = EstadoDocumento.PUBLICADO;
        } else {
            throw new IllegalStateException("Solo se pueden publicar documentos aprobados");
        }
    }

    /**
     * Archiva el documento
     */
    public void archivar() {
        this.estado = EstadoDocumento.ARCHIVADO;
    }

    /**
     * Verifica si el documento está activo
     */
    public boolean estaActivo() {
        return this.estado != EstadoDocumento.ARCHIVADO && this.estado != EstadoDocumento.ELIMINADO;
    }

    public enum TipoDocumento {
        ESPECIFICACION("Especificación Técnica"),
        MANUAL("Manual de Usuario"),
        PROCEDIMIENTO("Procedimiento Operativo"),
        INFORME("Informe Ejecutivo"),
        CONTRATO("Contrato o Acuerdo"),
        POLITICA("Política Empresarial"),
        GUIA("Guía de Referencia"),
        PRESENTACION("Presentación"),
        OTRO("Otro Tipo");

        private final String descripcion;

        TipoDocumento(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum EstadoDocumento {
        BORRADOR("Borrador"),
        REVISION("En Revisión"),
        APROBADO("Aprobado"),
        RECHAZADO("Rechazado"),
        PUBLICADO("Publicado"),
        ARCHIVADO("Archivado"),
        ELIMINADO("Eliminado");

        private final String descripcion;

        EstadoDocumento(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum PrioridadDocumento {
        BAJA("Baja"),
        MEDIA("Media"),
        ALTA("Alta"),
        CRITICA("Crítica");

        private final String descripcion;

        PrioridadDocumento(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }
}
