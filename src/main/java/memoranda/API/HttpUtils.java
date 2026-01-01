package main.java.memoranda.API;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * The {@code HttpUtils} class provides utility methods for making HTTP requests.
 * <p>
 * This class supports making HTTP GET and POST requests to a specified endpoint,
 * handling authentication via Bearer tokens, and sending JSON payloads with POST requests.
 * It abstracts away the complexities of HTTP connections, allowing for simple and reusable HTTP request handling.
 * </p>
 * 
 * Usage example:
 * <pre>
 * {@code
 * HttpUtils httpUtils = new HttpUtils();
 * String response = httpUtils.apiGetRequest("https://example.com/api/endpoint", "auth_token");
 * }
 * </pre>
 * 
 * @author Keelan Layden
 * @version 1.1
 * @since 2024-12-05
 */
public class HttpUtils {

    /**
     * Makes a general HTTP request to a specified endpoint using the given HTTP method.
     * <p>
     * This method sets the appropriate headers, handles authentication (if provided),
     * and processes the request's response.
     * </p>
     * 
     * @param endpoint The endpoint URL to send the request to.
     * @param method The HTTP method to use (e.g., GET, POST).
     * @param authToken The authentication token to include in the request header (can be {@code null}).
     * @param jsonPayload The JSON data to send with the request body (can be {@code null}).
     * @return The response body as a {@code String}.
     * @throws IOException If there is an error during the HTTP request or response handling.
     */
    private String makeHttpRequest(String endpoint, String method, String authToken,
            String jsonPayload) throws IOException {
        URL url = new URL(endpoint);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod(method);
        connection.setRequestProperty("Content-Type", "application/json");

        // Add authentication if provided
        if (authToken != null && !authToken.isEmpty()) {
            connection.setRequestProperty("Authorization", "Bearer " + authToken);
        }

        // Handle POST data if provided
        if (jsonPayload != null) {
            connection.setDoOutput(true);
            try (DataOutputStream writer = new DataOutputStream(connection.getOutputStream())) {
                writer.writeBytes(jsonPayload);
                writer.flush();
            }
        }

        // Handle the response
        int responseCode = connection.getResponseCode();
        StringBuilder response = new StringBuilder();
        if (responseCode == HttpURLConnection.HTTP_OK) {
         // Read the response
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream()))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }
            }
        }
        return response.toString();
    }

    /**
     * Makes an HTTP GET request to a specified endpoint with authentication.
     * 
     * @param endpoint The endpoint URL to send the GET request to.
     * @param authToken The authentication token to include in the request header.
     * @return The response body as a {@code String}.
     * @throws IOException If there is an error during the GET request or response handling.
     */
    public String apiGetRequest(String endpoint, String authToken) throws IOException {
        return makeHttpRequest(endpoint, "GET", authToken, null);
    }

    /**
     * Makes an HTTP POST request to a specified endpoint for authentication using a username and password.
     * 
     * @param endpoint The endpoint URL to send the POST request to.
     * @param username The username to include in the request body.
     * @param password The password to include in the request body.
     * @return The response body as a {@code String}.
     * @throws IOException If there is an error during the POST request or response handling.
     */
    public String apiPostAuth(String endpoint, String username, String password)
            throws IOException {
        String jsonPayload = String.format(
                "{\"type\":\"normal\",\"username\":\"%s\",\"password\":\"%s\"}", username,
                password);
        return makeHttpRequest(endpoint, "POST", null, jsonPayload);
    }
    
    /**
     * Makes an HTTP POST request to a specified endpoint to refresh an authentication token.
     * 
     * @param endpoint The endpoint URL to send the POST request to.
     * @param refreshToken The refresh token to include in the request body.
     * @return The response body as a {@code String}.
     * @throws IOException If there is an error during the POST request or response handling.
     */
    public String apiPostAuthRefresh(String endpoint, String refreshToken) throws IOException {
        String jsonPayload = String.format(
                "{\"refresh\":\"%s\"}", refreshToken);
        return makeHttpRequest(endpoint, "POST", null, jsonPayload);
    }
}
