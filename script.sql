DROP DATABASE IF EXISTS tienda_instrumentos;

CREATE DATABASE tienda_instrumentos;
USE tienda_instrumentos;

CREATE TABLE estado (
	id_estado		INT,
	nombre_estado	VARCHAR(15)		NOT NULL,
	
	CONSTRAINT pk_estado PRIMARY KEY (id_estado)
);

CREATE TABLE marca (
	id_marca		INT AUTO_INCREMENT,
	nombre_marca	VARCHAR(30)		NOT NULL,
	
	CONSTRAINT pk_marca PRIMARY KEY (id_marca),
    CONSTRAINT un_marca UNIQUE (nombre_marca)
);

CREATE TABLE material_cuerpo (
	id_material_cuerpo		INT,
	nombre_material_cuerpo	VARCHAR(10)		NOT NULL,
	
	CONSTRAINT pk_material_cuerpo PRIMARY KEY (id_material_cuerpo)
);

CREATE TABLE afinacion (
	id_afinacion		INT,
	nombre_afinacion	VARCHAR(10)		NOT NULL,
	
	CONSTRAINT pk_afinacion PRIMARY KEY (id_afinacion)
);

CREATE TABLE material_parche (
	id_material_parche		INT,
	nombre_material_parche	VARCHAR(10)		NOT NULL,
	
	CONSTRAINT pk_material_parche PRIMARY KEY (id_material_parche)
);

CREATE TABLE tipo_madera (
	id_tipo_madera		INT,
	nombre_tipo_madera	VARCHAR(30)		NOT NULL,
	
	CONSTRAINT pk_tipo_madera PRIMARY KEY (id_tipo_madera)
);

CREATE TABLE instrumento (
	codigo			VARCHAR(6),
	descripcion		VARCHAR(100)	NOT NULL,
	fk_id_marca 	INT				NOT NULL,
	modelo			VARCHAR(50)		NOT NULL,
	precio			DECIMAL			NOT NULL,
	stock			INT				NOT NULL,
	fk_id_estado	INT				NOT NULL,
	
	CONSTRAINT pk_instrumento PRIMARY KEY (codigo),
	CONSTRAINT ck_precio CHECK (precio > 0),
	CONSTRAINT ck_stock CHECK (stock >= 0)
);

CREATE TABLE cuerda (
	fk_codigo			VARCHAR(6),
	cantidad_cuerdas	INT			NOT NULL,
	es_electrico		BOOLEAN		NOT NULL,
	fk_id_tipo_madera	INT			NOT NULL,
	
	CONSTRAINT pk_cuerda PRIMARY KEY (fk_codigo),
	CONSTRAINT ck_cantidad_cuerdas CHECK (cantidad_cuerdas > 0)
);

CREATE TABLE percusion (
	fk_codigo				VARCHAR(6),
	es_afinable				BOOLEAN			NOT NULL,
	fk_id_material_parche	INT				NOT NULL,
	incluye_baquetas		BOOLEAN			NOT NULL,
	
	CONSTRAINT pk_percusion PRIMARY KEY (fk_codigo)
);

CREATE TABLE viento (
	fk_codigo				VARCHAR(6),
	fk_id_material_cuerpo	INT			NOT NULL,
	fk_id_afinacion			INT			NOT NULL,
	incluye_boquilla		BOOLEAN		NOT NULL,
	
	CONSTRAINT pk_viento PRIMARY KEY (fk_codigo)
);

-- 

ALTER TABLE instrumento ADD CONSTRAINT fk_instrumento_marca FOREIGN KEY (fk_id_marca)
	REFERENCES marca(id_marca);
ALTER TABLE instrumento ADD CONSTRAINT fk_instrumento_estado FOREIGN KEY (fk_id_estado)
	REFERENCES estado(id_estado);
	
ALTER TABLE cuerda ADD CONSTRAINT fk_cuerda_instrumento FOREIGN KEY (fk_codigo)
	REFERENCES instrumento(codigo);
ALTER TABLE cuerda ADD CONSTRAINT fk_cuerda_tipomadera FOREIGN KEY (fk_id_tipo_madera)
	REFERENCES tipo_madera(id_tipo_madera);
	
ALTER TABLE percusion ADD CONSTRAINT fk_percusion_instrumento FOREIGN KEY (fk_codigo)
	REFERENCES instrumento(codigo);
ALTER TABLE percusion ADD CONSTRAINT fk_percusion_materialPARCHE FOREIGN KEY (fk_id_material_parche)
	REFERENCES material_parche(id_material_parche);
	
ALTER TABLE viento ADD CONSTRAINT fk_viento_instrumento FOREIGN KEY (fk_codigo)
	REFERENCES instrumento(codigo);
