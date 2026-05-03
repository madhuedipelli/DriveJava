package com.learning.part1.InterfaceConcepts;

public interface InterfaceB {
    default void printSomething(){
        System.out.println("Printing something in interfaceB");
    }

}
