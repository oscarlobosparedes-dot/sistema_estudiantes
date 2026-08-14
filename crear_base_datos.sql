-- ============================================================
--  Base de datos del Sistema de Ventas
--  Ejecuta este script completo en MySQL Workbench antes de
--  correr el proyecto.
-- ============================================================

CREATE DATABASE IF NOT EXISTS sistema_estudiantes_db;
USE sistema_estudiantes_db;

-- ----- Modulo previo: Estudiantes (se conserva) -----
CREATE TABLE IF NOT EXISTS estudiantes (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    nombres   VARCHAR(100) NOT NULL,
    apellidos VARCHAR(100) NOT NULL,
    carnet    VARCHAR(50)  NOT NULL,
    email     VARCHAR(100)
);

-- ----- Modulo Sistema de Ventas -----
-- Se eliminan primero por si existian de una version anterior.
-- El orden respeta las llaves foraneas (primero las tablas hijas).
DROP TABLE IF EXISTS detalle_factura;
DROP TABLE IF EXISTS factura;
DROP TABLE IF EXISTS producto;
DROP TABLE IF EXISTS empleado;
DROP TABLE IF EXISTS cliente;

-- Cliente (hereda de Persona en el modelo Java)
CREATE TABLE cliente (
    id        INT PRIMARY KEY AUTO_INCREMENT,
    nombre    VARCHAR(100) NOT NULL,
    nit       VARCHAR(50),
    telefono  VARCHAR(50),
    direccion VARCHAR(150)
);

-- Empleado (hereda de Persona en el modelo Java)
CREATE TABLE empleado (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    nombre          VARCHAR(100) NOT NULL,
    nit             VARCHAR(50),
    telefono        VARCHAR(50),
    codigo_empleado VARCHAR(50),
    puesto          VARCHAR(100)
);

-- Producto
CREATE TABLE producto (
    id_producto INT PRIMARY KEY AUTO_INCREMENT,
    nombre      VARCHAR(100)   NOT NULL,
    precio      DECIMAL(10,2)  NOT NULL,
    existencia  INT            NOT NULL DEFAULT 0
);

-- Factura (cabecera) -> asociada a un cliente
CREATE TABLE factura (
    id_factura INT PRIMARY KEY AUTO_INCREMENT,
    fecha      DATE          NOT NULL,
    cliente_id INT           NOT NULL,
    total      DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_factura_cliente FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);

-- Detalle de factura -> parte de la factura (composicion) y asociado a un producto
CREATE TABLE detalle_factura (
    id              INT PRIMARY KEY AUTO_INCREMENT,
    factura_id      INT           NOT NULL,
    producto_id     INT           NOT NULL,
    cantidad        INT           NOT NULL,
    precio_unitario DECIMAL(10,2) NOT NULL,
    subtotal        DECIMAL(10,2) NOT NULL,
    CONSTRAINT fk_detalle_factura  FOREIGN KEY (factura_id)  REFERENCES factura(id_factura) ON DELETE CASCADE,
    CONSTRAINT fk_detalle_producto FOREIGN KEY (producto_id) REFERENCES producto(id_producto)
);

-- ----- Datos de ejemplo (opcionales, para probar de inmediato) -----
INSERT INTO cliente (nombre, nit, telefono, direccion) VALUES
    ('Ana Perez', '1234567-8', '5555-1111', 'Zona 1, Ciudad de Guatemala'),
    ('Carlos Lopez', '7654321-0', '5555-2222', 'Zona 10, Ciudad de Guatemala');

INSERT INTO empleado (nombre, nit, telefono, codigo_empleado, puesto) VALUES
    ('Maria Garcia', '9988776-5', '5555-3333', 'EMP-001', 'Vendedora');

INSERT INTO producto (nombre, precio, existencia) VALUES
    ('Cuaderno', 15.50, 100),
    ('Lapicero', 3.00, 500),
    ('Mochila', 125.00, 30);
