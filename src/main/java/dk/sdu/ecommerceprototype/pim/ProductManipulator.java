package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static org.postgresql.jdbc.EscapedFunctions.INSERT;

class ProductManipulator {

    Connection connection = DatabaseConnection.getInstance().getSqlConnection();


    public void create(String name, String description, String category, double price) throws SQLException {
        PreparedStatement insertStatement = connection.prepareStatement("INSERT INTO product (name, description, Category) VALUES (?, ?, ?)");
        insertStatement.setString(1, name);
        insertStatement.setString(2, description);
        insertStatement.setString(3, category);
        insertStatement.execute();

        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM product WHERE name = ? AND description = ? AND Category = ?");
        queryStatement.setString(1, name);
        queryStatement.setString(2, description);
        queryStatement.setString(3, category);
        ResultSet queryResultSet = queryStatement.executeQuery();

        if (queryResultSet.next()) {
            PreparedStatement insertStatement2 = connection.prepareStatement("INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (?, ?, ?, ?, ?)");
            insertStatement2.setInt(1, queryResultSet.getInt(1));
            insertStatement2.setDouble(2, price);
            insertStatement2.setDouble(3, 1);
            insertStatement2.setDouble(4, price*1);
            insertStatement2.setBoolean(5, false);
            insertStatement2.execute();

            PreparedStatement queryStatement2 = connection.prepareStatement("SELECT * FROM Prices WHERE product_ID = ? AND basePrice = ? AND discount = ? AND obsolete = false");
            queryStatement2.setInt(1, queryResultSet.getInt(1));
            queryStatement2.setDouble(2, price);
            queryStatement2.setDouble(3, 1);
            ResultSet queryResultSet2 = queryStatement2.executeQuery();

            if (queryResultSet2.next()) {
                PreparedStatement insertStatement3 = connection.prepareStatement("INSERT INTO Representation(product_ID, price_ID) VALUES (?, ?)");
                insertStatement3.setInt(1, queryResultSet.getInt(1));
                insertStatement3.setInt(2, queryResultSet2.getInt(1));
                insertStatement3.execute();
            }
        }

    }

    public void create(String name, String description, String category, double price, double discount) throws SQLException {
        PreparedStatement insertStatement = connection.prepareStatement("INSERT INTO product (name, description, Category) VALUES (?, ?, ?)");
        insertStatement.setString(1, name);
        insertStatement.setString(2, description);
        insertStatement.setString(3, category);
        insertStatement.execute();

        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM product WHERE name = ? AND description = ? AND Category = ?");
        queryStatement.setString(1, name);
        queryStatement.setString(2, description);
        queryStatement.setString(3, category);
        ResultSet queryResultSet = queryStatement.executeQuery();

        if (queryResultSet.next()) {
            PreparedStatement insertStatement2 = connection.prepareStatement("INSERT INTO Prices(product_ID, basePrice, discount, actualPrice, obsolete) VALUES (?, ?, ?, ?, ?)");
            insertStatement2.setInt(1, queryResultSet.getInt(1));
            insertStatement2.setDouble(2, price);
            insertStatement2.setDouble(3, discount);
            insertStatement2.setDouble(4, price*discount);
            insertStatement2.setBoolean(5, false);
            insertStatement2.execute();

            PreparedStatement queryStatement2 = connection.prepareStatement("SELECT * FROM Prices WHERE product_ID = ? AND basePrice = ? AND discount = ? AND obsolete = false");
            queryStatement2.setInt(1, queryResultSet.getInt(1));
            queryStatement2.setDouble(2, price);
            queryStatement2.setDouble(3, discount);
            ResultSet queryResultSet2 = queryStatement2.executeQuery();

            if (queryResultSet2.next()) {
                PreparedStatement insertStatement3 = connection.prepareStatement("INSERT INTO Representation(product_ID, price_ID) VALUES (?, ?)");
                insertStatement3.setInt(1, queryResultSet.getInt(1));
                insertStatement3.setInt(2, queryResultSet2.getInt(1));
                insertStatement3.execute();
            }
        }

    }

    public List<Product> getAllProducts() throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE obsolete = false");
        ResultSet queryResultSet = queryStatement.executeQuery();
        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(1), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }

    public List<Product> internalGetAllProducts() throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE obsolete = false");
        ResultSet queryResultSet = queryStatement.executeQuery();
        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(2), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }

    public Product getProduct(int id) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE id = ? AND obsolete = false");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        while (queryResultSet.next()) {
            return new Product(queryResultSet.getInt(1), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8));
        }
        return null;
    }

    public Product internalGetProduct(int id) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE product_id = ? AND obsolete = false");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        while (queryResultSet.next()) {
            return new Product(queryResultSet.getInt(2), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8));
        }
        System.out.println(queryResultSet.getInt(1));
        return null;
    }

    public boolean delete(int id) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM Representation WHERE product_id = ?");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement callStatement = connection.prepareStatement("CALL delete_from_representation(?)");
            callStatement.setInt(1, id);
            callStatement.execute();
            return true;
        }
        return false;
    }

    public void updateName(int id, String name) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM product WHERE id = ?");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement insertStatement = connection.prepareStatement("UPDATE product SET (name = ?) WHERE id = ?");
            insertStatement.setInt(2, id);
            insertStatement.setString(1, name);
            insertStatement.execute();
        } else {
            System.out.println("Error: No record found with id " + id);
        }
    }

    public void updateDescription(int id, String description) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM product WHERE id = ?");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement insertStatement = connection.prepareStatement("UPDATE product SET (description = ?) WHERE id = ?");
            insertStatement.setInt(2, id);
            insertStatement.setString(1, description);
            insertStatement.execute();
        } else {
            System.out.println("Error: No record found with id " + id);
        }
    }

    public void updateCategory(int id, String category) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM product WHERE id = ?");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement insertStatement = connection.prepareStatement("UPDATE product SET (Category = ?) WHERE id = ?");
            insertStatement.setInt(2, id);
            insertStatement.setString(1, category);
            insertStatement.execute();
        } else {
            System.out.println("Error: No record found with id " + id);
        }
    }

    public void updatePrice(int id, double price) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM Prices WHERE product_ID = ? AND obsolete = false");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement insertStatement = connection.prepareStatement("CALL update_price_baseprice(?, ?)");
            insertStatement.setInt(1, id);
            insertStatement.setDouble(2, price);
            insertStatement.execute();
        } else {
            System.out.println("Error: No record found with id " + id);
        }
    }

    public void updateDiscount(int id, double discount) throws SQLException {
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM Prices WHERE product_ID = ? AND obsolete = false");
        queryStatement.setInt(1, id);
        ResultSet queryResultSet = queryStatement.executeQuery();
        if (queryResultSet.next()) {
            PreparedStatement insertStatement = connection.prepareStatement("CALL update_price_discount(?, ?)");
            insertStatement.setInt(1, id);
            insertStatement.setDouble(2, discount);
            insertStatement.execute();
        } else {
            System.out.println("Error: No record found with id " + id);
        }
    }
}
