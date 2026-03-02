package base.client;
//23k-0010

import base.core.PaymentService;
import base.external.LegacyPayService;
import base.integration.LegacyPayIntegration;

public class Main {
    public static void main(String[] args) {
        System.out.println("Client initiating payment...");
        
        LegacyPayService legacyService = new LegacyPayService();
        PaymentService service = new LegacyPayIntegration(legacyService);
        
        service.processPayment(250.0);
        
        System.out.println("Payment completed successfully.");
    }
}
