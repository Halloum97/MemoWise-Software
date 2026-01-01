package main.java.memoranda.API;

import java.io.IOException;
import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import main.java.memoranda.Sprint;
import main.java.memoranda.TaigaProject;
import main.java.memoranda.UserStory;

/**
 * The ApiController class serves as the central hub for interacting with the Taiga API.
 * It manages authentication, data fetching, and acts as a factory for API-related objects.
 * 
 * <p>
 * Example usage:
 * <pre>
 * {@code
 * ApiController apiController = new ApiController();
 * apiController.authenticate("username", "password");
 * }
 * </pre>
 * </p>
 */
public class ApiController {
    private Auth auth;
    private HttpUtils connection;
    private final String baseUrl = "https://api.taiga.io/api/v1/";
    private ArrayList<TaigaProject> projects;

    /**
     * Constructs a new ApiController and initializes dependencies.
     * This instance manages the authentication process and facilitates API calls.
     */
    public ApiController() {
        auth = null;
        connection = new HttpUtils();
        this.projects = new ArrayList<>();
    }

    /**
     * Authenticates a user using the provided credentials and fetches related data.
     * 
     * @param username the username of the user attempting to log in.
     * @param password the password of the user attempting to log in.
     * @throws IOException if there is a network or API error during authentication.
     */
    public void authenticate(String username, String password) throws IOException {
        String authEndpoint = "auth";
        String response = connection.apiPostAuth(baseUrl + authEndpoint, username, password);
        if (!response.isEmpty()) {
            JSONObject jsonResponse = new JSONObject(response);
            auth = new Auth(jsonResponse);
            fetchData();
        } 
    }

    /**
     * Fetches project, sprint, and user story data for the authenticated user.
     * 
     * @throws IOException if there is an error during data retrieval.
     */
    private void fetchData() throws IOException {
        JSONArray projectArray = getProjectsByMember();
        
        for(int i = 0; i < projectArray.length(); i++) {
            JSONObject projectData = projectArray.getJSONObject(i);
            int projectId = projectData.getInt("id");
            JSONObject projectDetail = getProjectById(projectId);
            JSONArray milestonesArray = projectDetail.getJSONArray("milestones");
            
            JSONArray sprints = new JSONArray();
            
            for(int j = 0; j < milestonesArray.length(); j++) {
                JSONObject milestoneData = milestonesArray.getJSONObject(j);
                int milestoneId = milestoneData.getInt("id");
                JSONObject milestoneDetail = getMilestoneById(milestoneId);
                JSONArray userStoriesArray = milestoneDetail.getJSONArray("user_stories");
                
                JSONArray stories = new JSONArray();
                
                
                for(int k = 0; k < userStoriesArray.length(); k++) {
                    JSONObject userStoryData = userStoriesArray.getJSONObject(k);
                    int userStoryId = userStoryData.getInt("id");
                    JSONObject userStoryDetail = getUserStoryById(userStoryId);
                    JSONArray tasksArray = getUserStoryTasks(userStoryId);
                    
                    UserStory story = new UserStory(userStoryDetail, tasksArray);
                    stories.put(story.toJson());
                    
                }
                milestoneDetail.put("user_stories", stories);
                Sprint sprint = new Sprint(milestoneDetail);
                sprints.put(sprint.toJson());
            }
            TaigaProject project = new TaigaProject(projectDetail, sprints);
            projects.add(project);
        }
            
            
    }

    /**
     * Retrieves detailed information about a user story by its ID.
     * 
     * @param userStoryId the unique ID of the user story.
     * @return a JSONObject containing the user story details.
     * @throws IOException if there is an error during retrieval.
     */
    private JSONObject getUserStoryById(int userStoryId) throws IOException {
        String userStoryById = baseUrl + "userstories/" + userStoryId;
        String response = connection.apiGetRequest(userStoryById, auth.getAuthToken());
        return new JSONObject(response);
    }

