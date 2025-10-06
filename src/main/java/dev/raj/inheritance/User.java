package dev.raj.inheritance;

public class User {
        String name;
        String email;
        User(){
            System.out.println(name + email+ " User Constructor");
        }
        User(String name, String email){
            this.name = name;
            this.email = email;
        }
}
