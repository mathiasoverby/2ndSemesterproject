package dk.sdu.ecommerceprototype.cms.domain;

import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

class BannerInfo {


    public void showInfo(Label labelSizeX, Label labelSizeY, Label labelPosX, Label labelPosY, AnchorPane anchorPane){

        String anchorSizeX = Double.toString(anchorPane.getHeight());
        String anchorSizeY = Double.toString(anchorPane.getWidth());

        String posX = Double.toString(anchorPane.getLayoutX());
        String posY = Double.toString(anchorPane.getLayoutY());

        labelSizeX.setText(anchorSizeX);
        labelSizeY.setText(anchorSizeY);
        labelPosX.setText(posX);
        labelPosY.setText(posY);

    }
}
