package dk.sdu.ecommerceprototype.shop.backend;

import dk.sdu.ecommerceprototype.shop.frontend.CheckoutController;
import dk.sdu.ecommerceprototype.shop.interfaces.OmsInterface;
import dk.sdu.ecommerceprototype.shop.mock.OmsMock;

import java.util.HashMap;

public class Checkout {
    private String paymentOption;
    private Basket basket;
    private String firstName;
    private String lastName;
    private HashMap<String, String> customerAddress;
    private String customerEmail;
    private String customerPaymentInfo;
    private String customerPhoneNumber;
    private String date;
    private String cvc;

    public Checkout(Basket basket, String firstName, String lastName, String customerEmail, HashMap<String,
            String> customerAddress, String customerPhoneNumber, String paymentOption, String customerPaymentInfo, String date, String cvc) {
        this.basket = basket;
        this.firstName = firstName;
        this.lastName = lastName;
        this.customerEmail = customerEmail;
        this.customerAddress = customerAddress;
        this.customerPhoneNumber = customerPhoneNumber;
        this.paymentOption = paymentOption;
        this.customerPaymentInfo = customerPaymentInfo;
        this.date = date;
        this.cvc = cvc;
    }

    public HashMap<Integer, Integer> getBasketContent() {
        return basket.getQuantityList();
    }

    public double getTotalPrice() {
        return basket.getTotalPrice();
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public HashMap<String, String> getCustomerAddress() {
        return customerAddress;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public String getCustomerPaymentInfo() {
        return customerPaymentInfo;
    }

    public String getPaymentOption() {
        return paymentOption;
    }

    public String getCustomerPhoneNumber() {
        return customerPhoneNumber;
    }

    public String getDate() {
        return date;
    }

    public String getCvc() {
        return cvc;
    }
}
