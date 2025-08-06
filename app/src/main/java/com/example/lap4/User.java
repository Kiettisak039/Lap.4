package com.example.lap4;

public class User {
    // Attributes
    public String username;
    public String password;

    //getter method
    public String getUsername(){
        return username;
    }
    public String getPassword(){
        return password;
    }
    //setter method
    public void setUsername (String newUsername){
        this.username = newUsername;
    }
    public void setPassword(String newPassword){
        this.password = newPassword;
    }
    //Method
    abstract public String getSummary();

    //System.out.println(username+":"+password":");
}
