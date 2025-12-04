package dk.sdu.ecommerceprototype.shop.interfaces;

import dk.sdu.ecommerceprototype.shop.backend.Category;
import dk.sdu.ecommerceprototype.shop.backend.Product;

import java.util.List;

public interface PimInterface {

    Product getProduct(int id);

    List<Product> getByCategory(String category);

    List<Product> getBySale(String sale);

    List<Product> getByName(String name);

    List<Product> getAllProducts();

    List<Category> getAllCategories();

}