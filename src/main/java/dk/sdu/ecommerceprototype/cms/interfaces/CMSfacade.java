package dk.sdu.ecommerceprototype.cms.interfaces;

import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

public interface CMSfacade {
    void showInfo(Label labelSizeX, Label labelSizeY, Label labelPosX, Label labelPosY, AnchorPane anchorPane);
    AnchorPane clickAnchorPane(MouseEvent mouseEvent, AnchorPane anchorPane);
    void clickTextField(MouseEvent mouseEvent, TextField textField);
    void clickImage(MouseEvent mouseEvent, ImageView imageView);
    AnchorPane createBanner();
    TextField textFieldCreate(AnchorPane anchorPane, TextField textField);
    void movePane(AnchorPane anchorPane, TextField moveX, TextField moveY);
    void moveText(TextField textField, TextField moveX, TextField moveY);
    void sizePane(AnchorPane anchorPane, TextField sizeX, TextField sizeY);
    void saveBanner(double x, double y, double width, double height,String text);
}

