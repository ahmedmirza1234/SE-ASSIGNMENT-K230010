package exercise3.client;

import exercise3.core.PaymentService;
import exercise3.external.ConfirmPayService;
import exercise3.integration.ConfirmPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Client initiating payment...");
        ConfirmPayService ext = new ConfirmPayService();
        PaymentService service = new ConfirmPayIntegration(ext);
        service.processPayment(300.0);
        System.out.println("Payment completed successfully.");
    }
}