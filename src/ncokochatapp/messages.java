/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ncokochatapp;

import javax.swing.JOptionPane;
import java.io.*;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

/**
 *
 * @author RC_Student_Lab
 */
public class messages {
     private static int totalMessages = 0;
     private static int messageCounter = 0;
     
     public void messageFeautures(){
         JOptionPane.showMessageDialog(null, "Welcome to iNcoko Messaging", "Ncoko chat", JOptionPane.INFORMATION_MESSAGE);
         
         int option = 0;
         
         while (option != 3){
            String menuChoice = JOptionPane.showInputDialog("""
                                                         =============== Ncoko Chat Messaging Menu========
                                                         1. Send Messages
                                                         2. Show stored messages (coming soon..)
                                                         3. Quit
                                                         Enter your choice (1-3)"""); //menu is in a text box
            if (menuChoice == null) return; //this will return if user cancels
            if (!menuChoice.matches("\\d+")){
                JOptionPane.showMessageDialog(null, "Please enter a number (1-3)");
                continue;
            }
            
            option = Integer.parseInt(menuChoice);
            switch(option){
                case 1:
                    //sendMessages();
                    break;
                case 2:
                    //showStoredMessages();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Exiting Messaging. Returning to main menu");
                    break;
                default:
                   JOptionPane.showMessageDialog(null, "Invalid option. Please enter (1-3) ");
                    
            }

         } //end of while loop
     }
     
     private void sendMessages(){
         String userInput = JOptionPane.showInputDialog("How many messages would you like to send?");
         if (userInput == null || !userInput.matches("\\d+")){
             JOptionPane.showMessageDialog(null, "Invalid number entered");
             return;
         }
         int numOfMessages = Integer.parseInt(userInput);
         
         for (int i = 1; i<= numOfMessages; i++){ // initialising, setting condition and incrementing
            messageCounter++;
            String messageID = String.valueOf((int)(Math.random() * 1_000_000_000));
            String recipientNumber = JOptionPane.showInputDialog("Entr recipient cell number (+27...)");
             if (recipientNumber == null || !checkRecipientCell(recipientNumber)){
                 JOptionPane.showMessageDialog(null, "Invalid cell number. It must start with '+27' and be 10 digits long ");
             }
             
             String textMessage = JOptionPane.showInputDialog(" Enter your message (max 250 characters)");
               if(textMessage == null)return;
               if(textMessage.length()>250){
                   JOptionPane.showMessageDialog(null, "Message is too long" + (textMessage.length() - 250) + "characters.");
               }
            String messageHash = createMessageHash(messageID, textMessage, i);
            
            //Message actions using an array
             String[] options = {"Send Message","Disregard Message","Store Message"};
             int choice = JOptionPane.showOptionDialog(null,
                    "Choose an action for this message:",
                    "Message Options",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]);
             
             String status = ""; //this will show the result based on what the user picked
             
             switch(choice){
                 case 0: // start at zero because we are using an array to show the actions and the fisrt action is at index 0
                     status = "Message successfully sent!";
                     totalMessages++; //incrementing of messages
                     break;
                 case 1:
                     status = "Messag disregarded.";
                     break;
                 case 2:
                     status = "Message stored successfully";
                     storeMessage(messageID, recipientNumber, textMessage, messageHash);
                     break;
                 default:
                     status = "Action cancelled";
                     break;
                     
             }
             
              JOptionPane.showMessageDialog(null,
                    "Message Details:\n-------------------------\n"
                  + "Message ID: " + messageID + "\n"
                  + "Message Hash: " + messageHash + "\n"
                  + "Recipient: " + recipientNumber + "\n"
                  + "Message: " + textMessage + "\n\n"
                  + status);
             
            
         } //end of for loop
         JOptionPane.showMessageDialog(null, "Total messagaes sent are :" + totalMessages);
     } // end of send mssages method
     
     //STORING MESSAGES IN A JSON FIL USING CHATGPT
       
}
