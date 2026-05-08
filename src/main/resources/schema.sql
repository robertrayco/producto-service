CREATE DATABASE productoserviceDB;
USE productoserviceDB;

CREATE TABLE productos (
    id SERIAL PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    descripcion VARCHAR(250) NOT NULL,
    tipo_producto VARCHAR(50) NOT NULL,
    prima NUMERIC(10,2) NOT NULL,
    cobertura NUMERIC(15,2) NOT NULL,
    vigencia_meses INT NOT NULL
);