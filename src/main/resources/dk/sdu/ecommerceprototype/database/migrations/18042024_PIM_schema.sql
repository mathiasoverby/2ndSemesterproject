DROP VIEW IF EXISTS FullProduct;
DROP TABLE IF EXISTS Representation;
DROP TABLE IF EXISTS deletedproduct;
DROP TABLE IF EXISTS Prices;
DROP TABLE IF EXISTS Product;

CREATE TABLE Product (
	id serial PRIMARY KEY,
	name varchar(100) NOT NULL,
	description varchar(1000),
	Category varchar(100) NOT NULL
);

CREATE TABLE Prices (
	id serial PRIMARY KEY,
	product_ID integer NOT NULL REFERENCES Product(id),
	baseprice float NOT NULL,
    discount float NOT NULL,
    actualPrice float NOT NULL,
	obsolete boolean NOT NULL
);


CREATE TABLE Representation (
	id serial PRIMARY KEY,
	product_ID int REFERENCES Product(id),
	price_ID int REFERENCES Prices(id)
);

CREATE TABLE deletedproduct (
	id serial PRIMARY KEY,
	product_ID int REFERENCES Product(id),
	price_ID int REFERENCES Product(id)
);

TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY;

CREATE INDEX ON Product(id);
CREATE INDEX ON Product(name);
CREATE INDEX ON Product(Category);

CREATE INDEX ON Representation(id);
CREATE INDEX ON Representation(product_ID);
CREATE INDEX ON Representation(price_ID);

CREATE INDEX ON Prices(id);

CREATE OR REPLACE PROCEDURE update_price_baseprice(product_id1 INTEGER, baseprice1 float)
AS $$
DECLARE discount1 float := 0;
DECLARE Repre_ID INTEGER := 0;
DECLARE Price_ID1 INTEGER := 0;
BEGIN 
    SELECT discount INTO discount1 FROM Prices WHERE product_ID = product_id1 AND obsolete = false;
    UPDATE Prices SET obsolete = true WHERE product_ID = product_id1;
	INSERT INTO Prices(Product_id, basePrice, discount, actualPrice, obsolete) VALUES (product_id1, baseprice1, discount1, baseprice1*discount1, false);
	SELECT id INTO Repre_ID FROM Representation WHERE product_ID = product_id1;
	CALL delete_from_representation(Repre_ID);
	SELECT id INTO Price_ID1 FROM Prices WHERE product_ID = product_id1 AND obsolete = false;
	INSERT INTO Representation(Product_id, Price_id) VALUES (Product_id1, Price_ID1);
END; $$
LANGUAGE plpgsql;


CREATE OR REPLACE PROCEDURE update_price_discount(product_id1 INTEGER, discount1 float)
AS $$
DECLARE baseprice1 float := 0;
DECLARE Repre_ID INTEGER := 0;
DECLARE Price_ID1 INTEGER := 0;
BEGIN 
    SELECT baseprice INTO baseprice1 FROM Prices WHERE product_ID = product_id1 AND obsolete = false;
    UPDATE Prices SET obsolete = true WHERE product_ID = product_id1;
	INSERT INTO Prices(Product_id, basePrice, discount, actualPrice, obsolete) VALUES (product_id1, baseprice1, discount1, baseprice1*discount1, false);
	SELECT id INTO Repre_ID FROM Representation WHERE product_ID = product_id1;
	CALL delete_from_representation(Repre_ID);
	SELECT id INTO Price_ID1 FROM Prices WHERE product_ID = product_id1 AND obsolete = false;
	INSERT INTO Representation(Product_id, Price_id) VALUES (Product_id1, Price_ID1);
END; $$
LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE delete_from_representation(Rep_ID INTEGER)
AS $$
DECLARE product_ID1 INTEGER := 0;
DECLARE price_ID1 INTEGER := 0;
BEGIN
    SELECT product_ID INTO product_ID1 FROM Representation WHERE id = Rep_ID;
	SELECT price_ID INTO price_ID1 FROM Representation WHERE id = Rep_ID;
	INSERT INTO deletedproduct(product_ID, price_ID) VALUES (product_ID1, price_ID1);
	DELETE FROM Representation WHERE id = Rep_ID;
END; $$
LANGUAGE plpgsql;

CREATE OR REPLACE PROCEDURE truncutate()
AS $$
BEGIN
    TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY;
END; $$
LANGUAGE plpgsql;

CREATE VIEW FullProduct AS
SELECT * FROM ((SELECT Representation.*, Product.name, Product.description, Product.Category, Prices.baseprice, Prices.discount, Prices.actualprice, Prices.obsolete FROM Product
				INNER JOIN Prices ON product.id = Prices.product_ID 
				INNER JOIN Representation ON prices.id = Representation.price_ID));

SELECT * FROM FullProduct;

SELECT * FROM Representation;


create user pimUser with encrypted password 'pimPassword';

create user customerUser with encrypted password 'customerPassword';


ALTER VIEW FullProduct OWNER TO postgres;

ALTER TABLE Representation OWNER TO postgres;

ALTER TABLE deletedproduct OWNER TO postgres;

ALTER TABLE Product OWNER TO postgres;

ALTER TABLE Prices OWNER TO postgres;

ALTER VIEW FullProduct OWNER TO pimuser;

ALTER TABLE Representation OWNER TO pimuser;

ALTER TABLE deletedproduct OWNER TO pimuser;

ALTER TABLE Product OWNER TO pimuser;

ALTER TABLE Prices OWNER TO pimuser;

REVOKE ALL ON FullProduct FROM pimuser;
REVOKE ALL ON deletedproduct FROM pimuser;
REVOKE ALL ON Product FROM pimuser;
REVOKE ALL ON Prices FROM pimuser;
REVOKE ALL ON Representation FROM pimuser;

REVOKE ALL ON FullProduct FROM customeruser;


GRANT SELECT, UPDATE, INSERT, DELETE, TRUNCATE ON public.Representation TO pimuser;

GRANT SELECT, TRUNCATE ON public.FullProduct TO pimuser;

GRANT INSERT, TRUNCATE ON public.deletedproduct TO pimuser;

GRANT SELECT, UPDATE, INSERT, TRUNCATE ON public.Product TO pimuser;

GRANT SELECT, INSERT, TRUNCATE, UPDATE ON public.Prices TO pimuser;

GRANT SELECT ON FullProduct TO customeruser;




INSERT INTO product (name, description, Category) VALUES ('n', 'd', 'c');
INSERT INTO product (name, description, Category) VALUES ('s', 'j', 'k');
INSERT INTO product (name, description, Category) VALUES ('q', 'r', 't');
INSERT INTO product (name, description, Category) VALUES ('k', 'o', 'l');

SELECT * FROM Product;


INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (1, 2, 1, 2, false);
INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (2, 3, 1, 3, false);
INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (3, 4, 0.75, 3, false);
INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (4, 5, 0.8, 4, false);


INSERT INTO Representation(product_ID, price_ID) VALUES (1, 1);
INSERT INTO Representation(product_ID, price_ID) VALUES (2, 2);
INSERT INTO Representation(product_ID, price_ID) VALUES (3, 3);
INSERT INTO Representation(product_ID, price_ID) VALUES (4, 4);

SELECT * FROM Prices;
    





