-- ============================================
-- SCRIPT: tanksecurity_db.sql
-- PROYECTO: TankSecurity - Registro de Vehículos
-- ============================================

CREATE DATABASE IF NOT EXISTS tanksecurity_db
CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE tanksecurity_db;

CREATE TABLE IF NOT EXISTS vehiculos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    placa VARCHAR(20) NOT NULL UNIQUE,
    modelo VARCHAR(50) NOT NULL,
    nivel_blindaje VARCHAR(20),
    capacidad_valores DECIMAL(10,2) DEFAULT 0,
    estado_vehiculo VARCHAR(20) DEFAULT 'DISPONIBLE',
    nivel_combustible INT DEFAULT 100,
    fecha_registro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
) ENGINE=InnoDB;
