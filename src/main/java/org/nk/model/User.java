package org.nk.model;

public class User {

    private static int userCount = 0;
    private final long userId;
    private String userName;
    private final String email;
    private String mobileNumber;


    public User(String userName, String email, String mobileNumber) {
        this.userId = ++userCount;
        this.userName = userName;
        this.email = email;
        this.mobileNumber = mobileNumber;
    }

    public long getUserId() {
        return userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    @Override
    public String toString() {
        return "User{" +
                "userId=" + userId +
                ", userName='" + userName + '\'' +
                ", email='" + email + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                '}';
    }
}
