/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project;
import java.sql.*;

/**
 *
 * @author raymu_0z0rjmp
 */
public class ConnectionProvider {
    public static Connection getCon(){
        try {
    // Loading the JDBC driver
    Class.forName("com.mysql.cj.jdbc.Driver");
    
    // Establishing a connection to the MySQL database
    Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/bbms", "root", "Shital@mysql");
    
    return con; // Returning the established connection
} catch (ClassNotFoundException | SQLException e) {
    // Handling any exceptions that occur during the connection process
    e.printStackTrace(); // Printing the stack trace for debugging purposes
    return null; // Returning null if an exception occurs
}

       

}
    
}
