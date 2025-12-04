package dk.sdu.ecommerceprototype.oms;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class SalesReportDAO {

    public double getTotalSales(String startDate, String endDate) {
        double totalSales = 0.0;
        String query = "SELECT SUM(total_price) AS total_sales FROM Orders WHERE order_date BETWEEN ? AND ?";

        try (Connection connection = DatabaseConnection.getInstance().getSqlConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {

            preparedStatement.setString(1, startDate);
            preparedStatement.setString(2, endDate);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                totalSales = resultSet.getDouble("total_sales");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return totalSales;
    }
}
