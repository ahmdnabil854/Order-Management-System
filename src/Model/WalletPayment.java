package Model;

public class WalletPayment implements PaymentMethod{
    private String phoneNumber;
    private double balance;

    public WalletPayment(String phoneNumber, double balance) {
        if(phoneNumber == null || !phoneNumber.matches("\\d{11}") || phoneNumber.charAt(0) != '0' ||  phoneNumber.charAt(1) != '1'){
            throw new IllegalArgumentException("Invalid phone number");
        }

        if(balance < 0){
            throw new IllegalArgumentException("Invalid balance");
        }

        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }

    @Override
    public String getName() {
        return "“Wallet " + phoneNumber;
    }

    @Override
    public double calculateFee(double orderTotal) {
        return 0.0;
    }

    @Override
    public boolean pay(double amount) {
        if(amount <= balance){
            balance -= amount;
            return true;
        }
        return false;
    }
}