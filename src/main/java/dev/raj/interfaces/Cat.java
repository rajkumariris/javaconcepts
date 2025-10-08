package dev.raj.interfaces;

public class Cat implements Animal {
    @Override
    public void eat() {
        System.out.println("Cat is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Cat is sleeping");
    }

    @Override
    public void sound() {
        System.out.println("Meow");
    }

    public void Meow(){
        System.out.println("Meow Meow");
    }
}
