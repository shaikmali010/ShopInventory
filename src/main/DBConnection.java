package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static Connection con;

    public static Connection getConnection()
            throws SQLException {

        String url ="jdbc:mysql://localhost:3306/shop_inventory";

        String username = "root";                

        String password = "Shaikali@270";
               

        con = DriverManager.getConnection( url, username, password);
                
        return con;
    }

}