/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai08
{
    public static void main(String[] args)
    {
        Teacher t = new Teacher("Nguyen Hong Hanh", "Lap trinh Java");
        t.introduce();
    }
}

class Person
{
    String name;
    Person(String n)
    {
        name = n;
    }
    
    public void introduce()
    {
        System.out.println("Xin chao, toi ten la " + name);
    }
}

class Teacher extends Person
{
    String subject;
    
    Teacher(String n, String sub)
    {
        super(n);           // gọi constructor của Person
        subject = sub;
    }
    
    public void introduce()
    {
        super.introduce();  // gọi phương thức introduce() của Person
        System.out.println("Toi hoc mon " + subject);
    }
}