package dk.sdu.ecommerceprototype.shop.frontend;

import dk.sdu.ecommerceprototype.Root;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

public class BackofficeApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL res = Root.getFxmlFile("shop/primary-view.fxml");
        FXMLLoader fxmlLoader = new FXMLLoader(res);
        Scene scene = new Scene(fxmlLoader.load(),1200,800);
        stage.setTitle("Arne's Electronics");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}