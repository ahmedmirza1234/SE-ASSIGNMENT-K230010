package exercise4.client;

import exercise4.core.PaymentService;
import exercise4.external.LegacyPayService;
import exercise4.external.GlobalPayService;
import exercise4.integration.LegacyPayIntegration;
import exercise4.integration.GlobalPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Client initiating payment...");
        PaymentService current = new LegacyPayIntegration(new LegacyPayService());
        current.processPayment(120.0);
        
        System.out.println("[System] Payment provider switched.");
        System.out.println("Client initiating payment...");
        current = new GlobalPayIntegration(new GlobalPayService());
        current.processPayment(120.0);
        
        System.out.println("Payment completed successfully.");
    }
}