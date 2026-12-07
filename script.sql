DROP IF EXISTS tienda_instrumentos

CREATE TABLE marca (
	id_marca		INT,
	nombre_marca	VARCHAR(30)		NOT NULL,
	
	CONSTRAINT pk_marca PRIMARY KEY (id_marca)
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
	nombre_material_parche	VARCHAR		NOT NULL,
	
	CONSTRAINT pk_material_parche PRIMARY KEY (id_material_parche)
);

CREATE TABLE tipo_madera (
	id_tipo_madera		INT,
	nombre_tipo_madera	VARCHAR(30)		NOT NULL,
	
	CONSTRAINT pk_tipo_madera PRIMARY KEY (id_tipo_madera)
);

CREATE TABLE instrumento (
	codigo		VARCHAR(6),
	descripcion	VARCHAR(100)	NOT NULL,
	fk_id_marca INT				NOT NULL,
	modelo		VARCHAR(50)		NOT NULL,
	precio		NUMBER			NOT NULL,
	stock		INT				NOT NULL,
	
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
	fk_id_material_parche	BOOLEAN			NOT NULL,
	incluye_baquetas		BOOLEAN			NOT NULL,
	
	CONSTRAINT pk_percusion PRIMARY KEY (fk_codigo)
);



ALTER TABLE instrumento ADD CONSTRAINT fk_instrumento_marca FOREIGN KEY (fk_id_marca)
	REFERENCES marca(id_marca);
	
ALTER TABLE cuerda ADD CONSTRAINT fk_cuerda_instrumento FOREIGN KEY (fk_codigo)
	REFERENCES instrumento(codigo);
ALTER TABLE cuerda ADD CONSTRAINT fk_cuerda_tipomadera FOREIGN KEY (fk_id_tipo_madera)
	REFERENCES tipo_madera(id_tipo_madera);
	
ALTER TABLE percusion ADD CONSTRAINT fk_percusiona_instrumento FOREIGN KEY (fk_codigo)
	REFERENCES instrumento(codigo);
ALTER TABLE percusion ADD CONSTRAINT fk_percusion_materialparche FOREIGN KEY (fk_id_material_parche)
	REFERENCES material_parche(id_material_parche);