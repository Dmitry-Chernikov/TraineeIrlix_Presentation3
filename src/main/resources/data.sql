INSERT INTO owner(id, name, last_name, phone_number, email) VALUES
    (1, 'Jon', 'Ren',   '555-555-5555', 'jon_ren@rupost.com'),
    (2, 'Jane', 'Doe',  '555-555-5556', 'jane_doe@rupost.com'),
    (3, 'John', 'Kirk', '555-555-5557', 'john_kirk@rupost.com')
ON CONFLICT (id) DO NOTHING;

INSERT INTO supplier(id, name_organization, address, id_owner) VALUES
    (1, 'ITECO', 'Russia', 1),
    (2, 'Limoniy', 'Anglia', 2),
    (3, 'Samsung', 'Singapur', 3)
ON CONFLICT (id) DO NOTHING;

INSERT INTO confectionery(id, name, price, calories, ingredients,  id_supplier) VALUES
    (1, 'Chocolate', 100, 99, 'Milk', 1),
    (2, 'Candy', 50, 50, 'Caramel', 3),
    (3, 'Cake', 200, 100, 'Sugar', 2)
ON CONFLICT (id) DO NOTHING;

INSERT INTO type_confectionery(id, name, description) VALUES
    (1, 'Sugar', 'Chocolate'),
    (2, 'Flour', 'Candy')
ON CONFLICT (id) DO NOTHING;

INSERT INTO many_type_confectionery_has_many_confectionery (id, id_type_confectionery, id_confectionery) VALUES
    (1,1,1),
    (2,1,2),
    (3,2,3)
ON CONFLICT (id) DO NOTHING;

-- Проверка существования данных перед вставкой
/*DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM owner WHERE 1=1) THEN
        INSERT INTO owner(id, name, last_name, phone_number, email)
        VALUES (1, 'Jon', 'Ren', '555-555-5555', 'jon_ren@rupost.com'),
               (2, 'Jane', 'Doe', '555-555-5556', 'jane_doe@rupost.com'),
               (3, 'John', 'Kirk', '555-555-5557', 'john_kirk@rupost.com');
    END IF;
END $;*/