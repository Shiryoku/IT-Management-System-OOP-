public class User {
    private String fullName;
    private String username;
    private String password;
    private String contactNumber;

    public User(String fullName, String username, String password, String contactNumber) {
        this.fullName = fullName;
        this.username = username;
        this.password = password;
        this.contactNumber = contactNumber;
    }

    public String getFullName() {
        return fullName;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    @Override
    public String toString() {
        return fullName + "," + username + "," + password + "," + contactNumber;
    }

    public static User fromString(String userString) {
        String[] parts = userString.split(",");
        return new User(parts[0], parts[1], parts[2], parts[3]);
    }
}
