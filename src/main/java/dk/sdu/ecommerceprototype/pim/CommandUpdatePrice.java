package dk.sdu.ecommerceprototype.pim;

import java.sql.SQLException;
import java.util.Objects;

public class CommandUpdatePrice extends BaseCommand implements Command {
    double price;
    int id;

    ProductManipulator productManipulator = new ProductManipulator();

    CommandUpdatePrice() {
        description = "Opdaterer prisen på en genstand. Skriv 'prisopdater (id) (pris)'";
    }
    @Override
    public void execute(String command, String[] parameters) {
        if (parameters.length == 2) {
            try {
                id = Integer.parseInt(parameters[0]);
                price = Double.parseDouble(parameters[1]);
                productManipulator.updatePrice(id, price);

            } catch (IllegalArgumentException e) {
                System.out.println("Skriv id'en på genstanden du vil opdatere. Skriv derefter den opdaterede pris når du bruger prisopdater kommandoen");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Skriv id'en på genstanden du vil opdatere. Skriv derefter den opdaterede pris når du bruger prisopdater kommandoen");
        }
    }
}
