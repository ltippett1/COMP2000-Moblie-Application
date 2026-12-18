package com.example.comp2000_moblieapplication.models;

import com.google.gson.annotations.SerializedName;
public class User {

    //Fields to store the information

    @SerializedName("_id")
    private String userId;
    private String username;
    private String password;

    @SerializedName("firstname")
    private String firstName;

    @SerializedName("lastname")
    private String lastName;
    private String email;
    private String contact;

    @SerializedName("usertype")
    private String userType;
    //Constructor to help create new objects
    public User(String userId, String username,  String password, String firstName, String lastName, String email, String contact, String userType) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.contact = contact;
        this.userType = userType;
    }

//Getter to read a value and Setters to change a value
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getUserType() {
        return userType;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }
}
