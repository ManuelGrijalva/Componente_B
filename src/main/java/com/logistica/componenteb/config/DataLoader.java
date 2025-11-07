package com.logistica.componenteb.config;

import com.logistica.componenteb.entity.Documento;
import com.logistica.componenteb.entity.Reporte;
import com.logistica.componenteb.repository.DocumentoRepository;
import com.logistica.componenteb.repository.ReporteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataLoader implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataLoader.class);

    @Autowired
    private DocumentoRepository documentoRepository;

    @Autowired
    private ReporteRepository reporteRepository;

    @Override
    public void run(String... args) throws Exception {
        logger.info("Iniciando carga de datos de prueba (Componente B)");

        try {
            // Verificar si ya hay datos
            if (documentoRepository.count() == 0) {
                cargarDocumentos();
                logger.info("Documentos cargados correctamente");
            } else {
                logger.info("Los documentos ya existen, omitiendo carga");
            }

            if (reporteRepository.count() == 0) {
                cargarReportes();
                logger.info("Reportes cargados correctamente");
            } else {
                logger.info("Los reportes ya existen, omitiendo carga");
            }

            logger.info("Carga de datos completada");

        } catch (Exception e) {
            logger.error("Error cargando datos: {}", e.getMessage(), e);
        }
    }

    private void cargarDocumentos() {
        // Documento 1
        Documento doc1 = new Documento();
        doc1.setTitulo("Manual de Usuario - Sistema ERP");
        doc1.setTipoDocumento(Documento.TipoDocumento.MANUAL);
        doc1.setContenido("Manual completo del usuario para el nuevo sistema ERP empresarial. Incluye guías paso a paso para todas las funcionalidades principales, desde la gestión de proyectos hasta la generación de reportes avanzados.");
        doc1.setAutor("María López Rodríguez");
        doc1.setEmailAutor("maria.lopez@empresa.com");
        doc1.setProyectoAsociado(1L); // ERP Project
        doc1.setEstado(Documento.EstadoDocumento.APROBADO);
        doc1.setPrioridad(Documento.PrioridadDocumento.ALTA);
        doc1.setVersion("v2.1");
        doc1.setEtiquetas("erp,manual,usuario,documentacion,guia");
        doc1.setObservaciones("Revisado por el equipo de QA y aprobado por dirección");
        documentoRepository.save(doc1);

        // Documento 2
        Documento doc2 = new Documento();
        doc2.setTitulo("Especificación Técnica - Módulo de Recursos");
        doc2.setTipoDocumento(Documento.TipoDocumento.ESPECIFICACION);
        doc2.setContenido("Documento técnico detallado que especifica los requerimientos funcionales y no funcionales del módulo de gestión de recursos. Incluye diagramas de arquitectura, casos de uso, y especificaciones de APIs REST.");
        doc2.setAutor("Carlos Mendoza Silva");
        doc2.setEmailAutor("carlos.mendoza@empresa.com");
        doc2.setProyectoAsociado(1L); // ERP Project
        doc2.setEstado(Documento.EstadoDocumento.REVISION);
        doc2.setPrioridad(Documento.PrioridadDocumento.CRITICA);
        doc2.setVersion("v1.3");
        doc2.setEtiquetas("especificacion,tecnica,recursos,api,arquitectura");
        doc2.setObservaciones("Pendiente revisión del arquitecto de software");
        documentoRepository.save(doc2);

        // Documento 3
        Documento doc3 = new Documento();
        doc3.setTitulo("Procedimientos de Seguridad Informática");
        doc3.setTipoDocumento(Documento.TipoDocumento.PROCEDIMIENTO);
        doc3.setContenido("Conjunto de procedimientos y políticas de seguridad informática para la organización. Incluye protocolos de acceso, políticas de contraseñas, procedimientos de backup y recuperación ante desastres.");
        doc3.setAutor("Ana García Martínez");
        doc3.setEmailAutor("ana.garcia@empresa.com");
        doc3.setProyectoAsociado(2L); // Logistics Project
        doc3.setEstado(Documento.EstadoDocumento.PUBLICADO);
        doc3.setPrioridad(Documento.PrioridadDocumento.CRITICA);
        doc3.setVersion("v3.0");
        doc3.setEtiquetas("seguridad,procedimientos,iso27001,backup,politicas");
        doc3.setObservaciones("Actualizado según nuevas normativas internacionales");
        documentoRepository.save(doc3);

        // Documento 4
        Documento doc4 = new Documento();
        doc4.setTitulo("Informe de Avance - Q1 2024");
        doc4.setTipoDocumento(Documento.TipoDocumento.INFORME);
        doc4.setContenido("Reporte trimestral del primer quarter del 2024. Incluye métricas de rendimiento, indicadores clave de desempeño (KPIs), análisis financiero y recomendaciones para el siguiente trimestre.");
        doc4.setAutor("Jorge Ramírez Cruz");
        doc4.setEmailAutor("jorge.ramirez@empresa.com");
        doc4.setProyectoAsociado(3L); // Portal Project
        doc4.setEstado(Documento.EstadoDocumento.APROBADO);
        doc4.setPrioridad(Documento.PrioridadDocumento.MEDIA);
        doc4.setVersion("v1.0");
        doc4.setEtiquetas("informe,trimestral,q1,2024,kpi,metricas");
        doc4.setObservaciones("Presentado al comité ejecutivo");
        documentoRepository.save(doc4);

        logger.info("4 documentos de prueba insertados");
    }

    private void cargarReportes() {
        // Obtener documentos para asociar reportes
        Documento doc1 = documentoRepository.findByTitulo("Manual de Usuario - Sistema ERP");
        Documento doc2 = documentoRepository.findByTitulo("Especificación Técnica - Módulo de Recursos");
        Documento doc3 = documentoRepository.findByTitulo("Procedimientos de Seguridad Informática");
        Documento doc4 = documentoRepository.findByTitulo("Informe de Avance - Q1 2024");

        if (doc1 != null) {
            Reporte reporte1 = new Reporte();
            reporte1.setTitulo("Reporte de Progreso - Proyecto ERP Q4 2024");
            reporte1.setTipoReporte(Reporte.TipoReporte.PROGRESO_PROYECTO);
            reporte1.setDescripcion("Reporte detallado del progreso del proyecto ERP durante el cuarto trimestre. Incluye porcentaje de completitud, hitos alcanzados, recursos utilizados y proyecciones para finalización.");
            reporte1.setDocumento(doc1);
            reporte1.setGeneradoPor("María López Rodríguez");
            reporte1.setEmailGenerador("maria.lopez@empresa.com");
            reporte1.setEstado(Reporte.EstadoReporte.COMPLETADO);
            reporte1.setFormato(Reporte.FormatoReporte.PDF);
            reporte1.setTotalRegistros(1250);
            reporte1.setRegistrosProcesados(1250);
            reporte1.setProgreso(new BigDecimal("100.0"));
            reporte1.setParametros("{\"proyecto_id\":1,\"trimestre\":\"Q4\",\"año\":2024,\"incluir_graficos\":true}");
            reporte1.setObservaciones("Reporte mensual generado automáticamente");
            reporteRepository.save(reporte1);
        }

        if (doc2 != null) {
            Reporte reporte2 = new Reporte();
            reporte2.setTitulo("Análisis de Utilización de Recursos - Todos los Proyectos");
            reporte2.setTipoReporte(Reporte.TipoReporte.RECURSOS_UTILIZACION);
            reporte2.setDescripcion("Análisis completo de la utilización de recursos humanos, tecnológicos y materiales a través de todos los proyectos activos. Identifica cuellos de botella y oportunidades de optimización.");
            reporte2.setDocumento(doc2);
            reporte2.setGeneradoPor("Carlos Mendoza Silva");
            reporte2.setEmailGenerador("carlos.mendoza@empresa.com");
            reporte2.setEstado(Reporte.EstadoReporte.GENERANDO);
            reporte2.setFormato(Reporte.FormatoReporte.EXCEL);
            reporte2.setTotalRegistros(2800);
            reporte2.setRegistrosProcesados(2100);
            reporte2.setProgreso(new BigDecimal("75.0"));
            reporte2.setParametros("{\"incluir_costos\":true,\"desglose_por_tipo\":true,\"periodo\":\"ultimo_semestre\"}");
            reporte2.setObservaciones("Generación en proceso, 75% completado");
            reporteRepository.save(reporte2);
        }

        if (doc4 != null) {
            Reporte reporte3 = new Reporte();
            reporte3.setTitulo("Reporte Financiero Consolidado - 2024");
            reporte3.setTipoReporte(Reporte.TipoReporte.FINANCIERO);
            reporte3.setDescripcion("Estado financiero consolidado de todos los proyectos empresariales del año 2024. Incluye gastos, ingresos, ROI por proyecto y análisis de desviaciones presupuestarias.");
            reporte3.setDocumento(doc4);
            reporte3.setGeneradoPor("Jorge Ramírez Cruz");
            reporte3.setEmailGenerador("jorge.ramirez@empresa.com");
            reporte3.setEstado(Reporte.EstadoReporte.COMPLETADO);
            reporte3.setFormato(Reporte.FormatoReporte.PDF);
            reporte3.setTotalRegistros(5600);
            reporte3.setRegistrosProcesados(5600);
            reporte3.setProgreso(new BigDecimal("100.0"));
            reporte3.setParametros("{\"año\":2024,\"incluir_proyecciones\":true,\"moneda\":\"USD\",\"consolidado\":true}");
            reporte3.setObservaciones("Aprobado por el CFO para presentación al board");
            reporteRepository.save(reporte3);
        }

        if (doc1 != null) {
            Reporte reporte4 = new Reporte();
            reporte4.setTitulo("Estadísticas Generales del Sistema - Noviembre 2024");
            reporte4.setTipoReporte(Reporte.TipoReporte.ESTADISTICAS_GENERALES);
            reporte4.setDescripcion("Compendio de estadísticas generales del sistema empresarial incluyendo número de proyectos, recursos activos, documentos generados y métricas de rendimiento del sistema.");
            reporte4.setDocumento(doc1);
            reporte4.setGeneradoPor("Ana García Martínez");
            reporte4.setEmailGenerador("ana.garcia@empresa.com");
            reporte4.setEstado(Reporte.EstadoReporte.COMPLETADO);
            reporte4.setFormato(Reporte.FormatoReporte.HTML);
            reporte4.setTotalRegistros(890);
            reporte4.setRegistrosProcesados(890);
            reporte4.setProgreso(new BigDecimal("100.0"));
            reporte4.setParametros("{\"mes\":\"noviembre\",\"año\":2024,\"incluir_tendencias\":true,\"formato_web\":true}");
            reporte4.setObservaciones("Publicado en el portal interno de la empresa");
            reporteRepository.save(reporte4);
        }

        logger.info("4 reportes de prueba insertados");
    }
}
