package exercise4.integration;
//23k-0010

import exercise4.core.PaymentService;
import exercise4.external.LegacyPayService;

public class LegacyPayIntegration implements PaymentService {
    private LegacyPayService legacy;
    public LegacyPayIntegration(LegacyPayService legacy) {
        this.legacy = legacy;
    }
    @Override
    public boolean processPayment(double amount) {
        legacy.executePayment(amount);
        return true;
    }
}