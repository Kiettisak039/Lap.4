package com.example.lap4;

import java.util.List;
public class ChecklistUser extends User {
    //Attribute
    private List<String> UserPassword;

    //getter method
    private List<String> getUserid(){
        return UserPassword;
    }
    //setter method
    private void setUserid(List<String> newUserPassword){
        this.UserPassword = newUserPassword;
    }
    public String getSummary(){
        return username+":("+password+")";
    }


}
