package dk.sdu.ecommerceprototype.cms.domain;

import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

class Click {



    public AnchorPane clickAnchorPane(MouseEvent mouseEvent,AnchorPane anchorPane){
       return anchorPane = (AnchorPane) mouseEvent.getSource();
    }

    public void clickTextField(MouseEvent mouseEvent, TextField textField){
        textField = (TextField) mouseEvent.getSource();
    }

    public void clickImage(MouseEvent mouseEvent, ImageView imageView){
        imageView = (ImageView) mouseEvent.getSource();
    }

}
