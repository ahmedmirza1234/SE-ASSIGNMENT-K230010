package exercise4.external;
//23k-0010

public class GlobalPayService {
    public void sendPayment(String currency, double amount) {
        System.out.println("[GlobalPayService] Processing " + amount + " " + currency);
    }
}