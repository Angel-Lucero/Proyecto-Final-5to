-- Clientes con diferentes tipos de empresas
INSERT INTO clientes (nombre, email, telefono, empresa, direccion) VALUES
                                                                       ('Tech Solutions SA', 'contacto@techsolutions.com', '502 1234 5678', 'Tech Solutions', 'Av Reforma 10-50, Zona 9'),
                                                                       ('Marketing Digital GT', 'info@marketinggt.com', '502 2345 6789', 'Marketing Digital GT', 'Calzada Roosevelt 8-90, Zona 7'),
                                                                       ('Banco Nacional', 'proyectos@bancional.com', '502 3456 7890', 'Banco Nacional', '5a Ave 5-55, Zona 4'),
                                                                       ('Hospital Central', 'sistemas@hospitalcentral.com', '502 4567 8901', 'Hospital Central', '6a Calle 6-66, Zona 1'),
                                                                       ('Universidad Galileo', 'tic@galileo.edu', '502 5678 9012', 'Universidad Galileo', 'Campus Central, Zona 10'),
                                                                       ('StartUp Innovadora', 'ceo@startup.com', '502 6789 0123', 'Innovate Labs', 'Edificio Tecno 7-77, Zona 4'),
                                                                       ('Gobierno Local', 'tic@gobierno.local', '502 7890 1234', 'Municipalidad', 'Palacio Municipal, Zona 1'),
                                                                       ('Retail Chain GT', 'compras@retailgt.com', '502 8901 2345', 'SuperTiendas', 'Centro Comercial Megaplex, Zona 10');

-- Freelancers con diferentes especialidades y tarifas
INSERT INTO freelancers (nombre, email, telefono, habilidades, tarifa_por_hora) VALUES
                                                                                    ('Juan Pérez', 'juan@dev.com', '502 1111 2222', 'Java, Spring Boot, MySQL, Microservices', 75.00),
                                                                                    ('María García', 'maria@design.com', '502 2222 3333', 'UI/UX Design, Figma, Adobe XD, Prototyping', 60.00),
                                                                                    ('Carlos López', 'carlos@frontend.com', '502 3333 4444', 'React, Angular, JavaScript, TypeScript, CSS', 70.00),
                                                                                    ('Ana Martínez', 'ana@backend.com', '502 4444 5555', 'Python, Django, PostgreSQL, AWS, Docker', 80.00),
                                                                                    ('Luis Rodríguez', 'luis@mobile.com', '502 5555 6666', 'Flutter, React Native, Kotlin, Swift', 85.00),
                                                                                    ('Sofia Hernández', 'sofia@devops.com', '502 6666 7777', 'AWS, Kubernetes, Jenkins, Terraform, CI/CD', 90.00),
                                                                                    ('Diego Morales', 'diego@qa.com', '502 7777 8888', 'Testing, Selenium, Jest, Cypress, QA Automation', 55.00),
                                                                                    ('Elena Castro', 'elena@data.com', '502 8888 9999', 'Data Science, Python, SQL, Machine Learning', 95.00);

