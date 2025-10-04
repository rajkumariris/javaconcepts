package dev.raj.accessmodifier1;

import dev.raj.accessmod.Student;

public class StudentChild extends Student {
    public static void main(String[] args) {
      StudentChild st1 = new StudentChild();
      st1.age = 20;
      st1.batchId = 5;
//      st1.psp = 10; // cannot acces becoz psp is default
//      st1.name = "guru"; //  private

    }
}
