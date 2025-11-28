-- Script SQL para crear la base de datos de gestión de ingresos y gastos

CREATE DATABASE IF NOT EXISTS gestion_finanzas CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE gestion_finanzas;

-- Tabla de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario VARCHAR(50) UNIQUE NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Tabla de medios de ingreso (tipos de ingresos)
CREATE TABLE IF NOT EXISTS medios_ingreso (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Insertar medios de ingreso por defecto
INSERT INTO medios_ingreso (nombre) VALUES 
('Nómina'),
('Ingresos Adicionales'),
('Ventas')
ON DUPLICATE KEY UPDATE nombre=nombre;

-- Tabla de motivos de gasto
CREATE TABLE IF NOT EXISTS motivos_gasto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

-- Insertar motivos de gasto por defecto
INSERT INTO motivos_gasto (nombre) VALUES 
('Alimentación'),
('Transporte'),
('Servicios Públicos'),
('Entretenimiento'),
('Salud'),
('Educación'),
('Ropa'),
('Otros')
ON DUPLICATE KEY UPDATE nombre=nombre;

-- Tabla de ingresos
CREATE TABLE IF NOT EXISTS ingresos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    medio_ingreso_id INT NOT NULL,
    monto DECIMAL(10, 2) NOT NULL,
    descripcion TEXT,
    fecha DATE NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (medio_ingreso_id) REFERENCES medios_ingreso(id) ON DELETE RESTRICT
);

-- Tabla de gastos
CREATE TABLE IF NOT EXISTS gastos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    usuario_id INT NOT NULL,
    motivo_gasto_id INT NOT NULL,
    monto DECIMAL(10, 2) NOT NULL,
    descripcion TEXT,
    fecha DATE NOT NULL,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE,
    FOREIGN KEY (motivo_gasto_id) REFERENCES motivos_gasto(id) ON DELETE RESTRICT
);

-- Índices para mejorar el rendimiento
CREATE INDEX idx_ingresos_usuario ON ingresos(usuario_id);
CREATE INDEX idx_ingresos_fecha ON ingresos(fecha);
CREATE INDEX idx_gastos_usuario ON gastos(usuario_id);
CREATE INDEX idx_gastos_fecha ON gastos(fecha);

