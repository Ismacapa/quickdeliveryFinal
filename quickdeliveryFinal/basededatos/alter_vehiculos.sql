USE quickdelivery_db;

ALTER TABLE vehiculos
    ADD COLUMN capacidad DECIMAL(8,2) NOT NULL DEFAULT 0 AFTER placa;

ALTER TABLE vehiculos
    MODIFY marca VARCHAR(50) NULL,
    MODIFY anio INT NULL;