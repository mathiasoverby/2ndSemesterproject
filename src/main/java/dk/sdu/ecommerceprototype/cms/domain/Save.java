package dk.sdu.ecommerceprototype.cms.domain;

import dk.sdu.ecommerceprototype.database.DatabaseConnection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

class Save {

    static Connection connection = null;

    public void saveData(double x,double y,double width, double height,String text){

        DatabaseConnection database = DatabaseConnection.getInstance();

        try{
            PreparedStatement insertStatement = database.getSqlConnection().prepareStatement("INSERT INTO banner(x,y,heigth,width,text) VALUES(?,?,?,?,?)");
                insertStatement.setDouble(1,x);
                insertStatement.setDouble(2,y);
                insertStatement.setDouble(3,width);
                insertStatement.setDouble(4,height);
                insertStatement.setString(5,text);
                insertStatement.execute();
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}
