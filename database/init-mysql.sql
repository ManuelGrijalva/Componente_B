-- Script de inicialización para Railway MySQL (Componente B)
-- Crear las tablas si no existen

-- Tabla Documentos
CREATE TABLE IF NOT EXISTS documentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(150) NOT NULL,
    email_autor VARCHAR(150),
    tipo_documento ENUM('ESPECIFICACION', 'MANUAL', 'PROCEDIMIENTO', 'INFORME', 'CONTRATO', 'POLITICA', 'GUIA', 'PRESENTACION', 'OTRO') NOT NULL,
    estado ENUM('BORRADOR', 'REVISION', 'APROBADO', 'RECHAZADO', 'PUBLICADO', 'ARCHIVADO', 'ELIMINADO') NOT NULL,
    prioridad ENUM('BAJA', 'MEDIA', 'ALTA', 'CRITICA') NOT NULL,
    contenido TEXT,
    ruta_archivo VARCHAR(255),
    tamaño_archivo BIGINT,
    tipo_mime VARCHAR(50),
    version VARCHAR(100),
    proyecto_asociado BIGINT NOT NULL,
    proyecto_codigo VARCHAR(20),
    proyecto_nombre VARCHAR(100),
    etiquetas VARCHAR(500),
    observaciones VARCHAR(1000),
    aprobado_por VARCHAR(150),
    fecha_creacion DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion DATETIME(6),
    fecha_aprobacion DATETIME(6),
    INDEX idx_documentos_tipo (tipo_documento),
    INDEX idx_documentos_estado (estado),
    INDEX idx_documentos_proyecto (proyecto_asociado),
    INDEX idx_documentos_autor (autor),
    INDEX idx_documentos_fecha (fecha_creacion)
) ENGINE=InnoDB;

-- Tabla Proveedores
CREATE TABLE IF NOT EXISTS proveedores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    ruc VARCHAR(11) NOT NULL UNIQUE,
    direccion VARCHAR(200),
    telefono VARCHAR(15),
    email VARCHAR(100),
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    INDEX idx_proveedores_ruc (ruc),
    INDEX idx_proveedores_activo (activo)
) ENGINE=InnoDB;

-- Tabla Facturas
CREATE TABLE IF NOT EXISTS facturas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    numero_factura VARCHAR(50) NOT NULL UNIQUE,
    proveedor_id BIGINT NOT NULL,
    monto DECIMAL(10,2) NOT NULL,
    descripcion VARCHAR(500) NOT NULL,
    estado ENUM('PENDIENTE', 'PAGADA', 'VENCIDA', 'CANCELADA') NOT NULL,
    fecha_creacion DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    FOREIGN KEY (proveedor_id) REFERENCES proveedores(id),
    INDEX idx_facturas_numero (numero_factura),
    INDEX idx_facturas_proveedor (proveedor_id),
    INDEX idx_facturas_estado (estado),
    INDEX idx_facturas_fecha (fecha_creacion)
) ENGINE=InnoDB;

-- Tabla Reportes
CREATE TABLE IF NOT EXISTS reportes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descripcion VARCHAR(1000),
    tipo_reporte ENUM('PROYECTO_RESUMEN', 'RECURSOS_UTILIZACION', 'FINANCIERO', 'PROGRESO_PROYECTO', 'ESTADISTICAS_GENERALES', 'AUDITORIA', 'PERSONALIZADO') NOT NULL,
    formato ENUM('JSON', 'PDF', 'EXCEL', 'CSV', 'HTML') NOT NULL,
    estado ENUM('PENDIENTE', 'GENERANDO', 'COMPLETADO', 'FALLIDO', 'CANCELADO', 'ARCHIVADO') NOT NULL,
    generado_por VARCHAR(150) NOT NULL,
    email_generador VARCHAR(150),
    documento_id BIGINT NOT NULL,
    datos_json TEXT,
    metricas_calculadas TEXT,
    parametros VARCHAR(500),
    progreso DECIMAL(5,2),
    total_registros INT,
    registros_procesados INT,
    tiempo_generacion_ms BIGINT,
    ruta_archivo VARCHAR(255),
    tamaño_archivo BIGINT,
    mensaje_error VARCHAR(500),
    observaciones VARCHAR(1000),
    fecha_creacion DATETIME(6) NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    fecha_actualizacion DATETIME(6),
    fecha_inicio_generacion DATETIME(6),
    fecha_fin_generacion DATETIME(6),
    FOREIGN KEY (documento_id) REFERENCES documentos(id),
    INDEX idx_reportes_tipo (tipo_reporte),
    INDEX idx_reportes_estado (estado),
    INDEX idx_reportes_documento (documento_id),
    INDEX idx_reportes_generador (generado_por),
    INDEX idx_reportes_fecha (fecha_creacion)
) ENGINE=InnoDB;

-- Insertar datos de prueba si no existen
INSERT IGNORE INTO documentos (titulo, autor, email_autor, tipo_documento, estado, prioridad, contenido, proyecto_asociado, proyecto_codigo, proyecto_nombre)
VALUES
('Manual de Usuario del Sistema', 'Carlos Rodríguez', 'carlos@empresa.com', 'MANUAL', 'APROBADO', 'ALTA', 'Contenido del manual de usuario...', 1, 'PROJ-001', 'Sistema de Gestión Logística'),
('Especificación Técnica v1.0', 'Ana López', 'ana@empresa.com', 'ESPECIFICACION', 'REVISION', 'ALTA', 'Especificación técnica detallada...', 1, 'PROJ-001', 'Sistema de Gestión Logística'),
('Reporte Mensual de Progreso', 'Luis Martín', 'luis@empresa.com', 'INFORME', 'PUBLICADO', 'MEDIA', 'Reporte de progreso del proyecto...', 2, 'PROJ-002', 'Modernización de Almacén');

INSERT IGNORE INTO proveedores (nombre, ruc, direccion, telefono, email, activo)
VALUES
('TechSolutions S.A.C.', '20123456789', 'Av. Principal 123, Lima', '01-234-5678', 'contacto@techsolutions.com', TRUE),
('Innovate Corp', '20987654321', 'Jr. Comercio 456, Arequipa', '054-876-543', 'ventas@innovate.com', TRUE),
('Global Services', '20456789123', 'Calle Central 789, Trujillo', '044-321-654', 'info@global.com', TRUE);
