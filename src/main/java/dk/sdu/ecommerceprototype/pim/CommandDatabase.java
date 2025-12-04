package dk.sdu.ecommerceprototype.pim;

import java.sql.SQLException;
import java.util.Collection;
import java.util.List;

class CommandDatabase extends BaseCommand implements Command{

    ProductManipulator productManipulator = new ProductManipulator();

    CommandDatabase() {
        description = "Printer information om alle produkter i databasen.";
    }

    @Override
    public void execute(String command, String[] parameters) {
        Collection<Product> collection = null;
        try {
            collection = productManipulator.getAllProducts();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        //Prints Database
        for (Product product : collection) {
            System.out.println("Product ID: " + product.getId());
            System.out.println("Product name: " + product.getName());
            System.out.println("Product description: " + product.getDescription());
            System.out.println("Product category: " + product.getCategory());
            System.out.println("Product price: " + product.getPrice() + " DKK");
            System.out.println(" ");
        }
    }
}
