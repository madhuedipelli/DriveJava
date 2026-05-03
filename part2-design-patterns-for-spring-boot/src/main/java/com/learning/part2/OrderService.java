package com.learning.part2;

public class OrderService {

    private final PaymentProvider paymentProvider;

    public OrderService(PaymentProvider paymentProvider) {
        this.paymentProvider = paymentProvider;
    }

    public String checkout(String orderId, double amount) {
        return "Order " + orderId + " -> " + paymentProvider.process(amount);
    }
}
