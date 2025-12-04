package dk.sdu.ecommerceprototype.oms;

import java.util.Map;

public class Order {
    public enum Status {
        PENDING,
        PROCESSING,
        DELIVERED
    }

    private Status status;
    private Map<String, Integer> items;

    public Order() {
        this.status = Status.PENDING;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Status getStatus() {

        return status;
    }

    public Map<String, Integer> getItems() {
        return items;
    }
}
