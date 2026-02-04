/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai09 {
    public static void main(String[] args) {
        Animal animal;

        animal = new Dog();
        animal.makeSound();

        animal = new Cat();
        animal.makeSound();
    }
}

class Animal {
    public void makeSound() {
        System.out.println("Dong vat phat ra am thanh");
    }
}

class Dog extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Cho sua: Gau Gau");
    }
}

class Cat extends Animal {
    @Override
    public void makeSound() {
        System.out.println("Meo keuu: Meo meo");
    }
}