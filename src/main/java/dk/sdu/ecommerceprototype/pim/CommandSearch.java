package dk.sdu.ecommerceprototype.pim;

import java.sql.SQLException;
import java.util.List;
import java.util.Objects;

public class CommandSearch extends BaseCommand implements Command {

    double minprice;
    double maxprice;

    Search search = new Search();

    CommandSearch() {
        description = "Finder og printer en liste af de produkter, der passer til det parametre der bliver indtastet. Skriv enten 'søg (minimumpris) (maximumpris)', 'søg (kategori)' eller 'søg (navn)'";
    }
    @Override
    public void execute(String command, String[] parameters) {
        if (parameters.length == 2) {
            try {
                minprice = Double.parseDouble(parameters[0]);
                maxprice = Double.parseDouble(parameters[1]);
                List<Product> list = search.findProducts(minprice, maxprice);

                for (Product product : list) {
                    System.out.println("Product ID: " + product.getId());
                    System.out.println("Product Name: " + product.getName());
                    System.out.println("Product Price: " + product.getPrice());
                    System.out.println(" ");
                }


            } catch (IllegalArgumentException e) {
                System.out.println("Skriv enten 'søg minimumpris maximumpris', 'søg kategori' eller 'søg navn'.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Skriv enten 'søg minimumpris maximumpris', 'søg kategori' eller 'søg navn'.");
        }
    }
}
