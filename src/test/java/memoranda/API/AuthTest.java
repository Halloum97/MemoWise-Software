package test.java.memoranda.API;

import main.java.memoranda.API.ApiController;
import main.java.memoranda.API.Auth;
import main.java.memoranda.API.AuthenticationException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.io.IOException;

public class AuthTest {
    
    private ApiController controller;
    
    @BeforeEach
    void setUp() {
        controller = new ApiController();
    }
    
    @Test
    @DisplayName("Test a valid authentication with correct username and password")
    void testValidAuthentication() throws IOException {
       controller.authenticate("testing_api", "test1234");
       assertNotNull(controller.getAuth().getAuthToken());
       assertNotNull(controller.getAuth().getUserId());
       assertEquals("testing_api",controller.getAuth().getUsername());
    }
    
    @Test
    @DisplayName("Test an invalid authentication with incorrect username and password")
    void testInvalidAuthentication() throws IOException {
        controller.authenticate("test", "incorrect");
        assertNull(controller.getAuth());
    }
}
