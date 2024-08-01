-- MATCH FULL: Это означает, что все столбцы внешнего ключа должны быть равны соответствующим столбцам в родительском ключе для того, чтобы действие удаления или обновления было выполнено.
-- ON DELETE SET NULL: Это означает, что при удалении записи в родительской таблице, значение внешнего ключа в дочерней таблице будет установлено в NULL.
-- ON UPDATE CASCADE: Это означает, что при обновлении значения в родительской таблице, соответствующее значение в дочерней таблице будет также обновлено.

CREATE TABLE IF NOT EXISTS owner (
    id bigint PRIMARY KEY not null ,
    name varchar,
    last_name varchar,
    phone_number varchar,
    email varchar
);


CREATE TABLE IF NOT EXISTS supplier (
    id bigint primary key not null,
    name_organization varchar,
    address varchar,
    id_owner bigint unique
);


CREATE TABLE IF NOT EXISTS confectionery (
    id bigint primary key not null,
    name varchar,
    price float,
    calories float,
    ingredients varchar,
    id_supplier bigint
);


CREATE TABLE IF NOT EXISTS type_confectionery (
    id bigint primary key not null,
    name varchar,
    description varchar
);


CREATE TABLE IF NOT EXISTS many_type_confectionery_has_many_confectionery (
    id bigint primary key not null,
    id_type_confectionery bigint,
    id_confectionery bigint
);

ALTER TABLE supplier ADD FOREIGN KEY (id_owner) REFERENCES owner (id) MATCH FULL ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE confectionery ADD FOREIGN KEY (id_supplier) REFERENCES supplier (id) MATCH FULL ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE many_type_confectionery_has_many_confectionery ADD FOREIGN KEY (id_type_confectionery) REFERENCES type_confectionery (id) MATCH FULL ON DELETE RESTRICT ON UPDATE CASCADE;
ALTER TABLE many_type_confectionery_has_many_confectionery ADD FOREIGN KEY (id_confectionery) REFERENCES confectionery (id) MATCH FULL ON DELETE RESTRICT ON UPDATE CASCADE;

