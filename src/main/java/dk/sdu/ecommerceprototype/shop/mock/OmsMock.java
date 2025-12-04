package dk.sdu.ecommerceprototype.shop.mock;

import dk.sdu.ecommerceprototype.shop.backend.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import dk.sdu.ecommerceprototype.shop.interfaces.OmsInterface;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

public class OmsMock implements OmsInterface {

    private static OmsMock OMS;

    public static OmsInterface getInstance() {
        if (OMS == null) {
            OMS = new OmsMock();
        }
        return OMS;
    }

    private OmsMock() {
    }

    private String firstName, lastName, customerEmail, customerPhone, paymentOption, date, cvc;

    private double totalPrice;

    private HashMap<String, String> customerAddress;

    private HashMap<Integer, Integer> quantityList;

    private HashMap<Integer, Integer> stockOfProducts = new HashMap<>() {
        {
            Random random = new Random();
            for (int i = 1; i <= 30; i++) {
                put(i, random.nextInt(100));
            }

        }
    };

    @Override
    public void sentOrderDetails(HashMap<Integer, Integer> quantityList, double totalPrice, String firstName, String lastName,
                                 String customerEmail, HashMap<String, String> customerAddress, String customerPhone, String paymentOption,
                                 String paymentInformation, String date, String cvc) {
        this.quantityList = quantityList;
        this.totalPrice = totalPrice;
        this.firstName = firstName;
        this.lastName = lastName;
        this.customerEmail = customerEmail;
        this.customerAddress = customerAddress;
        this.customerPhone = customerPhone;
        this.paymentOption = paymentOption;
        this.date = date;
        this.cvc = cvc;
    }

    @Override
    public int getOrderDetails() {
        return 0;
    }

    @Override
    public int getStock(int id) {
        return stockOfProducts.get(id);
    }
}
