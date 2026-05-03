package com.learning.part1.Lambdas101;

public class WellWisher {

    public static void wish(Greeting greeting){
        greeting.greet();
    }

    public static void main(String[] args) {
        Greeting teluguGreeting = new TeluguGreeting();
        wish(teluguGreeting);

        Greeting englishGreeting = new EnglishGreeting();
        wish(englishGreeting);

    }

}
