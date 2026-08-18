-- Script para crear la base de datos y las tablas del sistema QuickDelivery S.A.
-- Proyecto Final - Entregable 2: Base de datos creada y funcional
-- Autor: Jimena

CREATE DATABASE IF NOT EXISTS quickdelivery_db
CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE quickdelivery_db;

-- Tabla Roles
CREATE TABLE IF NOT EXISTS roles (
	id_rol INT AUTO_INCREMENT PRIMARY KEY,
    nombre_rol VARCHAR(30) NOT NULL UNIQUE,
    descripcion VARCHAR(150)
);

-- Tabla Usuarios
CREATE TABLE IF NOT EXISTS usuarios (
	id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre_usuario VARCHAR(50) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    nombre_completo VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    id_rol INT NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    fecha_creacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_usuarios_rol
		FOREIGN KEY(id_rol) REFERENCES roles(id_rol)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Tabla Tipos de Vehiculo
CREATE TABLE IF NOT EXISTS tipos_vehiculo (
	id_tipo_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    nombre_tipo VARCHAR(40) NOT NULL UNIQUE,
    descripcion VARCHAR(150)
);

-- Tabla Conductores
CREATE TABLE IF NOT EXISTS conductores (
	id_conductor INT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT NOT NULL UNIQUE,
    licencia VARCHAR(30) NOT NULL UNIQUE,
    telefono VARCHAR(20),
    disponible BOOLEAN NOT NULL DEFAULT TRUE,
    CONSTRAINT fk_conductores_usuario
		FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Tabla Vehiculos
CREATE TABLE IF NOT EXISTS vehiculos (
	id_vehiculo INT AUTO_INCREMENT PRIMARY KEY,
    id_tipo_vehiculo INT NOT NULL,
    id_conductor INT,
    marca VARCHAR(50) NOT NULL,
    modelo VARCHAR(50) NOT NULL,
    anio INT NOT NULL,
    placa VARCHAR(15) NOT NULL UNIQUE,
    estado_vehiculo ENUM('DISPONIBLE', 'EN_RUTA', 'MANTENIMIENTO') NOT NULL DEFAULT 'DISPONIBLE',
    CONSTRAINT fk_vehiculos_tipo
		FOREIGN KEY(id_tipo_vehiculo) REFERENCES tipos_vehiculo(id_tipo_vehiculo)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_vehiculos_conductor
		FOREIGN KEY(id_conductor) REFERENCES conductores(id_conductor)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- Tabla Estados de Paquete
CREATE TABLE IF NOT EXISTS estados_paquete (
	id_estado INT AUTO_INCREMENT PRIMARY KEY,
    nombre_estado VARCHAR(30) NOT NULL UNIQUE
);

-- Tabla Clientes
CREATE TABLE IF NOT EXISTS clientes (
	id_cliente INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    telefono VARCHAR(20),
    direccion VARCHAR(200)
);

-- Tabla Paquetes
CREATE TABLE IF NOT EXISTS paquetes (
	id_paquete INT AUTO_INCREMENT PRIMARY KEY,
    codigo_paquete VARCHAR(20) NOT NULL UNIQUE,
    id_cliente INT NOT NULL,
    descripcion VARCHAR(200),
    direccion_entrega VARCHAR(200) NOT NULL,
    peso_kg DECIMAL(6,2),
    id_estado INT NOT NULL,
    fecha_registro TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_paquetes_cliente
		FOREIGN KEY(id_cliente) REFERENCES clientes(id_cliente)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_paquetes_estado
		FOREIGN KEY(id_estado) REFERENCES estados_paquete(id_estado)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Tabla Relacional Asignaciones de Paquetes (paquete - vehiculo)
CREATE TABLE IF NOT EXISTS asignaciones_paquetes (
	id_asignacion INT AUTO_INCREMENT PRIMARY KEY,
    id_paquete INT NOT NULL,
    id_vehiculo INT NOT NULL,
    fecha_asignacion TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    fecha_entrega_estimada DATETIME,
    entregado BOOLEAN NOT NULL DEFAULT FALSE,
    -- regla para evitar asignar el mismo paquete dos veces al mismo vehiculo
    UNIQUE KEY uq_asignaciones_paquete_vehiculo(id_paquete, id_vehiculo),
    CONSTRAINT fk_asignaciones_paquete
		FOREIGN KEY(id_paquete) REFERENCES paquetes(id_paquete)
        ON DELETE RESTRICT
        ON UPDATE CASCADE,
    CONSTRAINT fk_asignaciones_vehiculo
		FOREIGN KEY(id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Tabla Ubicaciones de Vehiculos (historico de tracking)
CREATE TABLE IF NOT EXISTS ubicaciones_vehiculos (
	id_ubicacion BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_vehiculo INT NOT NULL,
    latitud DECIMAL(10,7) NOT NULL,
    longitud DECIMAL(10,7) NOT NULL,
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_ubicaciones_vehiculo
		FOREIGN KEY(id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON DELETE RESTRICT
        ON UPDATE CASCADE
);

-- Tabla Incidencias
CREATE TABLE IF NOT EXISTS incidencias (
	id_incidencia INT AUTO_INCREMENT PRIMARY KEY,
    id_paquete INT,
    id_vehiculo INT,
    tipo_incidencia VARCHAR(50) NOT NULL,
    descripcion VARCHAR(255),
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_incidencias_paquete
		FOREIGN KEY(id_paquete) REFERENCES paquetes(id_paquete)
        ON DELETE SET NULL
        ON UPDATE CASCADE,
    CONSTRAINT fk_incidencias_vehiculo
		FOREIGN KEY(id_vehiculo) REFERENCES vehiculos(id_vehiculo)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- Tabla Logs del Sistema
CREATE TABLE IF NOT EXISTS logs_sistema (
	id_log BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_usuario INT,
    accion VARCHAR(100) NOT NULL,
    detalle VARCHAR(255),
    fecha_hora TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_logs_usuario
		FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario)
        ON DELETE SET NULL
        ON UPDATE CASCADE
);

-- INDICES ADICIONALES (mejoran las consultas mas frecuentes del monitoreo)
CREATE INDEX idx_paquetes_estado ON paquetes(id_estado);
CREATE INDEX idx_vehiculos_estado ON vehiculos(estado_vehiculo);
CREATE INDEX idx_ubicaciones_vehiculo_fh ON ubicaciones_vehiculos(id_vehiculo, fecha_hora);

-- INSERTS: catalogos base necesarios para que el sistema funcione

INSERT INTO roles (nombre_rol, descripcion)
VALUES ('ADMINISTRADOR', 'Control total del sistema');

INSERT INTO roles (nombre_rol, descripcion)
VALUES ('DESPACHADOR', 'Asigna paquetes y monitorea la flota');

INSERT INTO roles (nombre_rol, descripcion)
VALUES ('CONDUCTOR', 'Transporta paquetes y reporta su ubicacion');

INSERT INTO tipos_vehiculo (nombre_tipo, descripcion)
VALUES ('Motocicleta', 'Vehiculo de dos ruedas para entregas rapidas');

INSERT INTO tipos_vehiculo (nombre_tipo, descripcion)
VALUES ('Automovil Combustion', 'Automovil con motor de combustion interna');

INSERT INTO tipos_vehiculo (nombre_tipo, descripcion)
VALUES ('Automovil Electrico', 'Automovil con motor electrico y bateria');

INSERT INTO estados_paquete (nombre_estado) VALUES ('Pendiente');
INSERT INTO estados_paquete (nombre_estado) VALUES ('En Transito');
INSERT INTO estados_paquete (nombre_estado) VALUES ('Entregado');
INSERT INTO estados_paquete (nombre_estado) VALUES ('Incidencia');

-- INSERTS: datos de prueba (para comprobar que la base de datos es funcional)

INSERT INTO clientes (nombre, telefono, direccion)
VALUES ('Ana Jimenez', '8811-2233', 'San Jose, Sabana Norte');

INSERT INTO clientes (nombre, telefono, direccion)
VALUES ('Roberto Solano', '8822-4455', 'Heredia, Mercedes Norte');

INSERT INTO clientes (nombre, telefono, direccion)
VALUES ('Fabiola Chaves', '8833-6677', 'Cartago, Tejar');

INSERT INTO usuarios (nombre_usuario, contrasena, nombre_completo, correo, id_rol)
VALUES ('jrodriguez', 'admin123', 'Jose Rodriguez', 'jrodriguez@quickdelivery.com', 1);

INSERT INTO usuarios (nombre_usuario, contrasena, nombre_completo, correo, id_rol)
VALUES ('mgomez', 'despa123', 'Maria Gomez', 'mgomez@quickdelivery.com', 2);

INSERT INTO usuarios (nombre_usuario, contrasena, nombre_completo, correo, id_rol)
VALUES ('cvargas', 'cond123', 'Carlos Vargas', 'cvargas@quickdelivery.com', 3);

INSERT INTO usuarios (nombre_usuario, contrasena, nombre_completo, correo, id_rol)
VALUES ('lmora', 'cond123', 'Laura Mora', 'lmora@quickdelivery.com', 3);

INSERT INTO conductores (id_usuario, licencia, telefono, disponible)
VALUES (3, 'B1-0456-2023', '8888-1234', TRUE);

INSERT INTO conductores (id_usuario, licencia, telefono, disponible)
VALUES (4, 'B1-0789-2024', '8888-5678', TRUE);

INSERT INTO vehiculos (id_tipo_vehiculo, id_conductor, marca, modelo, anio, placa, estado_vehiculo)
VALUES (1, 1, 'Yamaha', 'MT-07', 2022, 'MOT-001', 'DISPONIBLE');

INSERT INTO vehiculos (id_tipo_vehiculo, id_conductor, marca, modelo, anio, placa, estado_vehiculo)
VALUES (2, 2, 'Toyota', 'Corolla', 2020, 'CAR-002', 'DISPONIBLE');

INSERT INTO vehiculos (id_tipo_vehiculo, id_conductor, marca, modelo, anio, placa, estado_vehiculo)
VALUES (3, NULL, 'Tesla', 'Model 3', 2022, 'CAR-003', 'MANTENIMIENTO');

INSERT INTO paquetes (codigo_paquete, id_cliente, descripcion, direccion_entrega, peso_kg, id_estado)
VALUES ('PKG-0001', 1, 'Caja de repuestos electronicos', 'San Jose, Barrio Escalante', 2.50, 1);

INSERT INTO paquetes (codigo_paquete, id_cliente, descripcion, direccion_entrega, peso_kg, id_estado)
VALUES ('PKG-0002', 2, 'Sobre de documentos legales', 'Heredia Centro', 0.20, 2);

INSERT INTO paquetes (codigo_paquete, id_cliente, descripcion, direccion_entrega, peso_kg, id_estado)
VALUES ('PKG-0003', 3, 'Paquete de ropa', 'Cartago, Los Angeles', 1.80, 3);

INSERT INTO asignaciones_paquetes (id_paquete, id_vehiculo, fecha_entrega_estimada, entregado)
VALUES (2, 1, '2026-07-27 15:00:00', FALSE);

INSERT INTO asignaciones_paquetes (id_paquete, id_vehiculo, fecha_entrega_estimada, entregado)
VALUES (3, 2, '2026-07-26 18:00:00', TRUE);

INSERT INTO ubicaciones_vehiculos (id_vehiculo, latitud, longitud)
VALUES (1, 9.9350890, -84.0900950);

INSERT INTO ubicaciones_vehiculos (id_vehiculo, latitud, longitud)
VALUES (2, 9.9987500, -84.1165500);

INSERT INTO incidencias (id_paquete, id_vehiculo, tipo_incidencia, descripcion)
VALUES (3, 2, 'Retraso', 'Trafico intenso en la ruta hacia Cartago');

INSERT INTO logs_sistema (id_usuario, accion, detalle)
VALUES (1, 'LOGIN', 'Inicio de sesion del administrador');

INSERT INTO logs_sistema (id_usuario, accion, detalle)
VALUES (2, 'ASIGNACION_PAQUETE', 'Se asigno el paquete PKG-0002 al vehiculo MOT-001');

COMMIT;

-- SELECT: consultas de prueba para verificar que la base de datos es funcional

SELECT * FROM usuarios;

SELECT * FROM vehiculos;

SELECT nombre_usuario, nombre_completo FROM usuarios
WHERE id_rol = 3;

SELECT v.placa, tv.nombre_tipo, c.licencia
FROM vehiculos v
JOIN tipos_vehiculo tv ON v.id_tipo_vehiculo = tv.id_tipo_vehiculo
LEFT JOIN conductores c ON v.id_conductor = c.id_conductor;

SELECT p.codigo_paquete, ep.nombre_estado
FROM paquetes p
JOIN estados_paquete ep ON p.id_estado = ep.id_estado;

SELECT * FROM paquetes
WHERE id_estado = 3;

SELECT * FROM incidencias;
-- tipos_vehiculo