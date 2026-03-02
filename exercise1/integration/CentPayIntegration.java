package exercise1.integration;
//23k-0010

import exercise1.core.PaymentService;
import exercise1.external.CentPayService;

public class CentPayIntegration implements PaymentService {
    private CentPayService centService;

    public CentPayIntegration(CentPayService centService) {
        this.centService = centService;
    }

    @Override
    public boolean processPayment(double amount) {
        int cents = (int) (amount * 100);
        centService.payInCents(cents);
        return true;
    }
}