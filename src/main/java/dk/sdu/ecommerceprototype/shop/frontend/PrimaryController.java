package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.Root;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.GridPane;

import java.net.URL;

public class PrimaryController {

    @FXML
    private GridPane mainGrid;

    private NavigationbarController navigationbarController;

    public void initialize() {
        URL res = Root.getFxmlFile("shop/navigationbar-view.fxml");
        FXMLLoader navigationBarLoader = new FXMLLoader(res);
        try {
            mainGrid.add(navigationBarLoader.load(), 0, 0);
            NavigationbarController navigationbarController = navigationBarLoader.getController();
            navigationbarController.setPrimaryController(this);
            this.navigationbarController = navigationbarController;
        } catch (Exception e) {
            e.printStackTrace();
        }
        res = Root.getFxmlFile("shop/frontpage-view.fxml");
        FXMLLoader frontPageLoader = new FXMLLoader(res);
        try {
            mainGrid.add(frontPageLoader.load(), 0, 1);
            FrontPageController frontPageController = frontPageLoader.getController();
            frontPageController.setPrimaryController(this);
            frontPageController.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToSearchResults(String search) {
        URL res = Root.getFxmlFile("shop/listofproducts-view.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            Node listofProductsView = fxmlLoader.load();
            mainGrid.add(listofProductsView, 0, 1);
            ListOfProductsController listOfProductsController = fxmlLoader.getController();
            listOfProductsController.setPrimaryController(this);
            listOfProductsController.setListView(search);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Node getNodeByRowColumnIndex(final int row, final int column, GridPane gridPane) {
        Node result = null;
        ObservableList<Node> childrens = gridPane.getChildren();

        for (Node node : childrens) {
            if (GridPane.getRowIndex(node) == row && GridPane.getColumnIndex(node) == column) {
                result = node;
                break;
            }
        }

        return result;
    }

    public void navigateToCategoryResult(String category) {
        URL res = Root.getFxmlFile("shop/listofproducts-view.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            Node listofProductsView = fxmlLoader.load();
            mainGrid.add(listofProductsView, 0, 1);
            ListOfProductsController listOfProductsController = fxmlLoader.getController();
            listOfProductsController.setPrimaryController(this);
            listOfProductsController.setListViewByCategories(category);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToFrontPage() {
        URL res = Root.getFxmlFile("shop/frontpage-view.fxml");
        FXMLLoader frontPageLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            mainGrid.add(frontPageLoader.load(), 0, 1);
            FrontPageController frontPageController = frontPageLoader.getController();
            frontPageController.setPrimaryController(this);
            frontPageController.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToBasket() {
        URL res = Root.getFxmlFile("shop/basket-view.fxml");
        FXMLLoader basketLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            mainGrid.add(basketLoader.load(), 0, 1);
            BasketController basketController = basketLoader.getController();
            basketController.setPrimaryController(this);
            basketController.update();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    void updateBasketIcon() {
        navigationbarController.updateBasketIcon();
    }

    public void navigateToDetailedProduct(int id) {
        URL res = Root.getFxmlFile("shop/detailedproduct-view.fxml");
        FXMLLoader detailedProductLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            mainGrid.add(detailedProductLoader.load(), 0, 1);
            DetailedProductController detailedProductController = detailedProductLoader.getController();
            detailedProductController.setPrimaryController(this);
            detailedProductController.setProduct(id);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToCheckout() {
        URL res = Root.getFxmlFile("shop/checkout-view.fxml");
        FXMLLoader checkoutLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            mainGrid.add(checkoutLoader.load(), 0, 1);
            CheckoutController checkoutController = checkoutLoader.getController();
            checkoutController.setPrimaryController(this);
            checkoutController.init();


        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void navigateToOrderConfirmation() {
        URL res = Root.getFxmlFile("shop/orderconfirmation-view.fxml");
        FXMLLoader orderConfirmationLoader = new FXMLLoader(res);
        try {
            Node nodeToRemove = getNodeByRowColumnIndex(1, 0, mainGrid);
            if (nodeToRemove != null) {
                mainGrid.getChildren().remove(nodeToRemove);
            }
            mainGrid.add(orderConfirmationLoader.load(), 0, 1);
            OrderConfirmationController orderConfirmationController = orderConfirmationLoader.getController();
            orderConfirmationController.setPrimaryController(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}