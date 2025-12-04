package dk.sdu.ecommerceprototype.shop.backend;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.util.*;
import dk.sdu.ecommerceprototype.pim.Product;

public class Basket {
    private double totalPrice;
    private double discountPrice;
    private ArrayList<Product> listOfProducts;
    private HashMap<Integer, Integer> quantityOfProduct;

    DecimalFormat decimalFormat = new DecimalFormat("0.00");

    public Basket() {
        this.listOfProducts = new ArrayList<>();
        this.quantityOfProduct = new HashMap<>();
    }

    private void incrementQuantityOfProduct(Product product) {
        int oldValue = quantityOfProduct.get(product.getId());
        int newValue = oldValue + 1;
        quantityOfProduct.replace(product.getId(), oldValue, newValue);
    }

    private void decrementQuantityOfProduct(Product product) {
        int oldValue = quantityOfProduct.get(product.getId());
        int newValue = oldValue - 1;
        quantityOfProduct.replace(product.getId(), oldValue, newValue);
    }

    public int getQuantityOfProduct(Product product) {
        return quantityOfProduct.get(product.getId());
    }

    public HashMap<Integer, Integer> getQuantityList() {
        return quantityOfProduct;
    }

    private void calculateTotalPrice() {
        totalPrice = 0;
        for (Product listOfProduct : listOfProducts) {
            totalPrice = totalPrice + listOfProduct.getPrice();
        }
    }

    public int getBasketSize() {
        return listOfProducts.size();
    }

    private void calculateDiscount() {
        discountPrice = 0;
        for (Product product : listOfProducts) {
            discountPrice = discountPrice + (product.getBasePrice() - product.getPrice());
        }
    }

    public double getDiscountPrice() {
        return discountPrice;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void addToBasket(Product product) {
        listOfProducts.add(product);
        calculateTotalPrice();
        calculateDiscount();
        if (!quantityOfProduct.containsKey(product.getId())) {
            quantityOfProduct.put(product.getId(), 1);
        } else {
            incrementQuantityOfProduct(product);
        }
    }

    public void deleteFromBasket(Product product) {
        if (Collections.frequency(listOfProducts, product) >= 2) {
            listOfProducts.remove(product);
            calculateTotalPrice();
            calculateDiscount();
            decrementQuantityOfProduct(product);
        }
    }

    public void deleteAllFromBasket(Product product) {
        listOfProducts.removeIf(productVar -> productVar.equals(product));
        quantityOfProduct.remove(product.getId());
        calculateTotalPrice();
        calculateDiscount();
    }

    public List<Product> getListOfProducts() {
        return listOfProducts;
    }
}