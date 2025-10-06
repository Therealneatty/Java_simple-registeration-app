package com.cyclobold.Cyclobold;

import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;




@Component
public class Login {

       @Autowired
    private UserRegister register; 
     Scanner sc = new Scanner(System.in);
 public String getUsername(){
  

        System.out.println("Enter your username");
        String username = sc.nextLine();
        
        return username;
 }




 public String getPassword(){
       
        System.out.print("Enter password: ");
        String password = sc.nextLine();
        return password;
 }



 public Boolean checkCredentials(String username, String password){
 return register.checkUser(username, password);
 }
}

