-- =========================================
-- COMPONENTE B - MYSQL
-- TABLAS: documentos, reportes
-- =========================================

-- Eliminar tablas existentes si existen
SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS reportes;
DROP TABLE IF EXISTS documentos;
SET FOREIGN_KEY_CHECKS = 1;

-- TABLA: documentos
CREATE TABLE documentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    tipo_documento ENUM('ESPECIFICACION', 'MANUAL', 'PROCEDIMIENTO', 'INFORME', 'CONTRATO', 'POLITICA', 'GUIA', 'PRESENTACION', 'OTRO') DEFAULT 'MANUAL',
    contenido LONGTEXT,
    autor VARCHAR(255) NOT NULL,
    email_autor VARCHAR(100),
    proyecto_asociado BIGINT NOT NULL,
    estado ENUM('BORRADOR', 'REVISION', 'APROBADO', 'RECHAZADO', 'PUBLICADO', 'ARCHIVADO', 'ELIMINADO') DEFAULT 'BORRADOR',
    prioridad ENUM('BAJA', 'MEDIA', 'ALTA', 'CRITICA') DEFAULT 'MEDIA',
    version VARCHAR(20) DEFAULT 'v1.0',
    observaciones TEXT,
    etiquetas VARCHAR(500),
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    fecha_aprobacion TIMESTAMP NULL,
    aprobado_por VARCHAR(255),
    INDEX idx_documento_proyecto (proyecto_asociado),
    INDEX idx_documento_estado (estado),
    INDEX idx_documento_tipo (tipo_documento),
    INDEX idx_documento_prioridad (prioridad),
    INDEX idx_documento_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- TABLA: reportes
CREATE TABLE reportes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(255) NOT NULL,
    tipo_reporte ENUM('PROYECTO_RESUMEN', 'RECURSOS_UTILIZACION', 'FINANCIERO', 'PROGRESO_PROYECTO', 'ESTADISTICAS_GENERALES', 'AUDITORIA', 'PERSONALIZADO') DEFAULT 'PROGRESO_PROYECTO',
    descripcion TEXT,
    documento_id BIGINT NOT NULL,
    generado_por VARCHAR(255) NOT NULL,
    email_generador VARCHAR(100),
    estado ENUM('PENDIENTE', 'GENERANDO', 'COMPLETADO', 'FALLIDO', 'CANCELADO', 'ARCHIVADO') DEFAULT 'PENDIENTE',
    formato ENUM('JSON', 'PDF', 'EXCEL', 'CSV', 'HTML') DEFAULT 'PDF',
    progreso DECIMAL(5,2) DEFAULT 0.00,
    total_registros INTEGER DEFAULT 0,
    registros_procesados INTEGER DEFAULT 0,
    observaciones TEXT,
    parametros TEXT,
    ruta_archivo VARCHAR(500),
    tamaño_archivo BIGINT DEFAULT 0,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    fecha_actualizacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    fecha_inicio_generacion TIMESTAMP NULL,
    fecha_fin_generacion TIMESTAMP NULL,
    FOREIGN KEY (documento_id) REFERENCES documentos(id) ON DELETE CASCADE,
    INDEX idx_reporte_documento (documento_id),
    INDEX idx_reporte_estado (estado),
    INDEX idx_reporte_tipo (tipo_reporte),
    INDEX idx_reporte_generador (generado_por),
    INDEX idx_reporte_fecha_creacion (fecha_creacion)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- DATOS DE PRUEBA
INSERT INTO documentos (titulo, tipo_documento, contenido, autor, email_autor, proyecto_asociado, estado, prioridad, version, etiquetas, observaciones) VALUES
('Manual de Usuario - Sistema ERP', 'MANUAL', 'Manual completo del usuario para el nuevo sistema ERP empresarial. Incluye guías paso a paso para todas las funcionalidades principales, desde la gestión de proyectos hasta la generación de reportes avanzados. El manual está diseñado para usuarios no técnicos y incluye capturas de pantalla detalladas.', 'María López Rodríguez', 'maria.lopez@empresa.com', 1, 'APROBADO', 'ALTA', 'v2.1', 'erp,manual,usuario,documentacion,guia', 'Revisado por el equipo de QA y aprobado por dirección'),

