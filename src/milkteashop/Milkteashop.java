package milkteashop;

import java.sql.*;
import java.util.*;

import dao.*;
import models.*;

public class Milkteashop {
    
    private static final Scanner sc = new Scanner(System.in);
    private static final AdminDAO adminDAO = new AdminDAO();
    
    private static final Admin admin = new Admin();
    private static class CancelException extends RuntimeException {}
    
    public static void main(String[] args) {
        
        System.out.println("TIP FOR THE SYSTEM:");
        System.out.println("Enter the keyword CANCEL or 0 to cancel a certain processes in the system. :>");
        boolean running = true;
        while(running){
            
            System.out.println("");
            System.out.println("----- WELCOME TO MILKTEA SHOP -----");
            System.out.println("Enter as:");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. or Exit?");
            try{
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch(choice){
                case 1: adminloginregister(); break;
                case 2: customerloginregister(); break;
                case 3: System.out.println("Goodbye Thank You!"); running = false;
                default: System.out.println("Invalid choice!");
            }
            }catch(CancelException e){
                System.out.println("Cancelled!");
            }catch(Exception e){
                System.out.println("ERROR: Invalid input!");
            }
            
        }
        
    }
    
    public static void adminloginregister(){
        while(true){
        System.out.println("");
        System.out.println("----- ADMIN -----");
        System.out.println("1. Sign in");
        System.out.println("2. Sign up");
            
        try{
            int choice = readInt("Select: "); 
            
            switch(choice){
                case 1: 
                    System.out.println("");
                    System.out.println("----- SIGN IN -----"); 
                    System.out.println("Enter email/username: ");
                    String email = readString();
                    System.out.println("Enter password: ");
                    String password = readString();
                    
                    adminDAO.authentication(email, password);
                    break;
                case 2: 
                    System.out.println("Enter your full name: ");
                    String fullname = readString();
                    System.out.println("Enter email/username: ");
                    String emailR = readString();
                    System.out.println("Enter password: ");
                    String passwordR = readString();
                    
                    Admin admin = new Admin(fullname, emailR, passwordR);
                    
                    adminDAO.registerAdmin(admin);
                    break;
                default: System.out.println("Invalid choice!");
            }
        }catch(CancelException e){
            System.out.println("Cancelled!");
            return;
        }
        
        }
    }
    
    public static void customerloginregister(){
        while(true){
        System.out.println("");
        System.out.println("----- CUSTOMERS -----");
        System.out.println("1. Sign in");
        System.out.println("2. Sign up");
            
        try{
            int choice = readInt("Select: "); 
            
            switch(choice){
                case 1: System.out.println("Incoming feature!"); break;
                case 2: System.out.println("Incoming feature!"); break;
                default: System.out.println("Invalid choice!");
            }
        }catch(CancelException e){
            System.out.println("Cancelled!");
            return;
        }
        
        }
    }
    
    //CancelException Handling Section --------------------------------------------------------------------------
    public static int readInt(String input){
        while(true){
            System.out.print(input);
            String select = sc.nextLine().trim();
            if(select.equalsIgnoreCase("cancel")){ throw new CancelException();}
      
            try{
                int num = Integer.parseInt(select);
                if(num == 0) {throw new CancelException();}
                return num;
            }catch(NumberFormatException e){
                System.out.println("ERROR: Invalid input. Please enter a valid number.");
            }
        }
    }
    
    public static String readString(){
        while(true){
            String select = sc.nextLine().trim();
            if(select.equalsIgnoreCase("cancel") || select.equals("0")){ throw new CancelException();}
            
            return select;
           
        }
    }
    
}
