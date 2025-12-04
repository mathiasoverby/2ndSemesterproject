package dk.sdu.ecommerceprototype.oms;

import java.util.HashMap;
import java.util.Map;

public class Inventory {
    private Map<String, Integer> stock; // Map of item name to quantity

    public Inventory() {
        this.stock = new HashMap<>();
        initializeInventory();
    }


    public void addStock(String item, int quantity) {
        stock.put(item, stock.getOrDefault(item, 0) + quantity);
    }


    public boolean removeStock(String item, int quantity) {
        if (stock.containsKey(item) && stock.get(item) >= quantity) {
            stock.put(item, stock.get(item) - quantity);
            return true; // Stock successfully removed
        }
        return false; // Insufficient stock
    }


    public void printInventory() {
        System.out.println("Inventory:");
        for (Map.Entry<String, Integer> entry : stock.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }


    private void initializeInventory() {
        OrderInformationInterfaceImpl orderInterface = new OrderInformationInterfaceImpl();
        Map<String, Integer> currentInventory = orderInterface.getCurrentInventory();
        if (currentInventory != null) {
            stock.putAll(currentInventory);
        }
    }


    public int getStock(String item) {
        return stock.getOrDefault(item, 0);
    }
}