('Especificación Técnica - Módulo de Recursos', 'ESPECIFICACION', 'Documento técnico detallado que especifica los requerimientos funcionales y no funcionales del módulo de gestión de recursos. Incluye diagramas de arquitectura, casos de uso, y especificaciones de APIs REST para la integración con sistemas externos.', 'Carlos Mendoza Silva', 'carlos.mendoza@empresa.com', 1, 'REVISION', 'CRITICA', 'v1.3', 'especificacion,tecnica,recursos,api,arquitectura', 'Pendiente revisión del arquitecto de software'),

('Procedimientos de Seguridad Informática', 'PROCEDIMIENTO', 'Conjunto de procedimientos y políticas de seguridad informática para la organización. Incluye protocolos de acceso, políticas de contraseñas, procedimientos de backup y recuperación ante desastres. Documento crítico para el cumplimiento de normativas ISO 27001.', 'Ana García Martínez', 'ana.garcia@empresa.com', 2, 'PUBLICADO', 'CRITICA', 'v3.0', 'seguridad,procedimientos,iso27001,backup,politicas', 'Actualizado según nuevas normativas internacionales'),

('Informe de Avance - Q1 2024', 'INFORME', 'Reporte trimestral del primer quarter del 2024. Incluye métricas de rendimiento, indicadores clave de desempeño (KPIs), análisis financiero y recomendaciones para el siguiente trimestre. Presenta gráficos y tablas con datos consolidados de todos los proyectos activos.', 'Jorge Ramírez Cruz', 'jorge.ramirez@empresa.com', 3, 'APROBADO', 'MEDIA', 'v1.0', 'informe,trimestral,q1,2024,kpi,metricas', 'Presentado al comité ejecutivo'),

('Guía de Instalación - Sistema IoT', 'GUIA', 'Guía completa de instalación y configuración del sistema de monitoreo IoT. Incluye requisitos de hardware, pasos de instalación del software, configuración de sensores y troubleshooting común. Diseñada para técnicos de campo con experiencia básica en IoT.', 'Patricia Fernández Luna', 'patricia.fernandez@empresa.com', 4, 'BORRADOR', 'ALTA', 'v0.9', 'iot,instalacion,guia,sensores,configuracion', 'En proceso de revisión técnica'),

('Contrato de Servicios - Consultoría AWS', 'CONTRATO', 'Contrato de servicios profesionales para la consultoría especializada en migración a Amazon Web Services. Define alcance del trabajo, entregables, cronograma, términos de pago y cláusulas de confidencialidad. Duración del contrato: 8 meses.', 'María López Rodríguez', 'maria.lopez@empresa.com', 5, 'APROBADO', 'CRITICA', 'v2.0', 'contrato,aws,consultoria,migracion,legal', 'Firmado por ambas partes, vigente hasta diciembre 2024'),

('Política de Trabajo Remoto', 'POLITICA', 'Política corporativa que establece las normas y procedimientos para el trabajo remoto. Define elegibilidad, herramientas tecnológicas requeridas, horarios de disponibilidad, medidas de seguridad y evaluación de productividad. Aplicable a todos los empleados.', 'Ana García Martínez', 'ana.garcia@empresa.com', 3, 'PUBLICADO', 'MEDIA', 'v1.5', 'politica,trabajo,remoto,empleados,normativa', 'Actualizada post-pandemia, vigente 2024'),

('Presentación Ejecutiva - Resultados 2024', 'PRESENTACION', 'Presentación ejecutiva para el board de directores mostrando los resultados y logros del año 2024. Incluye análisis financiero, proyectos completados, ROI obtenido y proyecciones para el 2025. Formato optimizado para presentación en reuniones ejecutivas.', 'Carlos Mendoza Silva', 'carlos.mendoza@empresa.com', 1, 'REVISION', 'ALTA', 'v1.2', 'presentacion,ejecutiva,resultados,2024,board', 'Preparada para reunión de board de diciembre');

