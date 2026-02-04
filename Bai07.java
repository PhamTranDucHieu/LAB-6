/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai07
{
    public static void main(String[] args)
    {
        Shape[] shapes = new Shape[2];
        
        shapes[0] = new Circle(4.5);
        shapes[1] = new Rectangle(6.0, 9.0);
        
        for (int i = 0; i < shapes.length; i++)
        {
            System.out.println("Dien tich hinh " + (i+1) + ": " + shapes[i].getArea());
        }
    }
}

abstract class Shape
{
    public abstract double getArea();
}

class Circle extends Shape
{
    double radius;
    
    Circle(double r)
    {
        radius = r;
    }
    
    public double getArea()
    {
        return 3.14159 * radius * radius;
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
    
    public double getArea()
    {
        return width * height;
    }
}