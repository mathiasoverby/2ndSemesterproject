package dk.sdu.ecommerceprototype.cms.interfaces;

import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public interface Banner {

    AnchorPane createBanner();

    void moveObject(AnchorPane anchorPane, TextField textField1, TextField textField2);

    void sizePane(AnchorPane anchorPane,TextField textField1,TextField textField2);
}
