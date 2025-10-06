package dev.raj.methodOverriding;

import java.util.ArrayList;
import java.util.List;

public class Client {
    public static void main(String[] args) {
        List<User> users = new ArrayList<>();
        users.add(new User());
        users.add(new Student());
        users.add(new Teacher());
        for (User user : users) {
            user.printname();
        }
    }
}
