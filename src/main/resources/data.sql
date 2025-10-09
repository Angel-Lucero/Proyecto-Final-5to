
-- 1. CLIENTES
INSERT IGNORE INTO clientes (nombre, email, telefono, empresa, direccion) VALUES
                                                                       ('Tech Solutions SA', 'contacto@techsolutions.com', '502 1234 5678', 'Tech Solutions', 'Av Reforma 10-50, Zona 9'),
                                                                       ('Marketing Digital GT', 'info@marketinggt.com', '502 2345 6789', 'Marketing Digital GT', 'Calzada Roosevelt 8-90, Zona 7'),
                                                                       ('Banco Nacional', 'proyectos@bancional.com', '502 3456 7890', 'Banco Nacional', '5a Ave 5-55, Zona 4'),
                                                                       ('Hospital Central', 'sistemas@hospitalcentral.com', '502 4567 8901', 'Hospital Central', '6a Calle 6-66, Zona 1'),
                                                                       ('Universidad Galileo', 'tic@galileo.edu', '502 5678 9012', 'Universidad Galileo', 'Campus Central, Zona 10'),
                                                                       ('Restaurante La Cueva', 'admin@lacueva.com', '502 6789 0123', 'La Cueva', '12 Calle 1-25, Zona 1'),
                                                                       ('Constructora Maya', 'proyectos@constructora.com', '502 7890 1234', 'Constructora Maya', 'Ruta 6 7-89, Zona 4'),
                                                                       ('Tienda Online GT', 'soporte@tiendaonline.com', '502 8901 2345', 'Tienda Online GT', 'Centro Comercial Miraflores'),
                                                                       ('Clínica Dental Sonrisa', 'citas@sonrisa.com', '502 9012 3456', 'Clínica Dental Sonrisa', '11 Calle 2-30, Zona 1'),
                                                                       ('Asesorías Legales', 'contacto@asesorialegal.com', '502 0123 4567', 'Asesorías Legales', 'Edificio Profesional, Zona 9');

-- 2. FREELANCERS
INSERT IGNORE INTO freelancers (nombre, email, telefono, habilidades, tarifa_por_hora) VALUES
                                                                                    ('Juan Pérez', 'juan@dev.com', '502 1111 2222', 'Java, Spring Boot, MySQL', 75.00),
                                                                                    ('María García', 'maria@design.com', '502 2222 3333', 'UI/UX Design, Figma, Adobe XD', 60.00),
                                                                                    ('Carlos López', 'carlos@frontend.com', '502 3333 4444', 'React, Angular, JavaScript', 70.00),
                                                                                    ('Ana Martínez', 'ana@backend.com', '502 4444 5555', 'Python, Django, PostgreSQL', 80.00),
                                                                                    ('Luis Rodríguez', 'luis@mobile.com', '502 5555 6666', 'Flutter, React Native, Kotlin', 85.00),
                                                                                    ('Sofia Hernández', 'sofia@fullstack.com', '502 6666 7777', 'MERN Stack, AWS, Docker', 90.00),
                                                                                    ('Diego González', 'diego@devops.com', '502 7777 8888', 'AWS, Kubernetes, CI/CD', 95.00),
                                                                                    ('Elena Ramírez', 'elena@qa.com', '502 8888 9999', 'Testing, Selenium, Cypress', 55.00),
                                                                                    ('Pedro Castro', 'pedro@data.com', '502 9999 0000', 'Data Science, Python, SQL', 85.00),
                                                                                    ('Laura Morales', 'laura@wordpress.com', '502 0000 1111', 'WordPress, PHP, CSS', 50.00);

