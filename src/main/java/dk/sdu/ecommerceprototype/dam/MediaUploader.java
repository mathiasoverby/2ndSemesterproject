package dk.sdu.ecommerceprototype.dam;

import dk.sdu.ecommerceprototype.Root;
import dk.sdu.ecommerceprototype.dam.interfaces.MediaTableItem;
import dk.sdu.ecommerceprototype.dam.providers.DatabaseStorageProvider;
import javafx.application.Application;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.*;

public class MediaUploader extends Application implements Initializable {
    public Button uploadButton;
    public TableView<MediaTableItem> mediaTable;
    public TableView<Attributes> AttributeTable;
    public ImageView currentImageView;
    public Label currentImageTitle;
    public Label lastEdited;
    public Label uploadedLabel;

    @FXML
    public HBox breadCrumb;
    public javafx.scene.control.TabPane tabPane;
    public TableColumn<Media, VBox> searchActions;

    @FXML
    private TextField searchBar;

    @FXML
    Button searchButton;

    @FXML
    private TableView<Media> searchResults;
    public TableColumn<Media, String> searchResultUploaded;
    public TableColumn<Media, String> searchResultFiletype;
    public TableColumn<Media, ImageView> searchResultPreview;
    public TableColumn<Media, String> searchResultName;
    public TableColumn<Media, String> searchResultID;
    public TableView<ProductMediaAssociation> productAssociationTable;
    public TableColumn<ProductMediaAssociation, String> productIdColumn;
    public Button createAssociatioButton;
    public Button deleteAssociationButton;

    @FXML
    private Button DeleteAttribute;
    public Button createFolderButton;
    public Button deleteFolderButton;
    @FXML
    public Button SetAttributes;

    @FXML
    private Button Editbutton;

    public Button dltmedia;

    @FXML
    private TableColumn<MediaTableItem, String> nameColumn;

    @FXML
    private TableColumn<Attributes, String> Attributes;

    @FXML
    private TableColumn<MediaTableItem, ImageView> iconColumn;