-- Proyectos con TODOS los estados posibles
INSERT INTO proyectos (titulo, descripcion, estado, fecha_inicio, fecha_limite, presupuesto, cliente_id, progreso, tiene_alertas, alertas_activas, ultimo_calculo_progreso) VALUES
                                                                                                                                                                                -- PLANNED
                                                                                                                                                                                ('App Móvil Bancaria', 'Aplicación móvil para banca en línea con biometría', 'PLANNED', '2024-04-01 08:00:00', '2024-08-01 17:00:00', 75000.00, 3, 0.0, false, NULL, '2024-03-12 10:00:00'),
                                                                                                                                                                                ('Portal Intranet Gobierno', 'Sistema interno para gestión documental', 'PLANNED', '2024-03-20 09:00:00', '2024-07-15 16:00:00', 45000.00, 7, 0.0, false, NULL, '2024-03-12 10:00:00'),

                                                                                                                                                                                -- IN_PROGRESS
                                                                                                                                                                                ('Sistema de Gestión ERP', 'Desarrollo de sistema ERP para gestión empresarial integral', 'IN_PROGRESS', '2024-01-15 09:00:00', '2024-06-20 18:00:00', 120000.00, 1, 45.5, true, 'BAJO_PROGRESO,PROYECTO_ATRASADO', '2024-03-12 10:00:00'),
                                                                                                                                                                                ('Sistema de Citas Médicas', 'Sistema online para agendar y gestionar citas médicas', 'IN_PROGRESS', '2024-01-20 08:30:00', '2024-05-20 17:30:00', 35000.00, 4, 65.0, false, NULL, '2024-03-12 10:00:00'),
                                                                                                                                                                                ('Plataforma E-learning', 'Sistema de educación en línea con cursos interactivos', 'IN_PROGRESS', '2024-02-10 10:00:00', '2024-07-10 18:00:00', 60000.00, 5, 30.0, true, 'PROXIMO_VENCIMIENTO', '2024-03-12 10:00:00'),

                                                                                                                                                                                -- IN_REVIEW
                                                                                                                                                                                ('Portal Web Universitario', 'Rediseño completo del portal web institucional', 'IN_REVIEW', '2024-01-10 10:00:00', '2024-03-25 16:00:00', 35000.00, 5, 95.0, true, 'PROXIMO_VENCIMIENTO', '2024-03-12 10:00:00'),
                                                                                                                                                                                ('Sistema de Inventarios', 'Control de inventario para cadena de retail', 'IN_REVIEW', '2024-02-15 09:00:00', '2024-04-15 17:00:00', 28000.00, 8, 98.0, false, NULL, '2024-03-12 10:00:00'),

                                                                                                                                                                                -- COMPLETED
                                                                                                                                                                                ('E-commerce Tienda Online', 'Plataforma de comercio electrónico completa', 'COMPLETED', '2024-01-05 09:00:00', '2024-02-28 18:00:00', 45000.00, 2, 100.0, false, NULL, '2024-03-12 10:00:00'),
                                                                                                                                                                                ('App Delivery StartUp', 'Aplicación de delivery para startup de comida', 'COMPLETED', '2023-12-01 08:00:00', '2024-01-31 17:00:00', 25000.00, 6, 100.0, false, NULL, '2024-03-12 10:00:00'),

                                                                                                                                                                                -- CANCELLED
                                                                                                                                                                                ('Sistema de CRM', 'Sistema de gestión de relaciones con clientes', 'CANCELLED', '2024-01-08 09:00:00', '2024-04-08 16:00:00', 30000.00, 1, 15.0, false, NULL, '2024-02-15 10:00:00'),

                                                                                                                                                                                -- PAUSED
                                                                                                                                                                                ('App Red Social', 'Aplicación de red social especializada', 'PAUSED', '2024-02-01 10:00:00', '2024-06-01 18:00:00', 55000.00, 6, 25.0, false, NULL, '2024-03-01 10:00:00');

-- Contratos con TODOS los tipos y estados
INSERT INTO contratos (numero_contrato, terminos, tipo, estado, monto_acordado, fecha_firma, fecha_fin, proyecto_id, freelancer_id) VALUES
                                                                                                                                        -- HOURLY - ACTIVE
                                                                                                                                        ('CTR-2024-001', 'Desarrollo backend a horas con reuniones diarias', 'HOURLY', 'ACTIVE', 45000.00, '2024-01-10 10:00:00', '2024-06-15 18:00:00', 3, 1),
                                                                                                                                        ('CTR-2024-002', 'Diseño de interfaz de usuario y experiencia', 'HOURLY', 'ACTIVE', 25000.00, '2024-01-12 11:00:00', '2024-04-12 17:00:00', 3, 2),

                                                                                                                                        -- FIXED_PRICE - ACTIVE
                                                                                                                                        ('CTR-2024-003', 'Desarrollo completo aplicación móvil bancaria', 'FIXED_PRICE', 'ACTIVE', 50000.00, '2024-01-25 09:30:00', '2024-07-25 16:30:00', 1, 5),
                                                                                                                                        ('CTR-2024-004', 'Implementación sistema de citas médicas', 'FIXED_PRICE', 'ACTIVE', 28000.00, '2024-01-22 08:00:00', '2024-05-22 17:00:00', 4, 4),

                                                                                                                                        -- HOURLY - COMPLETED
                                                                                                                                        ('CTR-2024-005', 'Desarrollo backend e-commerce', 'HOURLY', 'COMPLETED', 18000.00, '2024-01-08 08:00:00', '2024-02-28 17:00:00', 8, 4),

                                                                                                                                        -- FIXED_PRICE - COMPLETED
                                                                                                                                        ('CTR-2024-006', 'Desarrollo frontend plataforma e-commerce', 'FIXED_PRICE', 'COMPLETED', 15000.00, '2024-01-10 09:00:00', '2024-02-20 16:00:00', 8, 3),

                                                                                                                                        -- MILESTONE - ACTIVE
                                                                                                                                        ('CTR-2024-007', 'Desarrollo por hitos plataforma e-learning', 'MILESTONE', 'ACTIVE', 40000.00, '2024-02-12 10:00:00', '2024-07-12 18:00:00', 5, 1),

                                                                                                                                        -- MIXED - ACTIVE
                                                                                                                                        ('CTR-2024-008', 'Combinación precio fijo y por horas', 'MIXED', 'ACTIVE', 35000.00, '2024-02-18 11:00:00', '2024-05-18 17:00:00', 6, 6),

                                                                                                                                        -- SUSPENDED
                                                                                                                                        ('CTR-2024-009', 'Desarrollo app red social', 'FIXED_PRICE', 'SUSPENDED', 30000.00, '2024-02-01 10:00:00', '2024-06-01 18:00:00', 10, 5),

                                                                                                                                        -- CANCELLED
                                                                                                                                        ('CTR-2024-010', 'Sistema CRM empresarial', 'HOURLY', 'CANCELLED', 12000.00, '2024-01-15 09:00:00', '2024-04-15 16:00:00', 9, 1),

                                                                                                                                        -- UNDER_NEGOTIATION
                                                                                                                                        ('CTR-2024-011', 'Portal intranet gobierno', 'FIXED_PRICE', 'UNDER_NEGOTIATION', 38000.00, NULL, NULL, 2, 7);

