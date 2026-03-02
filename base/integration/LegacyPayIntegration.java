package base.integration;
//23k-0010

import base.core.PaymentService;
import base.external.LegacyPayService;

public class LegacyPayIntegration implements PaymentService {
    private LegacyPayService legacyService;

    public LegacyPayIntegration(LegacyPayService legacyService) {
        this.legacyService = legacyService;
    }

    @Override
    public boolean processPayment(double amount) {
        legacyService.executePayment(amount);
        return true;
    }
}
