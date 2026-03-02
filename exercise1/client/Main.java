package exercise1.client;

import exercise1.core.PaymentService;
import exercise1.external.CentPayService;
import exercise1.integration.CentPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Client initiating payment...");
        CentPayService cent = new CentPayService();
        PaymentService service = new CentPayIntegration(cent);
        service.processPayment(99.99);
        System.out.println("Payment completed successfully.");
    }
}