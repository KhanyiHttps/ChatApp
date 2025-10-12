/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package ncokochatapp;

import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Test class for Message class (Part 2)
 * @author RC_Student_lab
 */
public class MessageNGTest {
    
    Message msg = new Message(); //object so that i can use it to call methods i want to tst easier

    //  check if message is under 250 characters (success case)
    @Test
    public void testMessageWithinLimit() {
        Assert.assertTrue(msg.checkMessageLength("Hi Mike, can you join us for dinner tonight"));
    }

    //  checks if message exceeds 250 characters (failure case)
    @Test
    public void testMessageExceedsLimit() {
        String longMessage = "A".repeat(260);
        Assert.assertFalse(msg.checkMessageLength(longMessage));
    }

    //  check valid cellphone number (+27 format)
    @Test
    public void testValidRecipientCell() {
        Assert.assertTrue(msg.checkRecipientCell("+27718693002"));
    }

    //  check invalid cellphone number (missing +27)
    @Test
    public void testInvalidRecipientCell() {
        Assert.assertFalse(msg.checkRecipientCell("08575975889"));
    }

    //  checks correct message hash generation
    
    @Test
    public void testCreateMessageHash() {
        String result = msg.createMessageHash("00252025", "Hi thanks", 0);
        Assert.assertEquals(result, "00:0:HITHANKS");
    }

    // check message ID generation (not null or empty)
    @Test
    public void testGenerateMessageID() {
        String messageID = msg.generateMessageID();
        Assert.assertNotNull(messageID);
        Assert.assertTrue(messageID.length() > 0);
    }

    //  check send message outcomes based on choice
    @Test
    public void testSendMessageSent() {
        String result = msg.sendMessageAction(0); // if user selects Send
        Assert.assertEquals(result, "Message successfully sent!");
    }

    @Test
    public void testSendMessageDisregard() {
        String result = msg.sendMessageAction(1); // if user selects Disregard
        Assert.assertEquals(result, "Press 0 to delete message.");
    }

    @Test
    public void testSendMessageStore() {
        String result = msg.sendMessageAction(2); // if user selects Store
        Assert.assertEquals(result, "Message successfully stored.");
    }
}
