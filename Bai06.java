/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai06
{
    public static void main(String[] args)
    {
        Employee[] employees = new Employee[3];
        
        employees[0] = new FullTimeEmployee(18000000.0);
        employees[1] = new PartTimeEmployee(120.0, 150000.0);
        employees[2] = new FullTimeEmployee(22000000.0);
        
        for (int i = 0; i < employees.length; i++)
        {
            System.out.println("Luong nhan vien " + (i+1) + ": " + employees[i].getSalary());
        }
    }
}

class Employee
{
    Employee()
    {
    }
    
    double getSalary()
    {
        return 0;
    }
}

class FullTimeEmployee extends Employee
{
    double monthlySalary;
    
    FullTimeEmployee(double ms)
    {
        monthlySalary = ms;
    }
    
    double getSalary()
    {
        return monthlySalary;
    }
}

class PartTimeEmployee extends Employee
{
    double hours;
    double rate;
    
    PartTimeEmployee(double h, double r)
    {
        hours = h;
        rate = r;
    }
    
    double getSalary()
    {
        return hours * rate;
    }
}