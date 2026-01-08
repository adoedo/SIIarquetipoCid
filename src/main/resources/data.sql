-- Data SQL con datos dummy para pruebas
-- Se ejecuta automáticamente al iniciar la aplicación

-- Insertar Categorías
INSERT INTO categorias (codigo, nombre, descripcion, activo) VALUES
('CAT001', 'Electrónica', 'Dispositivos electrónicos y tecnológicos', TRUE),
('CAT002', 'Ropa', 'Prendas de vestir para hombres y mujeres', TRUE),
('CAT003', 'Hogar', 'Artículos para el hogar y decoración', TRUE),
('CAT004', 'Deportes', 'Equipamiento y accesorios deportivos', TRUE),
('CAT005', 'Libros', 'Libros físicos y digitales', TRUE);

-- Insertar Usuarios
INSERT INTO usuarios (nombre, email, fecha_nacimiento, activo) VALUES
('Juan Pérez', 'juan.perez@example.com', '1990-05-15', TRUE),
('María González', 'maria.gonzalez@example.com', '1985-08-22', TRUE),
('Carlos Rodríguez', 'carlos.rodriguez@example.com', '1992-11-30', TRUE),
('Ana Martínez', 'ana.martinez@example.com', '1988-03-10', TRUE),
('Luis Sánchez', 'luis.sanchez@example.com', '1995-07-18', TRUE),
('Laura Fernández', 'laura.fernandez@example.com', '1991-12-05', TRUE),
('Pedro López', 'pedro.lopez@example.com', '1987-09-25', TRUE),
('Sofía García', 'sofia.garcia@example.com', '1993-04-14', TRUE);

-- Insertar Productos
INSERT INTO productos (codigo, nombre, descripcion, precio, stock, categoria, activo) VALUES
('PROD001', 'Smartphone X', 'Teléfono inteligente última generación', 899.99, 50, 'Electrónica', TRUE),
('PROD002', 'Laptop Pro', 'Laptop profesional de alto rendimiento', 1299.99, 30, 'Electrónica', TRUE),
('PROD003', 'Auriculares Bluetooth', 'Auriculares inalámbricos con cancelación de ruido', 149.99, 100, 'Electrónica', TRUE),
('PROD004', 'Camiseta Básica', 'Camiseta de algodón 100% color blanco', 19.99, 200, 'Ropa', TRUE),
('PROD005', 'Jeans Clásicos', 'Pantalón jeans azul clásico', 49.99, 150, 'Ropa', TRUE),
('PROD006', 'Sofá Moderno', 'Sofá de 3 plazas color gris', 599.99, 10, 'Hogar', TRUE),
('PROD007', 'Mesa de Centro', 'Mesa de centro de madera', 199.99, 25, 'Hogar', TRUE),
('PROD008', 'Pelota de Fútbol', 'Pelota oficial de fútbol', 29.99, 80, 'Deportes', TRUE),
('PROD009', 'Raqueta de Tenis', 'Raqueta profesional de tenis', 89.99, 40, 'Deportes', TRUE),
('PROD010', 'El Quijote', 'Don Quijote de la Mancha - Edición completa', 24.99, 60, 'Libros', TRUE),
('PROD011', 'Cien Años de Soledad', 'Novela clásica de Gabriel García Márquez', 22.99, 45, 'Libros', TRUE),
('PROD012', 'Tablet 10 pulgadas', 'Tablet Android de 10 pulgadas', 299.99, 35, 'Electrónica', TRUE);

-- Insertar Pedidos
INSERT INTO pedidos (numero_pedido, usuario_id, fecha_pedido, estado, total, observaciones) VALUES
('PED-001', 1, '2025-01-01 10:30:00', 'COMPLETADO', 1049.98, 'Entrega urgente'),
('PED-002', 2, '2025-01-02 14:15:00', 'PENDIENTE', 69.98, NULL),
('PED-003', 3, '2025-01-03 09:20:00', 'EN_PROCESO', 1299.99, 'Cliente preferencial'),
('PED-004', 1, '2025-01-04 16:45:00', 'COMPLETADO', 149.99, NULL),
('PED-005', 4, '2025-01-05 11:00:00', 'PENDIENTE', 799.98, NULL),
('PED-006', 5, '2025-01-06 13:30:00', 'COMPLETADO', 47.98, NULL);

-- Insertar Detalles de Pedidos
INSERT INTO detalle_pedidos (pedido_id, producto_id, cantidad, precio_unitario, subtotal) VALUES
-- Pedido 1 (PED-001)
(1, 1, 1, 899.99, 899.99),  -- Smartphone X
(1, 3, 1, 149.99, 149.99),  -- Auriculares Bluetooth

-- Pedido 2 (PED-002)
(2, 4, 2, 19.99, 39.98),    -- Camiseta Básica x2
(2, 5, 1, 49.99, 49.99),    -- Jeans Clásicos

-- Pedido 3 (PED-003)
(3, 2, 1, 1299.99, 1299.99), -- Laptop Pro

-- Pedido 4 (PED-004)
(4, 3, 1, 149.99, 149.99),  -- Auriculares Bluetooth

-- Pedido 5 (PED-005)
(5, 6, 1, 599.99, 599.99),  -- Sofá Moderno
(5, 7, 1, 199.99, 199.99),  -- Mesa de Centro

-- Pedido 6 (PED-006)
(6, 8, 1, 29.99, 29.99),    -- Pelota de Fútbol
(6, 4, 1, 19.99, 19.99);    -- Camiseta Básica
