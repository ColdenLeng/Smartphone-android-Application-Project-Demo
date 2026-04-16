package com.example.motionxapp_0629;

public class UserInformation {
    public String username;
    public String email;

    public UserInformation() {
        // Default constructor required for calls to DataSnapshot.getValue(UserInformation.class)
    }

    public UserInformation(String username, String email) {
        this.username = username;
        this.email = email;
    }
}