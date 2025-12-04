package dk.sdu.ecommerceprototype.shop.backend;

import dk.sdu.ecommerceprototype.shop.interfaces.DamInterface;
import dk.sdu.ecommerceprototype.shop.interfaces.OmsInterface;
import dk.sdu.ecommerceprototype.shop.mock.DamMock;
import dk.sdu.ecommerceprototype.shop.mock.OmsMock;
import javafx.scene.image.Image;

import java.util.List;

public class Product {
    private double price;
    private String name;
    private String shortDescription;
    private String detailedDescription;
    private int id;
    private int mediaID;
    private String sale;
    private List<String> category;

    private OmsInterface OMS = OmsMock.getInstance();


    public Product(double price, String name, int mediaID, String shortDescription, String detailedDescription, int id, String sale, List<String> category) {
        this.price = price;
        this.mediaID = mediaID;
        this.name = name;
        this.shortDescription = shortDescription;
        this.detailedDescription = detailedDescription;
        this.id = id;
        this.sale = sale;
        this.category = category;
    }

    public Product(double price, String name, int id, String sale) {
        this.price = price;
        this.name = name;
        this.id = id;
        this.sale = sale;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getDetailedDescription() {
        return detailedDescription;
    }

    public int getId() {
        return id;
    }

    public int getStock() {
        return OMS.getStock(id);
    }

    public int getMediaID() {
        return mediaID;
    }

    public String getSale() {
        return sale;
    }

    public List<String> getCategories() {
        return category;
    }

    @Override
    public String toString() {
        return name;
    }
}