-- Tareas con TODOS los estados posibles
INSERT INTO tareas (titulo, descripcion, estado, horas_estimadas, horas_reales, fecha_inicio, fecha_fin, proyecto_id, freelancer_id, sobrepaso_horas, ultima_actualizacion_horas) VALUES
                                                                                                                                                                                      -- PENDING
                                                                                                                                                                                      ('Análisis Requerimientos App Bancaria', 'Recolectar y documentar requerimientos para app móvil', 'PENDING', 40, 0, '2024-04-01 09:00:00', NULL, 1, 5, false, NULL),
                                                                                                                                                                                      ('Diseño Arquitectura Portal Gobierno', 'Diseñar arquitectura técnica del sistema', 'PENDING', 35, 0, '2024-03-25 10:00:00', NULL, 2, 7, false, NULL),
                                                                                                                                                                                      ('Configuración Ambiente Desarrollo', 'Configurar servidores y ambiente de desarrollo', 'PENDING', 20, 0, '2024-04-05 08:00:00', NULL, 1, 6, false, NULL),

                                                                                                                                                                                      -- IN_PROGRESS
                                                                                                                                                                                      ('Desarrollo API REST ERP', 'Implementar endpoints del sistema ERP', 'IN_PROGRESS', 120, 150, '2024-01-26 08:00:00', NULL, 3, 1, true, '2024-03-12 09:00:00'),
                                                                                                                                                                                      ('Desarrollo Módulo Citas', 'Implementar módulo de gestión de citas médicas', 'IN_PROGRESS', 80, 65, '2024-01-22 08:30:00', NULL, 4, 4, false, '2024-03-11 14:00:00'),
                                                                                                                                                                                      ('Configuración Servidores Producción', 'Configurar ambiente de producción y despliegue', 'IN_PROGRESS', 30, 15, '2024-02-25 08:00:00', NULL, 3, 6, false, '2024-03-10 11:00:00'),
                                                                                                                                                                                      ('Desarrollo Frontend E-learning', 'Implementar interfaz de usuario plataforma', 'IN_PROGRESS', 100, 75, '2024-02-15 09:00:00', NULL, 5, 3, false, '2024-03-12 16:00:00'),

                                                                                                                                                                                      -- IN_REVIEW
                                                                                                                                                                                      ('Testing Sistema Universitario', 'Realizar pruebas de calidad del portal web', 'IN_REVIEW', 40, 45, '2024-03-01 10:00:00', '2024-03-20 17:00:00', 6, 7, true, '2024-03-20 17:00:00'),
                                                                                                                                                                                      ('Revisión Código Inventarios', 'Revisar calidad de código y estándares', 'IN_REVIEW', 25, 28, '2024-03-10 09:00:00', '2024-03-18 16:00:00', 7, 1, true, '2024-03-18 16:00:00'),

                                                                                                                                                                                      -- COMPLETED
                                                                                                                                                                                      ('Diseño Base de Datos ERP', 'Diseñar esquema de base de datos para ERP', 'COMPLETED', 40, 35, '2024-01-15 09:00:00', '2024-01-25 18:00:00', 3, 1, false, '2024-01-25 18:00:00'),
                                                                                                                                                                                      ('Diseño UI/UX E-commerce', 'Diseñar interfaz de usuario e-commerce', 'COMPLETED', 60, 55, '2024-01-12 10:00:00', '2024-02-10 17:00:00', 8, 2, false, '2024-02-10 17:00:00'),
                                                                                                                                                                                      ('Backend E-commerce', 'Implementar lógica de negocio e-commerce', 'COMPLETED', 80, 95, '2024-01-05 08:30:00', '2024-02-15 16:30:00', 8, 4, true, '2024-02-15 16:30:00'),
                                                                                                                                                                                      ('Frontend E-commerce', 'Desarrollar interfaz web tienda online', 'COMPLETED', 70, 68, '2024-01-08 09:00:00', '2024-02-18 17:00:00', 8, 3, false, '2024-02-18 17:00:00'),
                                                                                                                                                                                      ('Desarrollo App Delivery', 'Implementar aplicación móvil delivery', 'COMPLETED', 120, 110, '2023-12-05 08:00:00', '2024-01-25 16:00:00', 9, 5, false, '2024-01-25 16:00:00'),

                                                                                                                                                                                      -- BLOCKED
                                                                                                                                                                                      ('Integración API Pagos', 'Integrar con API de pasarela de pagos', 'BLOCKED', 30, 5, '2024-02-20 10:00:00', NULL, 5, 1, false, '2024-03-05 11:00:00'),

                                                                                                                                                                                      -- CANCELLED
                                                                                                                                                                                      ('Módulo CRM Clientes', 'Desarrollar módulo de gestión de clientes', 'CANCELLED', 50, 15, '2024-01-15 09:00:00', '2024-02-15 16:00:00', 9, 1, false, '2024-02-15 16:00:00');

