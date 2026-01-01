/**
 * StoryTask.java
 * 
 * This class contains information about a task for a user story.
 * 
 * @author - azeedyk
 * @version - 0.4
 */

package main.java.memoranda;

import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import org.json.JSONObject;
import org.json.JSONException;


/**
 * StoryTask objects contain the title of the task, the date and time created,
 * the date and time of completion, if completed, the Task# and the US#.
 * They will also contain a reference to the assigned team member when that class is available.
 */
public class StoryTask {	
	private String title;
	private ZonedDateTime creationTime;
	private ZonedDateTime completionTime;
	private int userStoryNumber;
	private int taskNumber;

	
	/**
	 * This specialized constructor takes a JSONObject as an input.
	 * The JSONObject is used to create the StoryTask instance.
	 * @param jsonObject - a JSONObject containing a StoryTask API reference
	 */
	public StoryTask(JSONObject jsonObject) {
		try {
			this.title = jsonObject.getString("subject");
			this.userStoryNumber = jsonObject.getJSONObject("user_story_extra_info").getInt("ref");
			this.taskNumber = jsonObject.getInt("ref");
			String unparsedCreationTime = jsonObject.getString("created_date");
			String unparsedCompletionTime = jsonObject.optString("finished_date");
			this.creationTime = ZonedDateTime.parse(unparsedCreationTime, DateTimeFormatter.ISO_ZONED_DATE_TIME);
			if(!unparsedCompletionTime.isEmpty()) {
			    this.completionTime = ZonedDateTime.parse(unparsedCompletionTime, DateTimeFormatter.ISO_ZONED_DATE_TIME);
			} else {
			    this.completionTime = null;
			}
		} catch (JSONException e) {
			System.err.println("The following error occured when reading Task JSON Object:");
			System.err.println(e);
		}
	}
	
	/**
	 * toJson returns a JSONObject representing the task.
	 * @return - JSONObject representing the task.
	 */
	public JSONObject toJson() {
		JSONObject storyTaskJson = new JSONObject();
		JSONObject extraInfo = new JSONObject();
		
		try {
			storyTaskJson.put("subject", this.title);
			storyTaskJson.put("ref", this.taskNumber);
			extraInfo.put("ref", this.userStoryNumber);
			storyTaskJson.put("user_story_extra_info", extraInfo);
			storyTaskJson.put("created_date", DateTimeFormatter.ISO_ZONED_DATE_TIME.format(this.creationTime));			
			if (this.completionTime != null) {
				storyTaskJson.put("finished_date", DateTimeFormatter.ISO_ZONED_DATE_TIME.format(this.creationTime));
			} else {
				storyTaskJson.put("finished_date", JSONObject.NULL);
			}
		} catch (JSONException e) {
			System.err.println("The following error occured when exporting Task to JSON:");
			System.err.println(e);
		}
		return storyTaskJson;
		
	}
	
	/**
	 * This is a getter for the title of the task.
	 * @return - a string containing the title of the task.
	 */
	public String getTitle() {
		return this.title;
	}
	
	/**
	 * This is a setter for the title of the task.
	 * @param title - a string containing the title of the task.
	 */
	public void setTitle(String title) {
		this.title = title;
	}
	
	/**
	 * This is a getter for the creation time of the task.
	 * @return - a ZonedDateTime object representing the creation time.
	 */
	public ZonedDateTime getCreationTime() {
		return this.creationTime;
	}
	
	/**
	 * This is a setter for the creation time of the task.
	 * @param creationTime - a ZonedDateTime object representing the creation time.
	 */
	public void setCreationTime(ZonedDateTime creationTime) {
		this.creationTime = creationTime;
	}
	
	/**
	 * This is a getter for the completion time of the task.
	 * NOTE: This may return null if the task is not complete!
	 * @return - a ZonedDateTime object representing the completion time. May return null.
	 */
	public ZonedDateTime getCompletedTime() {
		return this.completionTime;
	}
	
	/**
	 * This is a setter for the completion time of the task.
	 * @param completionTime - a ZonedDateTime object representing the completion time.
	 */
	public void setCompletedTime(ZonedDateTime completionTime) {
		this.completionTime = completionTime;
	}
	
	/**
	 * This is a getter for the task number of the task.
	 * @return - an integer representing the task number
	 */
	public int getTaskNumber() {
		return this.taskNumber;
	}
	
	/**
	 * This is a setter for the task number of the task.
	 * @param taskNumber -  an integer representing the task number
	 */
	public void setTaskNumber(int taskNumber) {
		this.taskNumber = taskNumber;
	}
	
	/**
	 * This is a getter for the user story number of the task.
	 * @return - an integer representing the user story number
	 */
	public int getStoryNumber() {
		return this.userStoryNumber;
	}
	
	/**
	 * This is a setter for the user story number of the task.
	 * @param storyNumber -  an integer representing the user story number
	 */
	public void setStoryNumber(int storyNumber) {
		this.userStoryNumber = storyNumber;
	}
}