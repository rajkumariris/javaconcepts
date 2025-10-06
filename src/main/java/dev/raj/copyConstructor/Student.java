package dev.raj.copyConstructor;

public class Student {
    int age;
    int psp;
    String name;

    public Student(){

    }
    public Student(String name , int psp, int age){
        this.name = name;
        this.psp  = psp;
        this.age = age;
    }

    // Copy Constructor
    public Student(Student s){
        this.name = s.name;
        this.psp = s.psp;
        this.age = s.age;
    }
}
