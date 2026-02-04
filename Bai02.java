/*
 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai02
{
public static void main(String[] args) {
        Employee e = new Employee("Nguyen Hong Hanh", 20, 15000000);

        e.displayInfo();
    }
}

class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void displayInfo() {
        System.out.println("Ten: " + name);
        System.out.println("Tuoi: " + age);
    }
}
class Employee extends Person {
    double salary;
    Employee(String name, int age, double salary) {
        super(name, age);   // gọi constructor lớp cha
        this.salary = salary;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Luong: " + salary);
    }
}