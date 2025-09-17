/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package registrationloginapp;

import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationLoginAppTest {
    
    private Registration registration;
    private Login login;
    private User validUser;
    
    void setUp() {
        registration = new Registration
        login = new Login();
        validUser = new User("kyl_1", "Ch&&sec@ke99!", "+27839686976", " kyle", "Smith");
    }
    
    // Username Test
    @Test
    public void testValidUsername() {
        assertTrue(registration.checkUserName("kyl_1"));
    }
    
    @Test
    public void testVaildUsername_NoUnderscore() {
         assertFalse(registration.checkUserName("kyle"));
    }

    @Test
    public void test() {
    }
    /**
     * Test of getCellPhone method, of class User.
     */
    

    /**
     * Test of getFisrtName method, of class User.
     */
    @Test
    public void testGetFisrtName() {
    }

    /**
     * Test of getLastName method, of class User.
     */
    @Test
    public void testGetLastName() {
    }
    
}
