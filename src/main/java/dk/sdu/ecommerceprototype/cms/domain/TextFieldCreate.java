package dk.sdu.ecommerceprototype.cms.domain;

import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class TextFieldCreate {


    public TextField textFieldCreate(AnchorPane anchorPane,TextField textField) {
            textField = new TextField();
            textField.setPromptText("Enter text");
            AnchorPane.setTopAnchor(textField, 10.0);
            AnchorPane.setLeftAnchor(textField, 10.0);
            anchorPane.getChildren().add(textField);
            return textField;
    }
}

