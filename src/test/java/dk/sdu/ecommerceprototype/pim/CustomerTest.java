package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.*;

class CustomerTest {

    ProductManipulator productManipulator = new ProductManipulator();
    Search search = new Search();

    Connection connection = DatabaseConnection.getInstance().getSqlConnection();

    @Test
    void externalFindProductsSale() {
        try {
            search.externalFindProductsSale();
        } catch (SQLException e) {
            assertTrue(false);
            throw new RuntimeException(e);
        }
        assertTrue(true);

    }

    @Test
    void permissionsTest() {
        Exception ex = null;
        try {
            PreparedStatement queryStatement = connection.prepareStatement("DELETE FROM Representation WHERE id = 1");
            queryStatement.execute();
        } catch (SQLException e) {
            ex = e;
            System.out.println(e.getMessage());
        }

        assertTrue(ex != null);

    }
}