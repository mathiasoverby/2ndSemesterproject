package dk.sdu.ecommerceprototype.pim;



import dk.sdu.ecommerceprototype.pim.Obsolete.DummyDatabase;

import java.sql.PreparedStatement;
import java.sql.SQLException;

public class CommandCreate extends BaseCommand implements Command {
    String name;
    String productDescription;
    String category;
    double price;
    int id;

    ProductManipulator productManipulator = new ProductManipulator();

    CommandCreate() {
        description = "Skaber et produkt i databasen. Skriv 'tilføj (id) (navnet) (beskrivelsen) (kategorien) (prisen)'";
    }

    @Override
    public void execute(String command, String[] parameters) {
        if (parameters.length == 5) {
            try {
                id = Integer.parseInt(parameters[0]);
                if (!DummyDatabase.products.containsKey(id)) {
                    name = parameters[1];
                    productDescription = parameters[2];
                    category = parameters[3];
                    price = Double.parseDouble(parameters[4]);
                    productManipulator.create(name, productDescription, category, price);
                } else {
                    System.out.println("Der eksisterer allerede et produkt med den brugte ID. Slet det eksisterende produkt eller brug en anden ID.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Skriv id, navnet, beskrivelsen, kategorien og pris på en genstand, i den rækkefølge når du bruger tilføj kommandoen.");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Skriv id, navnet, beskrivelsen, kategorien og pris på en genstand, i den rækkefølge når du bruger tilføj kommandoen.");
        }
    }
}
