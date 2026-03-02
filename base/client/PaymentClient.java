package base.client;
//23k-0010

import base.core.PaymentService;

public class PaymentClient {
    public void processPayment(PaymentService service, double amount) {
        System.out.println("Processing payment through AlphaSoft interface...");
        boolean result = service.processPayment(amount);
        if (result) {
            System.out.println("Payment processed successfully.");
        }
    }
}
