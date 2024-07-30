-- MATCH FULL: Это означает, что все столбцы внешнего ключа должны быть равны соответствующим столбцам в родительском ключе для того, чтобы действие удаления или обновления было выполнено.
-- ON DELETE SET NULL: Это означает, что при удалении записи в родительской таблице, значение внешнего ключа в дочерней таблице будет установлено в NULL.
-- ON UPDATE CASCADE: Это означает, что при обновлении значения в родительской таблице, соответствующее значение в дочерней таблице будет также обновлено.

CREATE TABLE IF NOT EXISTS owner (
    id bigint PRIMARY KEY,
    name varchar(50),
    last_name varchar(50),
    phone_number varchar(50),
    email varchar(50)
);


CREATE TABLE IF NOT EXISTS supplier (
    id bigint PRIMARY KEY,
    name_organization varchar(100),
    address varchar(100),
    id_owner bigint UNIQUE
);


CREATE TABLE IF NOT EXISTS confectionery (
    id bigint PRIMARY KEY,
    name varchar(50),
    price float,
    calories float,
    ingredients varchar(100),
    id_supplier bigint
);


CREATE TABLE IF NOT EXISTS type_confectionery (
    id bigint PRIMARY KEY,
    name varchar(50),
    description varchar(100)
);


CREATE TABLE IF NOT EXISTS many_type_confectionery_has_many_confectionery (
    id bigint PRIMARY KEY,
    id_type_confectionery bigint,
    id_confectionery bigint
);

ALTER TABLE supplier ADD FOREIGN KEY (id_owner) REFERENCES owner (id) MATCH FULL ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE confectionery ADD FOREIGN KEY (id_supplier) REFERENCES supplier (id) MATCH FULL ON DELETE SET NULL ON UPDATE CASCADE;

ALTER TABLE many_type_confectionery_has_many_confectionery ADD FOREIGN KEY (id_type_confectionery) REFERENCES type_confectionery (id) MATCH FULL ON DELETE RESTRICT ON UPDATE CASCADE;
ALTER TABLE many_type_confectionery_has_many_confectionery ADD FOREIGN KEY (id_confectionery) REFERENCES confectionery (id) MATCH FULL ON DELETE RESTRICT ON UPDATE CASCADE;

