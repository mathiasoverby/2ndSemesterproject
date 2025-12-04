package dk.sdu.ecommerceprototype.pim;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

class PIM implements PIMInterface {



    public ProductManipulator productManipulator = new ProductManipulator();

    public Search search = new Search();

    public void CreateProduct(String name, String description, String Category, double price){
        try {
            productManipulator.create(name, description, Category, price);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void DeleteProduct(int id) {
        try {
            productManipulator.delete(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void AssignCategory(int id, String category) {
        try {
            productManipulator.updateCategory(id, category);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void UpdateProducts(int id, double price) {
        try {
            productManipulator.updatePrice(id, price);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void CreateCategory(String category) {

    }

    public void DeleteCategory(String category) {

    }

    @Override
    public Product getProduct(int id) {
        try {
            return productManipulator.getProduct(id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Product> getByCategory(String category) {
        try {
            return search.findProductsCategory(category);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> getByPrice(double minPrice, double maxPrice) {
        try {
            return search.findProducts(minPrice, maxPrice);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> getByName(String name) {
        try {
            return search.findProducts(name);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> getAllProducts() {
        try {
            return productManipulator.getAllProducts();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Product> getBySale() {
        try {
            return search.externalFindProductsSale();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Set<String> getAllCategories() {
        return null;
    }
}