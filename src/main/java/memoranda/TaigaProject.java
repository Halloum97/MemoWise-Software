/**
 * TaigaProject.java
 * 
 * TaigaProject objects hold information about the main Taiga project. 
 * 
 * @author - azeedyk
 * @version - 0.1
 */

package main.java.memoranda;

import java.time.format.DateTimeFormatter;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;
import org.json.JSONException;

/**
 * TaigaProject objects hold a list of Sprint objects as well as
 * a title, a description, a created date, and a list of associated usernames.
 */
public class TaigaProject {
	private ArrayList<Sprint> sprints;
	private String title;
	private String description;
	private ZonedDateTime createdDate;
	private ArrayList<String> members;
	
	/**
	 * This specialized constructor takes a JSON object and a JSON array
	 * and uses them to construct a Taiga project. IMPORTANT: for User
	 * Story tasks to populate, the JSONArray sprints must be populated
	 * with the output of UserStory.toJson().
	 * 
	 * @param jsonObject A jsonObject containing information about the project.
	 * @param sprints A JSONArray containing information about the "milestones."
	 */
	public TaigaProject(JSONObject jsonObject, JSONArray sprints) {
		this.sprints = new ArrayList<>();
		this.members = new ArrayList<>();
		
		try {
			//read creation date and members array from project json object
			String unparsedCreatedTime = jsonObject.getString("created_date");						
			JSONArray membersArr = jsonObject.getJSONArray("members");
			
			//create sprint objects for each sprint in the jsonarray			
			for (int i = 0; i < sprints.length(); i++) {
				JSONObject newSprint = sprints.getJSONObject(i);
				Sprint newSprintObj = new Sprint(newSprint);
				//create user story objects if they exist
				if (newSprint.has("user_stories")) {
					JSONArray sprintStories = newSprint.getJSONArray("user_stories");
					UserStory newStory;
					for (int j = 0; j < sprintStories.length(); j++) {
						JSONObject story = sprintStories.getJSONObject(j);
						//populate tasks array (IMPORTANT: ONLY WORKS FOR OUTPUT OF UserStory.toJson()!!!)
						if (story.has("tasksArray")) {
							newStory = new UserStory(story, story.getJSONArray("tasksArray"));
						} else {
							newStory = new UserStory(story, new JSONArray());
						}
					newSprintObj.addUserStory(newStory);
					}
				}
				this.sprints.add(newSprintObj);
			}
			
			//add usernames associated with the project to a list
			for (int i = 0; i < membersArr.length(); i++) {
				this.members.add(membersArr.getJSONObject(i).getString("username"));
			}
			
			//add project title and created date
			this.title = jsonObject.getString("name");			
			this.createdDate = ZonedDateTime.parse(unparsedCreatedTime, DateTimeFormatter.ISO_ZONED_DATE_TIME);	

		} catch (JSONException e) {
			System.err.println("The following error occured when reading Project JSON Object:");
			System.err.println(e);
		}
	}
	
	/**
	 * This specialized constructor takes a constructed JSON object and uses
	 * it to reconstruct the TaigaProject object. Only works for JSON
	 * constructed by Memowise. WILL NOT WORK WITH API ALONE.
	 * 
	 * @param jsonObject A jsonObject containing information about the project.	 * 
	 */
	public TaigaProject(JSONObject jsonObject) {
		this.sprints = new ArrayList<>();
		this.members = new ArrayList<>();
		
		try {
			//read creation date and members array from project json object
			String unparsedCreatedTime = jsonObject.getString("created_date");						
			JSONArray membersArr = jsonObject.getJSONArray("members");
			JSONArray milestonesArr = jsonObject.getJSONArray("milestones");
			
			//create sprint objects for each sprint in the jsonarray			
			for (int i = 0; i < milestonesArr.length(); i++) {
				JSONObject newSprint = milestonesArr.getJSONObject(i);
				Sprint newSprintObj = new Sprint(newSprint);
				//create user story objects if they exist
				if (newSprint.has("user_stories")) {
					JSONArray sprintStories = newSprint.getJSONArray("user_stories");
					UserStory newStory;
					for (int j = 0; j < sprintStories.length(); j++) {
						JSONObject story = sprintStories.getJSONObject(j);
						//populate tasks array (IMPORTANT: ONLY WORKS FOR OUTPUT OF UserStory.toJson()!!!)
						if (story.has("tasksArray")) {
							newStory = new UserStory(story, story.getJSONArray("tasksArray"));
						} else {
							newStory = new UserStory(story, new JSONArray());
						}
					newSprintObj.addUserStory(newStory);
					}
				}
				this.sprints.add(newSprintObj); 
			}
			
			//add usernames associated with the project to a list
			for (int i = 0; i < membersArr.length(); i++) {
				this.members.add(membersArr.getJSONObject(i).getString("username"));
			}
			
			//add project title and created date
			this.title = jsonObject.getString("name");			
			this.createdDate = ZonedDateTime.parse(unparsedCreatedTime, DateTimeFormatter.ISO_ZONED_DATE_TIME);	

		} catch (JSONException e) {
			System.err.println("The following error occured when reading Project JSON Object:");
			System.err.println(e);
		}
	}	
	
	/**
	 * toJson returns a JSONObject representing the Sprint.
	 * @return - JSONObject representing the Project.
	 */	
	public JSONObject toJson() {
		JSONObject projectToJson = new JSONObject();
		JSONArray sprints = new JSONArray();
		JSONArray members = new JSONArray();
		try {			
			projectToJson.put("name", this.title);
			projectToJson.put("created_date", DateTimeFormatter.ISO_ZONED_DATE_TIME.format(this.createdDate));
				
			for (Sprint sprint : this.sprints) {
				sprints.put(sprint.toJson());
			}
			
			for (String member : this.members) {
				JSONObject memberJson = new JSONObject();
				memberJson.put("username", member);
				members.put(memberJson);
			}
 			projectToJson.put("members", members);
			projectToJson.put("milestones", sprints);	
			projectToJson.put("description", this.description);
		} catch (JSONException e) {
			System.err.println("The following error occured when exporting Project to JSON:");
			System.err.println(e);
		}
		return projectToJson;
	}

	public ArrayList<Sprint> getSprints() {
		return sprints;
	}

	public void setSprints(ArrayList<Sprint> sprints) {
		this.sprints = sprints;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public ZonedDateTime getCreatedDate() {
		return createdDate;
	}

	public void setCreatedDate(ZonedDateTime createdDate) {
		this.createdDate = createdDate;
	}

	public ArrayList<String> getMembers() {
		return members;
	}

	public void setMembers(ArrayList<String> members) {
		this.members = members;
	}

}