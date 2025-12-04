package dk.sdu.ecommerceprototype.shop.backend;

import dk.sdu.ecommerceprototype.dam.Media;
import dk.sdu.ecommerceprototype.dam.MediaFetcher;
import dk.sdu.ecommerceprototype.dam.interfaces.MediaFetcherInterface;
import dk.sdu.ecommerceprototype.pim.PIMInterface;
import dk.sdu.ecommerceprototype.pim.PIMRetriever;
import dk.sdu.ecommerceprototype.shop.interfaces.OmsInterface;
import dk.sdu.ecommerceprototype.shop.mock.OmsMock;
import dk.sdu.ecommerceprototype.pim.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ShopLogic {
    private Basket basket;

    PIMInterface PIM = PIMRetriever.getInstance();

    MediaFetcherInterface DAM = new MediaFetcher();

    OmsInterface OMS = OmsMock.getInstance();

    private static ShopLogic instance;

    public static ShopLogic getInstance() {
        if (instance == null) {
            instance = new ShopLogic();
        }
        return instance;
    }

    public int getStock(int id) {
        return OMS.getStock(id);
    }

    private ShopLogic() {
        this.basket = new Basket();
    }

    public Basket getBasket() {
        return basket;
    }

    public ArrayList<Media> getMedia(int id) {
        return DAM.getMediaByProductId(id);
    }

    public List<Product> filterSearch() {
        //TODO
        return null;
    }

    public List<Product> sortSearch() {
        //TODO
        return null;
    }

    public void updateBasketIcon() {
        basket.getBasketSize();
    }

    public List<Product> getProductsByName(String search) {
        return PIM.getByName(search);
    }

    public Article getArticle() {
        //TODO
        return null;
    }

    public int getBasketSize() {
        return basket.getBasketSize();
    }

    public List<Product> getProductsByCategory(String category) {
        return PIM.getByCategory(category);
    }

    public List<Product> getProductsBySale() {
        return PIM.getBySale();
    }

    public Set<String> getCategories() {
        return PIM.getAllCategories();
    }

    public Product getProduct(int id) {
        return PIM.getProduct(id);
    }

    public void clearBasket() {
        //TODO
    }

    public boolean checkoutBasket() {
        //TODO
        return false;
    }

    public void addToBasket(Product product) {
        basket.addToBasket(product);
    }

    public List<Product> getBasketContents() {
        return basket.getListOfProducts();
    }

    public void deleteFromBasket(Product product) {
        basket.deleteFromBasket(product);
    }

    public void deleteAllFromBasket(Product product) {
        basket.deleteAllFromBasket(product);
    }

    public double getTotalPrice() {
        return basket.getTotalPrice();
    }

    public void checkoutOrder(Checkout checkout) {
        OMS.sentOrderDetails(checkout.getBasketContent(), checkout.getTotalPrice(), checkout.getFirstName(), checkout.getLastName(), checkout.getCustomerEmail(),
                checkout.getCustomerAddress(), checkout.getCustomerPhoneNumber(), checkout.getPaymentOption(), checkout.getCustomerPaymentInfo(), checkout.getDate(), checkout.getCvc());
    }
}
