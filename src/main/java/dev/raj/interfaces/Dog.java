package dev.raj.interfaces;

public class Dog implements Animal{


    @Override
    public void eat() {
        System.out.println("Dog is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Dog is sleeping");
    }

    @Override
    public void sound() {
        System.out.println("Dog barks");
    }

    public void bark(){
        System.out.println("Bark Bark");
    }
}
