package Service;

import java.sql.*;
import java.util.Scanner;

public class ProductService {

    static Scanner sc =
            new Scanner(System.in);

    public static void addProduct(
            Connection con)
            throws SQLException {

        String query =
                """
                INSERT INTO products(
                name,
                price,
                stock)

                VALUES(?,?,?)
                """;

        PreparedStatement ps =
                con.prepareStatement(query);

        System.out.print(
                "Product Name:");

        String name =
                sc.nextLine();

        System.out.print(
                "Price:");

        double price =
                sc.nextDouble();

        System.out.print(
                "Stock:");

        int stock =
                sc.nextInt();

        ps.setString(1,name);
        ps.setDouble(2,price);
        ps.setInt(3,stock);

        int row =
                ps.executeUpdate();

        if(row>0)

            System.out.println(
                    "Product Added");

    }
    
//    SHOW PRODUCT --------------------------------------------------------------------
    public static void showProducts(
            Connection con)
            throws SQLException{

        String query=
                "SELECT * FROM products";

        PreparedStatement ps=
                con.prepareStatement(query);

        ResultSet rs=
                ps.executeQuery();

        while(rs.next()){

            System.out.println(

                    rs.getInt("prod_id")
                    +" | "

                    +rs.getString("name")
                    +" | "

                    +rs.getDouble("price")
                    +" | "

                    +rs.getInt("stock")
            );

        }

    }
    
    
//  LOW STOCK --------------------------------------------------------------------------------------
  public static void lowStock(
          Connection con)
          throws SQLException{

      String query=
              """
              SELECT *

              FROM products

              WHERE stock < 5
              """;

      PreparedStatement ps=
              con.prepareStatement(query);

      ResultSet rs=
              ps.executeQuery();

      while(rs.next()){

          System.out.println(

                  rs.getString("name")

                  +" | Stock: "

                  +rs.getInt("stock")
          );

      }

  }
}