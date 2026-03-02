package exercise5.client;

import exercise5.core.PaymentService;
import exercise5.external.MockPayService;
import exercise5.integration.MockPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Exercise 5 demo starting...");
        PaymentService svc = new MockPayIntegration(new MockPayService());
        svc.processPayment(42.00);
        System.out.println("Exercise 5 demo completed.");
    }
}
