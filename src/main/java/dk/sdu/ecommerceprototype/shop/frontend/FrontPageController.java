package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.shop.backend.Category;
import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FrontPageController {

    @FXML
    private Label labelSales;

    @FXML
    private ImageView adOneImage;

    @FXML
    private ImageView adTwoImage;

    @FXML
    private VBox productsOnSaleVBox;

    @FXML
    private PrimaryController primaryController;

    @FXML
    private ListView<String> listOfCategories = new ListView<>();

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    public void initialize() {
//      List<String> categoryNames = shopLogic.getCategories().stream().map(Category::getName).toList();
//      listOfCategories.getItems().addAll(categoryNames);

        List<String> categoryNames = new ArrayList<>();
//        for (String category : shopLogic.getCategories()) {
 //           categoryNames.add(category);
//        }
        listOfCategories.getItems().addAll(categoryNames);
        adOneImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/ad1.png").toURI().toString()));
        adTwoImage.setImage(new Image(new File("src/main/java/dk/sdu/ecommerceprototype/shop/images/ad2.png").toURI().toString()));
    }

    public void update() {
        List<Product> productsOnSale = shopLogic.getProductsBySale();
        for (int i = 0; i < productsOnSale.size(); i++) {
            FXMLLoader productLoader = new FXMLLoader(Root.getFxmlFile("shop/productInList.fxml"));
            try {
                HBox hbox = productLoader.load();
                ProductInListController productInListController = productLoader.getController();
                productInListController.setData(productsOnSale.get(i));
                productsOnSaleVBox.getChildren().add(hbox);
                productInListController.setPrimaryController(primaryController);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    void openCategory(MouseEvent event) {
        String category = listOfCategories.getSelectionModel().getSelectedItem();
        primaryController.navigateToCategoryResult(category);
    }
}