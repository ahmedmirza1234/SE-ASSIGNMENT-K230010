package exercise3.external;
//23k-0010

public class ConfirmPayService {
    public String pay(double amount) {
        System.out.println("[ConfirmPayService] processed " + amount);
        return "TXN-OK";
    }
}