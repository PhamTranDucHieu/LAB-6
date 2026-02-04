/*
 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai03
{
    public static void main(String[] args)
    {
        Dog d = new Dog("Daddy");
        d.sound();
    }
}

class Animal
{
    protected String name;
    
    void sound()
    {
        System.out.println("Dong vat phat ra am thanh");
    }
}

class Dog extends Animal
{
    Dog(String n)
    {
        name = n;
    }
    
    void sound()
    {
        System.out.println(name + " Meo:  Meo Meo");
    }
}
