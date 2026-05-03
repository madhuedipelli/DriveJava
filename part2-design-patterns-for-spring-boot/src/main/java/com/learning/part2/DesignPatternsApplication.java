package com.learning.part2;

public class DesignPatternsApplication {

    public static void main(String[] args) {
        PaymentProvider paymentProvider = new CardPaymentProvider();
        OrderService orderService = new OrderService(paymentProvider);

        System.out.println("Part 2: Design Patterns for Spring Boot");
        System.out.println(orderService.checkout("ORD-1001", 999.0));
    }
}
