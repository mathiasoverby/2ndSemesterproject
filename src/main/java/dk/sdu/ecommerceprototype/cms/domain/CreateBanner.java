package dk.sdu.ecommerceprototype.cms.domain;

import dk.sdu.ecommerceprototype.cms.interfaces.Banner;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

class CreateBanner implements Banner {




    @Override
    public AnchorPane createBanner() {
        AnchorPane anchorPane = new AnchorPane();
        anchorPane.setLayoutX(200);
        anchorPane.setLayoutY(200);
        anchorPane.setPrefSize(200,200);
        String color = "-fx-background-color: black;";
        anchorPane.setStyle(color);
        return anchorPane;

    }

    @Override
    public void moveObject(AnchorPane anchorPane, TextField textField1, TextField textField2) {
    }
    @Override
    public void sizePane(AnchorPane anchorPane, TextField textField1, TextField textField2) {

    }


}
