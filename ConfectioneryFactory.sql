-- Database generated with pgModeler (PostgreSQL Database Modeler).
-- pgModeler version: 0.9.4
-- PostgreSQL version: 13.0
-- Project Site: pgmodeler.io
-- Model Author: ---

-- Database creation must be performed outside a multi lined SQL file. 
-- These commands were put in this file only as a convenience.
-- 
-- object: new_database | type: DATABASE --
-- DROP DATABASE IF EXISTS new_database;
CREATE DATABASE new_database;
-- ddl-end --


-- object: "Main" | type: SCHEMA --
-- DROP SCHEMA IF EXISTS "Main" CASCADE;
CREATE SCHEMA "Main";
-- ddl-end --
ALTER SCHEMA "Main" OWNER TO postgres;
-- ddl-end --

SET search_path TO pg_catalog,public,"Main";
-- ddl-end --

-- object: public.owner_table | type: TABLE --
-- DROP TABLE IF EXISTS public.owner_table CASCADE;
CREATE TABLE public.owner_table (
	"owner_ID" integer NOT NULL,
	name text,
	last_name text,
	phone_number text,
	mail text,
	CONSTRAINT owner_table_pk PRIMARY KEY ("owner_ID")
);
-- ddl-end --
COMMENT ON TABLE public.owner_table IS E'Владелец';
-- ddl-end --
ALTER TABLE public.owner_table OWNER TO postgres;
-- ddl-end --

-- object: public.supplier_table | type: TABLE --
-- DROP TABLE IF EXISTS public.supplier_table CASCADE;
CREATE TABLE public.supplier_table (
	"supplier_ID" integer NOT NULL,
	name_organization text,
	address text,
	"owner_ID_owner_table" integer,
	CONSTRAINT supplier_table_pk PRIMARY KEY ("supplier_ID")
);
-- ddl-end --
COMMENT ON TABLE public.supplier_table IS E'Поставщик';
-- ddl-end --
ALTER TABLE public.supplier_table OWNER TO postgres;
-- ddl-end --

-- object: public.confectionery_table | type: TABLE --
-- DROP TABLE IF EXISTS public.confectionery_table CASCADE;
CREATE TABLE public.confectionery_table (
	"confectionery_ID" integer NOT NULL,
	name text,
	price float,
	calories float,
	"supplier_ID_supplier_table" integer,
	ingredients text,
	CONSTRAINT confectionery_table_pk PRIMARY KEY ("confectionery_ID")
);
-- ddl-end --
COMMENT ON TABLE public.confectionery_table IS E'Кондитерские изделия';
-- ddl-end --
COMMENT ON COLUMN public.confectionery_table.ingredients IS E'Состав';
-- ddl-end --
ALTER TABLE public.confectionery_table OWNER TO postgres;
-- ddl-end --

-- object: public.type_confectionery_table | type: TABLE --
-- DROP TABLE IF EXISTS public.type_confectionery_table CASCADE;
CREATE TABLE public.type_confectionery_table (
	"type_confectionery_ID" integer NOT NULL,
	name text,
	description text,
	CONSTRAINT type_confectionery_table_pk PRIMARY KEY ("type_confectionery_ID")
);
-- ddl-end --
COMMENT ON TABLE public.type_confectionery_table IS E'Вид кондитерских изделий\nсахарные \nмучные';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery_table."type_confectionery_ID" IS E'ID типа издели, первичный ключ';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery_table.name IS E'Имя типа кондитерского изделия';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery_table.description IS E'Описание';
-- ddl-end --
ALTER TABLE public.type_confectionery_table OWNER TO postgres;
-- ddl-end --

-- object: public.many_type_confectionery_table_has_many_confectionery_table | type: TABLE --
-- DROP TABLE IF EXISTS public.many_type_confectionery_table_has_many_confectionery_table CASCADE;
CREATE TABLE public.many_type_confectionery_table_has_many_confectionery_table (
	"type_confectionery_ID_type_confectionery_table" integer NOT NULL,
	"confectionery_ID_confectionery_table" integer NOT NULL,
	CONSTRAINT many_type_confectionery_table_has_many_confectionery_table_pk PRIMARY KEY ("type_confectionery_ID_type_confectionery_table","confectionery_ID_confectionery_table")
);
-- ddl-end --

-- object: type_confectionery_table_fk | type: CONSTRAINT --
-- ALTER TABLE public.many_type_confectionery_table_has_many_confectionery_table DROP CONSTRAINT IF EXISTS type_confectionery_table_fk CASCADE;
ALTER TABLE public.many_type_confectionery_table_has_many_confectionery_table ADD CONSTRAINT type_confectionery_table_fk FOREIGN KEY ("type_confectionery_ID_type_confectionery_table")
REFERENCES public.type_confectionery_table ("type_confectionery_ID") MATCH FULL
ON DELETE RESTRICT ON UPDATE CASCADE;
-- ddl-end --

-- object: confectionery_table_fk | type: CONSTRAINT --
-- ALTER TABLE public.many_type_confectionery_table_has_many_confectionery_table DROP CONSTRAINT IF EXISTS confectionery_table_fk CASCADE;
ALTER TABLE public.many_type_confectionery_table_has_many_confectionery_table ADD CONSTRAINT confectionery_table_fk FOREIGN KEY ("confectionery_ID_confectionery_table")
REFERENCES public.confectionery_table ("confectionery_ID") MATCH FULL
ON DELETE RESTRICT ON UPDATE CASCADE;
-- ddl-end --

-- object: supplier_table_fk | type: CONSTRAINT --
-- ALTER TABLE public.confectionery_table DROP CONSTRAINT IF EXISTS supplier_table_fk CASCADE;
ALTER TABLE public.confectionery_table ADD CONSTRAINT supplier_table_fk FOREIGN KEY ("supplier_ID_supplier_table")
REFERENCES public.supplier_table ("supplier_ID") MATCH FULL
ON DELETE SET NULL ON UPDATE CASCADE;
-- ddl-end --

-- object: owner_table_fk | type: CONSTRAINT --
-- ALTER TABLE public.supplier_table DROP CONSTRAINT IF EXISTS owner_table_fk CASCADE;
ALTER TABLE public.supplier_table ADD CONSTRAINT owner_table_fk FOREIGN KEY ("owner_ID_owner_table")
REFERENCES public.owner_table ("owner_ID") MATCH FULL
ON DELETE SET NULL ON UPDATE CASCADE;
-- ddl-end --

-- object: supplier_table_uq | type: CONSTRAINT --
-- ALTER TABLE public.supplier_table DROP CONSTRAINT IF EXISTS supplier_table_uq CASCADE;
ALTER TABLE public.supplier_table ADD CONSTRAINT supplier_table_uq UNIQUE ("owner_ID_owner_table");
-- ddl-end --


