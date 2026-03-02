package exercise4.integration;
//23k-0010

import exercise4.core.PaymentService;
import exercise4.external.GlobalPayService;

public class GlobalPayIntegration implements PaymentService {
    private GlobalPayService global;
    public GlobalPayIntegration(GlobalPayService global) {
        this.global = global;
    }
    @Override
    public boolean processPayment(double amount) {
        global.sendPayment("EUR", amount);
        return true;
    }
}