package com.example.lap4;

public class TextUser extends User {
    //Attribute
    private String textUsername;
    //getter Method
    public String getTextUsername(){
        return username;
    }
    //setter method
    public void setTextUsername(String newUsername){
        this.textUsername = newUsername;
    }
    //method
    public String getSummary(){
        return username+":("+password+")";
    }
    //return System.out.println(username+","+password",");
}
