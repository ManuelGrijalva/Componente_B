-- Datos de prueba para Componente B
-- Proveedores de prueba
INSERT INTO proveedores (id, nombre, ruc, email, telefono, direccion, fecha_creacion, activo) VALUES
(1, 'Distribuidora Lima S.A.C.', '20123456789', 'contacto@distribuidoralima.com', '+51987654321', 'Av. Industrial 123, Lima, Perú', CURRENT_TIMESTAMP, true),
(2, 'Comercial Huancayo E.I.R.L.', '20987654321', 'ventas@comercialhuancayo.com', '+51976543210', 'Jr. Real 456, Huancayo, Perú', CURRENT_TIMESTAMP, true),
(3, 'Transportes del Norte S.R.L.', '20456789123', 'info@transportesnorte.com', '+51965432109', 'Av. Tumbes 789, Piura, Perú', CURRENT_TIMESTAMP, false),
(4, 'Suministros Arequipa S.A.', '20654321987', 'suministros@arequipa.com', '+51954321098', 'Calle Mercaderes 321, Arequipa, Perú', CURRENT_TIMESTAMP, true);

-- Facturas de prueba
INSERT INTO facturas (id, proveedor_id, descripcion, monto, numero_factura, estado, fecha_creacion) VALUES
(1, 1, 'Compra de materiales de oficina y papelería', 1250.75, 'FAC-2024-001', 'PENDIENTE', CURRENT_TIMESTAMP),
(2, 1, 'Suministros de limpieza mensual', 350.50, 'FAC-2024-002', 'PAGADA', CURRENT_TIMESTAMP),
(3, 2, 'Equipos de cómputo y accesorios', 4500.00, 'FAC-2024-003', 'PENDIENTE', CURRENT_TIMESTAMP),
(4, 2, 'Mantenimiento de equipos', 800.25, 'FAC-2024-004', 'PAGADA', CURRENT_TIMESTAMP),
(5, 4, 'Combustible y lubricantes', 2150.80, 'FAC-2024-005', 'VENCIDA', CURRENT_TIMESTAMP),
(6, 4, 'Repuestos y herramientas', 1875.30, 'FAC-2024-006', 'CANCELADA', CURRENT_TIMESTAMP);
