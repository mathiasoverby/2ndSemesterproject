package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import com.google.gson.Gson;


public class PIMImport {
    private static final Logger LOGGER = Logger.getLogger(PIMImport.class.getName());

    ProductManipulator productManipulator = new ProductManipulator();


    public void importProductsFromFile(String filePath) {
        Gson gson = new Gson();
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Product product = gson.fromJson(line, Product.class);
                try {
                    insertProductIntoDatabase(product);
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
            LOGGER.info("Product information imported successfully.");
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error reading file or accessing database", e);
        }
    }


    private void insertProductIntoDatabase(Product product) throws SQLException {
        productManipulator.create(product.getName(), product.getDescription(), product.getCategory(), product.getBasePrice(), product.getSale());
    }
}
