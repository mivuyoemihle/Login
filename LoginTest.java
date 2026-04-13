/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.login;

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
public class LoginTest {
    
    public LoginTest() {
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
     * Test of main method, of class Login.
     */
    @Test
    public void testMain() {
        System.out.println("main");
        String[] args = null;
        Login.main(args);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkUserName method, of class Login.
     */
    @Test
    public void testCheckUserName() {
        System.out.println("checkUserName");
        String username = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkUserName(username);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkPasswordComplexity method, of class Login.
     */
    @Test
    public void testCheckPasswordComplexity() {
        System.out.println("checkPasswordComplexity");
        String password = "";
        Login instance = new Login();
        boolean expResult = false;
        boolean result = instance.checkPasswordComplexity(password);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
        
public class LoginTest {

// Helper method to create a valid user
private Login createValidUser() {
return new Login("kyl_1", "Ch&&sec@ke99!", "0838968976", "Kyle", "Smith");
}

// Test if valid username returns success message
@Test
public void testUsernameCorrectlyFormatted_ReturnsSuccessMessage() {
Login user = createValidUser();
String expected = "Username successfully captured. Password successfully captured. Cell phone number successfully added.";
assertEquals(expected, user.registerUser());
}

// Test if invalid username returns error message
@Test
public void testUsernameIncorrectlyFormatted_ReturnsErrorMessage() {
Login user = new Login("kyle!!!!!!!", "Ch&&sec@ke99!", "0838968976", "Kyle", "Smith");
String expected = "Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.";
assertEquals(expected, user.registerUser());
}

// Test if valid password passes validation (via registerUser)
@Test
public void testPasswordMeetsComplexity_ReturnsSuccessMessage() {
Login user = createValidUser();
String expected = "Username successfully captured. Password successfully captured. Cell phone number successfully added.";
assertEquals(expected, user.registerUser());
}

// Test if weak password returns error message
@Test
public void testPasswordDoesNotMeetComplexity_ReturnsErrorMessage() {
Login user = new Login("kyl_1", "password", "0838968976", "Kyle", "Smith");
String expected = "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
assertEquals(expected, user.registerUser());
}

// Test if valid phone number passes validation
@Test
public void testCellPhoneCorrectlyFormatted_ReturnsSuccessMessage() {
Login user = createValidUser();
String expected = "Username successfully captured. Password successfully captured. Cell phone number successfully added.";
assertEquals(expected, user.registerUser());
}

// Test if invalid phone number returns error message
@Test
public void testCellPhoneIncorrectlyFormatted_ReturnsErrorMessage() {
Login user = new Login("kyl_1", "Ch&&sec@ke99!", "08966553", "Kyle", "Smith");
String expected = "Cell phone number incorrectly formatted or does not contain international code.";
assertEquals(expected, user.registerUser());
}

// Test successful login returns true
@Test
public void testLoginSuccessful_ReturnsTrue() {
Login user = createValidUser();
assertTrue(user.loginUser("kyl_1", "Ch&&sec@ke99!"));
}

