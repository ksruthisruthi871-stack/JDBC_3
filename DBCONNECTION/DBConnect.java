package DBCONNECTION;

import java.sql.Connection;
import java.sql.DriverManager;
 public class DBConnect {
    public static void DBC() throws Exception{
        String url="jdbc:mysql://localhost:3306/college";
        String username="root";
        String password="Admin@123";
        
        Connection con=DriverManager.getConnection(url,username,password);
        System.out.println("Database connected....");
    }
}