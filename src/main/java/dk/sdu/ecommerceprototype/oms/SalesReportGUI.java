package dk.sdu.ecommerceprototype.oms;

import dk.sdu.ecommerceprototype.Root;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;

public class SalesReportGUI extends Application {

    @FXML
    private Button dailyReportButton;

    @FXML
    private Button exitButton;

    @FXML
    private Button returnButton;

    private SalesReportDAO salesReportDAO = new SalesReportDAO();
    @Override
    public void start(Stage primaryStage) throws Exception {
        URL url = Root.getFxmlFile("oms/SalesReportGUI.fxml");
        FXMLLoader loader = new FXMLLoader(url);
        Parent root = loader.load();
        primaryStage.setTitle("Sales Report Generator");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    @FXML
    private void showDailyReport() {
        LocalDate today = LocalDate.now();
        String startDate = today.toString();
        String endDate = today.toString();

        double totalSales = salesReportDAO.getTotalSales(startDate, endDate);

        showAlert(AlertType.INFORMATION, "Daily Sales Report", "Total sales for today: $" + totalSales);
    }

    @FXML
    private void showWeeklyReport() {
        LocalDate today = LocalDate.now();
        LocalDate startOfWeek = today.minusDays(today.getDayOfWeek().getValue() - 1);
        String startDate = startOfWeek.toString();
        String endDate = today.toString();

        double totalSales = salesReportDAO.getTotalSales(startDate, endDate);

        showAlert(AlertType.INFORMATION, "Weekly Sales Report", "Total sales for this week: $" + totalSales);
    }

    @FXML
    private void showMonthlyReport() {
        LocalDate today = LocalDate.now();
        LocalDate startOfMonth = today.withDayOfMonth(1);
        String startDate = startOfMonth.toString();
        String endDate = today.toString();

        double totalSales = salesReportDAO.getTotalSales(startDate, endDate);

        showAlert(AlertType.INFORMATION, "Monthly Sales Report", "Total sales for this month: $" + totalSales);
    }

    @FXML
    private void showQuarterlyReport() {
        LocalDate today = LocalDate.now();
        LocalDate startOfQuarter = today.withMonth((today.getMonthValue() - 1) / 3 * 3 + 1).withDayOfMonth(1);
        String startDate = startOfQuarter.toString();
        String endDate = today.toString();

        double totalSales = salesReportDAO.getTotalSales(startDate, endDate);

        showAlert(AlertType.INFORMATION, "Quarterly Sales Report", "Total sales for this quarter: $" + totalSales);
    }

    @FXML
    private void showYearlyReport() {
        LocalDate today = LocalDate.now();
        LocalDate startOfYear = today.withDayOfYear(1);
        String startDate = startOfYear.toString();
        String endDate = today.toString();

        double totalSales = salesReportDAO.getTotalSales(startDate, endDate);

        showAlert(AlertType.INFORMATION, "Yearly Sales Report", "Total sales for this year: $" + totalSales);
    }
    @FXML
    private void exitApplication() {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void returnToMain() {
        try {
            Stage stage = (Stage) returnButton.getScene().getWindow();
            URL url = Root.getFxmlFile("oms/SalesReportGUI.fxml");
            Parent root = FXMLLoader.load(url);
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Scene Change Failed", "Failed to load the main scene.");
        }
    }


    private void loadScene(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) dailyReportButton.getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert(AlertType.ERROR, "Scene Change Failed", "Failed to load the new scene.");
        }
    }

    private void showAlert(AlertType alertType, String title, String content) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
