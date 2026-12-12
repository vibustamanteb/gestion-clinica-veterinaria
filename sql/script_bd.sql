DROP DATABASE IF EXISTS clinica_vet_eft;
CREATE DATABASE clinica_vet_eft CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE clinica_vet_eft;

CREATE TABLE tipo_veterinario (
    id_tipo INT NOT NULL,
    nombre_tipo VARCHAR(30) NOT NULL,
    CONSTRAINT pk_tipo_vet PRIMARY KEY (id_tipo),
    CONSTRAINT uq_nombre_tipo UNIQUE (nombre_tipo)
);

CREATE TABLE veterinario (
    id INT NOT NULL AUTO_INCREMENT,
    id_tipo INT NOT NULL,
    rut VARCHAR(12) NOT NULL,
    nombre VARCHAR(100) NOT NULL,
    tarifa_base DECIMAL(10,2) NOT NULL,
    bono_urgencia BOOLEAN NULL,
    horas_operativo INT NULL,
    CONSTRAINT pk_vet PRIMARY KEY (id),
    CONSTRAINT uq_vet_rut UNIQUE (rut),
    CONSTRAINT fk_vet_tipo FOREIGN KEY (id_tipo) REFERENCES tipo_veterinario (id_tipo),
    CONSTRAINT ck_vet_tarifa CHECK (tarifa_base >= 0)
);

INSERT INTO tipo_veterinario (id_tipo, nombre_tipo) VALUES (1, 'Planta');
INSERT INTO tipo_veterinario (id_tipo, nombre_tipo) VALUES (2, 'Honorarios');

INSERT INTO veterinario (id_tipo, rut, nombre, tarifa_base, bono_urgencia, horas_operativo)
VALUES (1, '16.456.789-0', 'Camila Rojas Soto', 450000.00, TRUE, NULL);

INSERT INTO veterinario (id_tipo, rut, nombre, tarifa_base, bono_urgencia, horas_operativo)
VALUES (2, '17.654.321-K', 'Matias Munoz Perez', 25000.00, NULL, 12);
