package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;

import java.io.File;

public class NavigationbarController {

    @FXML
    private Button articlesButton;

    @FXML
    private ImageView frontpageImage;

    @FXML
    private Button basketButton;

    @FXML
    private Button frontpageButton;

    @FXML
    private Button searchButton;

    @FXML
    private TextField searchField;

    @FXML
    private ImageView articlesImage;

    @FXML
    private ImageView searchImage;

    @FXML
    private ImageView basketImage;

    @FXML
    private Label cartAmountLabel;

    private PrimaryController primaryController;

    private ShopLogic shopLogic = ShopLogic.getInstance();


    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    public void initialize() {
        frontpageImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/arnesElectronucs.png").toURI().toString()));
        articlesImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/letter.png").toURI().toString()));
        searchImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/search.png").toURI().toString()));
        basketImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/shopping-cart.png").toURI().toString()));
        if (!(shopLogic.getBasketSize() == 0)) {
            cartAmountLabel.setText(String.valueOf(shopLogic.getBasketSize()));
        }
    }

    public void updateBasketIcon() {
        cartAmountLabel.setText(String.valueOf(shopLogic.getBasketSize()));
    }

    @FXML
    void navigateToArticles(MouseEvent event) {

    }

    @FXML
    void navigateToBasket(MouseEvent event) {
        primaryController.navigateToBasket();
    }

    @FXML
    void navigateToFrontpage(MouseEvent event) {
        primaryController.navigateToFrontPage();
    }

    @FXML
    void navigateToSearchResults(MouseEvent event) {
        performSearch();
    }

    @FXML
    void search(KeyEvent event) {
        if (event.getCode().toString().equals("ENTER")) {
            performSearch();
        }
    }

    private void performSearch() {
        String searchText = searchField.getText();
        primaryController.navigateToSearchResults(searchText);
    }
}
