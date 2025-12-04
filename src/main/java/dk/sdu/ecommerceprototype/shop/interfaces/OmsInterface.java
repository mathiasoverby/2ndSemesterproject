package dk.sdu.ecommerceprototype.shop.interfaces;

import java.util.HashMap;

public interface OmsInterface {

    void sentOrderDetails(HashMap<Integer, Integer> quantityList, double totalPrice, String firstName, String lastName,
                          String customerEmail, HashMap<String, String> customerAddress, String customerPhone, String paymentOption,
                          String paymentInformation, String date, String cvc);

    int getOrderDetails();

    int getStock(int id);
}
