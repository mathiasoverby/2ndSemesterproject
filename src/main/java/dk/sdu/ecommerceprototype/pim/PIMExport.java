package dk.sdu.ecommerceprototype.pim;

import com.google.gson.Gson;
import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PIMExport {
    private static final Logger LOGGER = Logger.getLogger(PIMExport.class.getName());

    public void exportProductsToFile(String filePath) {
        try (FileWriter writer = new FileWriter(filePath, false);
             PreparedStatement queryStatement = DatabaseConnection.getInstance().getSqlConnection().prepareStatement("SELECT * FROM FullProduct WHERE obsolete = false");
             ResultSet resultSet = queryStatement.executeQuery()) {

            Gson gson = new Gson();


            while (resultSet.next()) {
                Product product = new Product(resultSet.getInt(1),
                        resultSet.getString(4),
                        resultSet.getString(5),
                        resultSet.getString(6),
                        resultSet.getDouble(7),
                        resultSet.getDouble(8));
                String json = gson.toJson(product);
                writer.write(json + "\n");
            }

            LOGGER.info("Product information exported successfully.");
        } catch (IOException | SQLException e) {
            LOGGER.log(Level.SEVERE, "Error during product export", e);
        }
    }
}
