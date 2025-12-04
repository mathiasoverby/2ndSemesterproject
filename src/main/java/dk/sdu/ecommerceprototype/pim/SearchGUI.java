package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.pim.Product;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.SQLException;
import java.util.List;

public class SearchGUI {
    private Search search;

    @FXML
    private TextField nameField, minPriceField, maxPriceField, categoryField;
    @FXML
    private TextArea resultArea;

    public SearchGUI() {
        search = new Search();
    }

    @FXML
    private void initialize() {
        // Initialization code here
    }

    @FXML
    private void performSearch() {
        String name = nameField.getText();
        String category = categoryField.getText();
        double minPrice = parseDouble(minPriceField.getText());
        double maxPrice = parseDouble(maxPriceField.getText());

        try {
            List<Product> products;
            if (!name.isEmpty()) {
                products = search.findProducts(name);
            } else if (!category.isEmpty()) {
                products = search.findProductsCategory(category);
            } else {
                products = search.findProducts(minPrice, maxPrice);
            }

            displayResults(products);
        } catch (SQLException ex) {
            resultArea.setText("Error occurred: " + ex.getMessage());
        }
    }

    @FXML
    private void displayResults(List<Product> products) {
        resultArea.setText("");
        if (products.isEmpty()) {
            resultArea.appendText("No matching products found.");
        } else {
            for (Product product : products) {
                resultArea.appendText(product.toString() + "\n");
            }
        }
    }

    @FXML
    private double parseDouble(String str) {
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException ex) {
            return 0.0;
        }
    }

    public TextField getNameField() {
        return nameField;
    }

    public static void main(String[] args) {
        // Application entry point
    }
}
