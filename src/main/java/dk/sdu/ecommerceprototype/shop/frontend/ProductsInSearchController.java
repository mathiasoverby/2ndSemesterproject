package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;

import java.io.File;

public class ProductsInSearchController {

    @FXML
    private Button buyButton;

    @FXML
    private Button infoButton;

    @FXML
    private Label priceLabel;

    @FXML
    private ImageView productImage;

    @FXML
    private Label productNameLabel;

    @FXML
    private Label saleLabel;

    @FXML
    private Label shortDescriptionLabel;

    @FXML
    private Label stockLabel;

    @FXML
    private ImageView addToBasketImage;

    @FXML
    private ImageView productInfoImage;

    Product product;

    PrimaryController primaryController;
    ShopLogic shopLogic = ShopLogic.getInstance();

    public void setData(Product product) {
        priceLabel.setText((product.getPrice()) + " DKK");
        if (!(product.getSale() == 1)) {
            saleLabel.setText((product.getSale()) + " DKK");
            saleLabel.setStyle("-fx-text-fill: red");
        } else {
            saleLabel.setVisible(false);
        }
        productImage.setImage(shopLogic.getMedia(product.getId()).get(0).asFxImage());
        productNameLabel.setText(product.getName());
        shortDescriptionLabel.setText(product.getDescription());
        this.product = product;
        stockLabel.setText(String.valueOf(shopLogic.getStock(product.getId())));
        addToBasketImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/add-to-cart.png").toURI().toString()));
        productInfoImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/info.png").toURI().toString()));
    }

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    @FXML
    void addToBasket(MouseEvent event) {
        shopLogic.addToBasket(product);
    }

    @FXML
    void goToDetailedProduct(MouseEvent event) {
        primaryController.navigateToDetailedProduct(product.getId());
    }

}