INSERT INTO reportes (titulo, tipo_reporte, descripcion, documento_id, generado_por, email_generador, estado, formato, total_registros, parametros, observaciones) VALUES
('Reporte de Progreso - Proyecto ERP Q4 2024', 'PROGRESO_PROYECTO', 'Reporte detallado del progreso del proyecto ERP durante el cuarto trimestre. Incluye porcentaje de completitud, hitos alcanzados, recursos utilizados y proyecciones para finalización.', 1, 'María López Rodríguez', 'maria.lopez@empresa.com', 'COMPLETADO', 'PDF', 1250, '{"proyecto_id":1,"trimestre":"Q4","año":2024,"incluir_graficos":true}', 'Reporte mensual generado automáticamente'),

('Análisis de Utilización de Recursos - Todos los Proyectos', 'RECURSOS_UTILIZACION', 'Análisis completo de la utilización de recursos humanos, tecnológicos y materiales a través de todos los proyectos activos. Identifica cuellos de botella y oportunidades de optimización.', 2, 'Carlos Mendoza Silva', 'carlos.mendoza@empresa.com', 'GENERANDO', 'EXCEL', 2800, '{"incluir_costos":true,"desglose_por_tipo":true,"periodo":"ultimo_semestre"}', 'Generación en proceso, 75% completado'),

('Reporte Financiero Consolidado - 2024', 'FINANCIERO', 'Estado financiero consolidado de todos los proyectos empresariales del año 2024. Incluye gastos, ingresos, ROI por proyecto y análisis de desviaciones presupuestarias.', 4, 'Jorge Ramírez Cruz', 'jorge.ramirez@empresa.com', 'COMPLETADO', 'PDF', 5600, '{"año":2024,"incluir_proyecciones":true,"moneda":"USD","consolidado":true}', 'Aprobado por el CFO para presentación al board'),

('Estadísticas Generales del Sistema - Noviembre 2024', 'ESTADISTICAS_GENERALES', 'Compendio de estadísticas generales del sistema empresarial incluyendo número de proyectos, recursos activos, documentos generados y métricas de rendimiento del sistema.', 1, 'Ana García Martínez', 'ana.garcia@empresa.com', 'COMPLETADO', 'HTML', 890, '{"mes":"noviembre","año":2024,"incluir_tendencias":true,"formato_web":true}', 'Publicado en el portal interno de la empresa'),

('Auditoría de Seguridad - Sistema Completo', 'AUDITORIA', 'Reporte de auditoría integral de seguridad del sistema empresarial. Incluye análisis de vulnerabilidades, cumplimiento de políticas de seguridad y recomendaciones de mejora.', 3, 'Patricia Fernández Luna', 'patricia.fernandez@empresa.com', 'PENDIENTE', 'PDF', 0, '{"tipo_auditoria":"completa","incluir_recomendaciones":true,"nivel_detalle":"alto"}', 'Programado para ejecución la próxima semana'),

('Reporte de Implementación IoT - Fase 1', 'PROYECTO_RESUMEN', 'Resumen ejecutivo de la implementación de la primera fase del sistema IoT. Detalla sensores instalados, conectividad establecida y primeras métricas de monitoreo obtenidas.', 5, 'Jorge Ramírez Cruz', 'jorge.ramirez@empresa.com', 'COMPLETADO', 'PDF', 450, '{"fase":"1","incluir_metricas":true,"sensores_activos":25}', 'Fase 1 completada exitosamente, 100% de sensores operativos'),

