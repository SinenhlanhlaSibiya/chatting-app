/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package registrationloginapp;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/**
 *
 * @author RC_Student_lab
 */
public class RegistrationLoginApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Registration registration = new Registration();
        Login login = new Login();
        
        System.out.println("=== User Registration ===");
        System.out.println("Please enter your first name: ");
        String firstName = scanner.nextLine();
        
        System.out.println("Please enter your last name: ");
        String lastName = scanner.nextLine();
        
        System.out.println("Please enter your username: ");
        String username = scanner.nextLine();
        
        System.out.println("Please enter your password: ");
        String password = scanner.nextLine();
        
        System.out.println("Please enter your cell phone number (e.g. +27831234567): ");
        String cellPhone = scanner.nextLine();
        
        User newUser = new User(username, password, cellPhone, firstName, lastName);
        String registrationMessage = registration.registerUser(newUser);
        System.out.println(registrationMessage);
        
        if (!registrationMessage.equals("User has been registered successfully.")){
            System.out.println("Please restart and try again.");
            return;
        }
        
        //Login Steps
        System.out.println("\n=== User Login ===");
        System.out.println("Enter username: ");
        String loginUsername = scanner.nextLine();
        
        System.out.println("Enter password: ");
        String loginPassword = scanner.nextLine();
        
        boolean loginStatus = login.loginUser(loginUsername, loginPassword, newUser);
        System.out.println(login.returnLoginStatus(loginStatus, newUser));
        
        scanner.close();
    }
    
}

