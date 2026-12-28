package Model;

public class CardPayment implements PaymentMethod {
    private String cardHolderName;
    private String cardNumber;
    private double availableLimit;

    public CardPayment(String cardHolderName, String cardNumber, double availableLimit) {
        if(cardHolderName == null || cardHolderName.isBlank()){
            throw new IllegalArgumentException("Card Holder Name cannot be null or blank");
        }

        if(cardNumber == null || !cardNumber.matches("\\d{16}")){
            throw new IllegalArgumentException("Card number must be exactly 16 digits.");
        }

        if(availableLimit <= 0){
            throw new IllegalArgumentException("Available limit must be greater than 0");
        }

        this.cardHolderName = cardHolderName;
        this.cardNumber = cardNumber;
        this.availableLimit = availableLimit;
    }

    @Override
    public String getName() {
        return "Card ending " + cardNumber.substring(12, 16);
    }

    @Override
    public double calculateFee(double orderTotal) {
        return orderTotal * 0.02;
    }

    @Override
    public boolean pay(double amount) {
        if(amount <= availableLimit){
            availableLimit -= amount;
            return true;
        }
        return false;
    }
}