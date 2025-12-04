package dk.sdu.ecommerceprototype.cms.domain;

import dk.sdu.ecommerceprototype.cms.interfaces.CMSfacade;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.AnchorPane;

class Facade implements CMSfacade {

    BannerInfo bannerInfo;
    Click click;
    CreateBanner createBanner;
    MoveObject moveObject;
    Save save;
    SizeObject sizeObject;
    TextFieldCreate textFieldCreate;

    public Facade() {
        bannerInfo = new BannerInfo();
        click = new Click();
        createBanner = new CreateBanner();
        moveObject = new MoveObject();
        save = new Save();
        sizeObject = new SizeObject();
        textFieldCreate = new TextFieldCreate();
    }

    @Override
    public void showInfo(Label labelSizeX, Label labelSizeY, Label labelPosX, Label labelPosY, AnchorPane anchorPane) {
        bannerInfo.showInfo(labelSizeX, labelSizeY, labelPosX, labelPosY, anchorPane);
    }

    @Override
    public AnchorPane clickAnchorPane(MouseEvent mouseEvent, AnchorPane anchorPane) {
        return click.clickAnchorPane(mouseEvent, anchorPane);
    }

    @Override
    public void clickTextField(MouseEvent mouseEvent, TextField textField) {
        click.clickTextField(mouseEvent, textField);
    }

    @Override
    public void clickImage(MouseEvent mouseEvent, ImageView imageView) {
        click.clickImage(mouseEvent, imageView);
    }

    @Override
    public AnchorPane createBanner() {
        return createBanner.createBanner();
    }

    @Override
    public TextField textFieldCreate(AnchorPane anchorPane, TextField textField) {
        return textFieldCreate.textFieldCreate(anchorPane, textField);
    }

    @Override
    public void movePane(AnchorPane anchorPane, TextField moveX, TextField moveY) {
        moveObject.movePane(anchorPane, moveX, moveY);
    }

    @Override
    public void moveText(TextField textField, TextField moveX, TextField moveY) {
        moveObject.moveText(textField, moveX, moveY);
    }

    @Override
    public void sizePane(AnchorPane anchorPane, TextField sizeX, TextField sizeY) {
        sizeObject.size(anchorPane, sizeX, sizeY);
    }

    @Override
    public void saveBanner(double x, double y, double width, double height,String text) {
        save.saveData(x, y, width, height,text);
    }

}
