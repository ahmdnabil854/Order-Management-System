package Model;

public class BulkProduct extends Product {

    private final int bulkThreshold;
    private final double discountPercent;

    public BulkProduct(String id, String name, double basePrice,  int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);

        if(bulkThreshold < 2){
            throw new IllegalArgumentException("Bulk threshold must be at least 2.");
        }

        if(discountPercent <= 0 || discountPercent > 50){
            throw new IllegalArgumentException("Discount percent must be greater than 0 and at most 50.");
        }

        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        checkQuantity(quantity);

        double total = quantity * getBasePrice();
        double discounted = total * discountPercent / 100;
        if(quantity >= bulkThreshold){
            return total -  discounted;
        }
        return total;
    }

    @Override
    public String getPricingNote() {
        return String.format("%.0f%% off when buying %d or more.", discountPercent, bulkThreshold);    }
}