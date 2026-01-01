package test.java.memoranda;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import main.java.memoranda.StoryTask;


class StoryTaskTest {

    private StoryTask test;
    JSONObject json;

    @BeforeEach
    void setUp() {
    	json = new JSONObject();        
        try {
			json.put("subject", "task 1");
			json.put("description", "description of user story 1");
			json.put("ref", "2");			
			json.put("created_date", DateTimeFormatter.ISO_ZONED_DATE_TIME.format(ZonedDateTime.now()));
			json.put("completed_date", DateTimeFormatter.ISO_ZONED_DATE_TIME.format(ZonedDateTime.now().plusDays(1)));
			JSONObject storyJson = new JSONObject();
			storyJson.put("ref", "1");
			json.put("user_story_extra_info", storyJson);
		} catch (JSONException e) {
			e.printStackTrace();
		}        
    }

    @Test
    @DisplayName("Test new scrum task")
    void testNewScrumTask() {
    	test = new StoryTask(json);
        assertTrue(test.getTitle().equals("task 1"));                
        
    }
    
    @Test
    @DisplayName("Test scrum task to json")
    void testToJson() {
    	test = new StoryTask(json);
    	JSONObject intermediateObject = test.toJson();
    	StoryTask testCopy = new StoryTask(intermediateObject);
        assertTrue(testCopy.getTitle().equals("task 1"));                
        
    }
    

}