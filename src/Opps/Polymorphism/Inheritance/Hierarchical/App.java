package Opps.Polymorphism.Inheritance.Hierarchical;

import java.util.HashMap;

public class App {
    public static void main(String[] args) {
       Bike b=new Bike();
       b.StratBike();
       b.StratVehicle();
        Car c=new Car();
        c.StratCar();
        c.StratVehicle();


    }
}
