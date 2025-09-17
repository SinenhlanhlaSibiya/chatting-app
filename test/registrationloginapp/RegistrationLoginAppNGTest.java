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
public class RegistrationLoginAppNGTest {
    
    private Registation registration;
    private Login login;
    private User validUser;
   
    void setUp(){
        registration = new Registration();
        login = new Login();
        validUser = new User
    }

    /**
     * Test of main method, of class RegistrationLoginApp.
     */
    @Test
    public void testMain() {
    }

    private static class Registation {

        public Registation() {
        }
    }
    
}
