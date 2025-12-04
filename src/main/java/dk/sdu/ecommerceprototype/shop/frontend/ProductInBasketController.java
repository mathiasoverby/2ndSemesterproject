package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.File;

public class ProductInBasketController {

    @FXML
    private Label priceLabel;

    @FXML
    private ImageView productImage;

    @FXML
    private Label productNameLabel;

    @FXML
    private TextField quantityTextField;

    @FXML
    private Spinner<Integer> quantitySpinner;

    @FXML
    private Button removeProductButton;

    @FXML
    private Label shortDescriptionLabel;

    @FXML
    private Label stockLabel;

    @FXML
    private ImageView decrementImage;

    @FXML
    private ImageView incrementImage;

    @FXML
    private ImageView productInfoImage;

    @FXML
    private ImageView removeProductImage;

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    private Product product;

    private BasketController basketController;

    public void setBasketController(BasketController basketController) {
        this.basketController = basketController;
    }

    PrimaryController primaryController;

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    @FXML
    void decrementQuantityOfProduct(MouseEvent event) {
        shopLogic.deleteFromBasket(product);
        quantityTextField.setText(String.valueOf(shopLogic.getBasket().getQuantityOfProduct(product)));
        basketController.updateTotalPrice();
        basketController.updateDiscountPrice();
        basketController.updateBasketIcon();
    }

    @FXML
    void incrementQuantityOfProduct(MouseEvent event) {
        shopLogic.addToBasket(product);
        quantityTextField.setText(String.valueOf(shopLogic.getBasket().getQuantityOfProduct(product)));
        basketController.updateTotalPrice();
        basketController.updateDiscountPrice();
        basketController.updateBasketIcon();
    }

    @FXML
    void deleteAllFromBasket(MouseEvent event) {
        shopLogic.deleteAllFromBasket(product);
        basketController.update();
    }

    @FXML
    void goToDetailedProduct(MouseEvent event) {
        primaryController.navigateToDetailedProduct(product.getId());
    }

    public void setData(Product product) {
        if (!(product.getSale() == 1)) {
            priceLabel.setText(String.valueOf(product.getSale()));
            priceLabel.setStyle("-fx-text-fill: red");
        } else {
            priceLabel.setText(String.valueOf(product.getPrice()));
        }
        productImage.setImage(shopLogic.getMedia(product.getId()).get(0).asFxImage());
        incrementImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/up.png").toURI().toString()));
        decrementImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/down.png").toURI().toString()));
        productNameLabel.setText(product.getName());
        shortDescriptionLabel.setText(product.getDescription());
        stockLabel.setText(String.valueOf(shopLogic.getStock(product.getId())));
        this.product = product;
        quantityTextField.setText(String.valueOf(shopLogic.getBasket().getQuantityOfProduct(product)));
        removeProductImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/remove-from-cart.png").toURI().toString()));
        productInfoImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/info.png").toURI().toString()));
    }
}
