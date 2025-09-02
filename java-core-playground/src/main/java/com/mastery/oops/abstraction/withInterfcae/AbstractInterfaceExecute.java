package com.mastery.oops.abstraction.withInterfcae;

public class AbstractInterfaceExecute {
    public static void main(String[] args) {
        Vehicle myCar = new Car();
        Vehicle myBike = new Bike();
        myCar.start(); // Car started
        myBike.start(); // Bike started
    }
}
