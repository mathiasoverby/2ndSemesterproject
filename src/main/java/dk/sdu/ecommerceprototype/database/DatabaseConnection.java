package dk.sdu.ecommerceprototype.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;




public class DatabaseConnection {

    private Connection connection;

    private static DatabaseConnection instance;

    private DatabaseConnection() {


        initializePostgresqlDatabase("localhost", 5432, "OMS", "postgres", "secret");
    }

    private void initializePostgresqlDatabase(String url, int port, String databaseName, String username, String password) {
        try {
            DriverManager.registerDriver(new org.postgresql.Driver());
            connection = DriverManager.getConnection("jdbc:postgresql://" + url + ":" + port + "/" + databaseName, username, password);
        } catch (SQLException | IllegalArgumentException ex) {
            System.err.println("Error occured while trying to connect to database, please check config in .env file \n\n\n");
            ex.printStackTrace(System.err);
        } finally {
            if (connection == null) System.exit(-1);
        }
    }


    public static DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }

        return instance;
    }

    public Connection getSqlConnection() {
        return connection;
    }
}
