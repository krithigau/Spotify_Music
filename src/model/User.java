package model;

public class User {
    private String userId;
    private String userName;
    private String userEmail;
    private boolean isAdmin;

    public User(String userId,String userName, String userEmail) {
        this.userId=userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.isAdmin=false;
    }

    public String getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public String getUserEmail() {
        return userEmail;
    }
}
