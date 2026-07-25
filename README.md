Esta es la base de datos que se necesita para compilar el proyecto: 
CREATE DATABASE bodega_cepa;

USE bodega_cepa;

-- Tabla de categorías
CREATE TABLE categoria(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL
);

-- Tabla de productos
CREATE TABLE producto(
    id INT PRIMARY KEY AUTO_INCREMENT,
    nombre VARCHAR(100) NOT NULL,
    idCategoria INT NOT NULL,
    precio DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (idCategoria) REFERENCES categoria(id)
);

-- Insertar categorías
INSERT INTO categoria (nombre) VALUES
('Bebidas'),
('Alimentos'),
('Limpieza'),
('Higiene Personal'),
('Papelería');

-- Insertar productos
INSERT INTO producto (nombre, idCategoria, precio) VALUES
('Agua Cristal 600ml', 1, 0.75),
('Coca Cola 1.5L', 1, 1.50),
('Jugo de Naranja', 1, 1.25),
('Galletas de Chocolate', 2, 1.00),
('Pan Integral', 2, 2.25),
('Arroz 1kg', 2, 1.75),
('Jabón para platos', 3, 2.50),
('Detergente 1kg', 3, 3.75),
('Cloro 1L', 3, 1.50),
('Jabón de baño', 4, 1.25),
('Shampoo 400ml', 4, 4.50),
('Pasta dental', 4, 2.75),
('Cuaderno universitario', 5, 2.00),
('Lapicero azul', 5, 0.50),
('Lápiz HB', 5, 0.35);

-- Ver categorías
SELECT * FROM categoria;

-- Ver productos
SELECT * FROM producto;

-- Ver productos con el nombre de su categoría
SELECT 
    p.id,
    p.nombre,
    c.nombre AS categoria,
    p.precio
FROM producto p
JOIN categoria c 
    ON c.id = p.idCategoria;
