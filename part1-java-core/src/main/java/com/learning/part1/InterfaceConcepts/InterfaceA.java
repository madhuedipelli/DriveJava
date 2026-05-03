package com.learning.part1.InterfaceConcepts;

public interface InterfaceA {

    default void printSomething(){
        System.out.println("Printing something in interfaceA");
    }

}
