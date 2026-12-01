CREATE DATABASE IF NOT EXISTS bembos;
USE bembos;

CREATE TABLE IF NOT EXISTS sucursal (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    region VARCHAR(80) NOT NULL,
    provincia VARCHAR(80) NOT NULL,
    distrito VARCHAR(80) NOT NULL,
    direccion VARCHAR(150) NOT NULL,
    fecha_registro DATE NOT NULL,
    gerente VARCHAR(100) NOT NULL,
    dni_gerente CHAR(8) NOT NULL,
    estado BOOLEAN NOT NULL
);
