/**
 * Sprint.java
 * 
 * Sprint objects contain information about a specific sprint for each project. 
 * 
 * @author - azeedyk
 * @version - 0.5
 */

package main.java.memoranda;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;

/**
 * Sprint objects contain a ArrayList of UserStory objects, \
 * a title stored as a String, and a start and end date stored as LocalDate objects.
 */
public class Sprint {
	private ArrayList<UserStory> userStories;
	private String title;
	private LocalDate sprintStart;
	private LocalDate sprintEnd;
	
	/**
	 * This specialized constructor takes a JSON objects as a parameter
	 * and uses it to construct a new Sprint object.
	 * 
	 * @param jsonObject A jsonObject containing information about the sprint.
	 */
	public Sprint(JSONObject jsonObject) {
		this.userStories = new ArrayList<>();
		try {
			String unparsedStartTime = jsonObject.getString("estimated_start");
			String unparsedEndTime = jsonObject.getString("estimated_finish");
			JSONArray userStoriesArr = jsonObject.getJSONArray("user_stories");
			
			for (int i = 0; i < userStoriesArr.length(); i++) {
				JSONObject newStory = userStoriesArr.getJSONObject(i);
				if (newStory.has("taskArray")) {
					JSONArray storyTasks = newStory.getJSONArray("taskArray");
					this.userStories.add(new UserStory(newStory, storyTasks));
				}				
				
			}
			this.title = jsonObject.getString("name");			
			this.sprintStart = LocalDate.parse(unparsedStartTime, DateTimeFormatter.ISO_LOCAL_DATE);
			this.sprintEnd = LocalDate.parse(unparsedEndTime, DateTimeFormatter.ISO_LOCAL_DATE);
					
		} catch (JSONException e) {
			System.err.println("The following error occured when reading Sprint JSON Object:");
			System.err.println(e);
		}
	}
	
	/**
	 * toJson returns a JSONObject representing the Sprint.
	 * @return - JSONObject representing the Sprint.
	 */	
	public JSONObject toJson() {
		JSONObject sprintToJson = new JSONObject();
		JSONArray userStories = new JSONArray();
		try {			
			sprintToJson.put("name", this.title);
			sprintToJson.put("estimated_start", DateTimeFormatter.ISO_LOCAL_DATE.format(this.sprintStart));	
			sprintToJson.put("estimated_finish", DateTimeFormatter.ISO_LOCAL_DATE.format(this.sprintEnd));	
			for (UserStory story : this.userStories) {
				userStories.put(story.toJson());
			}
			sprintToJson.put("user_stories", userStories);			
		} catch (JSONException e) {
			System.err.println("The following error occured when exporting Sprint to JSON:");
			System.err.println(e);
		}
		return sprintToJson;
	}

	/**
	 * A getter for sprint titles.
	 * 
	 * @return the title as a String
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * A setter for sprint titles
	 * 
	 * @param title - the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * A getter for sprint start dates.
	 * 
	 * @return the sprint start date as LocalDate object
	 */
	public LocalDate getSprintStart() {
		return sprintStart;
	}

	/**
	 * A setter for sprint start dates.
	 * 
	 * @param sprintStart - LocalDate object new start date.
	 */
	public void setSprintStart(LocalDate sprintStart) {
		this.sprintStart = sprintStart;
	}

	/**
	 * A getter for sprint end dates.
	 * 
	 * @return the sprint end date as LocalDate object
	 */
	public LocalDate getSprintEnd() {
		return sprintEnd;
	}

	/**
	 * A setter for sprint end dates.
	 * 
	 * @param sprintEnd - LocalDate object new end date.
	 */
	public void setSprintEnd(LocalDate sprintEnd) {
		this.sprintEnd = sprintEnd;
	}
	
	/**
	 * addUserStory takes a UserStory object as a parameter
	 * and adds it to the list of UserStories in the sprint.
	 * 
	 * @param story - UserStory object containing the new User Story
	 */
	public void addUserStory(UserStory story) {
		this.userStories.add(story);
	}
	
	/**
	 * removeUserStory takes a UserStory object as a parameter
	 * and if the User Story is already in the sprint, 
	 * removes it from the list.
	 * 
	 * @param story - the UserStory object to be removed
	 */
	public void removeUserStory(UserStory story) {
		if (this.userStories.contains(story)) {
			this.userStories.remove(story);
		}
	}
}