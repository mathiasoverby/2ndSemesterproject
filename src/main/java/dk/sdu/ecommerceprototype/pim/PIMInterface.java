package dk.sdu.ecommerceprototype.pim;

import java.util.List;
import java.util.Set;

public interface PIMInterface {
    Product getProduct(int id);

    List<Product> getByCategory(String category);

    List<Product> getByPrice(double minPrice, double maxPrice);

    List<Product> getByName(String name);

    List<Product> getAllProducts();

    List<Product> getBySale();

    Set<String> getAllCategories();
}