    void InitializeSearchTable(){
        searchResultName.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        searchResultPreview.setCellValueFactory(cellData -> getMediaPreview(cellData.getValue()));
        searchResultID.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getUuid().toString()));
        searchResultFiletype.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getFileType()));
        searchResultUploaded.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getCreatedAt().toString()));
        searchBar.setOnKeyPressed(e ->{
                if(e.getCode() == KeyCode.ENTER){
                    search(null);
                }
        });

        searchActions.setCellValueFactory(cellData -> {
            VBox box = new VBox();
            box.setSpacing(10);
            Button showButton = new Button("Show");
            showButton.setOnMouseClicked(e -> {
                currentFolder.set(cellData.getValue().getFolder());
                currentMedia.set(cellData.getValue());
                tabPane.getSelectionModel().select(0);

            });

            box.getChildren().add(showButton);

            Button copyButton = new Button("Copy ID");

            copyButton.setOnMouseClicked(e -> {
                Clipboard clipboard = Clipboard.getSystemClipboard();
                ClipboardContent content = new ClipboardContent();

                content.putString(cellData.getValue().getUuid().toString());
                clipboard.setContent(content);
            });

            box.getChildren().add(copyButton);

            if (cellData.getValue().isImage()) {
                Button copyImage = new Button("Copy Image");

                copyImage.setOnMouseClicked(e -> {
                    Clipboard clipboard = Clipboard.getSystemClipboard();
                    ClipboardContent content = new ClipboardContent();
                    content.putImage(cellData.getValue().asFxImage());
                    clipboard.setContent(content);
                });

                box.getChildren().add(copyImage);
            }

            return new SimpleObjectProperty<>(box);
        });
    }

    @FXML
    void search(ActionEvent event) {
        ArrayList<Media> results = provider.searchMedia(searchBar.getText());
        searchResults.getItems().clear();
        searchResults.getItems().addAll(results);
    }



    public static ObjectProperty<Media> currentMedia = new SimpleObjectProperty<>();

    public static ObjectProperty<MediaFolder> currentFolder = new SimpleObjectProperty<>();

    FileChooser fileChooser = new FileChooser();
    Stage primaryStage;

    DatabaseStorageProvider provider = DatabaseStorageProvider.getInstance();

    public MediaUploader() {
    }
    public SimpleObjectProperty<ImageView> getMediaPreview(MediaTableItem item) {
            if (item instanceof Media media) {
                ImageView icon;

                if (media.isImage()) {
                    icon = new ImageView(media.asFxImage());
                } else {
                    icon = new ImageView(new Image(media.getPlaceholderIcon().toString()));
                }

                icon.setFitWidth(40);
                icon.setPreserveRatio(true);

                return new SimpleObjectProperty<>(icon);
            } else {
                ImageView icon = new ImageView(new Image(String.valueOf(Root.getFxmlFile("dam/images/folder-icon.png"))));
                icon.setFitWidth(40);
                icon.setPreserveRatio(true);

                return new SimpleObjectProperty<>(icon);

            }
    }

    public static void main(String[] args) {
        launch(args);

    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        this.primaryStage = primaryStage;
        URL res = Root.getFxmlFile("dam/upload.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(res);
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);

        this.primaryStage.setScene(scene);
        this.primaryStage.show();

        currentFolder.set(null);
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        InitializeSearchTable();
        SetAttributes.setVisible(false);
        AttributeTable.setVisible(false);
        productAssociationTable.setVisible(false);
        nameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        iconColumn.setCellValueFactory(cellData -> getMediaPreview(cellData.getValue()));
        Attributes.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getAttribute()));
        productIdColumn.setCellValueFactory(cellData -> new SimpleStringProperty(String.valueOf(cellData.getValue().getProductId())));

        currentMedia.addListener(e -> {
            if (currentMedia.getValue() == null) {
                SetAttributes.setVisible(false);
                AttributeTable.setVisible(false);
                dltmedia.setVisible(false);
                currentImageTitle.setText("");
                lastEdited.setText("");
                uploadedLabel.setText("");
                currentImageView.setImage(null);
                DeleteAttribute.setVisible(false);
                createAssociatioButton.setVisible(false);
                productAssociationTable.setVisible(false);
                deleteAssociationButton.setVisible(false);
            } else {
                DeleteAttribute.setVisible(true);
                createAssociatioButton.setVisible(true);
                productAssociationTable.setVisible(true);
                deleteAssociationButton.setVisible(true);
                updateAttributes();
                updateAssociationsTable();
                dltmedia.setVisible(true);
                AttributeTable.setVisible(true);
                SetAttributes.setVisible(true);
                currentImageTitle.setText(currentMedia.getValue().getName());
                lastEdited.setText("Last edited: " + (new Date()) + "\nType: " + currentMedia.get().getFileType());
                uploadedLabel.setText("Uploaded: " + currentMedia.getValue().getCreatedAt().toString());
                currentImageView.setImage(currentMedia.get().asFxImage());
            }
        });

        mediaTable.setOnMouseClicked(e -> {
            MediaTableItem selectedItem = mediaTable.getSelectionModel().getSelectedItem();
            if (selectedItem != null) {
                if (selectedItem instanceof Media) {
                    currentMedia.set((Media) selectedItem);
                } else {
                    // We clicked on folder
                    MediaFolder folder = (MediaFolder) selectedItem;
                    currentFolder.set(folder);

                }
            }
        });

        currentFolder.addListener(e -> {
            updateTable();
            currentMedia.set(null);
        });

        this.updateTable();
    }


    public void uploadImage(ActionEvent actionEvent) {
        List<File> selectedfiles = fileChooser.showOpenMultipleDialog(this.primaryStage);

        if (!selectedfiles.isEmpty()) {
            selectedfiles.forEach(file -> {
                try {
                    provider.uploadMedia(file, getCurrentFolderId());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            });
        }


        this.updateTable();

    }

    public void deleteImage(MouseEvent mouseEvent) {
        provider.deleteMedia(currentMedia.getValue().getUuid());
        updateTable();
        currentMedia.set(null);
    }

    private void buildBreadcrumbs() {
        breadCrumb.getChildren().clear();
        // Add root folder
        Button root = new Button("/");
        root.setOnMouseClicked(e -> {
            currentFolder.set(null);
            breadCrumb.getChildren().clear();
            breadCrumb.getChildren().add(root);
            updateTable();
        });
        breadCrumb.getChildren().add(root);


        if (currentFolder.get() != null) {
            ArrayList<MediaFolder> folders = provider.getFolderPath(currentFolder.get());

            folders.forEach(folder -> {
                Button button = new Button(folder.getName());
                button.setOnMouseClicked(v -> {
                    currentFolder.set(folder);
                    updateTable();
                });
                breadCrumb.getChildren().add(button);
            });
        }

    }

    private void updateTable() {
        Optional<Integer> currentFolderId = getCurrentFolderId();
        ArrayList<MediaFolder> folders = provider.getFolders(currentFolderId);
        ArrayList<Media> mediaList = provider.getMediaByFolderId(currentFolderId);

        ArrayList<MediaTableItem> items = new ArrayList<>();

        items.addAll(folders);
        items.addAll(mediaList);

        mediaTable.setItems(FXCollections.observableList(items));
        deleteFolderButton.setVisible(currentFolderId.isPresent());
        buildBreadcrumbs();

    }

    private void updateAttributes() {
        ArrayList<Attributes> attributesArrayList = provider.getAttribute(currentMedia.get().getUuid());
        AttributeTable.getItems().clear();
        AttributeTable.getItems().addAll(attributesArrayList);
    }

    private void updateAssociationsTable() {
        ArrayList<ProductMediaAssociation> associationArrayList = provider.getAssociatedProducts(currentMedia.get().getUuid());
        productAssociationTable.getItems().clear();
        productAssociationTable.getItems().addAll(associationArrayList);
    }

    @FXML
    void EditButton(MouseEvent event) {
        try {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            URL res = Root.getFxmlFile("dam/Editable.fxml");
            FXMLLoader loader = new FXMLLoader(res);
            Parent root = loader.load();
            Scene scene = new Scene(root, stage.getScene().getWidth(), stage.getScene().getHeight());
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    void setAttributes(ActionEvent event) {

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Add Attribute");
        dialog.setHeaderText("Enter an identifying Attribute");


        ButtonType submitButtonType = new ButtonType("Submit");
        dialog.getDialogPane().getButtonTypes().addAll(submitButtonType, ButtonType.CANCEL);


        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));

        TextField Attribute = new TextField();
        Attribute.setPromptText("Attribute");


        grid.add(new Label("Attribute:"), 0, 0);
        grid.add(Attribute, 1, 0);


        dialog.getDialogPane().setContent(grid);


        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == submitButtonType) {
                provider.setAttribute(currentMedia.getValue().getUuid(), Attribute.getText());
                updateAttributes();
            }
            return null;
        });

        // Focus text field
        Attribute.requestFocus();
        dialog.showAndWait();
        Attribute.getText();
    }

    public void showCreateFolderDialog(ActionEvent actionEvent) {
        TextInputDialog dialog = new TextInputDialog("");

        dialog.setHeaderText("Create folder");

        Optional<String> folderName = dialog.showAndWait();


        if (folderName.isPresent()) {
            provider.createFolder(folderName.get(), getCurrentFolderId());
            updateTable();
        }
    }

    public static Optional<Integer> getCurrentFolderId() {
        return Optional.ofNullable(currentFolder.get() == null ? null : currentFolder.get().getId());
    }

    public void deleteFolder(ActionEvent actionEvent) {
        MediaFolder folder = currentFolder.get();
        boolean result = provider.deleteFolder(currentFolder.get());

        if (!result) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR, "Folder is not empty");
            errorAlert.showAndWait();
            return;
        }

        if (folder.getParentId() == null) {
            currentFolder.set(null);
        } else {
            MediaFolder parent = provider.getFolderById(folder.getParentId());
            currentFolder.set(parent);
        }

        updateTable();
    }

    @FXML
    public void deleteAttribute(ActionEvent event) {
        Attributes selectedAttribute = AttributeTable.getSelectionModel().getSelectedItem();
        if (selectedAttribute != null) {
            provider.deleteAttribute(selectedAttribute.getId());
            updateAttributes();
        }
    }

    public void clearSearch(ActionEvent actionEvent) {
        searchResults.getItems().clear();
        searchBar.clear();
    }
    public void createProductAssociation(ActionEvent actionEvent) {
        TextInputDialog dialog = new TextInputDialog("");

        dialog.setHeaderText("Associate product");

        Optional<String> productIdString = dialog.showAndWait();

        if (productIdString.isPresent()) {
            int productId = Integer.parseInt(productIdString.get());
            provider.associateMediaWithProduct(currentMedia.get().getUuid(), productId);
            updateAssociationsTable();
        }


    }

    public void deleteAssociation(ActionEvent actionEvent) {
        ProductMediaAssociation association = productAssociationTable.getSelectionModel().getSelectedItem();

        if (association != null) {
            provider.removeMediaProductAssociation(association.getId());
            updateAssociationsTable();
        }
    }
}


