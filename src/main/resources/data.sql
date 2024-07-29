INSERT INTO public.owner(
	id, name, last_name, phone_number, mail,  supplier_id)
	VALUES  (0, 'Jon', 'Ren',   '555-555-5555', 'jon_ren@rupost.com',2),
            (1, 'Jane', 'Doe',  '555-555-5555', 'jane_doe@rupost.com',1),
            (2, 'John', 'Kirk', '555-555-5555', 'john_kirk@rupost.com',0),


INSERT INTO public.supplier(
	id, name_organization, address, id_owner)
	VALUES  (0, ITECO, Russia, 2),
	        (1, Limoniy, Anglia, 1),
	        (2, Samsung, Singapur, 0);

INSERT INTO public.confectionery(
	id, name, price, calories, ingredients,  supplier_id)
	VALUES  (0, 'Chocolate', 100, 99, 'Milk', 1),
	        (1, 'Candy', 50, 50, 'Caramel', 2),
	        (2, 'Cake', 200, 100, 'Sugar', 2);

INSERT INTO public.type_confectionery(
	id, description, name)
	VALUES  (0, 'Sugar', 'Chocolate'),
            (1, 'Flour', 'Candy');
