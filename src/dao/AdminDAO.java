package dao;
import database.DatabaseConnection;
import models.Admin;
import java.sql.*;

public class AdminDAO {
    Connection connection;
    DatabaseConnection c = new DatabaseConnection();
    
    public AdminDAO(){
        this.connection = c.getConnection();
    }
    
    public void registerAdmin(Admin admin){
        String addQuery = "insert into admin (fullName, email, password) values (?, ?, ?)";
        
        try(PreparedStatement ps = connection.prepareStatement(addQuery)){
            ps.setString(1, admin.getFullName());
            ps.setString(2, admin.getEmail());
            ps.setString(3, admin.getPassword());
            
            int result = ps.executeUpdate();
            if(result > 0){
                System.out.println("Added succesfully!");
            }
        }catch(SQLException e){
            System.out.println("Database Error Occured!");
        }
    }
    
   public void authentication(String email, String password) {
    String authQuery = "SELECT * FROM admin"; 
    
    boolean matchFound = false;

    try (PreparedStatement ps = connection.prepareStatement(authQuery);
         ResultSet rs = ps.executeQuery()) { 
        
        while (rs.next()) {
            String emailAuth = rs.getString("email");
            String passwordAuth = rs.getString("password");
            
            
            if (emailAuth.equals(email) && passwordAuth.equals(password)) {
                String fullName = rs.getString("fullName");
                System.out.println("Account found! Welcome, " + fullName);
                matchFound = true;
                break; 
            }
        }
        
        if (!matchFound) {
            System.out.println("Invalid email or password.");
        }
        
    } catch (SQLException ex) {
        System.out.println("Database Error Occurred: " + ex.getMessage());
    }
}
}
