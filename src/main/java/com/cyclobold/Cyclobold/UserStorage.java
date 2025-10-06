package com.cyclobold.Cyclobold;

import java.util.Map;
import java.util.HashMap;

import org.springframework.stereotype.Component;

@Component
public class UserStorage {
    private Map<String, String> userstore = new HashMap<>();
    public void storeuser(String username, String password){
        userstore.put ("username", username);
        userstore.put("password", password);
    }



    public Boolean checkUser(String username , String password){
        if (userstore.containsKey("username") && userstore.containsKey("password")){
            var storedUsername = userstore.get("username");
            var storedPassword = userstore.get("password");

            if (storedUsername.equals(username) && storedPassword.equals(password)){
                return true;
            }
            return false;
        }
        return false;
    }
}


