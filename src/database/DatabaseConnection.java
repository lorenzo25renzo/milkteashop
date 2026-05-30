package database;
import java.sql.*;

public class DatabaseConnection {
    private static final String url = "jdbc:mysql://localhost:3306/milkteashop";
    private static final String username = "root";
    private static final String password = "";
    
    private Connection connection;
    
    public DatabaseConnection(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(url, username, password);
            System.out.println("Successful Database Connection!");
        }catch(Exception e){
            System.out.println("ERROR: " + e);
        }
    }
    
    public Connection getConnection(){
      return connection;
    }
}
