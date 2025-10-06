package dev.raj.inheritance;

public class Student extends User {
    int age;
    int psp;

    public Student(){
        // super should be first line of code
        // before child intializing parent attribues should initialize thatsy super first
       // super("raj", "akular@223"); // Calls the constructor of the parent class (User)
        System.out.println("Student Constructor");
    }

}
