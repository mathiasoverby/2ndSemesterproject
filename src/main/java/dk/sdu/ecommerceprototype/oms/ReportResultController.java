package dk.sdu.ecommerceprototype.oms;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.stage.Stage;

import java.io.IOException;

public class ReportResultController {

    private Stage primaryStage;

    public void setPrimaryStage(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    @FXML
    private ComboBox<String> reportTypeComboBox;

    @FXML
    private void generateReport() {
        String selectedReportType = reportTypeComboBox.getValue();
        if (selectedReportType != null) {

            String fxmlFile = selectedReportType + "Report.fxml";
            loadScene(fxmlFile);
        } else {
            showAlert(Alert.AlertType.ERROR, "Report Type Not Selected", "Please select a report type.");
        }
    }



    private void loadScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            primaryStage.setScene(new Scene(loader.load()));
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(Alert.AlertType.ERROR, "Scene Change Failed", "Failed to load the new scene.");
        }
    }

    private void showAlert(Alert.AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }
}
