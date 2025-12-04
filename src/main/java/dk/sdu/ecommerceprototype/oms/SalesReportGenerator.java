package dk.sdu.ecommerceprototype.oms;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class SalesReportGenerator {
    private OrderInformationInterfaceImpl orderInterface;

    public SalesReportGenerator(OrderInformationInterfaceImpl orderInterface) {
        this.orderInterface = orderInterface;
    }

    public Map<String, Double> retrieveSalesData(String reportType) {
        Map<String, Double> salesData = new TreeMap<>();
        Connection connection = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            // conn = DriverManager.getConnection(DatabaseConfig.JDBC_URL, DatabaseConfig.USERNAME, DatabaseConfig.PASSWORD);

            DatabaseConnection dbConnection = DatabaseConnection.getInstance();
            connection = dbConnection.getSqlConnection();
            String sql = "";

            switch (reportType) {
                case "daily":
                    sql = "SELECT DATE(order_date), SUM(total_price) FROM orders GROUP BY DATE(order_date)";
                    break;
                case "weekly":
                    sql = "SELECT YEARWEEK(order_date), SUM(total_price) FROM orders GROUP BY YEARWEEK(order_date)";
                    break;
                case "monthly":
                    sql = "SELECT DATE_FORMAT(order_date, '%Y-%m'), SUM(total_price) FROM orders GROUP BY DATE_FORMAT(order_date, '%Y-%m')";
                    break;
                case "quarterly":
                    sql = "SELECT CONCAT(YEAR(order_date), '-Q', QUARTER(order_date)), SUM(total_price) FROM orders GROUP BY YEAR(order_date), QUARTER(order_date)";
                    break;
                case "yearly":
                    sql = "SELECT YEAR(order_date), SUM(total_price) FROM orders GROUP BY YEAR(order_date)";
                    break;
            }

            stmt = connection.prepareStatement(sql);
            rs = stmt.executeQuery();
            while (rs.next()) {
                String periodStr = rs.getString(1);
                double totalRevenue = rs.getDouble(2);
                salesData.put(periodStr, totalRevenue);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
            return null;
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                if (connection != null) connection.close();
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }

        return salesData;
    }

    public void generateReport(String reportType, Map<String, Double> dataMap) {
        String filename = reportType + " Report.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (Map.Entry<String, Double> entry : dataMap.entrySet()) {
                writer.write(entry.getKey() + ": " + entry.getValue());
                writer.newLine();
            }
            System.out.println("Report generated and saved to file: " + filename);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
