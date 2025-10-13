package ncokochatapp;
import javax.swing.*; // imports for all JOptionPane
import java.io.*; // imports for fileReader and FileWriter
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_Lab
 */
public class Message {
    private static int totalMessages = 0;
    private static int messageCounter = 0;
    private static String allMessages = "";
    
    public boolean checkMessageID(String messageID){ // this method ensures that the message ID is <= 10 characaters
     return messageID != null && messageID.length()<= 10;   
    } //nd of checkmsgID //ASK JW
    
    
    public boolean checkRecipientCell(String cellNumber){ // validation of south african numbr
      return cellNumber != null && cellNumber.matches("\\+27\\d{9}"); // changed method to boolean
    } // end of check Cell
    
    
    public String createMessageHash(String ID, String message, int counter){ // will create a message hash
        String firstTwo = ID.length() >=2 ? ID.substring(0,2) : ID; //this gets the first two didgits of the ID
        
        String[] words = message.trim().split("\\s+"); // this will split the message into words
        String firstWord = words.length > 0 ? words [0] : "";
         String lastWord = words.length > 1 ? words[words.length - 1] : firstWord ;
         
         String hash = firstTwo + ":" + counter + ":" + firstWord + lastWord;
         
         return hash.toUpperCase(); //this converts the hash to all caps
        
        
    }
    public void messageFeatures(){
           JOptionPane.showMessageDialog(null,
            "Welcome Ncoko Chat App.",
            "Let's chat!",
            JOptionPane.INFORMATION_MESSAGE);

    int option = 0;

    while (option != 3) {
        String menuChoice = JOptionPane.showInputDialog("""
                =============== Ncoko Menu ===============
                 Enter your choice (1-3):                                       
                1. Send Messages
                2. Show recently sent messages
                3. Quit
               """);

        if (menuChoice == null) return; // exit if user cancels
        if (!menuChoice.matches("\\d+")) { //this maks sure the users input is a digit. if user types "hi", it will show an error
            JOptionPane.showMessageDialog(null, "Please enter a number between 1 and 3.");
            continue;
        }

        option = Integer.parseInt(menuChoice);// converts int to string

        switch (option) {
            case 1:
                sendMessage(); // calls the sendMessage() method
                break;
            case 2:
                JOptionPane.showMessageDialog(null, "This feature is still being developed (Coming Soon.)");
                break;
            case 3:
                JOptionPane.showMessageDialog(null, "Exiting App. Thank you for chatting with us!.");
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid option. Try again.");
        }
    } //end of msg features
    }
    //MAIN METHOD
    public void sendMessage(){ //displays message option menu (send, disregard, store)
        
       JOptionPane.showMessageDialog(null, "Welcome to iNcoko Messaging!", "Ncoko Chat", JOptionPane.INFORMATION_MESSAGE);
       
       String userInput = JOptionPane.showInputDialog("How many messages would you like to send?");
       
       if (userInput == null || !userInput.matches("\\d+")){
           JOptionPane.showMessageDialog(null, "Invalid number entered");
           //return; is this ncssary?
       }
       
       int numOfMessages = Integer.parseInt(userInput);
       
       for(int i = 1; i <= numOfMessages; i++){
           
           messageCounter++;  
           String messageID = String.valueOf((int) (Math.random()* 1_000_000_000)); //genrates mesageID
           
           String recipientNumber = JOptionPane.showInputDialog("Enter the recipient's numbr (+27)");
           if (recipientNumber == null || !checkRecipientCell(recipientNumber)){
               JOptionPane.showMessageDialog(null, "Invalid cell number. \nIt must start with '+27' and be 10 digits long.");
               continue;
           }
           
           String textMessage = JOptionPane.showInputDialog("Enter you message (max 250 characters");
           if (textMessage == null) return;
           if (textMessage.length()> 250){
               JOptionPane.showMessageDialog(null, "Your message exceeds specified charactrs by" + (textMessage.length()- 250) + "characters");
           }
           
           String messageHash = createMessageHash(messageID, textMessage, i);
           
           // message actions tha user will pick from
           String[] options = {"Send Message", "Disregard Message", "Store Message"};
           int choice = JOptionPane.showOptionDialog(
                   null,
                   "Choose an action for this message:", 
                   "Message Options",
                   JOptionPane.DEFAULT_OPTION, 
                   JOptionPane.INFORMATION_MESSAGE , 
                   null, options, 
                   options[0]);
           
           String status;  //this is dclaring the status of each message based on the users choices
           
           switch(choice){
               case 0:  //case starts at zero because i used an array to store the options. 0 = send messages etc
                   status = "Message successfully sent!";
                   totalMessages++; //increment
                   allMessages += "MessadeID:" + messageID + "\n" //assigned all
                               + "Recipient:" + recipientNumber + "\n"
                               + "Message:" + textMessage + "\n\n";
                   break;
               case 1:
                   status = "Message disregarded";
                   break;
               case 2:
                   status = "Message stored successfully.";
                   storeMessage(messageID, recipientNumber, textMessage, messageHash);
                   break;
               default:
                   status = "Action cancelled";
                   break;
           }
           
           JOptionPane.showMessageDialog(null, /// this display no matter what the user picked
                   "Message Details: \n=======\n"
                    + "Message ID: " + messageID + "\n"
                    + "Message Hash :" + messageHash + "\n"
                    + "Recipient:" + recipientNumber + "\n"
                    + "Message" + textMessage + "\n\n"
                    + status);
                 
           
          } //END OF FOR LOOP
        
    }
    
    public void printMessages(){ //method displays all the messages that have ben sent so far
        if (allMessages.isEmpty()){
            JOptionPane.showMessageDialog(null, "No messages have been sent yet");
        } else {
            JOptionPane.showMessageDialog(null, "Sent Messages: \n\n" + allMessages);
        }
    } //end of prntmsg method
    
    public int returnTotalMessages(){ 
     JOptionPane.showMessageDialog(null, "Total messages sent: " + totalMessages);// this method returns total number of messages sent so far
        return totalMessages;
    }
    
    @SuppressWarnings("unchecked")  // tells compiler to ignore warnings
    public void storeMessage(String ID, String recipient, String message, String hash){
        JSONParser parser = new JSONParser();
        JSONArray messageList = new JSONArray();

        try {
            FileReader reader = new FileReader("storedMessages.json");
            Object obj = parser.parse(reader);
            messageList = (JSONArray) obj;
            reader.close();
        } catch (IOException | ParseException e) {
            
        }

        JSONObject msg = new JSONObject();
        msg.put("MessageID", ID);
        msg.put("Recipient", recipient);
        msg.put("Message", message);
        msg.put("MessageHash", hash);
        messageList.add(msg);

        try (FileWriter file = new FileWriter("storedMessages.json")) {
            file.write(messageList.toJSONString());
            file.flush();
            JOptionPane.showMessageDialog(null, "Message saved successfully.");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error saving message.");
        }
     
    }
  // Helper methods for unit testing (non-redundant, small and isolated)
public boolean checkMessageLength(String message) {
    return message != null && message.length() <= 250;
}

public String generateMessageID() {
    return String.valueOf((int)(Math.random() * 1_000_000_000));
}

public String sendMessageAction(int choice) {
    switch (choice) {
        case 0: return "Message successfully sent!";
        case 1: return "Press 0 to delete message.";
        case 2: return "Message successfully stored.";
        default: return "Invalid action.";
    }
}
  
}