-- Facturas con TODOS los tipos y estados
INSERT INTO facturas (numero_factura, fecha_emision, fecha_vencimiento, subtotal, impuestos, total, notas, estado, tipo, proyecto_id, cliente_id) VALUES
                                                                                                                                                      -- PROFORMA - PENDING
                                                                                                                                                      ('FAC-2024-001', '2024-01-31 10:00:00', '2024-04-15 23:59:59', 25000.00, 3000.00, 28000.00, 'Factura proforma proyecto ERP - Primer pago', 'PENDING', 'PROFORMA', 3, 1),

                                                                                                                                                      -- FINAL - PENDING
                                                                                                                                                      ('FAC-2024-002', '2024-03-01 09:00:00', '2024-04-01 23:59:59', 15000.00, 1800.00, 16800.00, 'Factura final diseño UI/UX completado', 'PENDING', 'FINAL', 3, 1),

                                                                                                                                                      -- PROFORMA - PARTIALLY_PAID
                                                                                                                                                      ('FAC-2024-003', '2024-02-15 11:00:00', '2024-05-10 23:59:59', 10000.00, 1200.00, 11200.00, 'Avance desarrollo app móvil bancaria', 'PARTIALLY_PAID', 'PROFORMA', 1, 3),

                                                                                                                                                      -- FINAL - PAID
                                                                                                                                                      ('FAC-2024-004', '2024-02-01 08:30:00', '2024-02-16 23:59:59', 22500.00, 2700.00, 25200.00, 'Proyecto e-commerce finalizado y entregado', 'PAID', 'FINAL', 8, 2),

                                                                                                                                                      -- FINAL - OVERDUE
                                                                                                                                                      ('FAC-2024-005', '2024-01-28 10:00:00', '2024-02-28 23:59:59', 9000.00, 1080.00, 10080.00, 'Avance sistema médico - VENCIDA', 'OVERDUE', 'FINAL', 4, 4),

                                                                                                                                                      -- CORRECTIVE - PENDING
                                                                                                                                                      ('FAC-2024-006', '2024-03-05 14:00:00', '2024-04-05 23:59:59', 5000.00, 600.00, 5600.00, 'Factura correctiva por ajustes en requerimientos', 'PENDING', 'CORRECTIVE', 6, 5),

                                                                                                                                                      -- CREDIT_NOTE - PAID
                                                                                                                                                      ('FAC-2024-007', '2024-02-20 11:00:00', '2024-03-20 23:59:59', -2000.00, -240.00, -2240.00, 'Nota de crédito por descuento especial', 'PAID', 'CREDIT_NOTE', 8, 2),

                                                                                                                                                      -- DRAFT
                                                                                                                                                      ('FAC-2024-008', '2024-03-10 10:00:00', '2024-04-10 23:59:59', 18000.00, 2160.00, 20160.00, 'Borrador - Desarrollo plataforma e-learning', 'DRAFT', 'PROFORMA', 5, 5),

                                                                                                                                                      -- CANCELLED
                                                                                                                                                      ('FAC-2024-009', '2024-02-10 09:00:00', '2024-03-10 23:59:59', 8000.00, 960.00, 8960.00, 'Factura cancelada - Proyecto suspendido', 'CANCELLED', 'FINAL', 10, 6),

                                                                                                                                                      -- REFUNDED
                                                                                                                                                      ('FAC-2024-010', '2024-01-15 08:00:00', '2024-02-15 23:59:59', 12000.00, 1440.00, 13440.00, 'Factura reembolsada - Servicio no conforme', 'REFUNDED', 'FINAL', 9, 1);

