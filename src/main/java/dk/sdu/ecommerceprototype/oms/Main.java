package dk.sdu.ecommerceprototype.oms;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import javafx.application.Application;

import java.sql.*;
import java.util.*;
import java.util.Date;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        initDb();
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        CommandLineInterface cli = new CommandLineInterface(dbConnection);
        cli.processCommand(args);

        // Create an instance of OrderInformationInterfaceImpl
        OrderInformationInterfaceImpl orderInterface = new OrderInformationInterfaceImpl();

        // Generate dummy order
        OrderInformation dummyOrder = generateDummyOrder();

        // Pass the dummy order information to the order interface
        orderInterface.passOrderInformation(dummyOrder);

        // Create an instance of SalesReportGenerator and pass the order interface
        new SalesReportGenerator(orderInterface);

        fetchCustomerOrderDetails();

        // Launch JavaFX application
        Application.launch(SalesReportGUI.class, args);

    }
    private static double fetchPriceForProduct(int productId) {
        return 0.0;
    }
    private static OrderInformation generateDummyOrder() {
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        Connection conn = dbConnection.getSqlConnection();

        // Dummy customer data
        String firstName = "Morten";
        String lastName = "Johansen";
        String email = "Morten@johansen.com";
        String phoneNumber = "11223344";

        // Dummy billing address data
        String billingStreet = "Uvej";
        String billingStreetNumber = "2";
        String billingPostalCode = "5230";

        // Dummy shipping address data
        String shippingStreet = "Ugade";
        String shippingStreetNumber = "5";
        String shippingPostalCode = "5000";

        try {
            // Insert customer information
            String customerSql = "INSERT INTO Customers (firstName, lastName, email, phone_number) VALUES (?, ?, ?, ?)";
            PreparedStatement customerStmt = conn.prepareStatement(customerSql, Statement.RETURN_GENERATED_KEYS);
            customerStmt.setString(1, firstName);
            customerStmt.setString(2, lastName);
            customerStmt.setString(3, email);
            customerStmt.setString(4, phoneNumber);
            customerStmt.executeUpdate();

            ResultSet customerKeys = customerStmt.getGeneratedKeys();
            int customerId = -1;
            if (customerKeys.next()) {
                customerId = customerKeys.getInt(1);
            }

            // Insert billing address
            String billingAddressSql = "INSERT INTO BillingAddresses (street_name, street_number, postal_code) VALUES (?, ?, ?)";
            PreparedStatement billingAddressStmt = conn.prepareStatement(billingAddressSql, Statement.RETURN_GENERATED_KEYS);
            billingAddressStmt.setString(1, billingStreet);
            billingAddressStmt.setString(2, billingStreetNumber);
            billingAddressStmt.setString(3, billingPostalCode);
            billingAddressStmt.executeUpdate();

            ResultSet billingAddressKeys = billingAddressStmt.getGeneratedKeys();
            int billingAddressId = -1;
            if (billingAddressKeys.next()) {
                billingAddressId = billingAddressKeys.getInt(1);
            }

            // Insert shipping address
            String shippingAddressSql = "INSERT INTO ShippingAddresses (street_name, street_number, postal_code) VALUES (?, ?, ?)";
            PreparedStatement shippingAddressStmt = conn.prepareStatement(shippingAddressSql, Statement.RETURN_GENERATED_KEYS);
            shippingAddressStmt.setString(1, shippingStreet);
            shippingAddressStmt.setString(2, shippingStreetNumber);
            shippingAddressStmt.setString(3, shippingPostalCode);
            shippingAddressStmt.executeUpdate();

            ResultSet shippingAddressKeys = shippingAddressStmt.getGeneratedKeys();
            int shippingAddressId = -1;
            if (shippingAddressKeys.next()) {
                shippingAddressId = shippingAddressKeys.getInt(1);
            }

            // Insert order information
            String orderSql = "INSERT INTO Orders (customer_id, billing_address_id, shipping_address_id, order_date) VALUES (?, ?, ?, ?)";
            PreparedStatement orderStmt = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
            orderStmt.setInt(1, customerId);
            orderStmt.setInt(2, billingAddressId);
            orderStmt.setInt(3, shippingAddressId);
            orderStmt.setDate(4, (java.sql.Date) new Date(System.currentTimeMillis()));
            orderStmt.executeUpdate();

            ResultSet orderKeys = orderStmt.getGeneratedKeys();
            int orderId = -1;
            if (orderKeys.next()) {
                orderId = orderKeys.getInt(1);
            }

            // Insert order items
            Map<Integer, Integer> productList = new HashMap<>();
            productList.put(1, 2);
            productList.put(2, 3);

            for (Map.Entry<Integer, Integer> entry : productList.entrySet()) {
                int productId = entry.getKey();
                int quantity = entry.getValue();


                double price = fetchPriceForProduct(productId);

                String orderItemSql = "INSERT INTO OrderItems (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
                PreparedStatement orderItemStmt = conn.prepareStatement(orderItemSql);
                orderItemStmt.setInt(1, orderId);
                orderItemStmt.setInt(2, productId);
                orderItemStmt.setInt(3, quantity);
                orderItemStmt.setDouble(4, price);
                orderItemStmt.executeUpdate();
            }

            // Calculate total price
            double totalPrice = calculateTotalPrice(productList);


        return new OrderInformation("Morten", "Johansen", "morten@johansen.com", "Uvej", "2", "5230", "Ugade", "5", "5000", -1, -1, "11223344", productList, totalPrice, -1, -1, "billing", -1, -1, -1, -1, -1, -1.0, "A", "CS", "CS2", "action", -1, null, null, -1, null, null);

        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        }
    }
        private static double calculateTotalPrice(Map<Integer, Integer> productList) {
        Map<Integer, Double> productPrices = new HashMap<>();
        productPrices.put(1, 10.0); // Product ID 1 price
        productPrices.put(2, 15.0); // Product ID 2 price

        double totalPrice = 0.0;
        for (Map.Entry<Integer, Integer> entry : productList.entrySet()) {
            int productId = entry.getKey();
            int quantity = entry.getValue();
            double price = productPrices.getOrDefault(productId, 0.0); // Get price for product or default to 0.0
            totalPrice += price * quantity;
        }
        return totalPrice;
    }

    private static void initDb() {
        DatabaseConnection dbConnection = DatabaseConnection.getInstance();
        Connection conn = dbConnection.getSqlConnection();
        PreparedStatement stmt;

        try {

            String sql = "CREATE TABLE IF NOT EXISTS Prices (" +
                    "   id SERIAL PRIMARY KEY," +
                    "   product_id INTEGER," +
                    "   price DECIMAL(10, 2));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Customers (" +
                    "   customer_id SERIAL PRIMARY KEY," +
                    "   firstName VARCHAR(100) NOT NULL," +
                    "   lastName VARCHAR(100) NOT NULL," +
                    "   email VARCHAR(100) NOT NULL," +
                    "   phone_number VARCHAR(20) NOT NULL);";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS BillingAddresses (" +
                    "   billing_address_id SERIAL PRIMARY KEY," +
                    "   street_name VARCHAR(255) NOT NULL," +
                    "   street_number VARCHAR(10) NOT NULL," +
                    "   postal_code VARCHAR(10) NOT NULL);";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS ShippingAddresses (" +
                    "   shipping_address_id SERIAL PRIMARY KEY," +
                    "   street_name VARCHAR(255) NOT NULL," +
                    "   street_number VARCHAR(10) NOT NULL," +
                    "   postal_code VARCHAR(10) NOT NULL);";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS CustomerAddresses (" +
                    "   customer_id INT," +
                    "   billing_address_id INT," +
                    "   shipping_address_id INT," +
                    "   PRIMARY KEY (customer_id)," +
                    "   FOREIGN KEY (customer_id) REFERENCES Customers(customer_id)," +
                    "   FOREIGN KEY (billing_address_id) REFERENCES BillingAddresses(billing_address_id)," +
                    "   FOREIGN KEY (shipping_address_id) REFERENCES ShippingAddresses(shipping_address_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Statuses (" +
                    "   status_id SERIAL PRIMARY KEY," +
                    "   status_name VARCHAR(20));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Orders (" +
                    "   order_id SERIAL PRIMARY KEY," +
                    "   customer_id INT," +
                    "billing_address_id INT," +
                    "   shipping_address_id INT," +
                    "   order_date DATE," +
                    "   total_price DECIMAL(10, 2)," +
                    "   status_id INT," +
                    "   FOREIGN KEY (customer_id) REFERENCES Customers(customer_id)," +
                    "   FOREIGN KEY (status_id) REFERENCES Statuses(status_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Inventory (" +
                    "   product_id SERIAL PRIMARY KEY," +
                    "   quantity_in_stock INT,";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS OrderItems (" +
                    "   item_id SERIAL PRIMARY KEY," +
                    "   order_id INT," +
                    "   product_id INT," +
                    "   quantity INT," +
                    "   price DECIMAL(10, 2)," +
                    "   FOREIGN KEY (order_id) REFERENCES Orders(order_id)," +
                    "   FOREIGN KEY (product_id) REFERENCES Inventory(product_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();

            sql = "CREATE OR REPLACE FUNCTION update_inventory()\n" +
                    "RETURNS TRIGGER AS\n" +
                    "$$\n" +
                    "BEGIN\n" +
                    "    IF TG_OP = 'INSERT' THEN\n" +
                    "        UPDATE Inventory\n" +
                    "        SET quantity_in_stock = quantity_in_stock - NEW.quantity\n" +
                    "        WHERE product_id = NEW.product_id;\n" +
                    "    ELSIF TG_OP = 'DELETE' THEN\n" +
                    "        UPDATE Inventory\n" +
                    "        SET quantity_in_stock = quantity_in_stock + OLD.quantity\n" +
                    "        WHERE product_id = OLD.product_id;\n" +
                    "    ELSIF TG_OP = 'UPDATE' THEN\n" +
                    "        UPDATE Inventory\n" +
                    "        SET quantity_in_stock = quantity_in_stock + OLD.quantity - NEW.quantity\n" +
                    "        WHERE product_id = NEW.product_id;\n" +
                    "    END IF;\n" +
                    "    RETURN NULL;\n" +
                    "END;\n" +
                    "$$\n" +
                    "LANGUAGE plpgsql;\n" +
                    "\n" +
                    "CREATE TRIGGER IF NOT EXISTS order_items_trigger\n" +
                    "AFTER INSERT OR UPDATE OR DELETE ON OrderItems\n" +
                    "FOR EACH ROW\n" +
                    "EXECUTE FUNCTION update_inventory();";
            stmt = conn.prepareStatement(sql);
            stmt.execute();

            sql = "CREATE TABLE IF NOT EXISTS Shipping (" +
                    "   shipping_id SERIAL PRIMARY KEY," +
                    "   order_id INT," +
                    "   shipping_address_id INT," +
                    "   shipping_method VARCHAR(50)," +
                    "   FOREIGN KEY (order_id) REFERENCES Orders(order_id)," +
                    "   FOREIGN KEY (shipping_address_id) REFERENCES ShippingAddresses(shipping_address_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Roles (" +
                    "   role_id SERIAL PRIMARY KEY," +
                    "   role_name VARCHAR(50) UNIQUE);";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Users (" +
                    "   user_id SERIAL PRIMARY KEY," +
                    "   username VARCHAR(50) UNIQUE NOT NULL," +
                    "   password VARCHAR(50) NOT NULL," +
                    "   role_id INT," +
                    "   FOREIGN KEY (role_id) REFERENCES Roles(role_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


            sql = "CREATE TABLE IF NOT EXISTS Logs (" +
                    "   log_id SERIAL PRIMARY KEY," +
                    "   timestamp TIMESTAMP," +
                    "   action VARCHAR(255)," +
                    "   user_id INT," +
                    "   FOREIGN KEY (user_id) REFERENCES Users(user_id));";
            stmt = conn.prepareStatement(sql);
            stmt.execute();


        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
        private static void fetchCustomerOrderDetails() {
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            Connection conn = dbConnection.getSqlConnection();


            String sql = "SELECT " +
                    "    c.customer_id, " +
                    "    c.firstName, " +
                    "    c.lastName, " +
                    "    c.email, " +
                    "    c.phone_number, " +
                    "    b.street_name AS billing_street, " +
                    "    b.street_number AS billing_number, " +
                    "    b.postal_code AS billing_postal_code, " +
                    "    s.street_name AS shipping_street, " +
                    "    s.street_number AS shipping_number, " +
                    "    s.postal_code AS shipping_postal_code, " +
                    "    o.order_id, " +
                    "    o.order_date, " +
                    "    oi.product_id, " +
                    "    oi.quantity, " +
                    "    oi.price " +
                    "FROM " +
                    "    Customers c " +
                    "JOIN " +
                    "    CustomerAddresses ca ON c.customer_id = ca.customer_id " +
                    "JOIN " +
                    "    BillingAddresses b ON ca.billing_address_id = b.billing_address_id " +
                    "JOIN " +
                    "    ShippingAddresses s ON ca.shipping_address_id = s.shipping_address_id " +
                    "JOIN " +
                    "    Orders o ON c.customer_id = o.customer_id " +
                    "JOIN " +
                    "    OrderItems oi ON o.order_id = oi.order_id " +
                    "JOIN " +
                    "    Inventory i ON oi.product_id = i.product_id " +
                    "JOIN " +
                    "    Prices p ON oi.product_id = p.product_id " +
                    "WHERE " +
                    "    o.customer_id = c.customer_id " +
                    "ORDER BY " +
                    "    o.order_id;";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {

                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    System.out.println("Customer ID: " + rs.getInt("customer_id"));
                    System.out.println("Name: " + rs.getString("firstName") + " " + rs.getString("lastName"));
                    System.out.println("Email: " + rs.getString("email"));
                    System.out.println("Phone: " + rs.getString("phone_number"));
                    System.out.println("Billing Address: " + rs.getString("billing_street") + " " + rs.getString("billing_number") + ", " + rs.getString("billing_postal_code"));
                    System.out.println("Shipping Address: " + rs.getString("shipping_street") + " " + rs.getString("shipping_number") + ", " + rs.getString("shipping_postal_code"));
                    System.out.println("Order ID: " + rs.getInt("order_id"));
                    System.out.println("Order Date: " + rs.getDate("order_date"));
                    System.out.println("Product ID: " + rs.getInt("product_id"));
                    System.out.println("Quantity: " + rs.getInt("quantity"));
                    System.out.println("Price: " + rs.getBigDecimal("price"));
                    System.out.println("-----------------------------");
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
    }
    }





