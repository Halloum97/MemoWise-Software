package test.java.memoranda;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.java.memoranda.UserStory;


class UserStoryTest {

    private UserStory test;

    @BeforeEach
    void setUp() {
        
    }

    @Test
    @DisplayName("Test new User Story, no tasks")
    void testNewUserStory() {
        JSONObject json = new JSONObject();
        JSONArray tasklessArray = new JSONArray();
        try {
			json.put("subject", "user story 1");
			json.put("description", "description of user story 1");
			json.put("ref", "1");
			json.put("total_points", "18");
			JSONObject statusJson = new JSONObject();
			statusJson.put("name", "in-progress");
			json.put("status_extra_info", statusJson);
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        test = new UserStory(json, tasklessArray);
        assertTrue(test.getTitle().equals("user story 1"));                
        
    }
    
    //This test will ensure that toJson() produces
    //an accurate copy of the UserStory object that can be used
    //to recreate the original object.
    @Test
    @DisplayName("Test toJson() method")
    void testToJson() {
        JSONObject json = new JSONObject();
        JSONArray tasklessArray = new JSONArray();
        try {
			json.put("subject", "user story 1");
			json.put("description", "description of user story 1");
			json.put("ref", "1");
			json.put("total_points", "18");
			JSONObject statusJson = new JSONObject();
			statusJson.put("name", "in-progress");
			json.put("status_extra_info", statusJson);
			test = new UserStory(json, tasklessArray);
	        JSONObject toJson = test.toJson();	        
			UserStory testCopy = new UserStory(toJson, toJson.getJSONArray("taskArray"));
			assertTrue(testCopy.getTitle().equals("user story 1"));
		} catch (JSONException e) { 
			e.printStackTrace();
		}            
                        
        
    }

}