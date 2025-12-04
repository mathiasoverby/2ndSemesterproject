-- Your existing schema
CREATE TABLE IF NOT EXISTS Customers (
    customer_id SERIAL PRIMARY KEY,
    first_name VARCHAR(100) NOT NULL,
    last_name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    phone_number VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS BillingAddresses (
    billing_address_id SERIAL PRIMARY KEY,
    street_name VARCHAR(255) NOT NULL,
    street_number VARCHAR(10) NOT NULL,
    postal_code VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS ShippingAddresses (
    shipping_address_id SERIAL PRIMARY KEY,
    street_name VARCHAR(255) NOT NULL,
    street_number VARCHAR(10) NOT NULL,
    postal_code VARCHAR(10) NOT NULL
);

CREATE TABLE IF NOT EXISTS CustomerAddresses (
    customer_id INT REFERENCES Customers(customer_id),
    billing_address_id INT REFERENCES BillingAddresses(billing_address_id),
    shipping_address_id INT REFERENCES ShippingAddresses(shipping_address_id),
    PRIMARY KEY (customer_id)
);

CREATE TABLE IF NOT EXISTS Statuses (
    status_id SERIAL PRIMARY KEY,
    status_name VARCHAR(20) UNIQUE
);

CREATE TABLE IF NOT EXISTS Orders (
    order_id SERIAL PRIMARY KEY,
    customer_id INT REFERENCES Customers(customer_id),
    billing_address_id INT REFERENCES BillingAddresses(billing_address_id),
    shipping_address_id INT REFERENCES ShippingAddresses(shipping_address_id),
    order_date DATE DEFAULT CURRENT_DATE,
    total_price DECIMAL(10, 2),
    status_id INT REFERENCES Statuses(status_id),
    price_id INT REFERENCES Prices(id)  -- Add reference to Prices table
);

CREATE TABLE IF NOT EXISTS Inventory (
    product_id SERIAL PRIMARY KEY,
    product_name VARCHAR(255) NOT NULL,
    quantity_in_stock INT
);

CREATE TABLE IF NOT EXISTS OrderItems (
    item_id SERIAL PRIMARY KEY,
    order_id INT REFERENCES Orders(order_id),
    product_id INT REFERENCES Product(id),
    price_id INT REFERENCES Prices(id),
    quantity INT,
    price DECIMAL(10, 2)
);

CREATE TABLE IF NOT EXISTS Shipping (
    shipping_id SERIAL PRIMARY KEY,
    order_id INT REFERENCES Orders(order_id),
    shipping_address_id INT REFERENCES ShippingAddresses(shipping_address_id),
    shipping_method VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS Roles (
    role_id SERIAL PRIMARY KEY,
    role_name VARCHAR(50) UNIQUE
);

CREATE TABLE IF NOT EXISTS Users (
    user_id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role_id INT REFERENCES Roles(role_id)
);

CREATE TABLE IF NOT EXISTS Logs (
    log_id SERIAL PRIMARY KEY,
    timestamp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    action VARCHAR(255),
    user_id INT REFERENCES Users(user_id)
);

-- Function and Trigger to update inventory
CREATE OR REPLACE FUNCTION update_inventory()
    RETURNS TRIGGER AS
$$
BEGIN
    IF TG_OP = 'INSERT' THEN
        UPDATE Inventory
        SET quantity_in_stock = quantity_in_stock - NEW.quantity
        WHERE product_id = NEW.product_id;
    ELSIF TG_OP = 'DELETE' THEN
        UPDATE Inventory
        SET quantity_in_stock = quantity_in_stock + OLD.quantity
        WHERE product_id = OLD.product_id;
    ELSIF TG_OP = 'UPDATE' THEN
        UPDATE Inventory
        SET quantity_in_stock = quantity_in_stock + OLD.quantity - NEW.quantity
        WHERE product_id = NEW.product_id;
    END IF;
    RETURN NULL;
END;
$$
    LANGUAGE plpgsql;

DO $$
    BEGIN
        IF NOT EXISTS (
            SELECT 1 FROM pg_trigger WHERE tgname = 'order_items_trigger'
        ) THEN
            CREATE TRIGGER order_items_trigger
                AFTER INSERT OR UPDATE OR DELETE ON OrderItems
                FOR EACH ROW
            EXECUTE FUNCTION update_inventory();
        END IF;
    END $$;
