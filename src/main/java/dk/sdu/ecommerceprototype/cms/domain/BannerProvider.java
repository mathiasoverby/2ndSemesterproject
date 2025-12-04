package dk.sdu.ecommerceprototype.cms.domain;

import dk.sdu.ecommerceprototype.cms.interfaces.Banner;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

public class BannerProvider implements Banner {


    private BannerProvider(){
    }

    public static Banner getBannerMethods(){
        return new CreateBanner();
    }

    private final Banner bannerMethods = getBannerMethods();


    @Override
    public AnchorPane createBanner() {
        return null;
    }

    @Override
    public void moveObject(AnchorPane anchorPane, TextField textField1, TextField textField2) {
    }

    @Override
    public void sizePane(AnchorPane anchorPane,TextField textField1, TextField textField2){
    }
}