package dk.sdu.ecommerceprototype.oms;

import java.sql.Timestamp;
import java.sql.Date;
import java.util.Map;

public class OrderInformation {

    private final String firstName;
    private final String lastName;
    private final String email;
    private final String phoneNumber;
    private final String billStreetName;
    private final String billStreetNumber;
    private final String billPostalCode;
    private final String shipStreetName;
    private final String shipStreetNumber;
    private final String shipPostalCode;
    private final int billAddressId;
    private final int shipAddressId;
    private final double totalPrice;
    private final int customerId;
    private final int addressId;
    private final String addressType;
    private final int statusId;
    private final int productId;
    private final int quantityInStock;

    private final int orderId;
    private final double price;
    private final String shippingMethod;
    private final String roleName;
    private final String username;
    private final String password;
    private final int roleId;
    private final Timestamp timestamp;
    private final String action;
    private final int userId;
    private final Map<Integer, Integer> productList;
    private final Date orderDate;
    private final String statusName;

    public OrderInformation(String firstName, String lastName, String email,
                            String billStreetName, String billStreetNumber, String billPostalCode,
                            String shipStreetName, String shipStreetNumber, String shipPostalCode,
                            int billAddressId, int shipAddressId,
                            String phoneNumber, Map<Integer, Integer> productList, double totalPrice,
                            int customerId, int addressId, String addressType, int statusId,
                            int productId, int quantityInStock, int reorderLevel,
                            int orderId, double price, String shippingMethod,
                            String roleName, String username, String password, int roleId,
                            Timestamp timestamp, String action, int userId,
                            String statusName, Date orderDate) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.billStreetName = billStreetName;
        this.billStreetNumber = billStreetNumber;
        this.billPostalCode = billPostalCode;
        this.shipStreetName = shipStreetName;
        this.shipStreetNumber = shipStreetNumber;
        this.shipPostalCode = shipPostalCode;
        this.billAddressId = billAddressId;
        this.shipAddressId = shipAddressId;
        this.phoneNumber = phoneNumber;
        this.productList = productList;
        this.totalPrice = totalPrice;
        this.customerId = customerId;
        this.addressId = addressId;
        this.addressType = addressType;
        this.statusId = statusId;
        this.productId = productId;
        this.quantityInStock = quantityInStock;
        this.orderId = orderId;
        this.price = price;
        this.shippingMethod = shippingMethod;
        this.roleName = roleName;
        this.username = username;
        this.password = password;
        this.roleId = roleId;
        this.timestamp = timestamp;
        this.action = action;
        this.userId = userId;
        this.statusName = statusName;
        this.orderDate = orderDate;

    }



    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getBillStreetName() {
        return billStreetName;
    }

    public String getBillStreetNumber() {
        return billStreetNumber;
    }

    public String getBillPostalCode() {
        return billPostalCode;
    }

    public String getShipStreetName() {
        return shipStreetName;
    }

    public String getShipStreetNumber() {
        return shipStreetNumber;
    }

    public String getShipPostalCode() {
        return shipPostalCode;
    }

    public int getBillAddressId() {
        return billAddressId;
    }

    public int getShipAddressId() {
        return shipAddressId;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public int getCustomerId() {
        return customerId;
    }

    public int getAddressId() {
        return addressId;
    }

    public String getAddressType() {
        return addressType;
    }

    public int getStatusId() {
        return statusId;
    }

    public int getProductId() {
        return productId;
    }

    public int getQuantityInStock() {
        return quantityInStock;
    }



    public int getOrderId() {
        return orderId;
    }

    public double getPrice() {
        return price;
    }

    public String getShippingMethod() {
        return shippingMethod;
    }

    public String getRoleName() {
        return roleName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public int getRoleId() {
        return roleId;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public String getAction() {
        return action;
    }

    public int getUserId() {
        return userId;
    }

    public Map<Integer, Integer> getProductList() {
        return productList;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public String getStatusName() {
        return statusName;
    }
}
