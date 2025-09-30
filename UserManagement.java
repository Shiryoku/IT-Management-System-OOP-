// The UserManagement class is responsible for managing user data,
// including adding, updating, and deleting users. It also handles
// saving and loading user data from a file.

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserManagement {
    private static final String FILE_NAME = "users.txt"; // The name of the file where user data is stored
    private List<User> users; // A list to hold the user data in memory

    // Constructor initializes the users list and loads existing user data from the file
    public UserManagement() {
        users = new ArrayList<>();
        loadUsersFromFile();
    }

    // Method to add a new user to the list and save the updated list to the file
    public void addUser(User user) {
        users.add(user);
        saveUsersToFile();
    }

    // Method to update an existing user's data in the list and save the updated list to the file
    public void updateUser(String fullName, User updatedUser) {
        for (int i = 0; i < users.size(); i++) {
            // Find the user with the matching full name
            if (users.get(i).getFullName().equals(fullName)) {
                users.set(i, updatedUser); // Update the user's data
                break;
            }
        }
        saveUsersToFile();
    }

    // Method to delete a user from the list by full name and save the updated list to the file
    public void deleteUser(String fullName) {
        users.removeIf(user -> user.getFullName().equals(fullName));
        saveUsersToFile();
    }

    // Method to retrieve the list of users
    public List<User> getUsers() {
        return users;
    }

    // Method to load user data from the file into the users list
    private void loadUsersFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Convert each line of the file into a User object and add it to the list
                users.add(User.fromString(line));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to save the users list to the file
    private void saveUsersToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (User user : users) {
                // Write each User object to the file as a string
                bw.write(user.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