ALTER TABLE viento ADD CONSTRAINT fk_viento_materialcuerpo FOREIGN KEY (fk_id_material_cuerpo)
	REFERENCES material_cuerpo(id_material_cuerpo);
ALTER TABLE viento ADD CONSTRAINT fk_viento_afinacion FOREIGN KEY (fk_id_afinacion)
	REFERENCES afinacion(id_afinacion);
	
	
-- ==========================================================
-- POBLADO DE DATOS INICIALES
-- ==========================================================

INSERT INTO estado (id_estado, nombre_estado) VALUES
(1, 'Disponible'),
(2, 'En mantención'),
(3, 'Vendido');

INSERT INTO marca (id_marca, nombre_marca) VALUES
(1, 'SonorSur'),
(2, 'Andes Luthiers'),
(3, 'Viento Austral'),
(4, 'RitmoNorte');

INSERT INTO material_cuerpo (id_material_cuerpo, nombre_material_cuerpo) VALUES
(1, 'Madera'),
(2, 'Metal'),
(3, 'Plástico'),
(4, 'Plata');

INSERT INTO afinacion (id_afinacion, nombre_afinacion) VALUES
(1, 'Do'),
(2, 'Si bemol'),
(3, 'Mi bemol'),
(4, 'Fa');

INSERT INTO material_parche (id_material_parche, nombre_material_parche) VALUES
(1, 'Cuero'),
(2, 'Sintético'),
(3, 'Kevlar');

INSERT INTO tipo_madera (id_tipo_madera, nombre_tipo_madera) VALUES
(1, 'Caoba'),
(2, 'Arce'),
(3, 'Abeto'),
(4, 'Palo de Rosa');

-- Instrumentos de Cuerda
INSERT INTO instrumento (codigo, descripcion, fk_id_marca, modelo, precio, stock, fk_id_estado) VALUES
('C-0001', 'Guitarra eléctrica de cuerpo sólido', 1, 'Strato Pro', 450000, 4, 1),
('C-0002', 'Guitarra acústica folk de concierto', 2, 'Cordillera AC-20', 220000, 6, 2);

INSERT INTO cuerda (fk_codigo, cantidad_cuerdas, es_electrico, fk_id_tipo_madera) VALUES
('C-0001', 6, TRUE, 2),
('C-0002', 6, FALSE, 3);

-- Instrumentos de Viento
INSERT INTO instrumento (codigo, descripcion, fk_id_marca, modelo, precio, stock, fk_id_estado) VALUES
('V-0001', 'Saxofón alto de estudio lacado', 3, 'VientoAlto 280', 680000, 2, 1),
('V-0002', 'Clarinete soprano sistema Boehm', 3, 'ClarinetCL-10', 310000, 5, 1);

INSERT INTO viento (fk_codigo, fk_id_material_cuerpo, fk_id_afinacion, incluye_boquilla) VALUES
('V-0001', 2, 3, TRUE),
('V-0002', 1, 2, TRUE);

-- Instrumentos de Percusión
INSERT INTO instrumento (codigo, descripcion, fk_id_marca, modelo, precio, stock, fk_id_estado) VALUES
('P-0001', 'Caja redoblante metálica 14 pulgadas', 4, 'SnareX-14', 185000, 3, 1),
('P-0002', 'Conga tradicional de madera', 4, 'AfroSur 11"', 260000, 1, 3);

INSERT INTO percusion (fk_codigo, es_afinable, fk_id_material_parche, incluye_baquetas) VALUES
('P-0001', TRUE, 2, TRUE),
('P-0002', TRUE, 1, FALSE);
	


-- CONSULTAS
-- cargar()
/*
SELECT i.codigo, i.descripcion, i.modelo, i.precio, i.stock, i.fk_id_estado,
		m.id_marca, m.nombre_marca,
		v.fk_codigo AS cod_cuerda, v.fk_id_material_cuerpo, v.fk_id_afinacion, v.incluye_boquilla,
		p.fk_codigo AS cod_percusion, p.es_afinable, p.fk_id_material_parche, p.incluye_baquetas,
		c.fk_codigo AS cod_cuerda, c.cantidad_cuerdas, c.es_electrico, c.fk_id_tipo_madera
FROM instrumento i
JOIN marca m ON i.fk_id_marca = m.id_marca
LEFT JOIN viento v ON i.codigo = v.fk_codigo
LEFT JOIN percusion p ON i.codigo = p.fk_codigo
LEFT JOIN cuerda c ON i.codigo = c.fk_codigo
ORDER BY i.codigo;
 */