/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai04
{
    public static void main(String[] args)
    {
        Rectangle r = new Rectangle(5.0, 8.0);
        System.out.println("Dien tich: " + r.getArea());
    }
}

class Shape
{
    double getArea()
    {
        return 0;
    }
}

class Rectangle extends Shape
{
    double width;
    double height;
    
    Rectangle(double w, double h)
    {
        width = w;
        height = h;
    }
    
    double getArea()
    {
        return width * height;
    }
}
