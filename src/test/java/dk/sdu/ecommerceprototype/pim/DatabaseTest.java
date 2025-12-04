package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.Assert.assertEquals;

class DatabaseTest {

    ProductManipulator productManipulator = new ProductManipulator();
    Search search = new Search();

    Connection connection = DatabaseConnection.getInstance().getSqlConnection();

    @Test
    void priceUpdate() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            truncutation.execute();
            productManipulator.create("n", "d", "c", 10);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.updatePrice(1, 15);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            Assertions.assertEquals(15, productManipulator.internalGetProduct(1).getBasePrice());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.delete(1);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void categorySearch() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            truncutation.execute();
            productManipulator.create("n", "d", "c", 10);
            productManipulator.create( "n", "d", "c", 10);
            productManipulator.create("n", "d", "s", 10);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            assertEquals(2, search.findProductsCategory("c").size());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.delete(1);
            productManipulator.delete(2);
            productManipulator.delete(3);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void priceSearch() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            truncutation.execute();
            productManipulator.create("n", "d", "c", 10);
            productManipulator.create( "n", "d", "c", 20);
            productManipulator.create( "n", "d", "c", 30);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            assertEquals(2, search.findProducts(9, 25).size());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.delete(1);
            productManipulator.delete(2);
            productManipulator.delete(3);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void saleTest() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            truncutation.execute();
            productManipulator.create("n", "d", "c", 10);
            productManipulator.create( "a", "s", "c", 20);
            productManipulator.create( "n", "d", "c", 30);
            productManipulator.updateDiscount(1, 0.75);
            productManipulator.updateDiscount(2, 0.75);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            assertEquals(2, search.externalFindProductsSale().size());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.delete(1);
            productManipulator.delete(2);
            productManipulator.delete(3);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Test
    void nameSearch() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            truncutation.execute();
            productManipulator.create("ne", "d", "c", 10);
            productManipulator.create( "Na", "d", "c", 20);
            productManipulator.create( "d", "d", "c", 30);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            assertEquals(2, search.findProducts("n").size());
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        try {
            productManipulator.delete(1);
            productManipulator.delete(2);
            productManipulator.delete(3);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Test
    void permissionTest() {
        try {
            PreparedStatement truncutation = connection.prepareStatement("TRUNCATE TABLE Representation, Prices, Product, deletedproduct RESTART IDENTITY");
            productManipulator.create("N","d","c",1);
            PreparedStatement queryStatement = connection.prepareStatement("SELECT FROM Prices WHERE id = 1");
            ResultSet resultSet = queryStatement.executeQuery();
            if (resultSet.next()) {
                PreparedStatement deleteStatement = connection.prepareStatement("DELETE FROM Prices WHERE id = 1");
                deleteStatement.execute();
                ResultSet resultSet2 = queryStatement.executeQuery();
                assertEquals(resultSet2.next(), true);
            } else {
                assertEquals(true, false);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }
}