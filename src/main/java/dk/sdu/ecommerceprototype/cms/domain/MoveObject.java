package dk.sdu.ecommerceprototype.cms.domain;

import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

class MoveObject{


    public void movePane(AnchorPane anchorPane,TextField moveX,TextField moveY){
        try{
            double textFieldX = Double.parseDouble(moveX.getText());
            anchorPane.setLayoutX(textFieldX);
        }catch(Exception exception) {
            moveX.setText(null);
        }

        try{
            double textFieldY = Double.parseDouble(moveY.getText());
            anchorPane.setLayoutY(textFieldY);
        }catch(Exception exception) {
            moveY.setText(null);
        }

    }

    public void moveText(TextField textField,TextField moveX,TextField moveY){
        try {
            double textfieldX = Double.parseDouble(moveX.getText());
            textField.setMaxHeight(textfieldX);
        }catch(Exception exception) {
            moveX.setText(null);
        }
        try{
            double textfieldY = Double.parseDouble(moveY.getText());
            textField.setMaxWidth(textfieldY);
        }catch(Exception exception){
            moveY.setText(null);
        }
    }


}
