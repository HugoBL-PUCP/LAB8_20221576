CREATE DATABASE database_lab8_20221576;
USE database_lab8_20221576;

CREATE TABLE equipo (
 id INT AUTO_INCREMENT PRIMARY KEY,
 equipoNombre VARCHAR(100) NOT NULL,
 equipoTag VARCHAR(5) NOT NULL,
 capitanNombre VARCHAR(100) NOT NULL,
 jugadoresCantidad INT NOT NULL,
 juego VARCHAR(100) NOT NULL,
 pais VARCHAR(100) NOT NULL,
 correo VARCHAR(100) NOT NULL,
 telefono VARCHAR(9) NOT NULL,
 UNIQUE (equipoNombre, equipoTag)
);