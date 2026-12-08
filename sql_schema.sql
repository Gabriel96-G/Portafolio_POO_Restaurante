
CREATE DATABASE IF NOT EXISTS sabores_heredia;

USE sabores_heredia;


CREATE TABLE IF NOT EXISTS productos (
                                         codigo INT PRIMARY KEY,
                                         nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
    );

