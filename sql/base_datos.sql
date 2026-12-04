-- Base de datos para Evidencia GA7-220501096-AA3-EV01
CREATE DATABASE IF NOT EXISTS proyecto_sena_adso;
USE proyecto_sena_adso;

-- Tabla principal del módulo de usuarios
CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    rol VARCHAR(50) DEFAULT 'Usuario'
);

INSERT INTO usuarios (nombre, correo, rol)
VALUES ('Luisa Cardona', 'luisa@misena.edu.co', 'Administrador');
