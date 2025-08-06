CREATE DATABASE IF NOT EXISTS cotisoft_db;
USE cotisoft_db;

CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion TEXT,
    precio DECIMAL(10, 2),
    stock INT,
    categoria VARCHAR(50)
);

INSERT INTO productos (nombre, descripcion, precio, stock, categoria) VALUES
('Tablero Eléctrico 220V', 'Tablero principal para instalaciones industriales', 1200.50, 15, 'Tableros'),
('Interruptor Termomagnético 63A', 'Interruptor de seguridad para circuitos', 45.75, 42, 'Componentes'),
('Caja Térmica 3 Polos', 'Caja de protección térmica trifásica', 28.90, 30, 'Componentes');