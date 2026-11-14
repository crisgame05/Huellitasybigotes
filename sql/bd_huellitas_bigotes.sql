CREATE DATABASE IF NOT EXISTS bd_huellitas_bigotes CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE bd_huellitas_bigotes;

CREATE TABLE IF NOT EXISTS mascotas (
    id_mascota INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(60) NOT NULL,
    especie VARCHAR(30) NOT NULL,
    raza VARCHAR(50) NOT NULL,
    edad_meses INT NOT NULL,
    estado_adopcion VARCHAR(25) NOT NULL DEFAULT 'Disponible'
);
