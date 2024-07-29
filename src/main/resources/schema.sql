-- object: public.owner | type: TABLE --
-- DROP TABLE IF EXISTS public.owner;
CREATE TABLE IF NOT EXISTS public.owner (
	id bigint NOT NULL,
	name varchar(50),
	last_name varchar(50),
	phone_number varchar(50),
	email varchar(50),
	supplier_id bigint,
	CONSTRAINT owner_pkey PRIMARY KEY (id)
)
TABLESPACE pg_default;
-- ddl-end --
ALTER TABLE IF EXISTS public.owner OWNER TO admin;
-- ddl-end --


-- object: public.Supplier | type: TABLE --
-- DROP TABLE IF EXISTS public.Supplier;
CREATE TABLE IF NOT EXISTS public.supplier (
	id bigint NOT NULL,
	name_organization varchar(50),
	address varchar(100),
	id_owner bigint,
	CONSTRAINT supplier_pk PRIMARY KEY (id)
)
TABLESPACE pg_default;
-- ddl-end --
ALTER TABLE IF EXISTS public.supplier OWNER TO admin;
-- ddl-end --


-- object: public.confectionery | type: TABLE --
-- DROP TABLE IF EXISTS public.confectionery;
CREATE TABLE IF NOT EXISTS public.confectionery (
	id bigint NOT NULL,
	name varchar(50),
	price float,
	calories float,
	ingredients varchar(100),
	id_supplier bigint,
	CONSTRAINT confectionery_pk PRIMARY KEY (id)
)
TABLESPACE pg_default;
-- ddl-end --
ALTER TABLE IF EXISTS public.confectionery OWNER TO admin;
-- ddl-end --


-- object: public.type_confectionery | type: TABLE --
-- DROP TABLE IF EXISTS public.type_confectionery;
CREATE TABLE IF NOT EXISTS public.type_confectionery (
	id bigint NOT NULL,
	name varchar(50),
	description varchar(100),
	CONSTRAINT type_confectionery_pk PRIMARY KEY (id)
)
TABLESPACE pg_default;
-- ddl-end --
ALTER TABLE IF EXISTS public.type_confectionery OWNER TO admin;
-- ddl-end --