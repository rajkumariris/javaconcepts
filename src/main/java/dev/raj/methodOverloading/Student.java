package dev.raj.methodOverloading;

public class Student {
    int age;
    String name;

    public void printname(String name){
        System.out.println("String");
    }
    public void printname(Object name){
        System.out.println("Object");
    }
}
