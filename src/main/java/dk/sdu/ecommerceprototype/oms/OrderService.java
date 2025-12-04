package dk.sdu.ecommerceprototype.oms;

public interface OrderService {
    void saveOrder(Order order, Inventory inventory);
}
