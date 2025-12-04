package dk.sdu.ecommerceprototype.oms;

import java.util.Map;
import java.util.HashMap;

public class OMSInterfaceProvider {
    private static OrderInformationInterface omsProvider = new OrderInformationInterfaceImpl();
    private static Map<String, Integer> currentInventory = new HashMap<>(); // Current inventory information

    public static OrderInformationInterface getInstance() {
        return omsProvider;
    }

    public static void updateInventoryInformation(Map<String, Integer> inventory) {
        currentInventory = inventory;
    }

    public static Map<String, Integer> getCurrentInventory() {
        return currentInventory;
    }


}
