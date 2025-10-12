/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package ncokochatapp;

import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {
    
    public LoginNGTest() {
    }
   Login method = new Login();
    /**
     * Test of checkUsername method, of class Login.
     */
    @Test
    public void testCheckValidUsername() {
          Assert.assertTrue(method.checkUsername("Kha_y"));
    } //checkling valid username

     @Test
    public void testCheckInValidUsername() {
          Assert.assertFalse(method.checkUsername("Khanyii"));
    } //checking Invalid Username
    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testValidCheckPasswordComplexity() {
         Assert.assertTrue(method.checkPasswordComplexity("Khanyi@123"));
    }
    @Test
    public void testInvalidCheckPasswordComplexity() {
         Assert.assertFalse(method.checkPasswordComplexity("Khanyi"));
    }

    /**
     * Test of checkCellNumber method, of class Login.
     */
    @Test
    public void testValidCheckCellNumber() {
         Assert.assertTrue(method.checkCellNumber("+27786541243"));
    }
    @Test
    public void testInvalidCheckCellNumber() {
         Assert.assertFalse(method.checkCellNumber("0832612876"));
    }

    /**
     * Test of registerUser method, of class Login.
     */
    @Test
    public void testRegisterUser() {
         //  Successful registration
    String successMsg = method.registerUser("Kha_y", "Khanyi@123", "+27786541243");
    Assert.assertEquals(successMsg, "Registration successful!", "Valid registration should succeed.");

    // Unsuccessful registration
    String failMsg = method.registerUser("Khanyi", "Khanyi", "0832612876");
    Assert.assertTrue(failMsg.contains("Username is not correctly formatted") 
            || failMsg.contains("Password is not correctly formatted")
            || failMsg.contains("Cell number is incorrectly formatted"),
            "Invalid registration should return error messages.");
    }

    /**
     * Test of loginUser method, of class Login.
     */
    @Test
    public void testLoginUser() {
        method.registerUser("Kha_y", "Khanyi@123", "+27786541243");
        
        //successful login
        boolean loginSuccess = method.loginUser("Kha_y", "Khanyi@123");
    Assert.assertTrue(loginSuccess, "Login should succeed with correct credentials.");

    // Failed login
    boolean loginFail = method.loginUser("kh1", "bill");
    Assert.assertFalse(loginFail, "Login should fail with incorrect credentials.");
        
    }
    
}
