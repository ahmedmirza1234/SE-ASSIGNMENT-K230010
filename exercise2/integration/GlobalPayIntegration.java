package exercise2.integration;
//23k-0010

import exercise2.core.PaymentService;
import exercise2.external.GlobalPayService;

public class GlobalPayIntegration implements PaymentService {
    private GlobalPayService globalService;

    public GlobalPayIntegration(GlobalPayService globalService) {
        this.globalService = globalService;
    }

    @Override
    public boolean processPayment(double amount) {
        // default to USD for simplicity
        globalService.sendPayment("USD", amount);
        return true;
    }
}