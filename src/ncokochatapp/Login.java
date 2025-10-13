    package ncokochatapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author RC_Student_lab
 */
public class Login {

    public Login() {
    }
   
    private String username;
    private String password;
    private String cellNumber;
    private String userFirstName;
    private String userLastName;

    // Username validation
    public boolean checkUsername(String username) {
        return username.contains("_") && username.length() <= 5;
    }

    // Password validation
    public boolean checkPasswordComplexity(String password) { //Method to validate password complexity
        boolean hasUpper = password.matches(".*[A-Z].*"); // validates uppercase
        boolean hasDigit = password.matches(".*[0-9].*"); //validates digits
        boolean hasSpecial = password.matches(".*[!@#$%^&*(),.?\":{}|<>].*"); // validatesspcial characters
        boolean longEnough = password.length() >= 8; // validates password length

        return hasUpper && hasDigit && hasSpecial && longEnough;
    } // END OF PSSWD VALIDATION METHOD

    
    public boolean checkCellNumber(String cellNumber) { //// Cell number validation
        return cellNumber.matches("\\+27\\d{9}");
    } // END OF CELL VALIDATION METHOD

   // declare local so that each error message displays if user enters wrong details on each option
    public String registerUser(String username, String password, String cellNumber) {  // Registers a new user
        String message = "";
        if (!checkUsername(username)) { // NB  >when code runs only this method returs
            message += "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.\n";
        }
        if (!checkPasswordComplexity(password)) {
            message += "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.\n";
        }
        if (!checkCellNumber(cellNumber)) {
            message += "Cell number is incorrectly formatted or does not contain an international code, please correct the number and try again.\n";
        } //END OF REGISTRATION METHOD

        
        if(message.equals("")){ //this means there is no error
        this.username = username;
        this.password = password;
        this.cellNumber = cellNumber;
        return "Registration successful!";
        }else{
            return message;
        }
        
         

        
    }

    // Login
    public boolean loginUser(String username, String password) {
        return this.username != null && this.username.equals(username) && this.password.equals(password);
    } // END OF LOGIN METHOD
}



