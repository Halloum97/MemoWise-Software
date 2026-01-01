/**
 * UserStory.java
 * 
 * This class contains information about a user story.
 * 
 * @author - azeedyk
 * @version - 0.4
 */


package main.java.memoranda;

import java.util.ArrayList;

import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONArray;

/**
 * UserStory objects contain integers representing the User Story number and Story Points,
 * as well as a title, description, and status represented as strings,
 *  and a list of StoryTask objects.
 */
public class UserStory {
	private int storyPoints;
	private int userStoryNumber;
	private String title;
	private String description;
	private String status;
	private ArrayList<StoryTask> tasks;
	
	/**
	 * This specialized constructor takes a JSONObject and a JSONArray as an input.
	 * The JSONObject is used to create the StoryTask instance.
	 * The JSONArray is used to populate the "tasks" ArrayList.	  
	 * @param jsonObject - a JSONObject containing a StoryTask API reference
	 */
	public UserStory(JSONObject userStoryJson, JSONArray tasksArray) {
		try {
			this.title = userStoryJson.getString("subject");
			this.description = userStoryJson.getString("description");
			this.userStoryNumber = userStoryJson.getInt("ref");
			this.storyPoints = userStoryJson.optInt("total_points");
			this.status = userStoryJson.getJSONObject("status_extra_info").getString("name");
			this.tasks = new ArrayList<>();
			
			for (int i = 0; i < tasksArray.length(); i++) {
				tasks.add(new StoryTask(tasksArray.getJSONObject(i)));
			}
			
		} catch (JSONException e) {
			System.err.println("The following error occured when reading User Story JSON Object:" + e);			
		}
	}
	
	/**
	 * toJson returns a JSONObject representing the task.
	 * @return - JSONObject representing the task.
	 */	
	public JSONObject toJson() throws JSONException {
		JSONObject storyToJson = new JSONObject();
		JSONObject statusInfo = new JSONObject();
		JSONArray storyTasks = new JSONArray();
			
		storyToJson.put("description", this.description);
		storyToJson.put("subject", this.title);
		storyToJson.put("ref", this.userStoryNumber);
		storyToJson.put("total_points", this.storyPoints);
		statusInfo.put("name", status);
		storyToJson.put("status_extra_info", statusInfo);
		
		for (int i = 0; i < tasks.size(); i++) {
			storyTasks.put(tasks.get(i).toJson());
		}

		storyToJson.put("taskArray", storyTasks);
		
		return storyToJson;
	}		

	/**
	 * A getter for the total points of the user story.
	 * 
	 * @return - an integer representing the total story points
	 */
	public int getStoryPoints() {
		return storyPoints;
	}

	/**
	 * A setter for the total points of the user story.
	 * 
	 * @param storyPoints - an integer representing the total story points
	 */
	public void setStoryPoints(int storyPoints) {
		this.storyPoints = storyPoints;
	}

	/**
	 * A getter for the User Story number.
	 * 
	 * @return - an integer representing the User Story number
	 */
	public int getUserStoryNumber() {
		return userStoryNumber;
	}

	/**
	 * A setter for the User Story number.
	 * 
	 * @param userStoryNumber - the User Story number to set
	 */
	public void setUserStoryNumber(int userStoryNumber) {
		this.userStoryNumber = userStoryNumber;
	}

	/**
	 * A getter for the title/label of the User Story.
	 * 
	 * @return - the title/label of the User Story
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * A setter for the title/label of the User Story.
	 * 
	 * @param title - the title/label to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * A getter for the description of the User Story.
	 * 
	 * @return - a string containing the description of the User Story
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * A setter for the description of the User Story.
	 * 
	 * @param description - a string containing the description to set
	 */
	public void setDescription(String description) {
		this.description = description;
	}

	/**
	 * A getter for the status of the User Story (In progress, new, closed, etc.)
	 * 
	 * @return - a string representing the status of the User Story
	 */
	public String getStatus() {
		return status;
	}

	/**
	 * A setter for the status of the User Story.
	 * 
	 * @param status - string to set as the new status
	 */
	public void setStatus(String status) {
		this.status = status;
	}
	
	/**
	 * addTask is used to add a new task to an existing User Story.
	 * 
	 * @param task - A StoryTask object representing the task to be added.
	 */
	public void addTask(StoryTask task) {
		this.tasks.add(task);
	}
	
	/**
	 * addTask is used to add as new task to an existing User Story.
	 *  
	 * @param taskJson - A JSONObject representing the new task to be added.
	 */
	public void addtask(JSONObject taskJson) {
		this.tasks.add(new StoryTask(taskJson));
	}
	
	/**
	 * removeTask is used to remove a task from an existing User Story.
	 * 	
	 * @param taskNumber - an integer representing the task to be removed.
	 * @return - True if the task was successfully removed, else false.
	 */
	public Boolean removeTask(int taskNumber) {
		for (StoryTask task : tasks) {
			if (task.getTaskNumber() == taskNumber) {
				tasks.remove(task);
				return true;
			} 
		}
		return false;
	}


	
}