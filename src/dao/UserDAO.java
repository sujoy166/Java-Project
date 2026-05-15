package dao;

import model.User;
import java.util.HashMap;
import java.util.Map;

public class UserDAO {
    private static final Map<String, String> users = new HashMap<>();
    private static final Map<String, String> roles = new HashMap<>();
    
    static {
        // Pre-register demo users
        users.put("user", "1234");
        roles.put("user", "CUSTOMER");
        
        users.put("admin", "admin123");
        roles.put("admin", "ADMIN");
    }
    
    /**
     * Register a new CUSTOMER (cannot register as admin)
     * @param username the username
     * @param password the password
     * @return true if registration successful, false if username already exists
     */
    public static boolean registerUser(String username, String password) {
        if (users.containsKey(username)) {
            return false;
        }
        users.put(username, password);
        roles.put(username, "CUSTOMER");  // All new registrations are CUSTOMER only
        return true;
    }
    
    /**
     * Validate user credentials
     * @param username the username
     * @param password the password
     * @return true if credentials are valid
     */
    public static boolean validateUser(String username, String password) {
        if (!users.containsKey(username)) {
            return false;
        }
        return users.get(username).equals(password);
    }
    
    /**
     * Check if a user exists
     * @param username the username
     * @return true if user exists
     */
    public static boolean userExists(String username) {
        return users.containsKey(username);
    }
    
    /**
     * Get user role
     * @param username the username
     * @return "ADMIN" or "CUSTOMER"
     */
    public static String getUserRole(String username) {
        return roles.getOrDefault(username, "CUSTOMER");
    }
    
    /**
     * Check if user is admin
     * @param username the username
     * @return true if user is admin
     */
    public static boolean isAdmin(String username) {
        return "ADMIN".equals(roles.get(username));
    }
}
