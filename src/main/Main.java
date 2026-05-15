package main;

import java.sql.Connection;
import java.util.Scanner;

import Service.*;

public class Main {

				static Scanner sc=new Scanner(System.in);
				
				public static void main(String[] args)
				throws Exception{
				
				Connection con=DBConnection.getConnection();
				
				while(true){
				
				System.out.println("\n1 Add Product");
				
				System.out.println("2 Show Products");
				
				System.out.println("3 Create Order");
				
				System.out.println("4 Low Stock");
				
				System.out.println("5 Exit");
				
				int choice=sc.nextInt();
				
				switch(choice){
				
				case 1:
				
				ProductService.addProduct(con);
				
				break;
				
				
				case 2:
				
				ProductService.showProducts(con);
				
				break;
				
				
				case 3:
				
				OrderService.createOrder(con);
				
				break;
				
				
				case 4:
				
				ProductService.lowStock(con);
				
				break;
				
				
				case 5:
				
				System.exit(0);
				System.out.println("Exiting.............");
				
				}
				
				}

}
}