('Análisis Personalizado - Productividad por Departamento', 'PERSONALIZADO', 'Análisis customizado de productividad segmentado por departamento empresarial. Utiliza métricas específicas de cada área para generar insights accionables para la gerencia.', 4, 'María López Rodríguez', 'maria.lopez@empresa.com', 'FALLIDO', 'EXCEL', 0, '{"departamentos":["IT","RRHH","Finanzas","Operaciones"],"metricas_custom":true}', 'Falla en la conexión con el sistema de RRHH, reprogramado'),

('Reporte de Migración AWS - Estado Actual', 'PROGRESO_PROYECTO', 'Estado actual de la migración de sistemas a AWS. Incluye servicios migrados, servicios pendientes, costos incurridos y timeline actualizado para completar la migración total.', 6, 'Patricia Fernández Luna', 'patricia.fernandez@empresa.com', 'GENERANDO', 'JSON', 1200, '{"incluir_costos_aws":true,"servicios_migrados":true,"timeline_actualizado":true}', 'Migración 60% completada, dentro del presupuesto planificado');

-- Comentarios para documentación
ALTER TABLE documentos COMMENT = 'Tabla principal de documentos empresariales del sistema';
ALTER TABLE reportes COMMENT = 'Tabla de reportes generados a partir de documentos y datos del sistema';
ALTER TABLE documentos MODIFY COLUMN proyecto_asociado BIGINT NOT NULL COMMENT 'ID del proyecto al que pertenece este documento (referencia externa a PostgreSQL)';
ALTER TABLE reportes MODIFY COLUMN progreso DECIMAL(5,2) DEFAULT 0.00 COMMENT 'Porcentaje de progreso de generación del reporte (0.00 a 100.00)';
ALTER TABLE reportes MODIFY COLUMN parametros TEXT COMMENT 'Parámetros de configuración del reporte en formato JSON';

-- Procedimiento para calcular progreso automáticamente
DELIMITER $$
CREATE PROCEDURE ActualizarProgresoReporte(
    IN reporte_id BIGINT,
    IN registros_procesados_param INTEGER
)
BEGIN
    DECLARE total_registros_actual INTEGER DEFAULT 0;
    DECLARE nuevo_progreso DECIMAL(5,2) DEFAULT 0.00;

    SELECT total_registros INTO total_registros_actual
    FROM reportes WHERE id = reporte_id;

    IF total_registros_actual > 0 THEN
        SET nuevo_progreso = (registros_procesados_param / total_registros_actual) * 100.00;
        IF nuevo_progreso > 100.00 THEN
            SET nuevo_progreso = 100.00;
        END IF;
    END IF;

    UPDATE reportes
    SET registros_procesados = registros_procesados_param,
        progreso = nuevo_progreso,
        fecha_actualizacion = CURRENT_TIMESTAMP
    WHERE id = reporte_id;

    IF nuevo_progreso >= 100.00 THEN
        UPDATE reportes
        SET estado = 'COMPLETADO',
            fecha_fin_generacion = CURRENT_TIMESTAMP
        WHERE id = reporte_id;
    END IF;
END$$
DELIMITER ;

-- Función para obtener estadísticas de documentos por proyecto
DELIMITER $$
CREATE FUNCTION ObtenerEstadisticasDocumentosPorProyecto(proyecto_id_param BIGINT)
RETURNS JSON
READS SQL DATA
DETERMINISTIC
BEGIN
    DECLARE resultado JSON;

    SELECT JSON_OBJECT(
        'proyecto_id', proyecto_id_param,
        'total_documentos', COUNT(*),
        'documentos_aprobados', SUM(CASE WHEN estado = 'APROBADO' THEN 1 ELSE 0 END),
        'documentos_en_revision', SUM(CASE WHEN estado = 'REVISION' THEN 1 ELSE 0 END),
        'documentos_publicados', SUM(CASE WHEN estado = 'PUBLICADO' THEN 1 ELSE 0 END),
        'ultima_actualizacion', MAX(fecha_actualizacion)
    ) INTO resultado
    FROM documentos
    WHERE proyecto_asociado = proyecto_id_param;

    RETURN resultado;
END$$
DELIMITER ;
