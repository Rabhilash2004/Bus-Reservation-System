/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projectbus;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author abhil
 */
public class DBConnection {
     private static final String URL = "jdbc:mysql://localhost:3309/busdb?serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "Asharavi@2004"; // set your mysql root password if any

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
