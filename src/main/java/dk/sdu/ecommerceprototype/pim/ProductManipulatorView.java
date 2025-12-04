package dk.sdu.ecommerceprototype.pim;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductManipulatorView {

 @FXML
 private Button createBtn;

 @FXML
 private Button deleteBtn;

 @FXML
 private Button getAllProducts;

 @FXML
 private Button getProduct;

 @FXML
 private Button updateBtn;

 @FXML
 private TextField txtCategory;

 @FXML
 private TextField txtDescription;

 @FXML
 private TextField txtId;

 @FXML
 private TextField txtName;

 @FXML
 private TextField txtPrice;

 //Table
 @FXML
 private TableColumn<Product, Integer> idColumn;

 @FXML
 private TableColumn<Product, String> nameColumn;

 @FXML
 private TableColumn<Product, String> categoryColumn;

 @FXML
 private TableColumn<Product, String> descriptionColumn;

 @FXML
 private TableColumn<Product, Double> priceColumn;

 @FXML
 public TableColumn<Product, Double> discountColumn;


 @FXML
 private TableView<Product> productTableView;

 private final ProductManipulator productManipulator = new ProductManipulator();

 //Code for getProduct and getAllProducts

 @FXML
 public void initialize() {
  idColumn.setCellValueFactory(new PropertyValueFactory< >("id"));
  nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
  categoryColumn.setCellValueFactory(new PropertyValueFactory<>("category"));
  descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));
  priceColumn.setCellValueFactory(new PropertyValueFactory<>("basePrice"));
  discountColumn.setCellValueFactory(new PropertyValueFactory<>("discount"));
 }

 @FXML
 public void getAllProductsAction(ActionEvent event) {
  try {
   List<Product> allProducts = productManipulator.internalGetAllProducts();
   ObservableList<Product> productList = FXCollections.observableArrayList(allProducts);
   productTableView.setItems(productList);
  } catch (SQLException e) {
   e.printStackTrace();
  }
 }

 @FXML
 public void getProductAction(ActionEvent event) {
  int productId = Integer.parseInt(txtId.getText());
  try {
   Product product = productManipulator.internalGetProduct(productId);
   if (product != null) {
    ObservableList<Product> productList = FXCollections.observableArrayList(product);
    productTableView.setItems(productList);
   } else {
    System.out.println("Product not found with ID: " + productId);
   }
  } catch (SQLException e) {
   e.printStackTrace();
  }
 }

 @FXML
 void createBtnAction(ActionEvent event) {
  try {
   productManipulator.create(txtName.getText(), txtDescription.getText(), txtCategory.getText(), Double.parseDouble(txtPrice.getText()));
  } catch (SQLException e) {
   e.printStackTrace();
  }
 }

 @FXML
 void deleteBtnAction(ActionEvent event) {
  try {
   productManipulator.delete(Integer.parseInt(txtId.getText()));
  } catch (SQLException e) {
   e.printStackTrace();
  }
 }



 @FXML
 void updateBtnAction(ActionEvent event) {
  try {
   productManipulator.updateName(Integer.parseInt(txtId.getText()), txtName.getText());
   productManipulator.updateDescription(Integer.parseInt(txtId.getText()), txtDescription.getText());
   productManipulator.updateCategory(Integer.parseInt(txtId.getText()), txtCategory.getText());
   productManipulator.updatePrice(Integer.parseInt(txtId.getText()), Double.parseDouble(txtPrice.getText()));
  } catch (SQLException e) {
   e.printStackTrace();
  }
 }
}
