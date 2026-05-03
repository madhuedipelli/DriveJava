package com.learning.part1.InterfaceConcepts;

public class Car implements  Vehicle{

    public void cleanVehicle(){
        System.out.println("Cleaning the Vehicle");
    }

    public static void main(String[] args){
        Car  car = new Car();
        car.cleanVehicle();
        car.startVehicle();
    }

}
