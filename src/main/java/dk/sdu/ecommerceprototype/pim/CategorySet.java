package dk.sdu.ecommerceprototype.pim;

import java.util.HashSet;
import java.util.Set;

public class CategorySet {
    static Set<String> categorySet;

    public CategorySet() {
        categorySet = new HashSet<>();
    }

    public boolean categoryExists(String category) {
        return categorySet.contains(category);
    }

    public void createCategory(String category) {
        if (!categoryExists(category)) {
            categorySet.add(category);
        } else {
            System.out.println("Category already exists.");
        }
    }

    public void deleteCategory(String category) {
        categorySet.remove(category);
    }

    public void updateCategory(String oldCategory, String newCategory) {
        if (categoryExists(oldCategory)) {
            if (!categoryExists(newCategory)) {
                categorySet.remove(oldCategory);
                categorySet.add(newCategory);
            } else {
                System.out.println("New category already exists.");
            }
        } else {
            System.out.println("Old category does not exist.");
        }
    }

    public void showAllCategories() {
        System.out.println(categorySet);
    }
}