    /**
     * Retrieves detailed information about a milestone by its ID.
     * 
     * @param milestoneId the unique ID of the milestone.
     * @return a JSONObject containing the milestone details.
     * @throws IOException if there is an error during retrieval.
     */
    private JSONObject getMilestoneById(int milestoneId) throws IOException {
        String milestoneById = baseUrl + "milestones/" + milestoneId;
        String response = connection.apiGetRequest(milestoneById, auth.getAuthToken());
        return new JSONObject(response);
    }

    /**
     * Retrieves detailed information about a project by its ID.
     * 
     * @param projectId the unique ID of the project.
     * @return a JSONObject containing the project details.
     * @throws IOException if there is an error during retrieval.
     */
    private JSONObject getProjectById(int projectId) throws IOException {
        String projectById = baseUrl + "projects/" + projectId;
        String response = connection.apiGetRequest(projectById, auth.getAuthToken());
        return new JSONObject(response);
    }

    /**
     * Retrieves a list of projects associated with the authenticated user.
     * 
     * @return a JSONArray containing project summaries.
     * @throws IOException if there is an error during retrieval.
     */
    private JSONArray getProjectsByMember() throws IOException {
        String projectsByMember = baseUrl + "projects?member=" + auth.getUserId();
        String response = connection.apiGetRequest(projectsByMember, auth.getAuthToken());
        return new JSONArray(response);
    }
    
    /**
     * Retrieves tasks associated with a specific user story.
     * 
     * @param userStoryId the unique ID of the user story.
     * @return a JSONArray containing tasks for the user story.
     * @throws IOException if there is an error during retrieval.
     */
    private JSONArray getUserStoryTasks(int userStoryId) throws IOException {
        String tasksByUserStory = baseUrl + "tasks?user_story=" + userStoryId;
        String response = connection.apiGetRequest(tasksByUserStory, auth.getAuthToken());
        return new JSONArray(response);
    }

    /**
     * Retrieves the Auth instance managed by this controller.
     * 
     * @return the Auth object use for authentication.
     */
    public Auth getAuth() {
        return auth;
    }
    
    /**
     * Retrieves the connection utility used for API interactions.
     * 
     * @return the HttpUtils instance.
     */
    public HttpUtils getConnection() {
        return connection;
    }
    
    /**
     * Retrieves the base URL for the Taiga API.
     * 
     * @return the API base URL as a String.
     */
    public String getBaseUrl() {
        return baseUrl;
    }
    
    /**
     * Retrieves the list of projects fetched for the authenticated user.
     * 
     * @return an ArrayList of TaigaProject objects.
     */
    public ArrayList<TaigaProject> getProjects(){
        return projects;
    }
    
    /**
     * Refreshes the authentication token using the current refresh token.
     * 
     * @return true if the refresh was successful, false otherwise.
     * @throws IOException if there is an error during the refresh process.
     */
    public boolean refreshAuth() throws IOException {
        if (auth == null) {
            System.err.println("Error: Authentication object is null. Cannot refresh authentication.");
            // Throw an exception or handle it appropriately
            throw new IllegalStateException("Cannot refresh auth because 'auth' is null.");
        }

        String refreshEndpoint = baseUrl + "auth/refresh";

        try {
            // Attempt to refresh the auth token
            String response = connection.apiPostAuthRefresh(refreshEndpoint, auth.getRefreshToken());
            JSONObject refresh = new JSONObject(response);
            if (refresh.isEmpty()) {
                System.out.println("Refresh unsuccessful");
                return false;
            } else {
                String newAuthToken = refresh.getString("auth_token");
                auth.setAuthToken(newAuthToken);
                System.out.println("Authentication refreshed successfully");
                return true;
            }
        } catch (Exception e) {
            // Handle exceptions like IOException, API failures, etc.
            System.err.println("Failed to refresh authentication: " + e.getMessage());
            throw e;
        }
    }

}