-- 3. PROYECTOS
INSERT IGNORE INTO proyectos (titulo, descripcion, estado, fecha_inicio, fecha_limite, presupuesto, cliente_id) VALUES
                                                                                                             ('Sistema de Gestión ERP', 'Desarrollo de sistema ERP para gestión empresarial', 'EN_PROGRESO', '2024-01-15 09:00:00', '2024-06-15 18:00:00', 50000.00, 1),
                                                                                                             ('App Móvil Bancaria', 'Aplicación móvil para banca en línea', 'PLANIFICADO', '2024-02-01 08:00:00', '2024-05-01 17:00:00', 35000.00, 3),
                                                                                                             ('Portal Web Universitario', 'Rediseño del portal web institucional', 'EN_REVISION', '2024-01-10 10:00:00', '2024-03-30 16:00:00', 20000.00, 5),
                                                                                                             ('E-commerce Tienda Online', 'Plataforma de comercio electrónico', 'COMPLETADO', '2024-01-05 09:00:00', '2024-02-28 18:00:00', 25000.00, 8),
                                                                                                             ('Sistema de Citas Médicas', 'Sistema online para agendar citas', 'EN_PROGRESO', '2024-01-20 08:30:00', '2024-04-20 17:30:00', 18000.00, 4),
                                                                                                             ('App Delivery Restaurante', 'Aplicación para pedidos a domicilio', 'PLANIFICADO', '2024-02-15 10:00:00', '2024-05-30 18:00:00', 22000.00, 6),
                                                                                                             ('Sistema Constructora', 'Software de gestión para constructora', 'EN_PROGRESO', '2024-01-08 09:00:00', '2024-07-08 17:00:00', 40000.00, 7),
                                                                                                             ('Portal Marketing Digital', 'Sitio web para agencia de marketing', 'COMPLETADO', '2024-01-03 08:00:00', '2024-02-15 16:00:00', 15000.00, 2),
                                                                                                             ('Sistema Legal', 'Software de gestión para bufete', 'EN_REVISION', '2024-01-12 09:30:00', '2024-03-31 17:30:00', 28000.00, 10),
                                                                                                             ('App Dental', 'Aplicación para gestión dental', 'PLANIFICADO', '2024-02-10 08:00:00', '2024-06-10 18:00:00', 32000.00, 9);

-- 4. CONTRATOS
INSERT IGNORE INTO contratos (numero_contrato, terminos, tipo, estado, monto_acordado, fecha_firma, fecha_fin, proyecto_id, freelancer_id) VALUES
                                                                                                                                        ('CTR-2024-001', 'Desarrollo completo del sistema ERP', 'PRECIO_FIJO', 'ACTIVO', 50000.00, '2024-01-10 10:00:00', '2024-06-15 18:00:00', 1, 1),
                                                                                                                                        ('CTR-2024-002', 'Diseño de interfaz de usuario', 'POR_HORA', 'ACTIVO', 15000.00, '2024-01-12 11:00:00', '2024-03-12 17:00:00', 1, 2),
                                                                                                                                        ('CTR-2024-003', 'Desarrollo frontend aplicación móvil', 'PRECIO_FIJO', 'ACTIVO', 20000.00, '2024-01-25 09:30:00', '2024-04-25 16:30:00', 2, 3),
                                                                                                                                        ('CTR-2024-004', 'Desarrollo backend sistema', 'POR_HORA', 'ACTIVO', 18000.00, '2024-01-08 08:00:00', '2024-02-28 17:00:00', 4, 4),
                                                                                                                                        ('CTR-2024-005', 'Desarrollo app móvil delivery', 'PRECIO_FIJO', 'ACTIVO', 22000.00, '2024-01-30 10:00:00', '2024-05-30 18:00:00', 6, 5),
                                                                                                                                        ('CTR-2024-006', 'Desarrollo fullstack portal', 'POR_HORA', 'COMPLETADO', 12000.00, '2024-01-05 09:00:00', '2024-02-15 16:00:00', 8, 6),
                                                                                                                                        ('CTR-2024-007', 'Configuración DevOps', 'POR_HORA', 'ACTIVO', 8000.00, '2024-01-15 08:30:00', '2024-03-15 17:30:00', 1, 7),
                                                                                                                                        ('CTR-2024-008', 'Pruebas de calidad', 'PRECIO_FIJO', 'ACTIVO', 7000.00, '2024-01-18 11:00:00', '2024-04-18 16:00:00', 3, 8),
                                                                                                                                        ('CTR-2024-009', 'Análisis de datos', 'POR_HORA', 'ACTIVO', 10000.00, '2024-01-22 09:00:00', '2024-05-22 17:00:00', 5, 9),
                                                                                                                                        ('CTR-2024-010', 'Desarrollo WordPress', 'PRECIO_FIJO', 'ACTIVO', 9000.00, '2024-02-05 08:00:00', '2024-04-05 18:00:00', 7, 10);

