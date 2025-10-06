package dev.raj.copyConstructor;

public class Client {
    public static void main(String[] args) {

        Student st0 = new Student();
        Student st1 = new Student("raj", 60,10);
//        shallow copy does copy completely
        Student st2 = new Student(st1); // Copy Constructor
        System.out.println("debug");
    }
}
