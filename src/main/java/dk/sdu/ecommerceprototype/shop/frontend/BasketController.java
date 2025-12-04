package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.util.List;

public class BasketController {

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    private Product product;

    @FXML
    private Button checkoutButton;

    @FXML
    private VBox productsVBox;

    @FXML
    private Label totalPriceLabel;

    @FXML
    private Label discountPriceLabel;

    @FXML
    private ImageView testImage;

    @FXML
    private Label emptyBasketLabel;

    @FXML
    private VBox testVBox;

    @FXML
    private PrimaryController primaryController;

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    List<Product> products;

    public void initialize() {
    }

    public void updateBasketIcon() {
        primaryController.updateBasketIcon();
    }

    public void update() {
        products = shopLogic.getBasketContents();
        productsVBox.getChildren().clear();
        totalPriceLabel.setText(shopLogic.getTotalPrice() + " DKK");
        discountPriceLabel.setText(shopLogic.getBasket().getDiscountPrice() + " DKK");
        discountPriceLabel.setStyle("-fx-text-fill: red");
        if (products.isEmpty()) {
            testImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/cart.png").toURI().toString()));
            testImage.setVisible(true);
            emptyBasketLabel.setVisible(true);
            testVBox.setVisible(true);
        } else {
            for (int i = 0; i < products.size(); i++) {
                testImage.setVisible(false);
                emptyBasketLabel.setVisible(false);
                testVBox.setVisible(false);
                if (!checkIfProductAlreadyExists(products.get(i))) {
                    FXMLLoader basketLoader = new FXMLLoader(Root.getFxmlFile("shop/productInBasket.fxml"));
                    try {
                        HBox hbox = basketLoader.load();
                        ProductInBasketController productInBasketController = basketLoader.getController();
                        productInBasketController.setPrimaryController(primaryController);
                        productInBasketController.setData(products.get(i));
                        productInBasketController.setBasketController(this);
                        productsVBox.getChildren().add(hbox);
                    } catch (IOException e) {
                        throw new RuntimeException(e);
                    }
                }
            }
        }
    }

    @FXML
    void navigateToCheckout(ActionEvent event) {
        primaryController.navigateToCheckout();
    }

    public void updateTotalPrice() {
        totalPriceLabel.setText(shopLogic.getTotalPrice() + " DKK");
    }

    public void updateDiscountPrice() {
        discountPriceLabel.setText(shopLogic.getBasket().getDiscountPrice() + " DKK");
    }

    public boolean checkIfProductAlreadyExists(Product product) {
        for (int i = 0; i < productsVBox.getChildren().size(); i++) {
            HBox firstHBoxIndex = (HBox) productsVBox.getChildren().get(i);
            VBox firstVBoxIndex = (VBox) firstHBoxIndex.getChildren().get(1);
            Label label = (Label) firstVBoxIndex.getChildren().get(0);
            if (label.getText() == product.getName()) {
                return true;
            }
        }
        return false;
    }
}
