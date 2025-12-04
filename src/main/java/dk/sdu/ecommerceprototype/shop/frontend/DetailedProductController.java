package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class DetailedProductController {

    @FXML
    private Button addToBasketButton;

    @FXML
    private Label categoryLabel;

    @FXML
    private TextArea detailedDescriptionTextArea;

    @FXML
    private ImageView mediaImageView;

    @FXML
    private Label priceLabel;

    @FXML
    private Label productNameLabel;

    @FXML
    private Label saleLabel;

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    private Product product;

    @FXML
    private PrimaryController primaryController;

    @FXML
    void addToBasket(ActionEvent event) {
        shopLogic.addToBasket(product);
    }

    public void setProduct(int id) {
        product = shopLogic.getProduct(id);
        productNameLabel.setText(product.getName());
        priceLabel.setText(String.valueOf(product.getPrice()));
        detailedDescriptionTextArea.setText(product.getDescription());
        saleLabel.setText(String.valueOf(product.getSale()));
        categoryLabel.setText(product.getCategory());
        mediaImageView.setImage(shopLogic.getMedia(product.getId()).get(0).asFxImage());
    }

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }
}