-- Database generated with pgModeler (PostgreSQL Database Modeler).
-- pgModeler version: 0.9.4
-- PostgreSQL version: 13.0
-- Project Site: pgmodeler.io
-- Model Author: ---
-- object: admin | type: ROLE --
-- DROP ROLE IF EXISTS admin;
CREATE ROLE IF NOT EXISTS WITH LOGIN SUPERUSER INHERIT CREATEDB CREATEROLE REPLICATION BYPASSRLS PASSWORD 'admin';
--CREATE ROLE admin WITH
--    LOGIN
--    SUPERUSER
--    INHERIT
--    CREATEDB
--    CREATEROLE
--    REPLICATION
--    BYPASSRLS
--	ENCRYPTED PASSWORD 'SCRAM-SHA-256$4096:So9vok03ggpJp5keYQLG7g==$Eo0k+2TJHhP6Ejayb3Y6wARlYusme0SzRy21fRjINhQ=:ndvEo/iKVLW0+Tis1qHz5xzOOfk8R+xMrtjxOIjv8YY=';
-- ddl-end --

-- Database creation must be performed outside a multi lined SQL file.
-- These commands were put in this file only as a convenience.
--
-- object: factory | type: DATABASE --
-- DROP DATABASE IF EXISTS factory;
CREATE DATABASE factory
    OWNER = admin
    ENCODING = 'UTF8'
    LC_COLLATE = 'ru_RU.utf8'
    LC_CTYPE = 'ru_RU.utf8'
    TABLESPACE = pg_default
    CONNECTION LIMIT = -1
    IS_TEMPLATE = False;
-- ddl-end --
COMMENT ON DATABASE factory
    IS 'БД каталога кондитерских изделий';
-- ddl-end --

-- object: public.owner | type: TABLE --
-- DROP TABLE IF EXISTS public.owner;
CREATE TABLE IF NOT EXISTS public.owner (
	"id" bigint NOT NULL,
	name varchar(50),
	last_name varchar(50),
	phone_number varchar(50),
	mail varchar(50),
	CONSTRAINT owner_pk PRIMARY KEY ("id")
)
TABLESPACE pg_default;
-- ddl-end --
COMMENT ON TABLE public.owner IS E'Владелец';
-- ddl-end --
ALTER TABLE public.owner OWNER TO admin;
-- ddl-end --

-- object: public.Supplier | type: TABLE --
-- DROP TABLE IF EXISTS public.Supplier;
CREATE TABLE IF NOT EXISTS public.supplier (
	"id" bigint NOT NULL,
	name_organization varchar(50),
	address varchar(100),
	"id_owner" bigint,
	CONSTRAINT supplier_pk PRIMARY KEY ("id")
)
TABLESPACE pg_default;
-- ddl-end --
COMMENT ON TABLE public.supplier IS E'Поставщик';
-- ddl-end --
ALTER TABLE public.supplier OWNER TO admin;
-- ddl-end --

-- object: public.confectionery | type: TABLE --
-- DROP TABLE IF EXISTS public.confectionery;
CREATE TABLE IF NOT EXISTS public.confectionery (
	"id" bigint NOT NULL,
	name varchar(50),
	price float,
	calories float,
	ingredients varchar(100),
	"di_supplier" bigint,
	CONSTRAINT confectionery_pk PRIMARY KEY ("id")
)
TABLESPACE pg_default;
-- ddl-end --
COMMENT ON TABLE public.confectionery IS E'Кондитерские изделия';
-- ddl-end --
COMMENT ON COLUMN public.confectionery.ingredients IS E'Состав';
-- ddl-end --
ALTER TABLE public.confectionery OWNER TO admin;
-- ddl-end --

-- object: public.type_confectionery | type: TABLE --
-- DROP TABLE IF EXISTS public.type_confectionery;
CREATE TABLE IF NOT EXISTS public.type_confectionery (
	"id" bigint NOT NULL,
	name varchar(50),
	description varchar(100),
	CONSTRAINT type_confectionery_pk PRIMARY KEY ("id")
)
TABLESPACE pg_default;
-- ddl-end --
COMMENT ON TABLE public.type_confectionery IS E'Вид кондитерских изделий\nсахарные \nмучные';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery."id" IS E'id типа издели, первичный ключ';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery.name IS E'Имя типа кондитерского изделия';
-- ddl-end --
COMMENT ON COLUMN public.type_confectionery.description IS E'Описание';
-- ddl-end --
ALTER TABLE public.type_confectionery OWNER TO admin;
-- ddl-end --

-- object: public.many_type_confectionery_has_many_confectionery | type: TABLE --
-- DROP TABLE IF EXISTS public.many_type_confectionery_has_many_confectionery;
CREATE TABLE public.many_type_confectionery_has_many_confectionery (
	"id_type_confectionery" bigint NOT NULL,
	"id_confectionery" bigint NOT NULL,
	CONSTRAINT many_type_confectionery_has_many_confectionery_pk PRIMARY KEY ("id_type_confectionery","id_confectionery")
)
TABLESPACE pg_default;
-- ddl-end --

-- object: type_confectionery_fk | type: CONSTRAINT --
-- ALTER TABLE public.many_type_confectionery_has_many_confectionery DROP CONSTRAINT IF EXISTS type_confectionery_fk CASCADE;
ALTER TABLE public.many_type_confectionery_has_many_confectionery ADD CONSTRAINT type_confectionery_fk FOREIGN KEY ("id_type_confectionery")
REFERENCES public.type_confectionery ("id") MATCH FULL
ON DELETE RESTRICT ON UPDATE CASCADE;
-- ddl-end --

-- object: confectionery_fk | type: CONSTRAINT --
-- ALTER TABLE public.many_type_confectionery_has_many_confectionery DROP CONSTRAINT IF EXISTS confectionery_fk CASCADE;
ALTER TABLE public.many_type_confectionery_has_many_confectionery ADD CONSTRAINT confectionery_fk FOREIGN KEY ("id_confectionery")
REFERENCES public.confectionery ("id") MATCH FULL
ON DELETE RESTRICT ON UPDATE CASCADE;
-- ddl-end --

-- object: supplier_fk | type: CONSTRAINT --
-- ALTER TABLE public.confectionery DROP CONSTRAINT IF EXISTS supplier_fk CASCADE;
ALTER TABLE public.confectionery ADD CONSTRAINT supplier_fk FOREIGN KEY ("id_supplier")
REFERENCES public.supplier ("id") MATCH FULL
ON DELETE SET NULL ON UPDATE CASCADE;
-- ddl-end --

-- object: owner_fk | type: CONSTRAINT --
-- ALTER TABLE public.Supplier DROP CONSTRAINT IF EXISTS owner_fk CASCADE;
ALTER TABLE public.supplier ADD CONSTRAINT owner_fk FOREIGN KEY ("id_owner")
REFERENCES public.owner ("id") MATCH FULL
ON DELETE SET NULL ON UPDATE CASCADE;
-- ddl-end --

-- object: supplier_uq | type: CONSTRAINT --
-- ALTER TABLE public.Supplier DROP CONSTRAINT IF EXISTS supplier_uq CASCADE;
ALTER TABLE public.supplier ADD CONSTRAINT supplier_uq UNIQUE ("id_owner");
-- ddl-end --