-- 5. TAREAS
INSERT IGNORE INTO tareas (titulo, descripcion, estado, horas_estimadas, horas_reales, fecha_inicio, fecha_fin, proyecto_id, freelancer_id) VALUES
                                                                                                                                         ('Diseño Base de Datos', 'Diseñar esquema de base de datos para ERP', 'COMPLETADA', 40, 35, '2024-01-15 09:00:00', '2024-01-25 18:00:00', 1, 1),
                                                                                                                                         ('Desarrollo API REST', 'Implementar endpoints del sistema', 'EN_PROGRESO', 120, 80, '2024-01-26 08:00:00', NULL, 1, 1),
                                                                                                                                         ('Diseño UI/UX', 'Diseñar interfaz de usuario', 'COMPLETADA', 60, 55, '2024-01-12 10:00:00', '2024-02-10 17:00:00', 1, 2),
                                                                                                                                         ('Frontend App Móvil', 'Desarrollar interfaz móvil', 'PENDIENTE', 100, 0, '2024-02-01 09:00:00', NULL, 2, 3),
                                                                                                                                         ('Backend E-commerce', 'Implementar lógica de negocio', 'COMPLETADA', 80, 75, '2024-01-05 08:30:00', '2024-02-15 16:30:00', 4, 4),
                                                                                                                                         ('Testing Sistema', 'Realizar pruebas de calidad', 'EN_REVISION', 40, 45, '2024-01-20 10:00:00', '2024-02-05 17:00:00', 3, 8),
                                                                                                                                         ('Configuración Servidores', 'Configurar ambiente de producción', 'EN_PROGRESO', 30, 15, '2024-01-25 08:00:00', NULL, 1, 7),
                                                                                                                                         ('Análisis Requerimientos', 'Recolectar y analizar requerimientos', 'COMPLETADA', 20, 18, '2024-01-08 09:00:00', '2024-01-15 16:00:00', 5, 9),
                                                                                                                                         ('Desarrollo Módulo Legal', 'Implementar módulo legal', 'EN_PROGRESO', 90, 50, '2024-01-22 08:30:00', NULL, 9, 4),
                                                                                                                                         ('Optimización SEO', 'Optimizar sitio web para SEO', 'PENDIENTE', 25, 0, '2024-02-20 10:00:00', NULL, 8, 10);

-- 6. FACTURAS
INSERT IGNORE INTO facturas (numero_factura, fecha_emision, fecha_vencimiento, subtotal, impuestos, total, notas, estado, proyecto_id, cliente_id) VALUES
                                                                                                                                                ('FAC-2024-001', '2024-01-31 10:00:00', '2024-02-15 23:59:59', 12500.00, 1500.00, 14000.00, 'Primer pago proyecto ERP', 'PENDIENTE', 1, 1),
                                                                                                                                                ('FAC-2024-002', '2024-01-20 09:00:00', '2024-02-05 23:59:59', 7500.00, 900.00, 8400.00, 'Diseño UI/UX completado', 'PAGADA', 1, 1),
                                                                                                                                                ('FAC-2024-003', '2024-01-25 11:00:00', '2024-02-10 23:59:59', 5000.00, 600.00, 5600.00, 'Avance app móvil', 'PENDIENTE', 2, 3),
                                                                                                                                                ('FAC-2024-004', '2024-02-01 08:30:00', '2024-02-16 23:59:59', 12500.00, 1500.00, 14000.00, 'Proyecto e-commerce finalizado', 'PAGADA', 4, 8),
                                                                                                                                                ('FAC-2024-005', '2024-01-28 10:00:00', '2024-02-12 23:59:59', 4500.00, 540.00, 5040.00, 'Avance sistema médico', 'PARCIALMENTE_PAGADA', 5, 4),
                                                                                                                                                ('FAC-2024-006', '2024-01-15 09:00:00', '2024-01-30 23:59:59', 7500.00, 900.00, 8400.00, 'Proyecto marketing completado', 'PAGADA', 8, 2),
                                                                                                                                                ('FAC-2024-007', '2024-02-05 08:00:00', '2024-02-20 23:59:59', 7000.00, 840.00, 7840.00, 'Avance portal universitario', 'PENDIENTE', 3, 5),
                                                                                                                                                ('FAC-2024-008', '2024-01-22 11:30:00', '2024-02-06 23:59:59', 5500.00, 660.00, 6160.00, 'Configuración inicial servidores', 'PAGADA', 1, 1),
                                                                                                                                                ('FAC-2024-009', '2024-02-10 09:00:00', '2024-02-25 23:59:59', 3500.00, 420.00, 3920.00, 'Análisis de requerimientos', 'PENDIENTE', 5, 4),
                                                                                                                                                ('FAC-2024-010', '2024-01-18 10:00:00', '2024-02-02 23:59:59', 4500.00, 540.00, 5040.00, 'Desarrollo módulo legal', 'PARCIALMENTE_PAGADA', 9, 10);

