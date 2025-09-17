/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package rental.classes;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author Dell
 */
public class DB {
    
    private static String serverName = "localhost";
    private static String userName = "root";
    private static String dbName = "rent";
    private static int portNumber = 3308;
    private static String pass = "112233";
    
    public static Connection getConnection()
    { 
       Connection connection = null;
       try{
              
       Class.forName("com.mysql.jdbc.Driver");
       connection = DriverManager.getConnection("jdbc:mysql://"+ serverName + ":" + portNumber +"/"+ dbName,
               userName,pass );
       } catch (ClassNotFoundException| SQLException ex){
           Logger.getLogger(DB.class.getName()).log(Level.SEVERE, null , ex);
       }
       
       return connection;
    }
}
