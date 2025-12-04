package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.VBox;
import javafx.scene.image.ImageView;

import java.io.File;

public class OrderConfirmationController {

    ShopLogic shopLogic = ShopLogic.getInstance();

    @FXML
    private Label cityLabel;

    @FXML
    private Label customerEmailLabel;

    @FXML
    private Label customerNameLabel;

    @FXML
    private Label customerPhoneLabel;

    @FXML
    private VBox orderListVBox;

    @FXML
    private Label orderNumberLabel;

    @FXML
    private Label paymentOptionLabel;

    @FXML
    private Label streetLabel;

    @FXML
    private Label totalLabel;

    @FXML
    private ImageView deliveryCarImage;

    @FXML
    private Label totalPriceLabel;

    @FXML
    private Label zipLabel;

    private PrimaryController primaryController;

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    @FXML
    void navigateToFrontpage(ActionEvent event) {
        primaryController.navigateToFrontPage();
    }

    public void initialize() {
        deliveryCarImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/gifs/123.gif").toURI().toString()));
    }
}
