package dk.sdu.ecommerceprototype.pim;

public class Product {

    private String name = "Default Name";
    private String Description = "Default description";

    private String Category = "Default Category";

    private int id;

    private double basePrice;
    private double discount;


    public Product(int id, String name, String description, String Category, double price, double discount) {
        this.name = name;
        this.Description = description;
        this.Category = Category;
        this.basePrice = price;
        this.discount = discount;
        this.id = id;

    }

    public String getDescription() {
        return Description;
    }

    public double getPrice() {
        return basePrice*discount;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public double getSale() {
        return discount;
    }

    public String getCategory() {
        return Category;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return "Name: " + name + ", Price: " + basePrice*discount + ", Category: " + Category;
    }
}