-- 7. PAGOS
INSERT IGNORE INTO pagos (numero_factura, monto, estado, metodo, fecha_vencimiento, fecha_pago, notas, proyecto_id, cliente_id, factura_id) VALUES
                                                                                                                                         ('FAC-2024-002', 8400.00, 'PAGADO', 'TRANSFERENCIA_BANCARIA', '2024-02-05 23:59:59', '2024-02-03 14:30:00', 'Pago realizado por transferencia', 1, 1, 2),
                                                                                                                                         ('FAC-2024-004', 14000.00, 'PAGADO', 'TARJETA_CREDITO', '2024-02-16 23:59:59', '2024-02-10 10:15:00', 'Pago con tarjeta corporativa', 4, 8, 4),
                                                                                                                                         ('FAC-2024-005', 2500.00, 'PARCIALMENTE_PAGADO', 'TRANSFERENCIA_BANCARIA', '2024-02-12 23:59:59', '2024-02-05 16:45:00', 'Primer abono', 5, 4, 5),
                                                                                                                                         ('FAC-2024-006', 8400.00, 'PAGADO', 'PAYPAL', '2024-01-30 23:59:59', '2024-01-28 11:20:00', 'Pago internacional', 8, 2, 6),
                                                                                                                                         ('FAC-2024-008', 6160.00, 'PAGADO', 'TRANSFERENCIA_BANCARIA', '2024-02-06 23:59:59', '2024-02-04 09:30:00', 'Pago por servicios DevOps', 1, 1, 8),
                                                                                                                                         ('FAC-2024-010', 2000.00, 'PARCIALMENTE_PAGADO', 'TARJETA_CREDITO', '2024-02-02 23:59:59', '2024-01-30 15:10:00', 'Abono inicial', 9, 10, 10),
                                                                                                                                         ('FAC-2024-001', 5000.00, 'PARCIALMENTE_PAGADO', 'TRANSFERENCIA_BANCARIA', '2024-02-15 23:59:59', '2024-02-08 12:00:00', 'Primer pago del proyecto', 1, 1, 1),
                                                                                                                                         ('FAC-2024-003', 0.00, 'PENDIENTE', 'TRANSFERENCIA_BANCARIA', '2024-02-10 23:59:59', NULL, 'Pendiente de pago', 2, 3, 3),
                                                                                                                                         ('FAC-2024-007', 0.00, 'PENDIENTE', 'TRANSFERENCIA_BANCARIA', '2024-02-20 23:59:59', NULL, 'Esperando aprobación', 3, 5, 7),
                                                                                                                                         ('FAC-2024-009', 0.00, 'PENDIENTE', 'TRANSFERENCIA_BANCARIA', '2024-02-25 23:59:59', NULL, 'Por procesar', 5, 4, 9);

-- 8. ITEMS_FACTURA
INSERT IGNORE INTO items_factura (descripcion, cantidad, precio_unitario, precio_total, factura_id, tarea_id) VALUES
                                                                                                           ('Desarrollo módulo usuarios', 1, 5000.00, 5000.00, 1, 1),
                                                                                                           ('Diseño interfaz dashboard', 1, 7500.00, 7500.00, 2, 3),
                                                                                                           ('Desarrollo frontend app', 1, 5000.00, 5000.00, 3, 4),
                                                                                                           ('Plataforma e-commerce completa', 1, 12500.00, 12500.00, 4, 5),
                                                                                                           ('Módulo citas médicas', 1, 4500.00, 4500.00, 5, 8),
                                                                                                           ('Portal web marketing', 1, 7500.00, 7500.00, 6, 6),
                                                                                                           ('Desarrollo portal educativo', 1, 7000.00, 7000.00, 7, 6),
                                                                                                           ('Configuración servidores cloud', 1, 5500.00, 5500.00, 8, 7),
                                                                                                           ('Análisis requerimientos sistema', 1, 3500.00, 3500.00, 9, 8),
                                                                                                           ('Desarrollo módulo legal', 1, 4500.00, 4500.00, 10, 9);