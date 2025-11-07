package com.logistica.componenteb.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidad Reporte para el sistema de gestión documental empresarial
 */
@Entity
@Table(name = "reportes")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Reporte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título del reporte es obligatorio")
    @Size(min = 2, max = 200, message = "El título debe tener entre 2 y 200 caracteres")
    @Column(nullable = false, length = 200)
    private String titulo;

    @NotNull(message = "El tipo de reporte es obligatorio")
    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_reporte", nullable = false)
    private TipoReporte tipoReporte;

    @Size(max = 1000, message = "La descripción no debe exceder 1000 caracteres")
    @Column(length = 1000)
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "documento_id", nullable = false)
    @NotNull(message = "El documento es obligatorio")
    private Documento documento;

    @Column(name = "datos_json", columnDefinition = "TEXT")
    private String datosJson;

    @Column(name = "metricas_calculadas", columnDefinition = "TEXT")
    private String metricasCalculadas;

    @NotBlank(message = "El generado por es obligatorio")
    @Size(max = 150, message = "El generado por no debe exceder 150 caracteres")
    @Column(name = "generado_por", nullable = false, length = 150)
    private String generadoPor;

    @Email(message = "El email del generador debe tener un formato válido")
    @Column(name = "email_generador", length = 150)
    private String emailGenerador;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EstadoReporte estado = EstadoReporte.GENERANDO;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FormatoReporte formato = FormatoReporte.JSON;

    @Size(max = 255, message = "La ruta del archivo no debe exceder 255 caracteres")
    @Column(name = "ruta_archivo", length = 255)
    private String rutaArchivo;

    @Column(name = "tamaño_archivo")
    private Long tamañoArchivo;

    @DecimalMin(value = "0.0", message = "El progreso debe ser mayor o igual a 0")
    @DecimalMax(value = "100.0", message = "El progreso no puede exceder 100")
    @Column(precision = 5, scale = 2)
    private BigDecimal progreso = BigDecimal.ZERO;

    @Column(name = "tiempo_generacion_ms")
    private Long tiempoGeneracionMs;

    @Column(name = "total_registros")
    private Integer totalRegistros;

    @Column(name = "registros_procesados")
    private Integer registrosProcesados;

    @Size(max = 500, message = "El mensaje de error no debe exceder 500 caracteres")
    @Column(name = "mensaje_error", length = 500)
    private String mensajeError;

    @Size(max = 1000, message = "Las observaciones no deben exceder 1000 caracteres")
    @Column(length = 1000)
    private String observaciones;

    @Size(max = 500, message = "Los parámetros no deben exceder 500 caracteres")
    @Column(length = 500)
    private String parametros;

    @CreationTimestamp
    @Column(name = "fecha_creacion", nullable = false, updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "fecha_inicio_generacion")
    private LocalDateTime fechaInicioGeneracion;

    @Column(name = "fecha_fin_generacion")
    private LocalDateTime fechaFinGeneracion;

    // Métodos de negocio

    /**
     * Inicia la generación del reporte
     */
    public void iniciarGeneracion() {
        this.estado = EstadoReporte.GENERANDO;
        this.fechaInicioGeneracion = LocalDateTime.now();
        this.progreso = BigDecimal.ZERO;
        this.registrosProcesados = 0;
    }

    /**
     * Actualiza el progreso del reporte
     */
    public void actualizarProgreso(BigDecimal progreso, Integer registrosProcesados) {
        this.progreso = progreso;
        this.registrosProcesados = registrosProcesados;

        if (progreso.compareTo(new BigDecimal("100")) >= 0) {
            this.completarGeneracion();
        }
    }

    /**
     * Completa la generación del reporte exitosamente
     */
    public void completarGeneracion() {
        this.estado = EstadoReporte.COMPLETADO;
        this.fechaFinGeneracion = LocalDateTime.now();
        this.progreso = new BigDecimal("100");

        if (this.fechaInicioGeneracion != null) {
            this.tiempoGeneracionMs = java.time.Duration.between(
                this.fechaInicioGeneracion, this.fechaFinGeneracion).toMillis();
        }
    }

    /**
     * Marca el reporte como fallido
     */
    public void marcarComoFallido(String mensajeError) {
        this.estado = EstadoReporte.FALLIDO;
        this.mensajeError = mensajeError;
        this.fechaFinGeneracion = LocalDateTime.now();

        if (this.fechaInicioGeneracion != null) {
            this.tiempoGeneracionMs = java.time.Duration.between(
                this.fechaInicioGeneracion, this.fechaFinGeneracion).toMillis();
        }
    }

    /**
     * Cancela la generación del reporte
     */
    public void cancelar() {
        this.estado = EstadoReporte.CANCELADO;
        this.fechaFinGeneracion = LocalDateTime.now();

        if (this.fechaInicioGeneracion != null) {
            this.tiempoGeneracionMs = java.time.Duration.between(
                this.fechaInicioGeneracion, this.fechaFinGeneracion).toMillis();
        }
    }

    /**
     * Verifica si el reporte está en proceso
     */
    public boolean estaEnProceso() {
        return this.estado == EstadoReporte.GENERANDO;
    }

    /**
     * Verifica si el reporte está completado
     */
    public boolean estaCompletado() {
        return this.estado == EstadoReporte.COMPLETADO;
    }

    /**
     * Calcula el porcentaje de progreso
     */
    public BigDecimal calcularPorcentajeProgreso() {
        if (totalRegistros == null || totalRegistros == 0) {
            return progreso != null ? progreso : BigDecimal.ZERO;
        }

        if (registrosProcesados == null) {
            return BigDecimal.ZERO;
        }

        return BigDecimal.valueOf(registrosProcesados)
                .divide(BigDecimal.valueOf(totalRegistros), 4, java.math.RoundingMode.HALF_UP)
                .multiply(new BigDecimal("100"));
    }

    public enum TipoReporte {
        PROYECTO_RESUMEN("Resumen de Proyecto"),
        RECURSOS_UTILIZACION("Utilización de Recursos"),
        FINANCIERO("Reporte Financiero"),
        PROGRESO_PROYECTO("Progreso de Proyecto"),
        ESTADISTICAS_GENERALES("Estadísticas Generales"),
        AUDITORIA("Auditoría de Cambios"),
        PERSONALIZADO("Reporte Personalizado");

        private final String descripcion;

        TipoReporte(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum EstadoReporte {
        PENDIENTE("Pendiente"),
        GENERANDO("Generando"),
        COMPLETADO("Completado"),
        FALLIDO("Fallido"),
        CANCELADO("Cancelado"),
        ARCHIVADO("Archivado");

        private final String descripcion;

        EstadoReporte(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }

    public enum FormatoReporte {
        JSON("JSON"),
        PDF("PDF"),
        EXCEL("Excel"),
        CSV("CSV"),
        HTML("HTML");

        private final String descripcion;

        FormatoReporte(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }
    }
}
