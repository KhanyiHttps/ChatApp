/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ncokochatapp;
import java.util.Scanner;
import javax.swing.JOptionPane;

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
        boolean successfulLogin = false;

        System.out.println("Press 1 to access app");
      int option = input.nextInt();
      

        while (option !=3) {
            System.out.println("\n======================= Hello there, Welcome to iNcoko chat app ===================================");
            System.out.println("========================== Please choose an option ========================");
            System.out.println("1. Register");
            System.out.println("2. Login");
             // added this to integrat the messages feature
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
                    System.out.println("\n=== Login To Start Chatting ===");
                    System.out.print("Enter username: ");
                    String loginUser = input.nextLine();

                    System.out.print("Enter password: ");
                    String loginPass = input.nextLine();

                    boolean success = method.loginUser(loginUser, loginPass);
                    
                    if (success){
                        System.out.println("Login successful! Welcome, " + loginUser);
                        Message msgFeature = new Message(); //creating an instance and object of the Messag class
                        msgFeature.messageFeatures(); //calling the  method that will open the menu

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
        //END OF FIRST WHILE LOOP
         input.close();  
         
    }
  
    
   // private static void sendMessages(){
      //  String numOfMessages = JOptionPane.showInputDialog("How many messages would you like to send?");
        
        //     if (numOfMessages == null){
          //  return;
       // } //end of if statement
          //   int numMessages = Integer.parseInt(numOfMessages); //this will convert the string to an integer to avoid variables being incompatible
             
          //   if (numOfMessages.isEmpty() || !numOfMessages.matches("\\d+")){ // makes sure that what user entered is a valid number
           //      JOptionPane.showMessageDialog(null, " Please enter a valid number");
            // }
            
                 
             
             //for (int i = 1; i <= numMessages; i++){
             //    JOptionPane.showMessageDialog(null, "Sending " + i + "of" + numMessages);
        //String recipientCell = JOptionPane.showInputDialog("Enter recipient's cellphon number (+27):");
       // if (recipientCell == null) continue;
       // String textMssage = JOptionPane.showInputDialog("nter your message (max 250 characters):");//
        
 
    //} //end of for lopp
    }
 


//GITHUB REPOSITORY 
// https://github.com/KhanyiHttps/ChatApp.git
//System.out.println("=======Ncoko Messaging=========");
           //System.out.println("===Choose an option (1-3)===");
          // System.out.println("1. Send Messages");
         //  System.out.println("2. Show recently sent messages");
          // System.out.println("3. Quit");
           
           //int choice = userInput.nextInt();
           //userInput.nextLine(); // so that program moves to the next line