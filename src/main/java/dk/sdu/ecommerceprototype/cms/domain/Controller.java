package dk.sdu.ecommerceprototype.cms.domain;


import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

import java.net.URL;
import java.util.ResourceBundle;

public class Controller implements Initializable {

    @FXML
    Button createBanner;
    @FXML
    Button createText;
    @FXML
    Button size;
    @FXML
    Button move;
    @FXML
    Button save;
    @FXML
    Label sizeX;
    @FXML
    Label sizeY;
    @FXML
    Label posX;
    @FXML
    Label posY;
    @FXML
    private AnchorPane anchorPane = new AnchorPane();

    AnchorPane clickedPane;
    private TextField textField;
    @FXML
    public TextField setSizeX = new TextField();
    @FXML
    public TextField setSizeY = new TextField();
    @FXML
    private TextField setMoveX = new TextField();
    @FXML
    private TextField setMoveY = new TextField();
    @FXML
    private AnchorPane background = new AnchorPane();
    @FXML
    private AnchorPane toolbar = new AnchorPane();
    private Save saver = new Save();

    Facade maker = new Facade();



    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {

        background.getChildren().add(toolbar);
        toolbar.getChildren().addAll(createBanner, createText, setMoveX, setMoveY, setSizeX, setSizeY, posX, posY, save, move, size);

        createBanner.setOnAction(e -> {
            anchorPane = maker.createBanner();
            background.getChildren().add(anchorPane);
        });

        createText.setOnAction(e -> {
            textField = maker.textFieldCreate(clickedPane, textField);
        });

        anchorPane.setOnMouseClicked(e -> {
            maker.clickAnchorPane(e,anchorPane);
        });

        size.setOnAction(e -> {
            maker.sizePane(anchorPane, setSizeX, setSizeY);
        });

        move.setOnAction(e -> {
            maker.movePane(anchorPane, setMoveX, setMoveY);
        });


        save.setOnAction(e -> {
            saver.saveData(
                    clickedPane.getLayoutX(),
                    clickedPane.getLayoutY(),
                    clickedPane.getWidth(),
                    clickedPane.getHeight(),
                    textField.getText());
        });


    }
}