package dk.sdu.ecommerceprototype.oms;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;

import java.sql.*;
import java.util.Map;
import java.util.HashMap;

public class OrderInformationInterfaceImpl implements OrderInformationInterface {

    public Map<String, Integer> getCurrentInventory() {
        Map<String, Integer> currentInventory = new HashMap<>();

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            conn = dbConnection.getSqlConnection();

            String sql = "SELECT product_id, quantity_in_stock FROM Inventory";
            stmt = conn.prepareStatement(sql);

            // Execute query and process result set
            rs = stmt.executeQuery();
            while (rs.next()) {
                String productName = rs.getString("product_name");
                int quantityInStock = rs.getInt("quantity_in_stock");
                currentInventory.put(productName, quantityInStock);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (rs != null) {
                    rs.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return currentInventory;
    }

    @Override
    public void passOrderInformation(OrderInformation orderInformation) {
        System.out.println("Passing order information to SQL database:");

        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet generatedKeys = null;
        String sql = null;

        try {
            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            conn = dbConnection.getSqlConnection();

            sql = "INSERT INTO BillingAddresses (street_name, street_number, postal_code) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, orderInformation.getBillStreetName());
            stmt.setString(2, orderInformation.getBillStreetNumber());
            stmt.setString(3, orderInformation.getBillPostalCode());
            stmt.executeUpdate();

            // Retrieve generated billing address ID
            generatedKeys = stmt.getGeneratedKeys();
            int billAddressId = -1;
            if (generatedKeys.next()) {
                billAddressId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO CustomerAddresses (customer_id, address_id, address_type) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderInformation.getCustomerId());
            stmt.setInt(2, billAddressId);
            stmt.setString(3, "billing");
            stmt.executeUpdate();


            stmt.setInt(1, orderInformation.getCustomerId());
            stmt.setInt(2, orderInformation.getShipAddressId());
            stmt.setString(3, "shipping");
            stmt.executeUpdate();

            sql = "INSERT INTO Customers (firstName, lastName, email, phone_number) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, orderInformation.getFirstName());
            stmt.setString(2, orderInformation.getLastName());
            stmt.setString(3, orderInformation.getEmail());
            stmt.setString(4, orderInformation.getPhoneNumber());
            stmt.executeUpdate();

            // Retrieve generated customer ID
            generatedKeys = stmt.getGeneratedKeys();
            int customerId = -1;
            if (generatedKeys.next()) {
                customerId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO Inventory (product_id, quantity_in_stock, reorder_level) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderInformation.getProductId());
            stmt.setInt(2, orderInformation.getQuantityInStock());
            stmt.executeUpdate();

            sql = "INSERT INTO Logs (timestamp, action, user_id) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setTimestamp(1, orderInformation.getTimestamp());
            stmt.setString(2, orderInformation.getAction());
            stmt.setInt(3, orderInformation.getUserId());
            stmt.executeUpdate();

            sql = "INSERT INTO OrderItems (order_id, product_id, quantity, price) VALUES (?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderInformation.getOrderId());
            stmt.setInt(2, orderInformation.getProductId());
            stmt.setInt(3, orderInformation.getProductList().get(orderInformation.getProductId()));
            stmt.setDouble(4, orderInformation.getTotalPrice());
            stmt.executeUpdate();

            sql = "INSERT INTO Orders (customer_id, billing_address_id, shipping_address_id, order_date, total_price, status_id) VALUES (?, ?, ?, ?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setInt(1, orderInformation.getCustomerId());
            stmt.setInt(2, orderInformation.getBillAddressId());
            stmt.setInt(3, orderInformation.getShipAddressId());
            stmt.setDate(4, orderInformation.getOrderDate());
            stmt.setDouble(5, orderInformation.getTotalPrice());
            stmt.setInt(6, orderInformation.getStatusId());
            stmt.executeUpdate();

            // Retrieve generated order ID
            generatedKeys = stmt.getGeneratedKeys();
            int orderId = -1;
            if (generatedKeys.next()) {
                orderId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO Prices (product_id, price) VALUES (?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderInformation.getProductId());
            stmt.setDouble(2, orderInformation.getPrice());
            stmt.executeUpdate();

            sql = "INSERT INTO Roles (role_name) VALUES (?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, orderInformation.getRoleName());
            stmt.executeUpdate();

            // Retrieve generated role ID
            generatedKeys = stmt.getGeneratedKeys();
            int roleId = -1;
            if (generatedKeys.next()) {
                roleId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO Shipping (order_id, shipping_address_id, shipping_method) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, orderInformation.getOrderId());
            stmt.setInt(2, orderInformation.getShipAddressId());
            stmt.setString(3, orderInformation.getShippingMethod());
            stmt.executeUpdate();

            sql = "INSERT INTO ShippingAddresses (street_name, street_number, postal_code) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, orderInformation.getShipStreetName());
            stmt.setString(2, orderInformation.getShipStreetNumber());
            stmt.setString(3, orderInformation.getShipPostalCode());
            stmt.executeUpdate();

            // Retrieve generated shipping address ID
            generatedKeys = stmt.getGeneratedKeys();
            int shipAddressId = -1;
            if (generatedKeys.next()) {
                shipAddressId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO Statuses (status_name) VALUES (?)";
            stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            stmt.setString(1, orderInformation.getStatusName());
            stmt.executeUpdate();

            // Retrieve generated status ID
            generatedKeys = stmt.getGeneratedKeys();
            int statusId = -1;
            if (generatedKeys.next()) {
                statusId = generatedKeys.getInt(1);
            }

            sql = "INSERT INTO Users (username, password, role_id) VALUES (?, ?, ?)";
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, orderInformation.getUsername());
            stmt.setString(2, orderInformation.getPassword());
            stmt.setInt(3, orderInformation.getRoleId());
            stmt.executeUpdate();

            System.out.println("Order information inserted into database successfully.");

        } catch (SQLException ex) {
            ex.printStackTrace();
        } finally {
            try {
                if (generatedKeys != null) {
                    generatedKeys.close();
                }
                if (stmt != null) {
                    stmt.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
