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
import main.java.memoranda.TaigaProject;
import main.java.memoranda.UserStory;


class TaigaProjectTest {

	private TaigaProject projectTest;
    private UserStory testStory;
    private Sprint testSprint;
    JSONObject json;
	JSONObject jsonSprint;
	JSONObject jsonProject;
	JSONArray jsonStoriesArr;
	JSONArray jsonSprintsArr;

    @BeforeEach
    void setUp() {
    	json = new JSONObject();
    	jsonSprint = new JSONObject();
    	jsonStoriesArr = new JSONArray();
    	jsonProject = new JSONObject();
    	    	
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
			
			//create a sprints array
			jsonSprintsArr = new JSONArray();
			jsonSprint.put("name", "sprint 1");
			jsonSprint.put("estimated_start", DateTimeFormatter.ISO_LOCAL_DATE.format(ZonedDateTime.now()));
			jsonSprint.put("estimated_finish", DateTimeFormatter.ISO_LOCAL_DATE.format(ZonedDateTime.now().plusDays(1)));
			jsonSprint.put("user_stories", jsonStoriesArr);
			Sprint sprintObj = new Sprint(jsonSprint);
			JSONObject jsonSprintObj = sprintObj.toJson();
			jsonSprintsArr.put(jsonSprintObj);			
			
			//create a project
			JSONArray membersArr = new JSONArray();
			for (int i = 0; i < 3; i++) {
				JSONObject newMember = new JSONObject();
				newMember.put("username", "Username" + i);
				membersArr.put(i, newMember);
			}
			jsonProject.put("name", "Wolkenschieber");
			jsonProject.put("description", "SER 316 Project");
			jsonProject.put("members", membersArr);
			String createdTime = DateTimeFormatter.ISO_ZONED_DATE_TIME.format(ZonedDateTime.now());
			jsonProject.put("created_date", createdTime);			
			
			
		} catch (JSONException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	        	
    }

    @Test
    @DisplayName("Test New Project, One Sprint, One User Story")
    void testNewUserStory() {
        projectTest = new TaigaProject(jsonProject, jsonSprintsArr);
                
        assertTrue(projectTest.getTitle().equals("Wolkenschieber"));
        
    }
    
    @Test
    @DisplayName("Test Project to json and back")
    void testToJson() {    	
    	testSprint = new Sprint(jsonSprint);                     
        projectTest = new TaigaProject(jsonProject, jsonSprintsArr);
        JSONObject intermediateObject = projectTest.toJson();
        TaigaProject testCopy = new TaigaProject(intermediateObject);
        assertTrue(testCopy.getTitle().equals("Wolkenschieber"));
    }

}