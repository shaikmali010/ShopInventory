package Service;

import java.sql.*;
import java.util.Scanner;

public class OrderService {

    static Scanner sc =
            new Scanner(System.in);

    public static void createOrder(
            Connection con)
            throws SQLException {

        con.setAutoCommit(false);

        try{

            System.out.print(
                    "Product Id:");

            int pid =
                    sc.nextInt();

            System.out.print(
                    "Quantity:");

            int qty =
                    sc.nextInt();


//            CHECK STOCK
            String stockQuery =
                    """
                    SELECT stock

                    FROM products

                    WHERE prod_id=?
                    """;

            PreparedStatement ps1 =
                    con.prepareStatement(
                            stockQuery);

            ps1.setInt(1,pid);

            ResultSet rs =
                    ps1.executeQuery();

            rs.next();

            int stock =
                    rs.getInt("stock");


            if(qty > stock){

                System.out.println(
                        "Insufficient Stock");

                return;
            }

// INSER ORDER  
            String orderQuery =
                    """
                    INSERT INTO orders(
                    prod_id,
                    qty,
                    order_date)

                    VALUES(
                    ?,?,
                    NOW())
                    """;

            PreparedStatement ps2 =
                    con.prepareStatement(
                            orderQuery);

            ps2.setInt(1,pid);
            ps2.setInt(2,qty);

            ps2.executeUpdate();

// UPDATE ORDER 
            String updateStock =
                    """
                    UPDATE products

                    SET stock=
                    stock-?

                    WHERE prod_id=?
                    """;

            PreparedStatement ps3 =
                    con.prepareStatement(
                            updateStock);

            ps3.setInt(1,qty);
            ps3.setInt(2,pid);

            ps3.executeUpdate();


            con.commit();

            System.out.println(
                    "Order Created");

        }

        catch(Exception e){

            con.rollback();

            System.out.println(
                    "Transaction Failed");
        }

    }
  
}