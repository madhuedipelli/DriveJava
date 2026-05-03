package com.learning.part2;

public class CardPaymentProvider implements PaymentProvider {

    @Override
    public String process(double amount) {
        return "Card provider processed " + amount;
    }
}
