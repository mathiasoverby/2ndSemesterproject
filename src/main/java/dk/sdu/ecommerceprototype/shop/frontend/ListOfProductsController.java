package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.pim.Product;
import dk.sdu.ecommerceprototype.shop.backend.ShopLogic;
import dk.sdu.ecommerceprototype.shop.mock.PimMock;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.util.List;

public class ListOfProductsController {

    private final ShopLogic shopLogic = ShopLogic.getInstance();

    @FXML
    private VBox listOfProductsVBox;

    @FXML
    private PrimaryController primaryController;
    List<Product> results;

    public void setPrimaryController(PrimaryController primaryController) {
        this.primaryController = primaryController;
    }

    public void update(List<Product> products) {
        for (int i = 0; i < products.size(); i++) {
            FXMLLoader searchLoader = new FXMLLoader(Root.getFxmlFile("shop/productsInSearch.fxml"));
            try {
                HBox hbox = searchLoader.load();
                ProductsInSearchController productsInSearchController = searchLoader.getController();
                productsInSearchController.setData(products.get(i));
                listOfProductsVBox.getChildren().add(hbox);
                productsInSearchController.setPrimaryController(primaryController);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    void setListView(String search) {
        List<Product> results = shopLogic.getProductsByName(search);
        update(results);
    }

    void setListViewByCategories(String category) {
        List<Product> results = shopLogic.getProductsByCategory(category);
        update(results);
    }
}