-- Pagos con TODOS los métodos y estados
INSERT INTO pagos (numero_factura, monto, estado, metodo, fecha_vencimiento, fecha_pago, notas, proyecto_id, cliente_id, factura_id) VALUES
                                                                                                                                         -- BANK_TRANSFER - PAID
                                                                                                                                         ('FAC-2024-004', 25200.00, 'PAID', 'BANK_TRANSFER', '2024-02-16 23:59:59', '2024-02-10 14:30:00', 'Pago completo por transferencia bancaria', 8, 2, 4),

                                                                                                                                         -- CREDIT_CARD - PAID
                                                                                                                                         ('FAC-2024-007', 2240.00, 'PAID', 'CREDIT_CARD', '2024-03-20 23:59:59', '2024-02-25 10:15:00', 'Nota de crédito aplicada con tarjeta', 8, 2, 7),

                                                                                                                                         -- BANK_TRANSFER - PARTIALLY_PAID
                                                                                                                                         ('FAC-2024-003', 5000.00, 'PARTIALLY_PAID', 'BANK_TRANSFER', '2024-05-10 23:59:59', '2024-03-05 16:45:00', 'Primer abono proyecto app bancaria', 1, 3, 3),
                                                                                                                                         ('FAC-2024-001', 10000.00, 'PARTIALLY_PAID', 'BANK_TRANSFER', '2024-04-15 23:59:59', '2024-03-08 12:00:00', 'Anticipo proyecto ERP', 3, 1, 1),

                                                                                                                                         -- PAYPAL - PENDING
                                                                                                                                         ('FAC-2024-002', 16800.00, 'PENDING', 'PAYPAL', '2024-04-01 23:59:59', NULL, 'Pendiente de procesar por PayPal', 3, 1, 2),

                                                                                                                                         -- DEBIT_CARD - OVERDUE
                                                                                                                                         ('FAC-2024-005', 10080.00, 'OVERDUE', 'DEBIT_CARD', '2024-02-28 23:59:59', NULL, 'Pago vencido - enviar recordatorio', 4, 4, 5),

                                                                                                                                         -- CASH - PAID
                                                                                                                                         ('FAC-2024-006', 5600.00, 'PAID', 'CASH', '2024-04-05 23:59:59', '2024-03-06 11:20:00', 'Pago en efectivo en oficinas', 6, 5, 6),

                                                                                                                                         -- CRYPTO - CANCELLED
                                                                                                                                         ('FAC-2024-009', 8960.00, 'CANCELLED', 'CRYPTO', '2024-03-10 23:59:59', NULL, 'Pago cancelado - factura anulada', 10, 6, 9),

                                                                                                                                         -- BANK_TRANSFER - REFUNDED
                                                                                                                                         ('FAC-2024-010', 13440.00, 'REFUNDED', 'BANK_TRANSFER', '2024-02-15 23:59:59', '2024-02-01 09:30:00', 'Pago reembolsado por inconformidad', 9, 1, 10);

-- Items de factura relacionados con tareas
INSERT INTO items_factura (descripcion, cantidad, precio_unitario, precio_total, factura_id, tarea_id) VALUES
                                                                                                           ('Desarrollo módulo usuarios ERP', 1, 8000.00, 8000.00, 1, 10),
                                                                                                           ('Diseño interfaz dashboard administrativo', 1, 7500.00, 7500.00, 2, 11),
                                                                                                           ('Desarrollo frontend app bancaria', 1, 5000.00, 5000.00, 3, 1),
                                                                                                           ('Plataforma e-commerce completa', 1, 22500.00, 22500.00, 4, 12),
                                                                                                           ('Módulo gestión citas médicas', 1, 9000.00, 9000.00, 5, 5),
                                                                                                           ('Ajustes diseño portal universitario', 1, 5000.00, 5000.00, 6, 8),
                                                                                                           ('Descuento por pronto pago', 1, -2000.00, -2000.00, 7, NULL),
                                                                                                           ('Desarrollo backend e-learning', 1, 18000.00, 18000.00, 8, 7),
                                                                                                           ('Desarrollo app red social', 1, 8000.00, 8000.00, 9, 15),
                                                                                                           ('Módulo CRM clientes', 1, 12000.00, 12000.00, 10, 16);