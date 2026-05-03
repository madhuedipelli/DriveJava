package com.learning.part1.Lambdas101;

public class WellWisherLambda {

    public void wish(Greeting greeting){
        greeting.greet();
    }

    public static void main(String[] args) {
        WellWisherLambda ww = new WellWisherLambda();

        ww.wish(()->{
            System.out.println("Namaste");
        });

        ww.wish(()->{
            System.out.println("Hello");
        });

    }

}
