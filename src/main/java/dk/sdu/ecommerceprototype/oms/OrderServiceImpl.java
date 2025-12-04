package dk.sdu.ecommerceprototype.oms;

import java.util.Map;
public class OrderServiceImpl implements OrderService {
    @Override
    public void saveOrder(Order order, Inventory inventory) {
        System.out.println("Saving order: " + order);


        // Reduce inventory for each item in the order
        for (Map.Entry<String, Integer> entry : order.getItems().entrySet()) {
            String item = entry.getKey();
            int quantity = entry.getValue();
            boolean success = inventory.removeStock(item, quantity);
            if (!success) {
                System.out.println("Failed to update inventory for item: " + item);

            }
        }
    }

}