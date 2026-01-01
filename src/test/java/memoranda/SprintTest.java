package test.java.memoranda;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.java.memoranda.Sprint;
import main.java.memoranda.StoryTask;
import main.java.memoranda.UserStory;


class SprintTest {

    private UserStory testStory;
    private Sprint testSprint;
    JSONObject json;
	JSONObject jsonSprint;
	JSONArray jsonStoriesArr;

    @BeforeEach
    void setUp() {
    	json = new JSONObject();
    	jsonSprint = new JSONObject();
    	jsonStoriesArr = new JSONArray();
    	    	
    	try {
    		//create a user story
			json.put("subject", "user story 1");
			json.put("description", "description of user story 1");
			json.put("ref", "1");
			json.put("total_points", "18");
			JSONObject statusJson = new JSONObject();
			statusJson.put("name", "in-progress");
			json.put("status_extra_info", statusJson);
			jsonStoriesArr.put(json);
			
			//create a sprint
			jsonSprint.put("name", "sprint 1");
			jsonSprint.put("estimated_start", DateTimeFormatter.ISO_LOCAL_DATE.format(ZonedDateTime.now()));
			jsonSprint.put("estimated_finish", DateTimeFormatter.ISO_LOCAL_DATE.format(ZonedDateTime.now().plusDays(1)));
			jsonSprint.put("user_stories", jsonStoriesArr);			
			
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	        	
    }

    @Test
    @DisplayName("Test new Sprint, One User Story")
    void testNewUserStory() {
        testSprint = new Sprint(jsonSprint);
                
        assertTrue(testSprint.getTitle().equals("sprint 1"));                
        
    }
    
    @Test
    @DisplayName("Test Sprint to json and back")
    void testToJson() {    	
    	testSprint = new Sprint(jsonSprint);
    	JSONObject intermediateObject = testSprint.toJson();
    	Sprint testCopy = new Sprint(intermediateObject);
        assertTrue(testCopy.getTitle().equals("sprint 1"));                
        
    }

}