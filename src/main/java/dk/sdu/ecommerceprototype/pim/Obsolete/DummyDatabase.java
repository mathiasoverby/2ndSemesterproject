package dk.sdu.ecommerceprototype.pim.Obsolete;





import dk.sdu.ecommerceprototype.pim.Product;

import java.util.HashMap;

public class DummyDatabase {
    public static HashMap<Integer, Product> products = new HashMap<>();


    public static void main(String[] args) {
        initializeProducts();
        printProducts();
    }


    public static void initializeProducts() {

    }

    static void printProducts() {
        for (Product product : products.values()) {
            System.out.println(product);
        }
    }
}

