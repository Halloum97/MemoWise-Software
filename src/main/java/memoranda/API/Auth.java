package main.java.memoranda.API;

import org.json.JSONException;
import org.json.JSONObject;

/**
 * The {@code Auth} class represents authentication information for a user.
 * <p>
 * This class is used to store the user's username, authentication token, 
 * refresh token, and user ID, which are typically provided by an external
 * authentication service like the Taiga API. It does not handle the login 
 * process itself, but instead stores and provides access to authentication 
 * data once it has been obtained.
 * </p>
 * 
 * Usage example:
 * <pre>
 * {@code
 * Auth auth = new Auth(userAuthJson);  // userAuthJson contains authentication data.
 * String token = auth.getAuthToken();
 * String userId = auth.getUserId();
 * }
 * </pre>
 * 
 * @author Keelan Layden
 * @version 2.0
 * @since 2024-11-15
 */
public class Auth {
    private String user;
    private String authToken;
    private String refreshToken;
    private int userId;

    /**
     * Constructs an {@code Auth} object using the provided JSON object
     * containing user authentication information.
     * <p>
     * This constructor extracts the username, authentication token, refresh
     * token, and user ID from the given JSON object.
     * </p>
     * 
     * @param userAuthJson A {@link JSONObject} containing user authentication data.
     * @throws JSONException If there is an issue parsing the provided JSON object.
     */
    public Auth(JSONObject userAuthJson) {
        try {
            this.user = userAuthJson.getString("username");
            this.authToken = userAuthJson.getString("auth_token");
            this.refreshToken = userAuthJson.getString("refresh");
            this.userId = userAuthJson.getInt("id");
        } catch (JSONException e) {
            System.err.println("The following error occured when reading "
                    + "User Authentication JSON Object: " + e);
        }
    }
    
    /**
     * Retrieves the username associated with this {@code Auth} object.
     * 
     * @return The username as a {@code String}.
     */
    public String getUsername() {
        return user;
    }

    /**
     * Retrieves the user ID associated with this {@code Auth} object.
     * 
     * @return The user ID as an {@code int}.
     */
    public int getUserId() {
        return userId;
    }

    /**
     * Retrieves the authentication token associated with this {@code Auth} object.
     * 
     * @return The authentication token as a {@code String}.
     */
    public String getAuthToken() {
        return authToken;
    }
    
    /**
     * Sets the authentication token for this {@code Auth} object.
     * 
     * @param authToken The new authentication token as a {@code String}.
     */
    public void setAuthToken(String authToken) {
        this.authToken = authToken;
    }
    
    /**
     * Retrieves the refresh token associated with this {@code Auth} object.
     * 
     * @return The refresh token as a {@code String}.
     */
    public String getRefreshToken() {
        return refreshToken;
    }
    
}