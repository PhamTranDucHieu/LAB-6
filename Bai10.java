/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lab06;

/**
 *
 * @author ADMIN
 */
public class Bai10
{
    public static void main(String[] args)
    {
        Employee[] staff = new Employee[3];
        
        staff[0] = new OfficeEmployee("NV001", "Nguyen Van Nam", 15000000.0);
        staff[1] = new SalesEmployee("NV002", "Tran Thi Hau", 8000000.0, 4500000.0);
        staff[2] = new OfficeEmployee("NV003", "Le Huu Tuan", 18000000.0);
        
        double total = 0.0;
        
        for (int i = 0; i < staff.length; i++)
        {
            double sal = staff[i].calculateSalary();
            System.out.println("Nhan vien " + staff[i].name + " - Luong: " + sal);
            total = total + sal;
        }
        
        System.out.println("Tong luong cong ty: " + total);
    }
}

abstract class Employee
{
    String id;
    String name;
    
    Employee(String i, String n)
    {
        id = i;
        name = n;
    }
    
    public abstract double calculateSalary();
}

class OfficeEmployee extends Employee
{
    double fixedSalary;
    
    OfficeEmployee(String i, String n, double fs)
    {
        super(i, n);
        fixedSalary = fs;
    }
    
    public double calculateSalary()
    {
        return fixedSalary;
    }
}

class SalesEmployee extends Employee
{
    double baseSalary;
    double commission;
    
    SalesEmployee(String i, String n, double bs, double com)
    {
        super(i, n);
        baseSalary = bs;
        commission = com;
    }
    
    public double calculateSalary()
    {
        return baseSalary + commission;
    }
}