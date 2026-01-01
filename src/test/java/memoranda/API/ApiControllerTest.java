package test.java.memoranda.API;

import main.java.memoranda.API.ApiController;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.util.Scanner;

public class ApiControllerTest {
    
    private ApiController apiTest;
    
    @BeforeEach
    void setUp() {
        apiTest = new ApiController();
    }
    
    @Test
    @DisplayName("Test initial state of ApiController class")
    void testInitialState() {
       assertNull(apiTest.getAuth());
       assertNotNull(apiTest.getConnection());
       assertEquals("https://api.taiga.io/api/v1/", apiTest.getBaseUrl());
       assertNotNull(apiTest.getProjects());
       assertTrue(apiTest.getProjects().isEmpty());
    }
    
    @Test
    @DisplayName("Test authenticate method of ApiController to authenticate and fetch Taiga data")
    void testAuthenticateAndFetchAndRefresh() throws IOException {
        apiTest.authenticate("testing_api", "test1234");
        assertNotNull(apiTest.getAuth().getAuthToken());
        assertNotNull(apiTest.getAuth().getUserId());
        assertEquals("testing_api", apiTest.getAuth().getUsername());
        assertTrue(apiTest.getProjects().size() == 1);
        assertTrue(apiTest.getProjects().get(0).getSprints().size() == 1);
        assertTrue(apiTest.getProjects().get(0).getTitle().equals("Test project 1"));
        assertTrue(apiTest.getProjects().get(0).getSprints().get(0).getTitle().equals("Test sprint 1"));
        
        assertTrue(apiTest.refreshAuth());
    }
}
