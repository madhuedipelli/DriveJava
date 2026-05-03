package com.learning.part1.InterfaceConcepts;

public class InterfaceDriver implements InterfaceA, InterfaceB {

    @Override
    public void printSomething() {
        System.out.println(" inside the driver class ");
        InterfaceA.super.printSomething();
        InterfaceB.super.printSomething();
    }

    public static void main(String args[]){
        InterfaceDriver main = new InterfaceDriver();
        main.printSomething();
    }
}
