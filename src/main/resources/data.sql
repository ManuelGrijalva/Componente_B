-- Datos de inicialización para Componente B
-- Este archivo se ejecuta automáticamente al iniciar la aplicación

-- Proveedores iniciales
INSERT INTO proveedores (nombre, ruc, email, telefono, direccion, fecha_creacion, activo) VALUES
('Distribuidora Central S.A.C.', '20123456789', 'contacto@distribuidoracentral.com', '+51987654321', 'Av. Argentina 1234, Lima, Perú', CURRENT_TIMESTAMP, true),
('Comercial Norte E.I.R.L.', '20987654321', 'ventas@comercialnorte.com', '+51976543210', 'Jr. Libertad 567, Trujillo, Perú', CURRENT_TIMESTAMP, true),
('Transportes Sur S.R.L.', '20456789123', 'info@transportessur.com', '+51965432109', 'Av. Dolores 890, Arequipa, Perú', CURRENT_TIMESTAMP, true),
('Suministros Este S.A.', '20654321987', 'suministros@este.com', '+51954321098', 'Calle Real 123, Huancayo, Perú', CURRENT_TIMESTAMP, true),
('Logística Oeste EIRL', '20789123456', 'logistica@oeste.com', '+51943210987', 'Av. Grau 456, Piura, Perú', CURRENT_TIMESTAMP, true);

-- Facturas de ejemplo
INSERT INTO facturas (proveedor_id, descripcion, monto, numero_factura, estado, fecha_creacion) VALUES
((SELECT id FROM proveedores WHERE ruc = '20123456789'), 'Compra de materiales de oficina', 1250.75, 'FAC-2024-001', 'PENDIENTE', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20123456789'), 'Suministros de limpieza', 350.50, 'FAC-2024-002', 'PAGADA', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20987654321'), 'Equipos de cómputo', 4500.00, 'FAC-2024-003', 'PENDIENTE', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20987654321'), 'Mantenimiento mensual', 800.25, 'FAC-2024-004', 'PAGADA', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20456789123'), 'Servicios de transporte', 2150.80, 'FAC-2024-005', 'VENCIDA', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20654321987'), 'Suministros varios', 1875.30, 'FAC-2024-006', 'PENDIENTE', CURRENT_TIMESTAMP),
((SELECT id FROM proveedores WHERE ruc = '20789123456'), 'Combustible y lubricantes', 3200.45, 'FAC-2024-007', 'PAGADA', CURRENT_TIMESTAMP);
