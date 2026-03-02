package exercise3.integration;
//23k-0010

import exercise3.core.PaymentService;
import exercise3.external.ConfirmPayService;

public class ConfirmPayIntegration implements PaymentService {
    private ConfirmPayService service;

    public ConfirmPayIntegration(ConfirmPayService service) {
        this.service = service;
    }

    @Override
    public boolean processPayment(double amount) {
        String confirmation = service.pay(amount);
        System.out.println("[AlphaSoft Log] Payment successful -> " + confirmation + " :: Amount=" + amount);
        return true;
    }
}