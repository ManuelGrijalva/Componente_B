-- Script de configuración inicial para PostgreSQL - Componente B
-- Ejecutar como postgres: psql -U postgres -f setup-postgresql.sql

-- Crear base de datos
DROP DATABASE IF EXISTS logistica_componente_b;
CREATE DATABASE logistica_componente_b
WITH
ENCODING = 'UTF8'
LC_COLLATE = 'C'
LC_CTYPE = 'C'
TEMPLATE = template0;

-- Crear usuario para la aplicación
DROP USER IF EXISTS logistica;
CREATE USER logistica WITH PASSWORD 'password123';

-- Otorgar privilegios en la base de datos
GRANT ALL PRIVILEGES ON DATABASE logistica_componente_b TO logistica;

-- Conectar a la nueva base de datos
\c logistica_componente_b

-- Otorgar privilegios en el esquema public
GRANT ALL ON SCHEMA public TO logistica;
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO logistica;
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO logistica;

-- Configurar privilegios por defecto para futuras tablas
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO logistica;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO logistica;

-- Crear extensiones útiles
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";
CREATE EXTENSION IF NOT EXISTS "pgcrypto";

-- Verificar configuración
SELECT 'Base de datos creada exitosamente' AS status;
SELECT current_database() AS database_name;
SELECT current_user AS current_user;
SELECT version() AS postgresql_version;

-- Mostrar mensaje final
SELECT 'Configuración completada. Ahora puedes ejecutar el Componente B.' AS final_message;
