package exercise5.integration;
//23k-0010

import exercise5.core.PaymentService;
import exercise5.external.MockPayService;

public class MockPayIntegration implements PaymentService {
    private MockPayService mock;
    public MockPayIntegration(MockPayService mock) {
        this.mock = mock;
    }
    @Override
    public boolean processPayment(double amount) {
        mock.simulate(amount);
        System.out.println("[Test Mode] No real transaction executed.");
        return true;
    }
}