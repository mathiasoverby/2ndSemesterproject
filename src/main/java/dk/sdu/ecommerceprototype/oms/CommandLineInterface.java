package dk.sdu.ecommerceprototype.oms;
import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import java.sql.*;
import java.math.BigDecimal;
import java.util.*;
public class CommandLineInterface {
    private Inventory inventory;
    private List<OrderInformation> orders;
    private int orderIdCounter;
    private Scanner scanner;
    private DatabaseConnection dbConnection;
    public CommandLineInterface(DatabaseConnection dbConnection) {
        this.inventory = new Inventory();
        this.orders = new ArrayList<>();
        this.orderIdCounter = 0;
        this.scanner = new Scanner(System.in);
        this.dbConnection = dbConnection;
    }
    public void processCommand(String[] args) {
        if (args.length > 0) {
            switch (args[0]) {
                case "add":
                    processAddCommand(args);
                    break;
                case "order":
                    processOrderCommand(args);
                    break;
                case "remove":
                    processRemoveCommand(args);
                    break;
                case "inventory":
                    inventory.printInventory();
                    break;
                case "orders":
                    printAllOrders();
                    break;
                case "cancel":
                    processCancelCommand(args);
                    break;
                case "process":
                    processProcessCommand(args);
                    break;
                case "deliver":
                    processDeliverCommand(args);
                    break;
                default:
                    System.out.println("Invalid option.");
                    printUsage();
                    break;
            }
        } else {
            interactiveMode();
        }
    }
    private void processDeliverCommand(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: deliver <orderId>");
            return;
        }
        int deliverOrderId = Integer.parseInt(args[1]);
        deliverOrder(deliverOrderId);
    }
    private void processProcessCommand(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: process <orderId>");
            return;
        }
        int processOrderId = Integer.parseInt(args[1]);
        processOrder(processOrderId);
    }
    private void processCancelCommand(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: cancel <orderId>");
            return;
        }
        int orderId = Integer.parseInt(args[1]);
        cancelOrder(orderId);
    }
    private void processRemoveCommand(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: remove <item> <quantity>");
            return;
        }
        String removeItem = args[1];
        int removeQuantity = Integer.parseInt(args[2]);
        boolean success = inventory.removeStock(removeItem, removeQuantity);
        if (success) {
            System.out.println(removeQuantity + " " + removeItem + "(s) removed from inventory.");
        } else {
            System.out.println("Failed to remove " + removeQuantity + " " + removeItem + "(s) from inventory.");
        }
    }
    private void processOrderCommand(String[] args) {
        if (args.length < 13 || (args.length - 11) % 2 != 0) {
            System.out.println("Usage: order <firstName> <lastName> <email> <phone> <billStreetName> <billStreetNumber> <billPostalCode> <shipStreetName> <shipStreetNumber> <shipPostalCode> <item1> <quantity1> <item2> <quantity2> ...");
            return;
        }
        String firstName = args[1];
        String lastName = args[2];
        String email = args[3];
        String phone = args[4];
        String billStreetName = args[5];
        String billStreetNumber = args[6];
        String billPostalCode = args[7];
        String shipStreetName = args[8];
        String shipStreetNumber = args[9];
        String shipPostalCode = args[10];
        Map<Integer, Integer> productList = new HashMap<>();
        for (int i = 11; i < args.length; i += 2) {
            int productId = Integer.parseInt(args[i]);
            int quantity = Integer.parseInt(args[i + 1]);
            productList.put(productId, quantity);
        }
        double totalPrice = calculateTotalPrice(productList);
        OrderInformation order = new OrderInformation(
                "John", "Doe", "john@example.com",
                "123 Main St", "10A", "12345",
                "456 Elm St", "20B", "54321",
                1, 2, (String) "1234567890",
                (Map<Integer, Integer>) new HashMap<Integer, Integer>(), (Double) 0.0,
                1, 2, "home", 1,
                1, 10, 5, 1001,
                29.99, "Express", "Customer",
                "john_doe", "password",
                1, null, "order placed",
                1, "Pending", null);
        orders.add(order);
        insertOrderIntoDatabase(order);
        System.out.println("Order placed for " + firstName + " " + lastName + ".");
    }
    private void processAddCommand(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: add <item> <quantity>");
            return;
        }
        String addItem = args[1];
        int addQuantity = Integer.parseInt(args[2]);
        inventory.addStock(addItem, addQuantity);
        System.out.println(addQuantity + " " + addItem + "(s) added to inventory.");
    }
    private void processOrder(int orderId) {
        OrderInformation order = getOrderById(orderId);
        if (order != null && order.getStatusName().equals("PENDING")) {
            // Set order status to PROCESSING
            // Update order status in database
            System.out.println("Order " + orderId + " is now in processing state.");
        } else if (order == null) {
            System.out.println("Order with ID " + orderId + " not found.");
        } else {
            System.out.println("Cannot process order " + orderId + ". It must be in pending state.");
        }
    }
    private void deliverOrder(int orderId) {
        OrderInformation order = getOrderById(orderId);
        if (order != null && order.getStatusName().equals("PROCESSING")) {
            // Set order status to DELIVERED
            // Update order status in database
            System.out.println("Order " + orderId + " has been delivered.");
        } else if (order == null) {
            System.out.println("Order with ID " + orderId + " not found.");
        } else {
            System.out.println("Cannot deliver order " + orderId + ". It must be in processing state.");
        }
    }
    private OrderInformation getOrderById(int orderId) {
        for (OrderInformation order : orders) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }
    private void cancelOrder(int orderId) {
        OrderInformation cancelledOrder = getOrderById(orderId);
        if (cancelledOrder != null) {
            Map<Integer, Integer> items = cancelledOrder.getProductList();
            for (Map.Entry<Integer, Integer> entry : items.entrySet()) {
                int productId = entry.getKey();
                int quantity = entry.getValue();
                inventory.addStock(String.valueOf(productId), quantity);
            }
            orders.remove(cancelledOrder);
            System.out.println("Order " + orderId + " has been cancelled.");
        } else {
            System.out.println("Order with ID " + orderId + " not found.");
        }
    }
    private void printAllOrders() {
        System.out.println("All Orders:");
        Set<Integer> printedOrderIds = new HashSet<>();
        for (OrderInformation order : orders) {
            int orderId = order.getOrderId();
            if (!printedOrderIds.contains(orderId)) {
                System.out.println("Order ID: " + orderId + " - Status: " + order.getStatusName());
                // Add method to print order details if needed
                printedOrderIds.add(orderId);
            }
        }
    }
    private void interactiveMode() {
        System.out.println("Interactive mode. Enter commands (add, remove, order, inventory, orders, process, deliver, cancel, exit):");
        while (true) {
            System.out.print("> ");
            String command = scanner.nextLine().trim();
            if (command.equalsIgnoreCase("exit")) {
                break;
            }
            String[] tokens = command.split("\\s+");
            if (tokens.length > 0) {
                processCommand(tokens);
            }
        }
    }
    private void printUsage() {
        System.out.println("Usage: java CommandLineInterface <option>");
        System.out.println("Options:");
        System.out.println("add <item> <quantity>: Add item to inventory");
        System.out.println("order <firstName> <lastName> <email> <phone> <billStreetName> <billStreetNumber> <billPostalCode> <shipStreetName> <shipStreetNumber> <shipPostalCode> <item1> <quantity1> <item2> <quantity2> ...: Place an order");
        System.out.println("cancel <orderId>: Cancel an order");
        System.out.println("inventory: Print inventory");
        System.out.println("orders: Show all orders");
        System.out.println("process <orderId>: Process an order");
        System.out.println("deliver <orderId>: Deliver an order");
        System.out.println("exit: Exit the program");
    }
    private void insertOrderIntoDatabase(OrderInformation order) {
        try {
            Connection conn = dbConnection.getSqlConnection();
            conn.setAutoCommit(false); // Start transaction
            // Insert customer information
            String insertCustomerSql = "INSERT INTO Customers (firstName, lastName, email, phone_number) VALUES (?, ?, ?, ?) RETURNING customer_id";
            PreparedStatement customerStatement = conn.prepareStatement(insertCustomerSql);
            customerStatement.setString(1, order.getFirstName());
            customerStatement.setString(2, order.getLastName());
            customerStatement.setString(3, order.getEmail());
            customerStatement.setString(4, order.getPhoneNumber());
            ResultSet customerRs = customerStatement.executeQuery();
            customerRs.next();
            int customerId = customerRs.getInt("customer_id");
            // Insert shipping address
            String insertShippingAddressSql = "INSERT INTO ShippingAddresses (street_name, street_number, postal_code) VALUES (?, ?, ?) RETURNING shipping_address_id";
            PreparedStatement shippingAddressStatement = conn.prepareStatement(insertShippingAddressSql);
            shippingAddressStatement.setString(1, order.getShipStreetName());
            shippingAddressStatement.setString(2, order.getShipStreetNumber());
            shippingAddressStatement.setString(3, order.getShipPostalCode());
            ResultSet shippingAddressRs = shippingAddressStatement.executeQuery();
            shippingAddressRs.next();
            int shippingAddressId = shippingAddressRs.getInt("shipping_address_id");
            // Insert order
            String insertOrderSql = "INSERT INTO Orders (customer_id, order_date, total_price, status_id) VALUES (?, ?, ?, ?) RETURNING order_id";
            PreparedStatement orderStatement = conn.prepareStatement(insertOrderSql);
            orderStatement.setInt(1, customerId);
            orderStatement.setDate(2, order.getOrderDate()); // Assuming getOrderDate() returns a java.sql.Date object
            orderStatement.setBigDecimal(3, BigDecimal.valueOf(order.getTotalPrice()));
            orderStatement.setInt(4, order.getStatusId()); // Assuming getStatusId() returns the ID of the status
            ResultSet orderRs = orderStatement.executeQuery();
            orderRs.next();
            int orderId = orderRs.getInt("order_id");

            // Insert order items

            String insertOrderItemSql = "INSERT INTO OrderItems (order_id, product_id, quantity) VALUES (?, ?, ?)";
            PreparedStatement orderItemStatement = conn.prepareStatement(insertOrderItemSql);
            Map<Integer, Integer> productList = order.getProductList();
            for (Map.Entry<Integer, Integer> entry : productList.entrySet()) {
                int productId = entry.getKey();
                int quantity = entry.getValue();
                orderItemStatement.setInt(1, orderId);
                orderItemStatement.setInt(2, productId);
                orderItemStatement.setInt(3, quantity);
                orderItemStatement.executeUpdate();
            }
            conn.commit(); // Commit transaction
            System.out.println("Order inserted successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private double calculateTotalPrice(Map<Integer, Integer> productList) {
        double totalPrice = 0.0;
        // Calculate total price based on product prices and quantities
        return totalPrice;
    }
}