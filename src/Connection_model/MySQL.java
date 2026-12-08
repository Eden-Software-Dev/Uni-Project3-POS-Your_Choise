package Connection_model;

import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.ResultSet;

/**
 *
 * @author SHANGZ
 */
public class MySQL {
    
    private static Connection connection = null;
    
    private static void connect() throws Exception{
    
        if (connection == null) {
            
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/your_choise_db","root","Madushan@117");
        }
    }
    
    public static ResultSet execute(String query) throws Exception{
        
        connect();
         if (query.startsWith("SELECT")) {
            
             return connection.createStatement().executeQuery(query);
        }else{
             
             connection.createStatement().executeUpdate(query);
             return null;
         }
    }
}
