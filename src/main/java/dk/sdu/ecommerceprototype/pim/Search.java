package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

class Search {

    Connection connection = DatabaseConnection.getInstance().getSqlConnection();


    public List<Product> findProducts(double minPrice, double maxPrice) throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE actualPrice BETWEEN ? AND ?");
        queryStatement.setDouble(1, minPrice);
        queryStatement.setDouble(2, maxPrice);
        ResultSet queryResultSet = queryStatement.executeQuery();

        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(2), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }

    public List<Product> externalFindProductsSale() throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE discount != ?");
        queryStatement.setDouble(1, 1);
        ResultSet queryResultSet = queryStatement.executeQuery();

        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(1), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }

    public List<Product> findProducts(String name) throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE name ~* ?");
        queryStatement.setString(1, name);
        ResultSet queryResultSet = queryStatement.executeQuery();

        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(2), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }

    public List<Product> findProductsCategory(String category) throws SQLException {
        List<Product> matchingProducts = new ArrayList<>();
        PreparedStatement queryStatement = connection.prepareStatement("SELECT * FROM FullProduct WHERE Category = ?");
        queryStatement.setString(1, category);
        ResultSet queryResultSet = queryStatement.executeQuery();
        while (queryResultSet.next()) {
            matchingProducts.add(new Product(queryResultSet.getInt(2), queryResultSet.getString(4), queryResultSet.getString(5), queryResultSet.getString(6), queryResultSet.getDouble(7), queryResultSet.getDouble(8)));
        }
        return matchingProducts;
    }
}
