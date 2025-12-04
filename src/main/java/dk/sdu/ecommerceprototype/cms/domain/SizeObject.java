package dk.sdu.ecommerceprototype.cms.domain;

import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

class SizeObject {

    public void size(AnchorPane anchorPane, TextField sizeX, TextField sizeY) {

        try {
            double textfieldX = Double.parseDouble(sizeX.getText());
            anchorPane.setMaxHeight(textfieldX);
        } catch (Exception exception) {
            sizeX.setText(null);
        }
        try {
            double textfieldY = Double.parseDouble(sizeY.getText());
            anchorPane.setMaxWidth(textfieldY);
        } catch (Exception exception) {
            sizeY.setText(null);
        }

    }
}
