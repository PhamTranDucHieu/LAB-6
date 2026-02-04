/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab06;

/**
 *
 * @author ADMIN
 */
public class Bai05
{
    public static void main(String[] args)
    {
        ElectricCar ec = new ElectricCar("Tesla", 5, 75.0);
        
        ec.start();
        ec.showInfo();
    }
}

class Vehicle
{
    String brand;
    
    void start()
    {
        System.out.println(brand + " dang khoi dong...");
    }
}

class Car extends Vehicle
{
    int seatCount;
    
    Car(String b, int s)
    {
        brand = b;
        seatCount = s;
    }
}

class ElectricCar extends Car
{
    double batteryCapacity;
    
    ElectricCar(String b, int s, double bc)
    {
        super(b, s);
        batteryCapacity = bc;
    }
    
    void showInfo()
    {
        System.out.println("Hang: " + brand);
        System.out.println("So cho ngoi: " + seatCount);
        System.out.println("Dung luong pin: " + batteryCapacity + " kWh");
    }
}
