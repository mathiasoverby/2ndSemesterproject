package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.pim.Obsolete.DummyDatabase;

import java.sql.SQLException;
import java.util.Objects;

public class CommandUpdate extends BaseCommand implements Command {
    String temp;
    String name;
    String productDescription;
    String category;
    double price;
    int id;

    ProductManipulator productManipulator = new ProductManipulator();

    CommandUpdate() {
       description = "Opdaterer navnet, beskrivelsen og kategorien på et produkt. Skriv 'opdater (id) (navn) (beskrivelse) (kategori)'. Skriv 'same' ved de parametre, som du ikke vil ændre.";
    }

    @Override
    public void execute(String command, String[] parameters) {
        if (parameters.length == 4) {
            try {
                id = Integer.parseInt(parameters[0]);
                name = parameters[1];
                if (Objects.equals(name, "same")) {
                    name = DummyDatabase.products.get(id).getName();
                }
                productDescription = parameters[2];
                if (Objects.equals(productDescription, "same")) {
                    productDescription = DummyDatabase.products.get(id).getDescription();
                }
                category = parameters[3];
                if (Objects.equals(category, "same")) {
                    category = DummyDatabase.products.get(id).getCategory();
                }
                if (categoryExists(id, category)) {
                    System.out.println("En kategori med dette navn/id eksisterer allerede.");
                    return;
                }
                productManipulator.updateName(id, name);
                productManipulator.updateDescription(id, description);
                productManipulator.updateCategory(id, category);

            } catch (NumberFormatException e) {
                System.out.println("Ugyldigt id format. Skriv venligst et heltal som id.");
            } catch (SQLException e) {
                throw new RuntimeException(e);

            } catch (IllegalArgumentException e) {
                System.out.println("Skriv id'en på genstanden du vil opdatere. Skriv derefter den opdaterede navn, beskrivelse og kategori når du bruger opdater kommandoen.");

                throw new RuntimeException(e);
            }
        } else {
            System.out.println("Skriv id'en på genstanden du vil opdatere. Skriv derefter den opdaterede navn, beskrivelse og kategori når du bruger opdater kommandoen.");
        }
    }

    private boolean categoryExists(int id, String category) {
if (category == category){
return true;
}else {
return false;
}
    }
}
