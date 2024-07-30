INSERT INTO owner(id, name, last_name, phone_number, email) VALUES
    (0, 'Jon', 'Ren',   '555-555-5555', 'jon_ren@rupost.com'),
    (1, 'Jane', 'Doe',  '555-555-5555', 'jane_doe@rupost.com'),
    (2, 'John', 'Kirk', '555-555-5555', 'john_kirk@rupost.com');

INSERT INTO supplier(id, name_organization, address, id_owner) VALUES
    (0, 'ITECO', 'Russia', 2),
    (1, 'Limoniy', 'Anglia', 1),
    (2, 'Samsung', 'Singapur', 0);

INSERT INTO confectionery(id, name, price, calories, ingredients,  id_supplier) VALUES
    (0, 'Chocolate', 100, 99, 'Milk', 1),
    (1, 'Candy', 50, 50, 'Caramel', 2),
    (2, 'Cake', 200, 100, 'Sugar', 2);

INSERT INTO type_confectionery(id, name, description) VALUES
    (0, 'Sugar', 'Chocolate'),
    (1, 'Flour', 'Candy');

INSERT INTO many_type_confectionery_has_many_confectionery (id, id_type_confectionery, id_confectionery) VALUES
    (0,0,0),
    (1,0,1),
    (2,1,2);
