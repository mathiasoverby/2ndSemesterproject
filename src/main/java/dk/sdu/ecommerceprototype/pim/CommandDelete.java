package dk.sdu.ecommerceprototype.pim;

import java.sql.SQLException;

public class CommandDelete  extends BaseCommand implements Command  {
    ProductManipulator productManipulator = new ProductManipulator();

    CommandDelete() {
        description = "Sletter et produkt fra databasen. Skriv 'slet (id)'";
    }
    public void execute(String command, String[] parameters) {
        if (parameters.length == 1) {
            try {
                int id = Integer.parseInt(parameters[0]);
                    productManipulator.delete(id);
            } catch (IllegalArgumentException e) {
                System.out.println("Skriv id'en på et product når du bruger slet kommandoen.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Skriv id'en på et product når du bruger slet kommandoen.");
        }
    }
}
