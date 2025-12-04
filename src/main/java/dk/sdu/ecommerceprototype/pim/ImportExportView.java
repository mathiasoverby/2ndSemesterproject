package dk.sdu.ecommerceprototype.pim;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import java.io.File;

public class ImportExportView extends Application {

    @Override
    public void start(Stage primaryStage) {

        VBox vbox = new VBox(10);
        vbox.setAlignment(javafx.geometry.Pos.CENTER);


        TextField exportFilePath = new TextField();
        exportFilePath.setPromptText("Export file path");

        TextField importFilePath = new TextField();
        importFilePath.setPromptText("Import file path");


        Button exportBtn = new Button("Export Products");
        Button importBtn = new Button("Import Products");


        exportBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Save Export File");
            FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("JSON files (*.json)", "*.json");
            fileChooser.getExtensionFilters().add(extFilter);
            File file = fileChooser.showSaveDialog(primaryStage);
            if (file != null) {
                exportFilePath.setText(file.getAbsolutePath());
                PIMExport pimExport = new PIMExport();
                pimExport.exportProductsToFile(file.getAbsolutePath());
            }
        });

        // Set up the import functionality
        importBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Open JSON File");
            FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("JSON files (*.json)", "*.json");
            fileChooser.getExtensionFilters().add(extFilter);
            File file = fileChooser.showOpenDialog(primaryStage);
            if (file != null) {
                importFilePath.setText(file.getAbsolutePath());
                PIMImport pimImport = new PIMImport();
                pimImport.importProductsFromFile(file.getAbsolutePath());
            }
        });


        vbox.getChildren().addAll(exportFilePath, exportBtn, importFilePath, importBtn);

        Scene scene = new Scene(vbox, 400, 200);
        primaryStage.setTitle("Product Import and Export Tool");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
