/*
  * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */

public class Bai01 {
    public static void main(String[] args) {
        Student s = new Student();
        s.name = "Nguyen Hong Hanh";
        s.age = 21;
        s.studentId = "B02312005";

        // Gọi phương thức displayInfo
        s.displayInfo();
    }
}

// Lớp cha
class Person {
    String name;
    int age;

    void displayInfo() {
        System.out.println("Ten: " + name);
        System.out.println("Tuoi: " + age);
    }
}

// Lớp con
class Student extends Person {
    String studentId;

    @Override
    void displayInfo() {
        System.out.println("Ten: " + name);
        System.out.println("Tuoi: " + age);
        System.out.println("Ma sinh vien: " + studentId);
    }
}
