package com.cyclobold.Cyclobold;
import org.springframework.stereotype.Component;
import java.util.HashMap;
import java.util.Scanner;


@Component
public class UserRegister {

    // Store registered users in memory
    private HashMap<String, String> users = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void registerUser() {
        System.out.println("=== USER REGISTRATION ===");
        System.out.print("Enter new username: ");
        String newUsername = sc.nextLine();

        if (users.containsKey(newUsername)) {
            System.out.println("Username already exists! Try another one.");
            return;
        }

        System.out.print("Enter password: ");
        String newPassword = sc.nextLine();

        users.put(newUsername, newPassword);
        System.out.println("Registration successful!\n");
    }

    public boolean checkUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }

    public HashMap<String, String> getUsers() {
        return users;
    }
}