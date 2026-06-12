/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.prog5121part3;

import java.util.Scanner;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class LoginSystem_1Test {
    
    public LoginSystem_1Test() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of checkUserName method, of class LoginSystem_1.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "kyl_1";
        boolean expResult = true;
        boolean result = LoginSystem_1.checkUserName(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class LoginSystem_1.
     */
    @Test    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "Ch&&sec@ke99";
        boolean expResult = true;
        boolean result = LoginSystem_1.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkCellPhoneNumber method, of class LoginSystem_1.
     */
    @Test
    public void testCheckCellPhoneNumber() {
        System.out.println("checkCellPhoneNumber");
        String number = "+27";
        boolean expResult = false;
        boolean result = LoginSystem_1.checkCellPhoneNumber(number);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageID method, of class LoginSystem_1.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        String MessageID = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.checkMessageID(MessageID);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkRecipientCell method, of class LoginSystem_1.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        String cell = "";
        String expResult = "";
        String result = LoginSystem_1.checkRecipientCell(cell);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of registerUser method, of class LoginSystem_1.
     */
    @Test
    public void testRegisterUser() {
        System.out.println("registerUser");
        String username = "";
        String password = "";
        String expResult = "";
        String result = LoginSystem_1.registerUser(username, password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of loginUser method, of class LoginSystem_1.
     */
    @Test
    public void testLoginUser() {
        System.out.println("loginUser");
        String username = "kyl_1";
        String password = "Ch&&sec@ke99";
        String storedUsername = "kyl_1";
        String storedPassword = "Ch&&sec@ke99";
        boolean expResult = true;
        boolean result = LoginSystem_1.loginUser(username, password, storedUsername, storedPassword);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of returnLoginStatus method, of class LoginSystem_1.
     */
    @Test
    public void testReturnLoginStatus() {
        System.out.println("returnLoginStatus");
        boolean status = false;
        String expResult = "Username or password incorrect, please try again.";
        String result = LoginSystem_1.returnLoginStatus(status);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of generateMessageID method, of class LoginSystem_1.
     */
    @Test
    public void testGenerateMessageID() {
        System.out.println("generateMessageID");
        String expResult = "";
        String result = LoginSystem_1.generateMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class LoginSystem_1.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        String messageId = "";
        String message = "";
        String expResult = "";
        String result = LoginSystem_1.createMessageHash(messageId, message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageLength method, of class LoginSystem_1.
     */
    @Test
    public void testCheckMessageLength() {
        System.out.println("checkMessageLength");
        String message = "";
        String expResult = "";
        String result = LoginSystem_1.checkMessageLength(message);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessages method, of class LoginSystem_1.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        int expResult = 0;
        int result = LoginSystem_1.returnTotalMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of sentMessage method, of class LoginSystem_1.
     */
    @Test
    public void testSentMessage() {
        System.out.println("sentMessage");
        String message = "";
        Scanner scanner = null;
        String messages = "";
        String senderCell = "";
        LoginSystem_1.sentMessage(message, scanner, messages, senderCell);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of storeMessage method, of class LoginSystem_1.
     */
    @Test
    public void testStoreMessage() {
        System.out.println("storeMessage");
        String messageId = "";
        String message = "";
        String recipient = "";
        LoginSystem_1.storeMessage(messageId, message, recipient);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of printMessages method, of class LoginSystem_1.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        String expResult = "";
        String result = LoginSystem_1.printMessages();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displayAllSendersAndRecipients method, of class LoginSystem_1.
     */
    @Test
    public void testDisplayAllSendersAndRecipients() {
        System.out.println("displayAllSendersAndRecipients");
        LoginSystem_1.displayAllSendersAndRecipients();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displayLongestMessage method, of class LoginSystem_1.
     */
    @Test
    public void testDisplayLongestMessage() {
        System.out.println("displayLongestMessage");
        LoginSystem_1.displayLongestMessage();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of searchByMessageID method, of class LoginSystem_1.
     */
    @Test
    public void testSearchByMessageID() {
        System.out.println("searchByMessageID");
        String searchID = "";
        LoginSystem_1.searchByMessageID(searchID);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of searchByRecipient method, of class LoginSystem_1.
     */
    @Test
    public void testSearchByRecipient() {
        System.out.println("searchByRecipient");
        String searchRecipient = "";
        LoginSystem_1.searchByRecipient(searchRecipient);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of deleteByHash method, of class LoginSystem_1.
     */
    @Test
    public void testDeleteByHash() {
        System.out.println("deleteByHash");
        String hash = "";
        boolean expResult = false;
        boolean result = LoginSystem_1.deleteByHash(hash);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of displayFullReport method, of class LoginSystem_1.
     */
    @Test
    public void testDisplayFullReport() {
        System.out.println("displayFullReport");
        LoginSystem_1.displayFullReport();
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }

    /**
     * Test of main method, of class LoginSystem_1.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        LoginSystem_1.main(args);
        // TODO review the generated test code and remove the default call to fail.
        //fail("The test case is a prototype.");
    }
    
}
