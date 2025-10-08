package dev.raj.interfaces;

public interface Animal {
    void eat();
    void sleep();

    void sound();
//only default method implementaion is possible in interface

//no other method should have body
    default void info(){
        System.out.println("This is an animal");
    }

}
