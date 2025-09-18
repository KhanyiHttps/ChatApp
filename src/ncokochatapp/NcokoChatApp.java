/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ncokochatapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class NcokoChatApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        Scanner input = new Scanner(System.in);
        Login method = new Login();

        System.out.println("Press 1 to access app");
      int option = input.nextInt();
      

        while (option !=3) {
            System.out.println("\n======================= Hello there, Welcome to iNcoko chat app ===================================");
            System.out.println("========================== Please choose an option ========================");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
           
            option = input.nextInt(); //allows user to enter input
            input.nextLine(); // 

            switch (option) {
                case 1: // Registration
                    System.out.println("\n=== Register ===");
                    System.out.print("Enter a username that is <= 5 charactrs long and contains an underscore ('_'): ");
                    String username = input.nextLine();

                    System.out.print("Enter a password that is atleast 8 characters long, has an uppercase, a lowercasee, a digit and a special character: ");
                   
                         
                    String password = input.nextLine();

                    System.out.print("Enter South African cell number (+27...): ");
                    String cellNumber = input.nextLine();

                    String output = method.registerUser(username, password, cellNumber); //calling the register method
                    System.out.println(output);
                    break;

                case 2: // Login
                    System.out.println("\n=== Login ===");
                    System.out.print("Enter username: ");
                    String loginUser = input.nextLine();

                    System.out.print("Enter password: ");
                    String loginPass = input.nextLine();

                    boolean success = method.loginUser(loginUser, loginPass);
                    
                    if (success){
                        System.out.println("Login successful! Welcome, " + loginUser);
                    } else{
                        System.out.println("Login failed! Invalid username or password."   );
                    }
                     
                    break;

                case 3: // Exit
                    System.out.println("Exiting the application. Bye!");
          
                    break;
 
                default: // defaut message will show an invalid choice
                    System.out.println("Invalid option. Please try again.");
            }
        }
        //END OF WHILE LOOP
         input.close();  
    }
 
}


//ERRORS - ASK SAM J
// DOES NOT DISPLAY ERROR WHEN WRONG USERNAME IS ENTERED, IT JUST GOES TO THE 'ENTER PASSWORD..' LINE