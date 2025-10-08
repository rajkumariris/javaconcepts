package dev.raj.interfaces;

public class Client {
    public static void main(String[] args) {
        Animal animal = new Cat();
        animal.eat();
        animal.sleep();
        animal.sound();
    }
}
