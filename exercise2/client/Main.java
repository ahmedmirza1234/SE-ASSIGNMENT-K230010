package exercise2.client;

import exercise2.core.PaymentService;
import exercise2.external.GlobalPayService;
import exercise2.integration.GlobalPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Client initiating payment...");
        GlobalPayService gps = new GlobalPayService();
        PaymentService service = new GlobalPayIntegration(gps);
        service.processPayment(150.75);
        System.out.println("Payment completed successfully.");
    }
}