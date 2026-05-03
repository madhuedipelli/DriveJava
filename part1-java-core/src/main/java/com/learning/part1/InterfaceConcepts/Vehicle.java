package com.learning.part1.InterfaceConcepts;

public interface Vehicle {

    void cleanVehicle();

    // interfaces can now have default methods
    default void startVehicle(){
        System.out.println("Vehicle is starting");
    }

}
